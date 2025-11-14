# Gym Management System

A comprehensive Java-based system designed to manage all aspects of a modern gymnasium, from member tracking to equipment maintenance and payment processing.

---

## Description

The Gym Management System is a complete solution for gym owners and managers to organize and streamline their operations. It handles multiple interconnected components such as members, trainers, classes, equipment, and payments in a unified platform.

### The Problem

Managing a gym involves juggling multiple complex tasks simultaneously:

- **Member Data Chaos**: Tracking hundreds of members with different subscription types, statuses, and renewal dates becomes unmanageable with traditional methods
- **Trainer Scheduling Nightmare**: Assigning trainers to multiple classes and managing their schedules is error-prone
- **Overcrowded Classes**: Without proper capacity management, classes become overcrowded and unsafe
- **Equipment Tracking Issues**: No visibility into which equipment is available, under maintenance, or assigned to specific classes
- **Payment Management Headaches**: Difficulty tracking who paid, who hasn't, and identifying overdue payments
- **Membership Renewal Confusion**: Manual tracking of expired memberships and complex renewal processes

### The Solution

This system provides an integrated platform that:

- ✅ Automatically organizes member data with intelligent status tracking
- ✅ Manages trainer assignments and class schedules efficiently
- ✅ Controls class capacity to prevent overcrowding
- ✅ Tracks equipment status (Available/Under Maintenance) and assignments
- ✅ Monitors payments and automatically identifies overdue accounts
- ✅ Simplifies membership renewal with automated status updates
- ✅ Generates comprehensive reports for business insights

---

## System Architecture

### Core Components

```
GymManagement (Main Controller)
    ├── Member (Member profiles and subscriptions)
    ├── Trainer (Trainer profiles and class assignments)
    ├── GymClass (Classes with capacity management)
    ├── Equipment (Equipment tracking and maintenance)
    └── Payment (Payment processing and tracking)
```

### Data Flow Workflow

```
1. INITIALIZATION
   └─→ Create GymManagement instance

2. SETUP PHASE
   ├─→ Add Members (with subscription info)
   ├─→ Add Trainers (with specialties)
   ├─→ Create Classes (assign trainers, set capacity)
   └─→ Register Equipment

3. OPERATIONAL PHASE
   ├─→ Add Members to Classes (with capacity validation)
   ├─→ Assign Equipment to Classes
   ├─→ Track Member Payments
   └─→ Monitor Equipment Status

4. MAINTENANCE PHASE
   ├─→ Update Member Memberships
   ├─→ Mark Payments as Paid/Overdue
   ├─→ Update Equipment Status
   └─→ Generate Reports

5. REPORTING PHASE
   └─→ View comprehensive statistics and data
```

---

## Installation

### Requirements

- Java 8 or higher
- No external dependencies

### Setup Steps

1. **Clone/Download the project files**

   ```
   Equipment.java
   GymClass.java
   GymManagement.java
   Main.java
   Member.java
   Payment.java
   Trainer.java
   ```

2. **Navigate to the project directory**

   ```powershell
   cd "C:\Users\[YourUsername]\3D Objects\GymSystem"
   ```

3. **Compile all Java files**

   ```powershell
   javac *.java
   ```

4. **Run the application**
   ```powershell
   java Main
   ```

---

## Usage

### Quick Start Example

```java
// 1. Create the management system
GymManagement gym = new GymManagement();

// 2. Add members
Member member1 = new Member(1, "Ahmed Mohamed", "01012345678",
                            "Monthly", "Active", LocalDate.now().plusMonths(1));
gym.addMember(member1);

// 3. Add trainers
Trainer trainer1 = new Trainer(101, "Ahmed Athlete", "Strength Training");
gym.addTrainer(trainer1);

// 4. Create classes
GymClass class1 = new GymClass(201, "Weight Lifting", trainer1,
                               LocalDateTime.now().plusDays(1), 20);
gym.addClass(class1);

// 5. Assign members to classes
class1.addMember(member1);

// 6. Track equipment
Equipment eq1 = new Equipment(301, "Treadmill");
eq1.assignToClass(class1);
gym.addEquipment(eq1);

// 7. Process payments
Payment payment1 = new Payment(401, member1, 100.0, LocalDate.now());
gym.addPayment(payment1);

// 8. Generate report
gym.generateReport();
```

