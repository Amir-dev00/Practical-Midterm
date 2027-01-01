# To Do List

میان‌ترم عملی درس اصول طراحی نرم‌افزار

امیرحسین زمان زاده - 40213418

لینک مخزن: [https://github.com/Amir-dev00/Practical-Midterm](https://github.com/Amir-dev00/Practical-Midterm)

برنامه با Java 17 یا جدیدتر، بدون کتابخانه خارجی و بدون پایگاه داده اجرا می‌شود. داده‌ها فقط تا پایان اجرای برنامه در حافظه باقی می‌مانند.

## اجرا

در Linux / macOS:

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out todo.Main
```

در Windows PowerShell:

```powershell
mkdir out
javac -encoding UTF-8 -d out (Get-ChildItem src -Recurse -Filter *.java).FullName
java -cp out todo.Main
```

ابتدا ثبت‌نام و سپس ورود کنید. شماره عملیات مطابق داستان‌های کاربری است.
اولویت با اعداد 1 (کم)، 2 (متوسط) و 3 (زیاد) و تاریخ میلادی با قالب YYYY-MM-DD وارد می‌شود. برای کار بدون مهلت، ورودی تاریخ را خالی بگذارید. برای ویرایش فقط مقادیر مورد نظر را عوض کنید و سایر مقادیر را دوباره وارد کنید. برای حذف کار، y را وارد کنید.

## ساختار

- src/todo/model: مدل‌ها و اشیای مقداری
- src/todo/service: منطق برنامه، اعتبارسنجی، ورود و کنترل مالکیت
- src/todo/repository: واسط‌های مخزن و ذخیره‌سازی درون‌حافظه‌ای
- src/todo/cli: منوی خط فرمان و نمایش
- src/todo/Main.java: ساخت وابستگی‌ها و اجرای برنامه
- test/todo/BehaviorTest.java: آزمون شرایط پذیرش
- docs/diagrams: فایل‌های قابل ویرایش DOT/SVG و تصاویر نمودارها
- docs/repository-contracts.md: قرارداد واسط‌ها
- docs/initial-tests.txt و docs/final-tests.txt: اجرای آزمون قبل و بعد
- docs/report.pdf: گزارش نهایی فارسی (۲۳ صفحه، جلد اصلاح‌شده)
- docs/report-source.zip: فایل قابل ویرایش گزارش در Document Studio؛ پس از استخراج index.html را با Chrome یا Edge باز کنید.

## اجرای آزمون

```bash
javac -encoding UTF-8 -cp out -d out test/todo/BehaviorTest.java test/todo/RepositoryContractTest.java
java -cp out todo.BehaviorTest
java -cp out todo.RepositoryContractTest
```

نسخه اولیه با tag به نام initial-v1 و نسخه نهایی دارای گزارش اصلاح‌شده با tag به نام final-v3 مشخص شده است. نتایج انتشار و لینک Pull Requestهای واقعی در [docs/github.md](docs/github.md) قرار دارند. نسخه منتشرشده در شاخه main است.
