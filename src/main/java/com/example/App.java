package com.example;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class App {

    private static final String PAGE = """
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>My CI/CD Pipeline</title>
<style>
  * { box-sizing: border-box; margin: 0; padding: 0; }
  body {
    font-family: -apple-system, "Segoe UI", Roboto, Arial, sans-serif;
    background: linear-gradient(135deg, #0f172a 0%, #1e1b4b 50%, #312e81 100%);
    color: #e2e8f0;
    min-height: 100vh;
  }
  .wrap { max-width: 960px; margin: 0 auto; padding: 48px 20px; }
  .badge {
    display: inline-block; padding: 6px 14px; border-radius: 999px;
    background: rgba(34,197,94,0.15); color: #4ade80; font-size: 14px;
    border: 1px solid rgba(74,222,128,0.4);
  }
  h1 { font-size: 46px; margin: 20px 0 12px; line-height: 1.15; color: #fff; }
  h1 span { color: #818cf8; }
  .sub { font-size: 18px; color: #94a3b8; max-width: 640px; line-height: 1.6; }
  h2 { margin: 56px 0 20px; font-size: 24px; color: #fff; }
  .grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(170px, 1fr)); gap: 16px; }
  .card {
    background: rgba(255,255,255,0.06); border: 1px solid rgba(255,255,255,0.12);
    border-radius: 16px; padding: 22px 18px; text-align: center;
  }
  .card .icon { font-size: 34px; margin-bottom: 10px; }
  .card h3 { font-size: 17px; color: #fff; margin-bottom: 6px; }
  .card p { font-size: 14px; color: #94a3b8; line-height: 1.5; }
  .step { color: #818cf8; font-size: 13px; font-weight: 600; margin-bottom: 8px; }
  .stats { display: flex; gap: 16px; flex-wrap: wrap; margin-top: 8px; }
  .stat {
    flex: 1; min-width: 140px; background: rgba(129,140,248,0.12);
    border-radius: 14px; padding: 18px; text-align: center;
  }
  .stat b { display: block; font-size: 28px; color: #fff; }
  .stat small { color: #94a3b8; }
  footer { margin-top: 64px; text-align: center; color: #64748b; font-size: 14px; }
</style>
</head>
<body>
<div class="wrap">
  <span class="badge">&#9679; Live and deployed automatically</span>
  <h1>Hello from my <span>CI/CD pipeline</span></h1>
  <p class="sub">
    Is website ko kisi ne haath se upload nahi kiya. Code GitHub par push hua,
    aur baaqi sab kuch Jenkins ne khud kiya: build, quality check, Docker image
    aur deploy.
  </p>

  <h2>Pipeline kaise chalti hai</h2>
  <div class="grid">
    <div class="card"><div class="step">STEP 1</div><div class="icon">&#128221;</div><h3>GitHub</h3><p>Code push hota hai aur webhook Jenkins ko bulata hai.</p></div>
    <div class="card"><div class="step">STEP 2</div><div class="icon">&#128295;</div><h3>Jenkins + Maven</h3><p>Code build hota hai aur app.jar banta hai.</p></div>
    <div class="card"><div class="step">STEP 3</div><div class="icon">&#128269;</div><h3>SonarQube</h3><p>Code ki quality aur ghaltiyan check hoti hain.</p></div>
    <div class="card"><div class="step">STEP 4</div><div class="icon">&#128051;</div><h3>Docker Hub</h3><p>Image banti hai aur online save hoti hai.</p></div>
    <div class="card"><div class="step">STEP 5</div><div class="icon">&#9729;&#65039;</div><h3>AWS Server</h3><p>Naya container chalta hai aur website update hoti hai.</p></div>
  </div>

  <h2>Is project mein</h2>
  <div class="stats">
    <div class="stat"><b>3</b><small>AWS servers</small></div>
    <div class="stat"><b>5</b><small>Pipeline stages</small></div>
    <div class="stat"><b>0</b><small>Manual steps</small></div>
  </div>

  <footer>Built with Jenkins, SonarQube, Docker and AWS</footer>
</div>
</body>
</html>
""";

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", exchange -> {
            byte[] body = PAGE.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });
        server.start();
    }
}