### Key Operations

#### Member Management

```java
// Create a member
Member member = new Member(1, "John Doe", "01012345678", "Monthly", "Active", LocalDate.now().plusMonths(1));

// Check if membership is active
if (member.isMembershipActive()) {
    System.out.println("Membership is valid");
}

// Renew membership
member.renewMembership(LocalDate.now().plusMonths(1));

// Update member details
member.updateDetails("John Doe", "01087654321", "Yearly");
```

#### Trainer Assignment

```java
// Create a trainer
Trainer trainer = new Trainer(101, "Ahmed Athlete", "Strength Training");

// Assign trainer to a class
trainer.assignClass(gymClass);

// View trainer's schedule
List<String> schedule = trainer.getSchedule();
for (String slot : schedule) {
    System.out.println(slot);
}
```

#### Class Capacity Control

```java
// Create a class with max capacity of 20
GymClass class1 = new GymClass(201, "Weight Lifting", trainer,
                               LocalDateTime.now().plusDays(1), 20);

// Add member (validates capacity)
boolean added = class1.addMember(member);
if (!added) {
    System.out.println("Class is full!");
}

// Check current capacity
int current = class1.getCurrentCapacity();
int max = class1.getMaxCapacity();
System.out.println("Capacity: " + current + "/" + max);
```

#### Equipment Management

```java
// Create equipment
Equipment eq = new Equipment(301, "Treadmill");

// Assign to class
eq.assignToClass(class1);

// Mark as under maintenance
eq.markAsUnderMaintenance();

// Mark as available
eq.markAsAvailable();
```

#### Payment Tracking

```java
// Create payment
Payment payment = new Payment(401, member, 100.0, LocalDate.now());

// Mark as paid
payment.markAsPaid();

// Check if overdue
if (payment.isOverdue()) {
    System.out.println("Payment is overdue!");
}
```

---

## Features

### 1. **Member Management**

- Store comprehensive member information
- Track subscription types (Monthly, Yearly, etc.)
- Monitor membership status (Active, Expired)
- Automatic status updates upon renewal
- Member detail updates

### 2. **Trainer Management**

- Register trainers with specialties
- Assign trainers to multiple classes
- View trainer schedules
- Track class assignments

### 3. **Class Management**

- Create classes with flexible capacity limits
- Prevent overcrowding with automatic capacity validation
- Add/remove members from classes
- Automatic duplicate prevention
- View class details and current capacity

### 4. **Equipment Tracking**

- Register and track all equipment
- Maintain equipment status (Available/Under Maintenance)
- Assign equipment to specific classes
- Easy maintenance marking
- Equipment availability reporting

### 5. **Payment Processing**

- Record member payments with due dates
- Track payment status (Paid/Pending/Overdue)
- Automatic overdue detection
- Payment history per member
- Generate payment statistics

### 6. **Reporting System**

- Comprehensive gym statistics
- Member count and status breakdown
- Trainer information and workload
- Class capacity utilization
- Equipment status summary
- Payment statistics (total, paid, pending, overdue)

---

## Workflow Explanation

### Complete Operational Flow

#### Phase 1: System Initialization

```
User starts application
    ↓
GymManagement instance created
    ↓
Empty lists initialized for:
- Members
- Trainers
- Classes
- Equipment
- Payments
```

#### Phase 2: Data Entry

```
Add Members
    ↓
Add Trainers
    ↓
Create Classes (assign trainers)
    ↓
Register Equipment
```

#### Phase 3: Class Setup

```
Create GymClass with trainer and capacity
    ↓
Add members to class (validates capacity)
    ↓
Assign trainer to class
    ↓
Assign equipment to class
```

#### Phase 4: Payment Processing

```
Create Payment records
    ↓
Monitor payment status
    ↓
Mark payments as paid
    ↓
System identifies overdue payments
```

#### Phase 5: Membership Management

```
Check member status
    ↓
If expired → Offer renewal
    ↓
Update membership end date
    ↓
Change status to Active
```

#### Phase 6: Equipment Maintenance

```
Monitor equipment status
    ↓
If needs maintenance → Mark as "Under Maintenance"
    ↓
Remove from class assignment
    ↓
After repair → Mark as "Available"
    ↓
Reassign to class
```

#### Phase 7: Reporting

