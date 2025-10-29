# Jam Lead Integration (Java / Spring Boot)

שירות קטן שמקבל ליד דרך REST ושולח אותו ל־Lead.im בפורמט `application/x-www-form-urlencoded`.

 
  
## ⚙️ הרצה מקומית
דרישות: Java 17+, Maven 3.9+

```bash
mvn spring-boot:run
```

ברירת מחדל האפליקציה רצה על `http://localhost:8080`.

 משתני סביבה / קונפיג
ניתן להגדיר כמשתני סביבה או בקובץ `application.properties`:

```
LEADIM_FORM=104022
LEADIM_KEY=9305f4ecf1
LEADIM_BASE_URL=https://api.lead.im/v2/submit
```

(בקובץ כבר קיימות ברירות מחדל זהות).

 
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

# 
