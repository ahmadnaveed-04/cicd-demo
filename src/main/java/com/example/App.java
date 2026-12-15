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
