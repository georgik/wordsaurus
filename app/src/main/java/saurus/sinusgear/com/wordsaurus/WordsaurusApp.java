package saurus.sinusgear.com.wordsaurus;

import android.app.Application;

import androidx.appcompat.app.AppCompatDelegate;

public class WordsaurusApp extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        int themeMode = getSharedPreferences(WordSearchActivity.PREFS_NAME, MODE_PRIVATE)
                .getInt(WordSearchActivity.PREF_THEME_MODE, AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
        AppCompatDelegate.setDefaultNightMode(themeMode);
    }
}