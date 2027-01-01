# انتشار در GitHub

تاریخچه واقعی Git به صورت محلی آماده شده، اما مخزن آنلاین و Pull Request هنوز ایجاد نشده‌اند. برای تکمیل مرحله ۵ باید در حساب خودتان مخزن خالی بسازید (بدون README خودکار) و مراحل زیر را انجام دهید.

اگر فایل zip را استخراج می‌کنید، پوشه project شامل .git و شاخه‌هاست. ابتدا در همان پوشه:

```bash
git log --oneline --graph --all
git branch
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git
```

برای اینکه بتوانید PR هر مرحله را واقعی ایجاد کنید، ابتدا main و develop آنلاین را با اولین commit بسازید (در Git Bash):

```bash
root=$(git rev-list --max-parents=0 main)
git push origin "$root:refs/heads/main"
git push origin "$root:refs/heads/develop"
git push origin domain-design initial-implementation architecture-refactoring uml-diagrams delivery
```

در GitHub به ترتیب PR با مقصد develop و مبدا domain-design، initial-implementation، architecture-refactoring، uml-diagrams و delivery باز و Merge کنید. از گزینه Create a merge commit استفاده کنید. در پایان PR از develop به main ایجاد و ادغام کنید.

نام واقعی حساب و مخزن را در README و گزارش (docs/report.html و سپس PDF) جایگزین عبارت «پس از ایجاد مخزن GitHub وارد شود» کنید. برای تولید دوباره PDF، فایل HTML را در Chrome/Edge باز کنید و Print → Save as PDF بزنید؛ تنظیمات A4 landscape و بدون header/footer مناسب است. سپس فایل‌ها را در یک commit با پیام `docs: Add GitHub repository link` و PR به develop و main منتقل کنید. اگر لازم است هویت commit از این پس به نام خودتان باشد، git config user.name و git config user.email را تنظیم کنید.

در صورت نیاز به فایل bundle مستقل: git bundle create todo.bundle --all
