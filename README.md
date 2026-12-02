# studentmang – TP Docker (Atelier 4)

Spring Boot 3 / Java 17 application (REST API for students, H2 in-memory database).
Port: **8089**. VM: **192.168.33.10** (Jenkins is already on 8080).

Endpoints:

| Method | URL | Description |
|---|---|---|
| GET | `/` | `{"app":"studentmang","status":"UP"}` |
| GET | `/students` | list of students (2 loaded at startup) |
| GET | `/students/{id}` | one student |
| POST | `/students` | create (`{"firstName":"..","lastName":"..","email":".."}`) |
| PUT | `/students/{id}` | update |
| DELETE | `/students/{id}` | delete |

---

## 1. Push the project to GitHub (on Windows)

Create an **empty** repository `studentmang` on github.com (no README), then in PowerShell:

```powershell
cd C:\Users\raies\devops\studentmang
git remote add origin https://github.com/<your-user>/studentmang.git
git push -u origin main
```

## 2. Build the image (on the VM)

```bash
vagrant up && vagrant ssh
git clone https://github.com/<your-user>/studentmang.git
cd studentmang
cat Dockerfile                        # 📸 screenshot 1
docker build -t studentmang-app .
docker images                         # 📸 screenshot 2 (build + docker images)
```

The Dockerfile compiles the code with Maven inside Docker, so the VM needs nothing but Docker.

## 3. Test the image locally

```bash
docker run -d -p 8089:8089 --name studentmang-container studentmang-app
docker ps                             # 📸 screenshot 3
docker logs -f studentmang-container  # wait for "Started StudentmangApplication", Ctrl+C
```

In Postman or a browser on Windows: **GET http://192.168.33.10:8089/students** → 200 with 2 students. 📸 screenshot 4

## 5. Clean up

```bash
docker stop studentmang-container
docker rm studentmang-container
```

## 6. Jenkins pipeline

1. **Docker permissions for Jenkins** (once, on the VM):
   ```bash
   sudo usermod -aG docker jenkins
   sudo systemctl restart jenkins
   ```
2. **Docker Hub token**: hub.docker.com → Account settings → Personal access tokens → Generate (Read & Write).
3. **Jenkins credentials**: http://192.168.33.10:8080 → Manage Jenkins → Credentials → System → Global → Add Credentials
   - Kind: *Username with password*
   - Username: your Docker Hub username
   - Password: the token
   - ID: **`dockerhub-creds`**
4. In the `Jenkinsfile`, replace `your-dockerhub-username` with your username, then commit and push.
5. **Create the job**: New Item → `studentmang-pipeline` → *Pipeline* → Pipeline script from SCM → Git → your repo URL → branch `*/main` → Script Path `Jenkinsfile` → Save → **Build Now**.
6. 📸 screenshot 6: Stage View with all stages green (including *Création de l'image Docker* and *Push de l'image sur Docker Hub*).
7. 📸 screenshot 5: hub.docker.com → your repository `studentmang-app` with tags `latest` and the build number.

> If the Maven stage fails with `mvn: not found`, add Maven in Manage Jenkins → Tools (name `maven`) and add
> `tools { maven 'maven' }` under `agent any`, or delete the Maven stage: the Docker stage compiles by itself.

## Screenshots for the PDF (Blackboard)

1. Content of the Dockerfile
2. `docker build` + `docker images`
3. `docker ps`
4. Postman/browser: correct response from `/students`
5. Image on Docker Hub
6. Jenkins: Docker stages successful
