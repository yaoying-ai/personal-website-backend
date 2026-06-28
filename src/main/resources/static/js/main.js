// Mobile hamburger menu
document.addEventListener("DOMContentLoaded", () => {
  const hamburger = document.querySelector(".hamburger");
  const navMenu = document.querySelector("nav ul");

  if (hamburger) {
    hamburger.addEventListener("click", () => {
      navMenu.classList.toggle("open");
    });
  }

  // Highlight active nav link
  const current = location.pathname.split("/").pop() || "index.html";
  document.querySelectorAll("nav ul li a").forEach((link) => {
    if (link.getAttribute("href") === current) {
      link.classList.add("active");
    }
  });

  // Contact form submission
  const contactForm = document.getElementById("contactForm");
  if (contactForm) {
    contactForm.addEventListener("submit", async (e) => {
      e.preventDefault();
      const status = document.getElementById("formStatus");
      const btn = document.getElementById("submitBtn");
      btn.disabled = true;
      btn.textContent = "发送中...";

      try {
        const res = await fetch("/api/contact", {
          method: "POST",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify({
            name: document.getElementById("name").value,
            email: document.getElementById("email").value,
            subject: document.getElementById("subject").value,
            message: document.getElementById("message").value,
          }),
        });
        const data = await res.json();
        if (data.success) {
          status.style.display = "block";
          status.style.background = "#d1fae5";
          status.style.color = "#065f46";
          status.textContent = data.message;
          contactForm.reset();
        }
      } catch (err) {
        status.style.display = "block";
        status.style.background = "#fee2e2";
        status.style.color = "#991b1b";
        status.textContent = "发送失败，请稍后重试。";
      } finally {
        btn.disabled = false;
        btn.textContent = "发送消息";
      }
    });
  }
});
