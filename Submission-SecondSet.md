# Programming Portfolio - Second Set of Exercises


*Please complete this document to confirm the work that has been done. You will also add your answers to the provided 
questions in the space provided*

Please replace ${\color{green}-- todo}$ with ${\color{blue}-- completed}$ once done.\
\
Include an appropriate screenshot from your application to confirm completion. Screenshots should be added to 
the /images folder in the top-level repo.\
\
Include the provided question for your exercise and your answer in the space provided.

---

### Cupcake ###

|                  **Screen 1**                  |                  **Screen 2**                  |            **Screen 3**      |                  **Screen 4**                  |
|:----------------------------------------------:|:----------------------------------------------:|:----------------------------------:|:----------------------------------------:|
| ![cupcake screen shot](./images/ccone.png) | ![cupcake screen shot](./images/cctwo.png) | ![cupcake screen shot](./images/ccthree.png) | ![cupcake screen shot](./images/ccfour.png) |



|                  **Screen 1**                  |                  **Screen 2**                  |                    **Screen 3**                    |                    **Screen 4**                     |                    **Screen 5**                     |
|:----------------------------------------------:|:----------------------------------------------:|:--------------------------------------------------:|:---------------------------------------------------:|:---------------------------------------------------:|
| ![cupcake screen shot](./images/cupcake1ext.png) | ![cupcake screen shot](./images/cupcake2ext.png) | ![cupcake screen shot](./images/cupcake3ext.png) | ![cupcake screen shot](./images/cupcake4ext.png) | ![cupcake screen shot](./images/cupcake5ext.png) |



#### Question ####
In the CupCake example, a NavHostController object is used. This allows the popBackStack method to be called. Which class does the NavHostController extend that contains the popBackStack() method?

Which other method(s) in this parent class is/are used to move between the other screens in the Cupcake example? How are these used - please make reference to the code and not just the visual output? 


#### Answer ####
Within the Cupcake app, NavHostController is used to handle the screen navigation, and it does this by extending the NavController class, which is where the popBackStack method comes from.
This method is used in the app to return to the start screen when the user cancels their order, for example by calling navController.popBackStack. 

Another method from the NavController class that is used in the Cupcake app is 'navigate', which is called to move between each screen by passing the appropriate route name. For example, after selecting a quantity on the start screen, the app uses navController.nvaigate(CupcakeScreen.Flavor.name) to go to the Flavour screen. The same method is used to move through the rest of the page order, like from flavour to topping and so on. These route names match the ones defined in NavHost where all the screens are linked to a composable function. 

---
### DiceRoller ###

|    **First Part ${\color{blue}-- completed}$**     |     **Extension ${\color{blue}-- completed}$**     |
|:----------------------------------------------:|:----------------------------------------------:|
| ![diceroller part 1](./images/dicerollercl.png) | ![diceroller part 2](./images/dicerollerext.png) |


#### Question ####
onCreate is passed a parameter (savedInstanceState: Bundle?). What is this? What value will it have on first run. Please evidence this value with the use of the debugger and an appropriate screenshot.

What may cause this Bundle to change in DiceRoller?

In your own implementation of DiceRoller, are you using this Bundle in anyway. Please note that depending on how you have approached DiceRoller will determine the correct response to this section.

#### Answer ####
The savedInstanceState: Bundle? parameter in the onCreate method is used to restore an activity's previous state if it is being reset or destroyed, which is most common during events like when the user rotates their device or tabs out of the application. When the app is first launched, savedInstanceState will be null due to there being no previous state to restore, which can be confirmed by setting a breakpoint on the onCreate method. When the app pauses during debugging, the Variables tab in the debugger will show savedInstanceState = null, which confirms that no data is present.

In my own implementation of DiceRoller, I used the rememberSaveable function to store the dice values. This meant that as the state is being stored and restored using the savedInstanceState bundle, the dice values would persist correctly even after an orientation change. 

|      **Setting Breakpoint**       |       **savedInstanceState**       |
|:--------------------------------------------------:|:--------------------------------------------------:|
| ![Setting Breakpoint](./images/breakpoint.png) | ![savedInstanceState](./images/sisnull.png) |

---

### DessertClicker ###

|      **Portrait ${\color{blue}-- completed}$**       |       **Landscape ${\color{blue}-- completed}$**       |
|:--------------------------------------------------:|:--------------------------------------------------:|
| ![Portrait](./images/portraitone.png) | ![Landscape](./images/landscapeone.png) |

|      **Extension Portrait ${\color{blue}-- completed}$**       |       **Extension Landscape ${\color{blue}-- completed}$**       |
|:--------------------------------------------------:|:--------------------------------------------------:|
| ![Extension Portrait](./images/portraittwo.png) | ![Extension Landscape](./images/landscape2.png) |



#### Question ####
In completing the extension for DessertClicker you will have created a ViewModel class. Why is a viewmodel class instance created with the first line shown below and not the second?

val viewModel: DessertViewModel = viewModel()

val viewModel: DessertViewModel = DessertViewModel()

How might this understanding be evidenced through the use of the debugger. Please include a screenshot.

What design patterns are being used here.

(Please note that if you have not completed the extension to DessertClicker - you can use MarsPhoto ViewModel as the case study for the question)

#### Answer ####
A ViewModel class instance is created using viewModel so that it isn’t lost when the screen is rotated or the activity is recreated, keeping any stored state consistent across configuration changes. If the ViewModel was created directly with DessertViewModel, it would not be retained, and all stored values would be reset. This behaviour can be seen using the debugger, as when viewModel is used, the same instance remains even if the device is rotated. If created manually, a different instance would appear instead.

The screenshot below shows the DessertViewModel instance in the debugger using viewModel. When the device is rotated, the same memory address is kept (23912), showing that the ViewModel is not recreated and the state is preserved.

|      **ViewModel Memory Address**       |
|:--------------------------------------------------:|
| ![Portrait](./images/vmmemadd.png) |


The main design pattern used here is the ViewModel pattern, which is used to keep the app’s logic separate from the UI. The app also follows the Observer pattern, as the UI automatically updates whenever the data in the ViewModel changes.

---

### MarsPhoto ###

|    **First Part ${\color{blue}-- completed}$**    |    **Extension ${\color{green}-- todo}$**     |
|:---------------------------------------------:|:---------------------------------------------:|
| ![marsphoto part 1](./images/marscl.png) | ![marsphoto part 2](./images/placeholder.jpg) |


#### Question ####
In MarsPhoto an external API is used to populate the application. This required a change to the manifest file to allow this to happen. What change was this?

If this change was not there, what would be the implication when the app was run? Please indicate as part of the answer the exception that is thrown by including a screenshot from the Logcat window.

Finally as part of this question – the manifest file will have an IntentFilter applied to an Activity. In the MarsPhoto, this would be:

<intent-filter>

<action android:name="android.intent.action.MAIN" />
<category android:name="android.intent.category.LAUNCHER" />

</intent-filter >

Please expand on the purpose of this

#### Answer ####
To allow the MarsPhoto app to acess data from an external API, 'android.permission.INTERNET' would need to be added to the manifest file. If this permission is missing then the app will still compile, but it will crash at runtime when attempting to connect to the internet and throw a fatal exception with the message 'missing internet permissions?' as can be seen in the below screenshot:

|      **Missing Internet Permission Crash in Logcat**       |
|:--------------------------------------------------:|
| ![ErrorMsg](./images/logcatinternet.png) |

---

