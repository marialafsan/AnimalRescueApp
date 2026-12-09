# Animal Rescue App

Android app for an animal shelter built with **Kotlin** in **Android Studio** with the use of **XML**

The user is welcomed to the shelter with a list of the cats and dogs waiting for a home, each one shown in a card with its picture, its name and a short description of its personality. From a button bar at the top, the user can open a screen dedicated only to the cats or only to the dogs, through a clean three-screen interface built from **reusable components**.

## Why

> Kotlin project developed in Android Studio to practice:
>
> - Building an app with **three Activities** and **navigation between screens**
> - Designing the screens with **XML layouts**
> - Creating **reusable components** as independent XML files and adding them to the screens with **include**
> - Use of UI components: **ScrollView**, **LinearLayout**, **TextView**, **ImageView** and **Button**
> - Distributing the buttons proportionally with **layout_weight**
> - Using **drawable** resources for the pictures of the animals
> - Defining the look of the app in resources: a colour palette in `colors.xml`, texts in `strings.xml`, text **styles** in `style.xml` and custom **fonts** (*Nunito*, *Open Sans* and *Playfair Display*)
> - Linking the views to the code with **findViewById** and handling user interaction with **click listeners**
> - Opening the screens with **Intent** and registering every Activity in the **AndroidManifest**
> - Organizing the code into methods: `inicializarComponentes()`
> - **Version control** using Git and GitHub

## How it works

>### **Home** *MainActivity - First screen*
>
>Contains the shelter header (**componente_titulo**), the button bar (**botonera**) with the **todos**, **perros** and **gatos** buttons, and a scrollable list of animal cards, three cats and three dogs.
>
>Each card is a reusable component (**componente_cat** / **componente_dog**) with the picture of the animal, its name and its description.
>
> - The **gatos** button opens the cats screen through an **Intent**
> - The **perros** button opens the dogs screen through an **Intent**

>### **Cats** *ActivityCats - Second screen*
>
>Reuses the same header and shows the title *Nuestros Gatos*, a gallery with the pictures of the cats in two rows (**tabla_gatos**) and a description of what cats are like.
>
>The **página principal** button takes the user back to the home screen.

>### **Dogs** *ActivityDogs - Third screen*
>
>Same structure as the cats screen: the header, the title *Nuestros Perros*, a gallery with the pictures of the dogs in two rows (**tabla_perros**) and a description of what dogs are like.
>
>The **página principal** button takes the user back to the home screen.

## Layout

### Home

![home screen](app_screenshots/activity_01_emulator.png)

### Cats

![cats screen](app_screenshots/activity_02_emulator.png)

### Dogs

![dogs screen](app_screenshots/activity_03_emulator.png)
 