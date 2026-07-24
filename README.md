# Lab05 — Coffee Menu Service

REST API สำหรับจัดการรายการเมนูกาแฟ (CRUD) ด้วย Spring Boot

## วิธีรัน

```bash
# Clone repo
git clone https://github.com/thanaphat06/Lab5_6733804040_4.git
cd Lab05_Spring_Been_Scope

# รันโปรเจกต์
mvn spring-boot:run
```

แอปจะรันที่ `http://localhost:8080`

## ตัวอย่างการเรียก API (curl)

### 1. ดูเมนูทั้งหมด
```bash
curl http://localhost:8080/coffees
```

### 2. ดูเมนูตาม id
```bash
curl http://localhost:8080/coffees/1
```

### 3. เพิ่มเมนูใหม่
```bash
curl -X POST http://localhost:8080/coffees \
     -H "Content-Type: application/json" \
     -d '{"name":"Cappuccino","price":60.0}'
```

### 4. แก้ไขเมนู
```bash
curl -X PUT http://localhost:8080/coffees/2 \
     -H "Content-Type: application/json" \
     -d '{"name":"Latte","price":50.0}'
```

### 5. ลบเมนู
```bash
curl -X DELETE http://localhost:8080/coffees/3
```

## โครงสร้างโปรเจกต์

```
src/main/java/com/example/coffeemenu/
├── CoffeeMenuApplication.java   ← Main class
├── Coffee.java                  ← Model
├── CoffeeService.java           ← Service (logic + List ใน memory)
└── CoffeeController.java        ← Controller (REST endpoints)
```

## Endpoints

| Method | Path | ทำอะไร |
|--------|------|--------|
| GET | /coffees | ดูเมนูทั้งหมด |
| GET | /coffees/{id} | ดูเมนู 1 รายการ |
| POST | /coffees | เพิ่มเมนูใหม่ |
| PUT | /coffees/{id} | แก้ไขเมนู |
| DELETE | /coffees/{id} | ลบเมนู |
"# Lab5_6733804040_4" 