```
Call gym.generateReport()
    ↓
Display all members (with status)
    ↓
Display all trainers (with assignments)
    ↓
Display all classes (with capacity)
    ↓
Display payment statistics
    ↓
Display equipment status
```

---

## Program Execution Flow

When you run `java Main`, the program:

1. **Creates a GymManagement instance**
2. **Adds sample members** with different subscription types and statuses
3. **Registers trainers** with their specialties
4. **Creates gym classes** and assigns trainers
5. **Adds members to classes** (demonstrates capacity management)
6. **Registers equipment** and assigns them to classes
7. **Demonstrates equipment maintenance** functionality
8. **Creates payment records** for members
9. **Marks payments** as paid or checks for overdue status
10. **Demonstrates membership renewal** for expired members
11. **Generates a comprehensive report** showing:
    - All members and their membership status
    - All trainers and their class assignments
    - All classes with current capacity
    - Payment statistics
    - Equipment status summary

---

## Class Descriptions

### Member Class

- **Attributes**: ID, Name, Phone, Membership Type, Status, End Date
- **Key Methods**:
  - `isMembershipActive()`: Check if membership is valid
  - `renewMembership()`: Renew membership with new end date
  - `updateDetails()`: Update member information

### Trainer Class

- **Attributes**: ID, Name, Specialty, Assigned Classes List
- **Key Methods**:
  - `assignClass()`: Assign trainer to a class
  - `removeClass()`: Remove trainer from a class
  - `getSchedule()`: Get trainer's class schedule

### GymClass Class

- **Attributes**: ID, Name, Trainer, Schedule, Max Capacity, Members List
- **Key Methods**:
  - `addMember()`: Add member with capacity validation
  - `removeMember()`: Remove member from class
  - `isFull()`: Check if class is at capacity
  - `getCurrentCapacity()`: Get current member count

### Equipment Class

- **Attributes**: ID, Name, Status, Assigned Class
- **Key Methods**:
  - `assignToClass()`: Assign to a specific class
  - `removeFromClass()`: Unassign from class
  - `markAsUnderMaintenance()`: Set maintenance status
  - `markAsAvailable()`: Set available status

### Payment Class

- **Attributes**: ID, Member, Amount, Payment Date, Paid Status
- **Key Methods**:
  - `markAsPaid()`: Mark payment as completed
  - `isOverdue()`: Check if payment is overdue (compared to current date)

### GymManagement Class

- **Core Methods**:
  - `addMember()`, `removeMember()`: Member management
  - `addTrainer()`: Trainer management
  - `addClass()`: Class management
  - `addEquipment()`: Equipment management
  - `addPayment()`: Payment management
  - `generateReport()`: Comprehensive reporting

---

## Sample Output

Running the program produces:

```
============================================
     GYM MANAGEMENT SYSTEM
============================================

PROBLEM 1: Tracking Member Data
   - Need to store: name, phone, membership type, status, end date
   - Must identify active vs expired memberships

SOLUTION: Create Member objects with proper data structure
   Added 3 members with all their information stored properly
   Member1 Status: Active
   Member3 Status: Expired

[... continues through all problems and solutions ...]

============================================
     COMPREHENSIVE GYM REPORT
============================================

===== GYM MANAGEMENT REPORT =====
--- MEMBERS (3) ---
ID: 1, Name: Ahmed Mohamed, Membership: Monthly, Status: Active
ID: 2, Name: Fatima Ali, Membership: Yearly, Status: Active
ID: 3, Name: Sara Khalid, Membership: Monthly, Status: Active

[... continues with detailed statistics ...]
```

---

## Future Enhancements

Potential features for future versions:

- Database integration (MySQL, PostgreSQL)
- GUI interface (JavaFX, Swing)
- Email notifications for overdue payments
- SMS reminders for class bookings
- Member attendance tracking
- Performance analytics and charts
- Mobile app integration
- Multi-gym management support
- Advanced reporting with export options (PDF, Excel)

---

## License

This project is open source and available for educational and commercial use.

---

## Support

For issues, questions, or suggestions, please review the code documentation or contact the development team.

---

**Version**: 1.0  
**Last Updated**: November 2025  
**Language**: Java 8+

---

---

# نظام إدارة الصالة الرياضية

نظام شامل قائم على Java مصمم لإدارة جميع جوانب الصالة الرياضية الحديثة، من تتبع الأعضاء إلى صيانة المعدات ومعالجة الدفعات.

