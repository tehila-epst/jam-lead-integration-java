# Jam Lead Integration (Java / Spring Boot)

שירות קטן שמקבל ליד דרך REST ושולח אותו ל־Lead.im בפורמט `application/x-www-form-urlencoded`.

## ✨ מה יש כאן
- Endpoint: `POST /api/leads`
- ולידציה: `name`, `phone` – חובה
- שליחה ל־Lead.im עם `lm_form`, `lm_key`, `lm_redirect=no`
- לוגים בסיסיים (בקשה יוצאת/תגובה/שגיאות)
- בדיקות: בדיקות ולידציה (MockMvc) + בדיקת אינטגרציה עם Mock ל־RestTemplate
- Postman Collection לדוגמאות הצלחה/שגיאה
  
## ⚙️ הרצה מקומית
דרישות: Java 17+, Maven 3.9+

```bash
mvn spring-boot:run
```

ברירת מחדל האפליקציה רצה על `http://localhost:8080`.

## 🔐 משתני סביבה / קונפיג
ניתן להגדיר כמשתני סביבה או בקובץ `application.properties`:

```
LEADIM_FORM=104022
LEADIM_KEY=9305f4ecf1
LEADIM_BASE_URL=https://api.lead.im/v2/submit
```

(בקובץ כבר קיימות ברירות מחדל זהות).

## 📡 API
### POST `/api/leads`
Body (JSON):
```json
{
  "name": "שם פרטי",
  "lname": "שם משפחה",
  "email": "mail@example.com",
  "phone": "+972501234567"
}
```

תשובת הצלחה (דוגמה):
```json
{
  "result": "LEAD_SUBMITTED",
  "data": "{"result":"12345"}"
}
```

תשובת שגיאה (ולידציה):
```json
{
  "error": "validation_failed",
  "details": ["name: name is required"]
}
```

## 🧪 בדיקות
```bash
mvn test
```

- `ValidationTest` – בודק שגיאות ולידציה (חסרים name/phone).
- `IntegrationMockTest` – מראה שימוש ב־MockRestServiceServer ל־Lead.im (ללא קריאה אמיתית).

## 📬 Postman Collection
קובץ: `postman_collection.json` כולל:
- **Lead - success** – בקשה תקינה.
- **Lead - missing name** – שגיאת ולידציה.
סביבה (Environment) עם משתנים: `base_url`, `lm_form`, `lm_key`.

## 🧱 מבנה הפרויקט
```
src/
  main/
    java/com/example/jamlead/
      JamLeadIntegrationApplication.java
      config/RestConfig.java
      controller/LeadController.java
      dto/LeadRequest.java
      service/LeadSubmissionService.java
    resources/
      application.properties
  test/java/com/example/jamlead/
      ValidationTest.java
      IntegrationMockTest.java
postman_collection.json
README.md
pom.xml
```

---

## 🚀 איך להעלות ל־GitHub (צעד-צעד)
1. צרי חשבון ב־https://github.com (אם אין).
2. לחצי על **New** כדי ליצור Repository חדש (Public), בשם: `jam-lead-integration-java`.
3. במחשב שלך, פתחי טרמינל בתיקייה של הפרויקט:
   ```bash
   git init
   git add .
   git commit -m "Initial commit: Jam Lead Integration (Java)"
   git branch -M main
   git remote add origin https://github.com/USERNAME/jam-lead-integration-java.git
   git push -u origin main
   ```
4. החליפי את `USERNAME` בשם המשתמש שלך.
5. שלחי את הקישור שקיבלת ב־GitHub כמענה למטלה.

> טיפים:
> - ודאי שה־repo **ציבורי** (Public).
> - אפשר להוסיף קובץ LICENSE (אופציונלי).
> - שמרי על README ברור — זה נמדד!

בהצלחה! ☕
