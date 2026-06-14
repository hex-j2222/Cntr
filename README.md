# تطبيق Android - بناء عبر GitHub Actions

## كيفية البناء بدون Android Studio

### الخطوات:

1. **أنشئ repository جديد على GitHub**
   - اذهب إلى github.com
   - اضغط "New repository"
   - سمّه مثلاً: `my-android-app`

2. **ارفع الملفات**
   - اضغط "uploading an existing file"
   - ارفع جميع ملفات المشروع (احتفظ بنفس البنية)
   - أو استخدم git:
   ```bash
   git init
   git add .
   git commit -m "Initial commit"
   git remote add origin https://github.com/USERNAME/my-android-app.git
   git push -u origin main
   ```

3. **البناء التلقائي**
   - بمجرد رفع الكود، سيبدأ GitHub Actions تلقائياً
   - اذهب إلى تبويب **Actions** في الـ repository
   - ستجد workflow يعمل باسم "Build Android APK"

4. **تحميل الـ APK**
   - بعد انتهاء البناء (3-5 دقائق)
   - اضغط على الـ workflow run
   - في الأسفل ستجد قسم **Artifacts**
   - اضغط `app-debug-X` لتحميل الـ APK

---

## مواصفات التطبيق

| المواصفة | القيمة |
|---------|--------|
| minSdk | 21 (Android 5.0) |
| targetSdk | 35 (Android 15) |
| AGP | 8.10.0 |
| Gradle | 8.11.1 |
| JDK | 17 |

## الصلاحيات المطلوبة

- 📷 الكاميرا
- 📍 الموقع الدقيق + الخلفية
- 📁 الوصول لجميع الملفات
- 🔔 الإشعارات (Android 13+)
- 🔄 التشغيل مع الجهاز
- ⚡ العمل في الخلفية

## هيكل المشروع

```
AndroidApp/
├── .github/workflows/build.yml    ← GitHub Actions
├── app/
│   ├── src/main/
│   │   ├── java/com/myapp/surveillance/
│   │   │   ├── ui/
│   │   │   │   ├── PermissionActivity.java  ← شاشة الصلاحيات
│   │   │   │   ├── MainActivity.java        ← الشاشة الرئيسية
│   │   │   │   └── SideMenuActivity.java    ← القائمة الجانبية
│   │   │   └── service/
│   │   │       ├── PersistentService.java   ← خدمة دائمة
│   │   │       ├── BootReceiver.java        ← إقلاع مع الجهاز
│   │   │       └── RestartReceiver.java     ← إعادة التشغيل
│   │   ├── res/
│   │   │   ├── layout/                      ← واجهات المستخدم
│   │   │   ├── drawable/                    ← الأشكال والأيقونات
│   │   │   └── values/                      ← النصوص والثيمات
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
├── settings.gradle
├── gradle.properties
└── gradlew
```