---

## الوصف

نظام إدارة الصالة الرياضية هو حل شامل لأصحاب وإدارة الصالات لتنظيم وتبسيط عملياتهم. يتعامل مع مكونات متعددة مترابطة مثل الأعضاء والمدربين والفصول والمعدات والدفعات في منصة موحدة.

### المشكلة

إدارة صالة رياضية تتطلب التعامل مع مهام معقدة متعددة في نفس الوقت:

- **فوضى بيانات الأعضاء**: تتبع مئات الأعضاء بأنواع اشتراكات مختلفة وحالات وتواريخ تجديد مختلفة يصبح غير قابل للإدارة بالطرق التقليدية
- **كابوس جدولة المدربين**: تعيين المدربين لفصول متعددة وإدارة جداولهم يكون عرضة للأخطاء
- **الفصول المكتظة**: بدون إدارة صحيحة للسعة، تصبح الفصول مكتظة وغير آمنة
- **مشاكل تتبع المعدات**: عدم القدرة على معرفة أي معدة متاحة أو تحت الصيانة أو مخصصة لفصول محددة
- **مشاكل إدارة الدفعات**: صعوبة تتبع من دفع وسجل الدفعات المتأخرة
- **ارتباك تجديد الاشتراكات**: متابعة يدوية للاشتراكات المنتهية وعمليات تجديد معقدة

### الحل

يوفر هذا النظام منصة متكاملة:

- ✅ تنظيم بيانات الأعضاء تلقائياً مع تتبع ذكي للحالة
- ✅ إدارة تعيينات المدربين وجداول الفصول بكفاءة
- ✅ التحكم في سعة الفصول لمنع الاكتظاظ
- ✅ تتبع حالة المعدات (متاحة/تحت الصيانة) والتخصيصات
- ✅ مراقبة الدفعات وتحديد الحسابات المتأخرة تلقائياً
- ✅ تبسيط تجديد الاشتراكات مع تحديثات الحالة التلقائية
- ✅ إنشاء تقارير شاملة لرؤى تجارية

---

## هيكل النظام

### المكونات الأساسية

```
إدارة الصالة (المتحكم الرئيسي)
    ├── عضو (ملفات الأعضاء والاشتراكات)
    ├── مدرب (ملفات المدربين وتعيينات الفصول)
    ├── فصل الصالة (الفصول مع إدارة السعة)
    ├── معدة (تتبع المعدات والصيانة)
    └── دفعة (معالجة الدفعات والتتبع)
```

### سير البيانات

```
1. التهيئة
   └─→ إنشاء نسخة من GymManagement

2. مرحلة الإعداد
   ├─→ إضافة الأعضاء (مع معلومات الاشتراك)
   ├─→ إضافة المدربين (مع التخصصات)
   ├─→ إنشاء الفصول (تعيين المدربين، تحديد السعة)
   └─→ تسجيل المعدات

3. المرحلة التشغيلية
   ├─→ إضافة الأعضاء إلى الفصول (مع التحقق من السعة)
   ├─→ تخصيص المعدات للفصول
   ├─→ تتبع دفعات الأعضاء
   └─→ مراقبة حالة المعدات

4. مرحلة الصيانة
   ├─→ تحديث اشتراكات الأعضاء
   ├─→ تعليم الدفعات كمدفوعة/متأخرة
   ├─→ تحديث حالة المعدات
   └─→ إنشاء التقارير

5. مرحلة التقرير
   └─→ عرض الإحصائيات والبيانات الشاملة
```

---

## التثبيت

### المتطلبات

- Java 8 أو أحدث
- بدون مكتبات خارجية

### خطوات الإعداد

1. **تحميل/استنساخ ملفات المشروع**

   ```
   Equipment.java
   GymClass.java
   GymManagement.java
   Main.java
   Member.java
   Payment.java
   Trainer.java
   ```

2. **الانتقال إلى مجلد المشروع**

   ```powershell
   cd "C:\Users\[اسم المستخدم]\3D Objects\GymSystem"
   ```

3. **ترجمة ملفات Java**

   ```powershell
   javac *.java
   ```

4. **تشغيل التطبيق**
   ```powershell
   java Main
   ```

---

## الاستخدام

### مثال البدء السريع

