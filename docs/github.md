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
git push origin domain-design initial-implementation architecture-refactoring uml-diagrams delivery report-update
```

در GitHub به ترتیب PR با مقصد develop و مبدا domain-design، initial-implementation، architecture-refactoring، uml-diagrams، delivery و report-update باز و Merge کنید. از گزینه Create a merge commit استفاده کنید. در پایان PR از develop به main ایجاد و ادغام کنید.

نام واقعی حساب و مخزن را در README و گزارش جایگزین عبارت «پس از ایجاد مخزن GitHub وارد شود» کنید. برای ویرایش گزارش، docs/report-source.zip را استخراج کنید، index.html را در Chrome یا Edge باز کنید، Edit را بزنید و لینک مخزن را در آخرین صفحه وارد کنید. سپس با Print / PDF خروجی A4 بگیرید (Margins: None و Background graphics: On) و آن را جایگزین docs/report.pdf کنید. در صورت ذخیره نسخه قابل ویرایش، فایل منبع را هم به‌روز کنید. سپس تغییرها را با پیام `docs: Add GitHub repository link` ثبت و از طریق PR به develop و main منتقل کنید. اگر لازم است هویت commit از این پس به نام خودتان باشد، git config user.name و git config user.email را تنظیم کنید.

در صورت نیاز به فایل bundle مستقل: git bundle create todo.bundle --all
