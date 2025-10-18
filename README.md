# 🎨 Animated Collapsing Toolbar - Jetpack Compose

A smooth, modern collapsing toolbar implementation using Jetpack Compose with Material3 design. No more XML, no more CoordinatorLayout - just pure Compose magic! ✨

![Platform](https://img.shields.io/badge/Platform-Android-green.svg)
![Kotlin](https://img.shields.io/badge/Kotlin-1.9.0-blue.svg)
![Compose](https://img.shields.io/badge/Compose-1.5.0-brightgreen.svg)
![License](https://img.shields.io/badge/License-MIT-purple.svg)

## 📱 Demo

<p align="center">
  <img src="demo/collapsing_toolbar_demo.gif" alt="Collapsing Toolbar Demo" width="300"/>
</p>

## ✨ Features

- 🎯 **Smooth Animations**: Butter-smooth 60fps scroll animations
- 🎨 **Dynamic Color Transitions**: Animated color changes based on scroll progress
- 👤 **Profile Header**: Avatar with scaling animations
- 📐 **Custom Scroll Handling**: Precise control using NestedScrollConnection
- 🎭 **Material3 Design**: Following latest Material Design guidelines
- 📱 **Edge-to-Edge Display**: Proper status bar integration
- ⚡ **Performance Optimized**: Efficient recomposition with proper state management

## 🛠️ Tech Stack

- **Jetpack Compose** - Modern UI toolkit for Android
- **Material3** - Latest Material Design components
- **Kotlin** - 100% Kotlin code
- **Compose Animation APIs** - For smooth transitions

## 🚀 Getting Started

### Prerequisites

- Android Studio Hedgehog or newer
- Minimum SDK 21
- Target SDK 34
- Kotlin 1.9.0+

### Installation

1. Clone the repository
```bash
git clone https://github.com/wenubey/collapsing-toolbar.git
```

2. Open the project in Android Studio
```bash
cd collapsing-toolbar
```

3. Sync project with Gradle files

4. Run the app on an emulator or physical device

## 💻 Implementation

### Key Components

#### 1. Custom Nested Scroll Connection
```kotlin
val nestedScrollConnection = remember {
    object : NestedScrollConnection {
        override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
            val delta = available.y
            val newOffset = (scrollOffset + delta).coerceIn(-maxOffset, 0f)
            scrollOffset = newOffset
            return Offset.Zero
        }
    }
}
```

#### 2. Animated Properties
```kotlin
// Animate toolbar height
val toolbarHeight by animateDpAsState(
    targetValue = expandedHeight - (expandedHeight - collapsedHeight) * collapseProgress,
    animationSpec = tween(durationMillis = 300)
)

// Animate background color
val backgroundColor by animateColorAsState(
    targetValue = if (collapseProgress > 0.5f) 
        MaterialTheme.colorScheme.primary 
    else 
        MaterialTheme.colorScheme.primaryContainer
)
```

#### 3. Collapse Progress Calculation
```kotlin
val collapseProgress = abs(scrollOffset) / maxOffset
// This single value drives all animations!
```

## 📂 Project Structure

```
collapsing-toolbar/
├── app/
│   ├── src/main/java/com/wenubey/collapsingtoolbar/
│   │   ├── MainActivity.kt          # Main implementation
│   │   └── ui/theme/
│   │       ├── Color.kt
│   │       ├── Theme.kt
│   │       └── Type.kt
│   └── res/
│       └── values/
│           └── themes.xml           # Edge-to-edge support
└── README.md
```

## 🎨 Customization

You can easily customize the following properties:

- **Heights**: Adjust `expandedHeight` and `collapsedHeight`
- **Colors**: Modify the color scheme in your theme
- **Animation Duration**: Change `tween(durationMillis)` values
- **Avatar**: Replace with your own image or composable
- **Content**: Customize the profile information

### Example Customization

```kotlin
// Change heights
val expandedHeight = 300.dp  // Default: 280.dp
val collapsedHeight = 56.dp  // Default: 64.dp

// Change animation duration
animationSpec = tween(durationMillis = 500)  // Default: 300ms

// Change collapse threshold
if (collapseProgress > 0.3f)  // Adjust when changes trigger
```

## 🔧 Requirements

### Dependencies

Add these to your `app/build.gradle.kts`:

```kotlin
dependencies {
    implementation("androidx.compose.ui:ui:1.5.4")
    implementation("androidx.compose.material3:material3:1.1.2")
    implementation("androidx.compose.ui:ui-tooling-preview:1.5.4")
    implementation("androidx.activity:activity-compose:1.8.0")
    
    // For debugging (optional)
    debugImplementation("androidx.compose.ui:ui-tooling:1.5.4")
}
```

## 📸 Screenshots

<p align="center">
  <img src="screenshots/expanded.png" alt="Expanded State" width="250"/>
  <img src="screenshots/mid_scroll.png" alt="Mid Scroll" width="250"/>
  <img src="screenshots/collapsed.png" alt="Collapsed State" width="250"/>
</p>

## 🤝 Contributing

Contributions are welcome! Feel free to:

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- Inspired by the classic CoordinatorLayout behavior
- Built with Jetpack Compose's modern animation APIs
- Material3 design guidelines

## 📧 Contact

Wenubey - [LinkedIn Profile](https://www.linkedin.com/in/mertfatihsimsekpl/)

Project Link: [https://github.com/wenubey/collapsing-toolbar](https://github.com/wenubey/collapsing-toolbar)

## 🌟 Show your support

Give a ⭐️ if this project helped you!

---

**Made with ❤️ using Jetpack Compose**