```java
// 1. إنشاء نظام الإدارة
GymManagement gym = new GymManagement();

// 2. إضافة الأعضاء
Member member1 = new Member(1, "أحمد محمد", "01012345678",
                            "شهري", "نشط", LocalDate.now().plusMonths(1));
gym.addMember(member1);

// 3. إضافة المدربين
Trainer trainer1 = new Trainer(101, "أحمد الرياضي", "تدريب القوة");
gym.addTrainer(trainer1);

// 4. إنشاء الفصول
GymClass class1 = new GymClass(201, "رفع الأثقال", trainer1,
                               LocalDateTime.now().plusDays(1), 20);
gym.addClass(class1);

// 5. تخصيص الأعضاء للفصول
class1.addMember(member1);

// 6. تتبع المعدات
Equipment eq1 = new Equipment(301, "جهاز المشي");
eq1.assignToClass(class1);
gym.addEquipment(eq1);

// 7. معالجة الدفعات
Payment payment1 = new Payment(401, member1, 100.0, LocalDate.now());
gym.addPayment(payment1);

// 8. إنشاء التقرير
gym.generateReport();
```

### العمليات الأساسية

#### إدارة الأعضاء

```java
// إنشاء عضو
Member member = new Member(1, "عبد الله", "01012345678", "شهري", "نشط", LocalDate.now().plusMonths(1));

// التحقق من نشاط الاشتراك
if (member.isMembershipActive()) {
    System.out.println("الاشتراك صالح");
}

// تجديد الاشتراك
member.renewMembership(LocalDate.now().plusMonths(1));

// تحديث معلومات العضو
member.updateDetails("عبد الله", "01087654321", "سنوي");
```

#### تعيين المدربين

```java
// إنشاء مدرب
Trainer trainer = new Trainer(101, "أحمد الرياضي", "تدريب القوة");

// تعيين المدرب لفصل
trainer.assignClass(gymClass);

// عرض جدول المدرب
List<String> schedule = trainer.getSchedule();
for (String slot : schedule) {
    System.out.println(slot);
}
```

#### التحكم في سعة الفصل

```java
// إنشاء فصل بسعة قصوى 20
GymClass class1 = new GymClass(201, "رفع الأثقال", trainer,
                               LocalDateTime.now().plusDays(1), 20);

// إضافة عضو (يتحقق من السعة)
boolean added = class1.addMember(member);
if (!added) {
    System.out.println("الفصل ممتلئ!");
}

// التحقق من السعة الحالية
int current = class1.getCurrentCapacity();
int max = class1.getMaxCapacity();
System.out.println("السعة: " + current + "/" + max);
```

#### إدارة المعدات

```java
// إنشاء معدة
Equipment eq = new Equipment(301, "جهاز المشي");

// تخصيص للفصل
eq.assignToClass(class1);

// تعليم كمراد صيانتها
eq.markAsUnderMaintenance();

// تعليم كمتاحة
eq.markAsAvailable();
```

#### تتبع الدفعات

```java
// إنشاء دفعة
Payment payment = new Payment(401, member, 100.0, LocalDate.now());

// تعليم كمدفوعة
payment.markAsPaid();

// التحقق من التأخر
if (payment.isOverdue()) {
    System.out.println("الدفعة متأخرة!");
}
```

---

## الميزات

### 1. **إدارة الأعضاء**

- تخزين معلومات الأعضاء الشاملة
- تتبع أنواع الاشتراكات (شهري، سنوي، إلخ)
- مراقبة حالة الاشتراك (نشط، منتهي)
- تحديثات الحالة التلقائية عند التجديد
- تحديثات معلومات الأعضاء

### 2. **إدارة المدربين**

- تسجيل المدربين مع التخصصات
- تعيين المدربين لفصول متعددة
- عرض جداول المدربين
- تتبع تعيينات الفصول

### 3. **إدارة الفصول**

- إنشاء فصول بحدود سعة مرنة
- منع الاكتظاظ مع التحقق التلقائي من السعة
- إضافة/إزالة الأعضاء من الفصول
- منع التكرار التلقائي
- عرض تفاصيل الفصل والسعة الحالية

### 4. **تتبع المعدات**

- تسجيل وتتبع جميع المعدات
- الحفاظ على حالة المعدات (متاحة/تحت الصيانة)
- تخصيص المعدات لفصول محددة
- تعليم الصيانة بسهولة
- تقرير توفر المعدات

