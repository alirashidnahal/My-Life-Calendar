# عمر من (My Life) - Android Application

A minimal Android application that displays a user's life in time squares. The app allows users to visualize their life journey by showing lived and remaining time in a customizable grid format.

## Features

### ✅ Core Features
1. **Birth Date Input**: 
   - Support for both Persian (Shamsi) and Gregorian calendars
   - Date picker for easy selection

2. **Life Expectancy Settings**:
   - Configurable life expectancy (default: 90 years)
   - Range: 50-120 years

3. **Display Modes**:
   - **Years**: 90 squares for 90 years
   - **Months**: 1080 squares (90 years × 12 months)
   - **Weeks**: ~4680 squares (90 years × 52 weeks)
   - **Days**: ~32,850 squares (90 years × 365 days)

4. **Visual Life Grid**:
   - Blue squares for lived time
   - Gray squares for remaining time
   - Adaptive grid layout
   - Progress indicator

5. **Statistics**:
   - Current age display
   - Lived vs remaining time
   - Percentage of life completed
   - Real-time updates

6. **Data Persistence**:
   - Uses DataStore for preferences
   - Automatic data saving
   - Persistent settings

### 🎨 UI/UX Features
- **Material Design 3**: Modern, clean interface
- **RTL Support**: Full Persian language support
- **Responsive Design**: Adapts to different screen sizes
- **Dark/Light Theme**: Automatic theme switching
- **Minimal Design**: Focus on content, not clutter

### 📱 Technical Features
- **Jetpack Compose**: Modern UI toolkit
- **MVVM Architecture**: Clean separation of concerns
- **Kotlin Coroutines**: Asynchronous operations
- **Navigation Component**: Screen navigation
- **DataStore**: Modern preferences storage

## Project Structure

```
app/src/main/java/com/mylife/app/
├── data/
│   ├── UserData.kt          # Data models and enums
│   └── DataStore.kt         # Data persistence
├── ui/
│   ├── MainScreen.kt        # Main screen with life grid
│   ├── SettingsScreen.kt    # Settings and configuration
│   ├── MainViewModel.kt     # Business logic and state
│   └── theme/               # UI theme and styling
├── util/
│   └── LifeCalculator.kt    # Life calculations
└── MainActivity.kt          # App entry point
```

## Installation

1. **Prerequisites**:
   - Android Studio Arctic Fox or later
   - Android SDK 24+ (API level 24)
   - Kotlin 1.8.20+

2. **Build Steps**:
   ```bash
   # Clone the repository
   git clone <repository-url>
   cd myLife
   
   # Open in Android Studio
   # Or build from command line
   ./gradlew build
   ```

3. **Run the App**:
   - Connect an Android device or start an emulator
   - Click "Run" in Android Studio
   - Or use: `./gradlew installDebug`

## Usage

### First Time Setup
1. Launch the app
2. Tap the settings icon (⚙️)
3. Enter your birth date
4. Set your life expectancy
5. Choose display mode (weeks recommended)
6. Select calendar type (Persian/Gregorian)

### Main Screen
- **Life Grid**: Visual representation of your life
- **Statistics**: Current age and progress
- **Settings**: Quick access to configuration
- **Share**: Export your life visualization

### Settings
- **Birth Date**: Change your birth date
- **Life Expectancy**: Adjust expected lifespan
- **Display Mode**: Switch between years/months/weeks/days
- **Calendar Type**: Persian or Gregorian

## Technical Details

### Architecture
- **MVVM Pattern**: ViewModel manages UI state
- **Repository Pattern**: DataStore handles persistence
- **Composable UI**: Declarative UI with Compose

### Key Components
- **LifeCalculator**: Handles all time calculations
- **UserDataStore**: Manages user preferences
- **MainViewModel**: Coordinates UI and data
- **LifeGrid**: Custom grid component

### Data Flow
1. User inputs birth date and settings
2. Data is saved to DataStore
3. ViewModel calculates life statistics
4. UI updates with new data
5. Life grid renders with current state

## Future Enhancements

### Planned Features
- [ ] **Persian Date Library**: Full Persian calendar support
- [ ] **Advanced Date Picker**: Better date selection UI
- [ ] **Export Functionality**: Save grid as image
- [ ] **Sharing**: Share life visualization
- [ ] **Notifications**: Weekly/monthly reminders
- [ ] **Widgets**: Home screen widget
- [ ] **Backup**: Cloud backup of settings

### Technical Improvements
- [ ] **Unit Tests**: Comprehensive testing
- [ ] **UI Tests**: Automated UI testing
- [ ] **Performance**: Optimize large grids
- [ ] **Accessibility**: Better accessibility support
- [ ] **Localization**: More language support

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Acknowledgments

- Inspired by the "Your Life in Weeks" concept
- Built with modern Android development tools
- Designed for Persian-speaking users
- Focus on minimal, meaningful design

---

**عمر من** - Visualize your life journey, one square at a time. 