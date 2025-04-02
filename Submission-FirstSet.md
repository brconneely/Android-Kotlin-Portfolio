# Programming Portfolio - First Set of Exercises

*Please complete this document to confirm the work that has been done. You will also add your answers to the provided 
questions in the space provided*

Please replace ${\color{green}-- todo}$ with ${\color{blue}-- completed}$ once done.\
\
Include an appropriate screenshot from your application to confirm completion. Screenshots should be added to 
the /images folder in the top-level repo.\
\
Include the provided question for your exercise and your answer in the space provided.

---

### Happy Birthday ###

|   **First Part ${\color{blue}-- completed}$**    |    **Extension ${\color{blue}-- completed}$**    |
|:--------------------------------------------:|:--------------------------------------------:|
| ![birthday part 1](./images/happybirthday.png) | ![birthday part 2](./images/happybirthdayextension.png) |



#### Question ####

The Birthday/Christmas Example is localised to the English language. What changes would need to be done to make this app localised for the Spanish language.

https://developer.android.com/guide/topics/resources/localization

How would you test that your localised app worked as expected on the emulator?

Please include a screenshot of the new version working as part of the answer.

#### Answer ####

In order to make the app localised for the Spanish lanugage I added another strings.xml resource file and set its qualifier to be Spanish.
I then took the strings from the english .xml file and translated them into Spanish.
To make sure this worked, I went into the settings app on the emulator and set the preferred language to be Spanish.
When I rebuilt the project and ran the app again, it showed the translated text as can be seen below:

|   **Answer ${\color{blue}-- completed}$**    |
|:--------------------------------------------:|
| ![question](./images/happybirthdayquestion.png) |
---

### Quadrants ###

|    **First Part ${\color{blue}-- completed}$**    |    **Extension ${\color{blue}-- completed}$**     |
|:---------------------------------------------:|:---------------------------------------------:|
| ![quadrants part 1](./images/quadrants.png) | ![quadrants part 2](./images/quadrantsextension.png) |


#### Question ####

In the quadrants exercise, the layout of 2x2 has no issues on an orientation change. However, consider the impact a 3x2 in portrait would have when orientated. Is the preference for it to remain 3x2?

Typically, layouts adapt to meet user expectations.

For this question, please provide an answer indicating how this would be done using Composables. You should include in the answer the specific code elements that are aware of the device orientation. A good place to start is androidx.compose.ui.platform

To further demonstrate your knowledge of the answer - include a screenshot of a modified version of your quadrants to handle a 3x2 to 2x3 switch. Add as a final commit to your quadrants branch.

#### Answer ####

While working through this excerise I found that using a 2x3 layout felt more balanced than a 3x2, mainly because it provided better spacing for both the images and the text, but also because it looked more visually appealing. Since users typically expect layouts in apps to adjust automatically when they turn their device, I used Jetpack Compose's LocalConfiguration.current.orientation from androidx.compose.ui.platform to detect screen orientation and adjust the layout dynamically. When in portrait, the layout is arranged as three rows with two columns each (3x2) and when rotated to landscape, it switches to two rows with three columns each (2x3). I did this by checking the screen orientation with LocalConfiguration.current.orientation and by using an if-else statement to switch between both the 3x2 and 2x3 layout. I’ve included screenshots of both the original and modified layouts below and I’ve committed the changes to my main-quadrants branch.

#### Screenshots ####
|   **Unmodified Layout ${\color{blue}-- completed}$**    |    **Modified Layout ${\color{blue}-- completed}$**    |
|:--------------------------------------------:|:--------------------------------------------:|
| ![birthday part 1](./images/quadrantsunmodified.png) | ![birthday part 2](./images/quadrantsmodified.png) |

---

### Woof ###

| **First Part ${\color{blue}-- completed}$**  |  **Extension ${\color{blue}-- light}$**  |  **Extension ${\color{blue}-- dark}$**  |
|:----------------------------------------:|:----------------------------------------:|:----------------------------------------:|
| ![woof part 1](./images/woof.png) | ![woof part 2](./images/wooflight.png) | ![woof part 3](./images/woofdark.png)


#### Question ####

Woof displays a list of Cards. The Material 3 API offers several card definitions.

https://developer.android.com/reference/kotlin/androidx/compose/material3/package-summary

Having looked at this documentation, please list the changes that will need to be made to produce the following effect on a card - a pressed state that removes a dropped shadow. See the screenshot, this shows an elevated default state with a raised shadow and a pressed state with no elevation.

While this type of material change is the default behaviour for a Pressed State, how could this be overriden so that a border is added on the Pressed state.

Useful information can be found at:

https://developer.android.com/develop/ui/compose/touch-input/user-interactions/handling-interactions

Please add an additional commit to your woof branch and include a screenshot similar to the one shown. Please note the the colour of your card is unimportant and you should just use the card colours that you currently have in your project.

#### Answer ####

To achieve the pressed state effect that removes the dropped shadow from the card, I used the ElevatedCard composable from the Material 3 API. I then set the defaultElevation for the raised shadow and the pressedElevation to 0.dp to completely remove the shadow when the card is pressed. This way, the card has a raised shadow when it's not pressed and no shadow when it is. I then added a border modifier that adds a gray, 3.dp border when pressed.

| **Standard Card ${\color{blue}-- completed}$**  |  **Pressed State ${\color{blue}-- completed}$**  |  **Pressed State with Border ${\color{blue}-- completed}$**  |
|:----------------------------------------:|:----------------------------------------:|:----------------------------------------:|
| ![standardcard](./images/woofnotpressed.png) | ![woof part 2](./images/woofpressed.png) | ![woof part 3](./images/woofpressedborder.png)


### Affirmations ###

|     **First Part ${\color{blue}-- completed}$**     |     **Extension ${\color{green}-- todo}$**      |
|:-----------------------------------------------:|:-----------------------------------------------:|
| ![affirmation part 1](./images/affirmations.png) | ![affirmation part 2](./images/placeholder.jpg) |


#### Question ####

n the documentation for Compose and LazyColumn, there is the paragraph:

https://developer.android.com/jetpack/compose/lists

“If you need to display a large number of items (or a list of an unknown length), using a layout such as Column can cause performance issues, since all the items will be composed and laid out whether or not they are visible.”

Using the LayoutInspector tool and the Affirmation example further explain the above statement. It is expected that your included answer will include a screenshot from the LayoutInspector tool that shows the issue with using Column rather than LazyColumn for long lists.

Layout Inspector is a tool inside of Android Studio that will show live views from the emulator

https://developer.android.com/studio/debug/layout-inspector
#### Answer ####