### 5. **معالجة الدفعات**

- تسجيل دفعات الأعضاء بتواريخ الاستحقاق
- تتبع حالة الدفعة (مدفوعة/معلقة/متأخرة)
- كشف التأخر التلقائي
- سجل الدفعات لكل عضو
- إحصائيات الدفعات

### 6. **نظام التقارير**

- إحصائيات شاملة للصالة
- تقسيم أعداد الأعضاء وحالاتهم
- معلومات المدربين والعبء الوظيفي
- استخدام سعة الفصول
- ملخص حالة المعدات
- إحصائيات الدفعات (الإجمالي، المدفوع، المعلق، المتأخر)

---

## شرح سير العمل

### سير العمل التشغيلي الكامل

#### المرحلة 1: تهيئة النظام

```
يبدأ المستخدم التطبيق
    ↓
إنشاء نسخة من GymManagement
    ↓
تهيئة قوائم فارغة:
- الأعضاء
- المدربين
- الفصول
- المعدات
- الدفعات
```

#### المرحلة 2: إدخال البيانات

```
إضافة الأعضاء
    ↓
إضافة المدربين
    ↓
إنشاء الفصول (تعيين المدربين)
    ↓
تسجيل المعدات
```

#### المرحلة 3: إعداد الفصول

```
إنشاء GymClass مع المدرب والسعة
    ↓
إضافة الأعضاء للفصل (يتحقق من السعة)
    ↓
تعيين المدرب للفصل
    ↓
تخصيص المعدات للفصل
```

#### المرحلة 4: معالجة الدفعات

```
إنشاء سجلات الدفعات
    ↓
مراقبة حالة الدفعة
    ↓
تعليم الدفعات كمدفوعة
    ↓
النظام يحدد الدفعات المتأخرة
```

#### المرحلة 5: إدارة الاشتراكات

```
التحقق من حالة العضو
    ↓
إذا انتهى → عرض خيار التجديد
    ↓
تحديث تاريخ انتهاء الاشتراك
    ↓
تغيير الحالة إلى نشط
```

#### المرحلة 6: صيانة المعدات

```
مراقبة حالة المعدات
    ↓
إذا احتاجت صيانة → تعليم كـ "تحت الصيانة"
    ↓
إزالة من تخصيص الفصل
    ↓
بعد الإصلاح → تعليم كـ "متاحة"
    ↓
إعادة تخصيص للفصل
```

#### المرحلة 7: التقرير

```
استدعاء gym.generateReport()
    ↓
عرض جميع الأعضاء (مع الحالة)
    ↓
عرض جميع المدربين (مع التعيينات)
    ↓
عرض جميع الفصول (مع السعة)
    ↓
عرض إحصائيات الدفعات
    ↓
عرض حالة المعدات
```

---

## سير التنفيذ

عند تشغيل `java Main`، البرنامج يقوم بـ:

1. **إنشاء نسخة من GymManagement**
2. **إضافة أعضاء نموذجيين** بأنواع اشتراكات وحالات مختلفة
3. **تسجيل المدربين** مع تخصصاتهم
4. **إنشاء فصول الصالة** وتعيين المدربين
5. **إضافة الأعضاء للفصول** (يوضح إدارة السعة)
6. **تسجيل المعدات** وتخصيصها للفصول
7. **توضيح وظيفة صيانة المعدات**
8. **إنشاء سجلات الدفعات** للأعضاء
9. **تعليم الدفعات** كمدفوعة أو التحقق من التأخر
10. **توضيح تجديد الاشتراك** للأعضاء المنتهين
11. **إنشاء تقرير شامل** يعرض:
    - جميع الأعضاء وحالة اشتراكهم
    - جميع المدربين وتعيينات فصولهم
    - جميع الفصول مع السعة الحالية
    - إحصائيات الدفعات
    - ملخص حالة المعدات

---

## وصف الأصناف

### صنف العضو (Member)

- **الخصائص**: المعرّف، الاسم، الهاتف، نوع الاشتراك، الحالة، تاريخ الانتهاء
- **الدوال الأساسية**:
  - `isMembershipActive()`: التحقق من صحة الاشتراك
  - `renewMembership()`: تجديد الاشتراك بتاريخ جديد
  - `updateDetails()`: تحديث معلومات العضو

