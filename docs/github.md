# انتشار در GitHub

مخزن پروژه: [https://github.com/Amir-dev00/Practical-Midterm](https://github.com/Amir-dev00/Practical-Midterm)

شاخه‌های مراحل پروژه و سه tag اصلی با تاریخچه واقعی Git منتشر شدند و ادغام‌ها با Pull Request و Merge Commit انجام شدند. هیچ Force Push یا بازنویسی تاریخچه‌ای انجام نشده است. نسخه نهایی در شاخه main قرار دارد.

## Pull Requestهای مراحل پروژه

| شاخه | Pull Request | وضعیت |
| --- | --- | --- |
| domain-design | [#1](https://github.com/Amir-dev00/Practical-Midterm/pull/1) | Merged |
| initial-implementation | [#2](https://github.com/Amir-dev00/Practical-Midterm/pull/2) | Merged |
| architecture-refactoring | [#3](https://github.com/Amir-dev00/Practical-Midterm/pull/3) | Merged |
| uml-diagrams | [#4](https://github.com/Amir-dev00/Practical-Midterm/pull/4) | Merged |
| delivery | [#5](https://github.com/Amir-dev00/Practical-Midterm/pull/5) | Merged |
| report-update | [#6](https://github.com/Amir-dev00/Practical-Midterm/pull/6) | Merged |
| github-link | [#7](https://github.com/Amir-dev00/Practical-Midterm/pull/7) | Merged |
| develop → main | [#8](https://github.com/Amir-dev00/Practical-Midterm/pull/8) | Merged |

لینک مخزن در README و صفحه آخر گزارش درج شده است. آزمون‌های BehaviorTest روی نسخه اولیه و نهایی (۱۲ داستان)، RepositoryContractTest و اجرای CLI دوباره بررسی شدند.

## راهنمای اولیه (برای مرجع تاریخی)

مراحل زیر راهنمای اولیه پیش از انتشار بودند و دیگر نیازی به اجرای مجدد آن‌ها نیست.

در نسخه پیش از انتشار، تاریخچه واقعی Git به صورت محلی آماده شده بود و مخزن آنلاین و Pull Request هنوز ایجاد نشده بودند. برای تکمیل مرحله ۵ باید در حساب خودتان مخزن خالی بسازید (بدون README خودکار) و مراحل زیر را انجام دهید.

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
