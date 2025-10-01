<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Portfolyx</title>
  <link rel="icon" href="/images/PLogo.png" type="image/x-icon" />
  <style>
    :root {
      --bg-hero: #f5f9ff;
      --bg-features: #f8fafd;
      --bg-about: #fdfaf5;
      --bg-testimonials: #fff6f0;
      --bg-footer: #f8fafb;
    }
    body {
      margin: 0;
      background: #fff;
      color: #1a2026;
      font-family: -apple-system, BlinkMacSystemFont, "SF Pro Display", "Segoe UI", Roboto, Arial,
        sans-serif;
      font-size: 1.18rem;
      min-height: 100vh;
      min-width: 100%;
    }
    header {
      width: 100%;
      padding: 20px 0;
      display: flex;
      justify-content: center;
      align-items: center;
      background: #fff;
    }
    header img {
      height: 42px;
      margin-right: 14px;
    }
    header span {
      font-size: 2.1rem;
      font-weight: 700;
      letter-spacing: -0.02em;
    }
    nav {
      display: flex;
      justify-content: center;
      gap: 36px;
      font-size: 1.05rem;
      margin-bottom: 16px;
      background: #fff;
    }
    nav a {
      text-decoration: none;
      color: #1a2026;
      opacity: 0.85;
      font-weight: 500;
      transition: color 0.16s;
    }
    nav a:hover {
      color: #0976fd;
      opacity: 1;
    }

    /* Section containers with light backgrounds and padding */
    .hero-section,
    .features-section,
    .about-section,
    .testimonials-section,
    .footer-section {
      padding-top: 60px;
      padding-bottom: 60px;
      margin-top: 40px;
      margin-bottom: 40px;
      box-sizing: border-box;
    }

    .hero-section {
      background: var(--bg-hero);
    }
    .features-section {
      background: var(--bg-features);
    }
    .about-section {
      background: var(--bg-about);
    }
    .testimonials-section {
      background: var(--bg-testimonials);
    }
    .footer-section {
      background: var(--bg-footer);
    }

    /* Internal content padding */
    .hero {
      padding-left: 24px;
      padding-right: 24px;
      padding-top: 38px;
      padding-bottom: 38px;
      text-align: center;
      max-width: 100%;
      margin: 0 auto;
    }
    .hero img {
      width: 83px;
      margin-bottom: 19px;
    }
    .hero-title {
      font-size: 2.5rem;
      font-weight: 700;
      letter-spacing: -0.03em;
      margin-bottom: 14px;
    }
    .hero-desc {
      color: #80848a;
      font-size: 1.23rem;
      font-weight: 400;
      line-height: 1.6;
      margin-bottom: 28px;
    }
    .cta-btn {
      background: #0976fd;
      color: #fff;
      border: none;
      border-radius: 11px;
      padding: 17px 38px;
      font-size: 1.13em;
      font-weight: 600;
      letter-spacing: 0.01em;
      box-shadow: 0 2px 8px rgba(0, 130, 255, 0.12);
      text-decoration: none;
      transition: background 0.17s, transform 0.13s;
      outline: none;
      display: inline-block;
    }
    .cta-btn:hover,
    .cta-btn:focus {
      background: #1a43a5;
      transform: scale(1.04);
    }

    main {
      max-width: 100%;
      margin: 0 auto 0 auto;
      padding-left: 20px;
      padding-right: 20px;
    }
    h2 {
      margin-top: 44px;
      margin-bottom: 14px;
      font-size: 1.45rem;
      font-weight: 700;
      text-align: center;
      letter-spacing: -0.01em;
    }
    .features {
      display: flex;
      flex-direction: column;
      gap: 26px;
      margin-top: 0;
      margin-bottom: 32px;
      padding-left: 20px;
      padding-right: 20px;
    }
    .feature {
      font-size: 1.11rem;
      color: #3b4352;
      text-align: center;
      padding: 0 2vw;
      line-height: 1.52;
    }
    .about-blurb {
      color: #85899d;
      text-align: center;
      margin-bottom: 36px;
      padding: 16px 20px;
      font-size: 1.07rem;
    }
    .testimonials {
      display: flex;
      flex-direction: column;
      gap: 26px;
      margin-bottom: 32px;
      padding-left: 20px;
      padding-right: 20px;
    }
    .testimonial {
      font-size: 1.11rem;
      color: #796300;
      text-align: center;
      padding: 0 2vw;
      line-height: 1.52;
      font-style: italic;
      margin: 0;
    }
    .author {
      color: #1a2026;
      font-style: normal;
      font-weight: 600;
      margin-top: 7px;
      display: inline-block;
    }
    footer {
      margin-top: 50px;
      text-align: center;
      font-size: 1rem;
      color: #bfc3c9;
      padding: 26px 16px 22px 16px;
      max-width: 100%;
    }

    @media (max-width: 480px) {
      .hero,
      main {
        max-width: 100%;
        padding: 0 2vw;
      }
      .hero-title {
        font-size: 1.25rem;
      }
      .author {
        font-size: 0.99em;
      }
    }
  </style>
</head>
<body>
  <header>
    <img src="/images/PLogo.png" alt="Portfolyx Logo" /><span>Portfolyx</span>
  </header>
  <nav>
    <a href="#about">About</a>
    <a href="#features">Features</a>
    <a href="#testimonials">Stories</a>
    <a href="adminlogin" style="color: #0976fd; font-weight: 600">Sign Up</a>
  </nav>

  <div class="hero-section">
    <section class="hero">
      <img src="/images/PLogo.png" alt="Portfolyx Logo" />
      <div class="hero-title">A Better Home for Student Projects</div>
      <div class="hero-desc">
        Portfolyx helps students and educators organize, showcase, and share project work in the
        cleanest digital space possible.
      </div>
      <a href="adminlogin" class="cta-btn">Get Started</a>
    </section>
  </div>

  <main>
    <div class="features-section">
      <h2 id="features">Incredibly Simple Features</h2>
      <div class="features">
        <div class="feature">
          <strong>Effortless Showcasing:</strong> Highlight all projects—academic or personal—in a clear,
          streamlined timeline.
        </div>
        <div class="feature">
          <strong>Visible Progress:</strong> Instantly see growth, iterations, and milestones in a distraction-free
          view.
        </div>
        <div class="feature">
          <strong>Seamless Sharing:</strong> Collaborate and receive feedback with only the essentials—no clutter.
        </div>
      </div>
    </div>

    <div class="about-section">
      <h2 id="about">Designed for Focus</h2>
      <div class="about-blurb">
        Portfolyx is built on Steve Jobs’ values: usability, clarity, and design that serves the user—never
        distracts.
      </div>
    </div>

    <div class="testimonials-section">
      <h2 id="testimonials" style="color: #ef6c00">What Our Users Say</h2>
      <div class="testimonials">
        <div class="testimonial">
          “Portfolyx made my college applications organized and stress-free.”
          <div class="author">— Neha, Student</div>
        </div>
        <div class="testimonial">
          “Reviewing student work is focused and fast—I can actually give better feedback.”
          <div class="author">— Prof. Kumar, Educator</div>
        </div>
      </div>
    </div>
  </main>

  <div class="footer-section">
    <footer>&copy; 2025 Portfolyx. Clean, minimal, and made for you.</footer>
  </div>
</body>
</html>