### صنف المدرب (Trainer)

- **الخصائص**: المعرّف، الاسم، التخصص، قائمة الفصول المعيّنة
- **الدوال الأساسية**:
  - `assignClass()`: تعيين المدرب لفصل
  - `removeClass()`: إزالة المدرب من فصل
  - `getSchedule()`: الحصول على جدول المدرب

### صنف فصل الصالة (GymClass)

- **الخصائص**: المعرّف، الاسم، المدرب، الجدول، السعة القصوى، قائمة الأعضاء
- **الدوال الأساسية**:
  - `addMember()`: إضافة عضو مع التحقق من السعة
  - `removeMember()`: إزالة عضو من الفصل
  - `isFull()`: التحقق من امتلاء الفصل
  - `getCurrentCapacity()`: الحصول على عدد الأعضاء الحاليين

### صنف المعدة (Equipment)

- **الخصائص**: المعرّف، الاسم، الحالة، الفصل المخصص
- **الدوال الأساسية**:
  - `assignToClass()`: تخصيص لفصل محدد
  - `removeFromClass()`: إلغاء التخصيص من الفصل
  - `markAsUnderMaintenance()`: تعليم حالة الصيانة
  - `markAsAvailable()`: تعليم حالة المتاح

### صنف الدفعة (Payment)

- **الخصائص**: المعرّف، العضو، المبلغ، تاريخ الدفع، حالة الدفع
- **الدوال الأساسية**:
  - `markAsPaid()`: تعليم الدفعة كمكتملة
  - `isOverdue()`: التحقق من تأخر الدفعة (مقارنة بالتاريخ الحالي)

### صنف إدارة الصالة (GymManagement)

- **الدوال الأساسية**:
  - `addMember()`, `removeMember()`: إدارة الأعضاء
  - `addTrainer()`: إدارة المدربين
  - `addClass()`: إدارة الفصول
  - `addEquipment()`: إدارة المعدات
  - `addPayment()`: إدارة الدفعات
  - `generateReport()`: إنشاء التقرير الشامل

---

## مثال على الإخراج

يعطي تشغيل البرنامج:

```
============================================
     نظام إدارة الصالة الرياضية
============================================

المشكلة 1: تتبع بيانات الأعضاء
   - الحاجة إلى تخزين: الاسم، الهاتف، نوع الاشتراك، الحالة، تاريخ الانتهاء
   - يجب تحديد الاشتراكات النشطة والمنتهية

الحل: إنشاء كائنات العضو بهيكل بيانات مناسب
   تم إضافة 3 أعضاء مع تخزين جميع معلوماتهم بشكل صحيح
   حالة العضو 1: نشط
   حالة العضو 3: منتهي

[... يستمر من خلال جميع المشاكل والحلول ...]

============================================
     تقرير الصالة الشامل
============================================

===== تقرير إدارة الصالة =====
--- الأعضاء (3) ---
المعرّف: 1، الاسم: أحمد محمد، الاشتراك: شهري، الحالة: نشط
المعرّف: 2، الاسم: فاطمة علي، الاشتراك: سنوي، الحالة: نشط
المعرّف: 3، الاسم: سارة خالد، الاشتراك: شهري، الحالة: نشط

[... يستمر مع إحصائيات مفصلة ...]
```

---

## التحسينات المستقبلية

الميزات المحتملة للإصدارات المستقبلية:

- تكامل قاعدة البيانات (MySQL، PostgreSQL)
- واجهة رسومية (JavaFX، Swing)
- إشعارات البريد الإلكتروني للدفعات المتأخرة
- تنبيهات SMS لحجوزات الفصول
- تتبع حضور الأعضاء
- تحليلات الأداء والرسوم البيانية
- تكامل تطبيق الهاتف المحمول
- دعم إدارة صالات متعددة
- تقارير متقدمة مع خيارات التصدير (PDF، Excel)

---

## الترخيص

هذا المشروع مفتوح المصدر ومتاح للاستخدام التعليمي والتجاري.

---

## الدعم

للمشاكل أو الأسئلة أو الاقتراحات، يرجى مراجعة توثيق الكود أو التواصل مع فريق التطوير.

---

**الإصدار**: 1.0  
**آخر تحديث**: نوفمبر 2025  
**اللغة**: Java 8+
