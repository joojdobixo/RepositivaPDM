package com.example.repositivapdm;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class SharedPreferencesHelper {
    private static final String PREF_NAME = "FavoritesPrefs";
    private static final String KEY_FAVORITES = "favorite_facts";
    private SharedPreferences sharedPreferences;
    private Gson gson;

    public SharedPreferencesHelper(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void addFavorite(Fact fact) {
        List<Fact> favorites = getFavorites();
        if (!favorites.contains(fact)) {
            favorites.add(fact);
            saveFavorites(favorites);
        }
    }

    public void removeFavorite(Fact fact) {
        List<Fact> favorites = getFavorites();
        favorites.remove(fact);
        saveFavorites(favorites);
    }

    public List<Fact> getFavorites() {
        String json = sharedPreferences.getString(KEY_FAVORITES, "");
        if (json.isEmpty()) {
            return new ArrayList<>();
        }
        Type type = new TypeToken<List<Fact>>(){}.getType();
        return gson.fromJson(json, type);
    }

    public boolean isFavorite(Fact fact) {
        return getFavorites().contains(fact);
    }

    private void saveFavorites(List<Fact> favorites) {
        String json = gson.toJson(favorites);
        sharedPreferences.edit().putString(KEY_FAVORITES, json).apply();
    }
}