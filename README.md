# Image Memories App

A simple Android application that allows users to **add images**, **save titles/descriptions**, **view memories**, **edit or delete saved items**, and **download images locally**. The entire app works **fully offline**, using an internal SQLite database.

---

## 📱 Features

### ✔️ Add New Memory
- Select an image from the gallery.
- Enter a title or short description.
- Save the memory locally.
- If the user presses **Save** without entering text or selecting an image, the app shows the message:
  **"Enter name and select image"**

### ✔️ View Saved Memories
- Displays all stored memories in a list.
- Each item shows:
  - Thumbnail image
  - Title
  - Short description
  - Last updated date
- Smooth card-based UI.

### ✔️ Edit Memory
- Opens a dialog with the selected image and text.
- Users can update the title.
- Image preview includes a **download button**, which saves the image to internal storage.

### ✔️ Delete Memory
- Remove any stored memory with a single tap.

### ⚡ Works Fully Offline
- All data is stored in a local SQLite database.
- Images are saved as file paths in the database.

---

## 🗂️ Project Structure
```
app/
 ├── manifests/
 │     └── AndroidManifest.xml
 ├── java/com.example.imagedatabaseapp/
 │     ├── DatabaseHelper.java
 │     ├── DataItem.java
 │     ├── EditDialog.java
 │     ├── ImageAdapter.java
 │     ├── ImageModel.java
 │     └── MainActivity.java
 ├── res/
 │     ├── drawable/
 │     ├── layout/
 │     └── values/
```

---

## 📦 Technologies Used
- **Java (Android)**
- **RecyclerView** for listing saved memories
- **SQLite Database** for offline storage
- **File Handling** to save selected images
- **Dialogs** for editing memories

---

## 🖼️ App Screenshots
(Add the screenshot images here as needed)

---

## 🚀 How It Works

### 1. Selecting an Image
The app uses an intent to open the gallery:
```java
Intent intent = new Intent(Intent.ACTION_PICK);
intent.setType("image/*");
startActivityForResult(intent, REQUEST_CODE);
```

### 2. Saving Memory
- The image is copied into internal storage.
- Title and image path are stored in SQLite.

### 3. Reading Memories
- RecyclerView fetches all records from the database.

### 4. Editing Memory
- Opens a custom dialog with image preview and text.
- Includes a **download button**.

### 5. Deleting Memory
- Removes both the DB entry and the stored file.

---

## 📥 Image Download Feature
From the Edit Dialog, users can:
- Tap the download icon
- The app saves the image into internal storage (e.g., `/storage/emulated/0/Download/`)

---

## ⚠️ Validation
When the Save button is clicked without entering a name **or** selecting an image, the app shows:
```
"Enter name and select image"
```
This prevents empty or invalid entries.

---

## 📌 Future Improvements
- Add long descriptions
- Add cloud backup (optional)
- Add categories/tags
- Add sharing options

---

## ❤️ Author
Your Name :- Harsh vardhan

Feel free to update the README as your app grows!
