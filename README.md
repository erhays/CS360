# CS 360 – Mobile Architecture and Android Development

## Final Project Reflection

### Summary & Requirements

Wareforce is an Android inventory tracking app that lets users create an account, log in, and start tracking inventory. Its target audience is independent warehouse operators and small business owners, such as e-commerce entrepreneurs. Key requirements included persistent local storage with SQLite through the Room API, and a notification permission request so the app can alert users when inventory runs low.

### Design Approach

The interface called for five activities: **Login**, **Sign Up**, **Inventory List**, **Add Item**, and a shared **View/Edit Item** activity that renders either mode depending on whether an `ItemId` extra is included in the intent. The diagram below shows the primary user flow:

![User flow diagram](docs/user-flow.png)

For the visual design, I went with an industrial look: a clean white interface with cobalt blue accents. High-contrast colors and a clear visual hierarchy maximize readability, and familiar design patterns let users navigate the app comfortably on first use. Tap targets were kept comfortably sized, and Material Design guidelines served as a reference throughout.

![Wareforce screens](docs/showcase.png)

### Development Approach

I followed an iterative development process. First, I built the project skeleton, laying out each of the five activities in XML. The app follows the Model-View-ViewModel (MVVM) pattern, so the next step was creating separate packages for the entity models and the Data Access Objects (DAOs). I then integrated the Room API with the appropriate annotations and built the database for the first time. Once the data layer was working, I moved on to the ViewModels, which hold most of the logic behind each activity.

Getting all the pieces working together took extensive functional testing and some layout adjustments. I also identified and tested edge cases such as empty form submissions and invalid input. This iterate-test-refine cycle is a great way to build systems: get a working prototype first, then improve from there.

### Final Thoughts

Some tradeoffs were necessary to finish the project on schedule. A few features from my original design turned out to be too complex for version 1.0:

- **Notification `PendingIntent`s**, so tapping an alert would take users back into the app
- **Dynamic category tags**, so users could add and remove categories as needed

My biggest takeaway, and one that will guide future decisions, is that a product doesn't have to be perfect. It needs to meet its requirements as efficiently as possible.
