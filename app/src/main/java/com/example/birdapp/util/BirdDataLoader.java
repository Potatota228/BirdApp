package com.example.birdapp.util;

import android.content.Context;

import com.example.birdapp.model.Bird;
import com.example.birdapp.model.BirdPhoto;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class BirdDataLoader {

    public static List<Bird> loadAll(Context context) {
        List<Bird> birds = new ArrayList<>();
        try {
            InputStream is = context.getResources().openRawResource(
                    context.getResources().getIdentifier(
                            "birds", "raw", context.getPackageName())
            );
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, StandardCharsets.UTF_8);

            JSONArray array = new JSONArray(json);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);

                List<BirdPhoto> photos = new ArrayList<>();
                JSONArray photosArray = obj.getJSONArray("photos");
                for (int j = 0; j < photosArray.length(); j++) {
                    JSONObject photoObj = photosArray.getJSONObject(j);
                    photos.add(new BirdPhoto(
                            photoObj.getString("filename"),
                            photoObj.getString("caption")
                    ));
                }

                Bird bird = new Bird();
                setField(bird, "id", obj.optString("id"));
                setField(bird, "nameRu", obj.optString("nameRu"));
                setField(bird, "nameLatin", obj.optString("nameLatin"));
                setField(bird, "description", obj.optString("description"));
                setField(bird, "behavior", obj.optString("behavior"));
                setField(bird, "humanRelation", obj.optString("humanRelation"));
                setField(bird, "interestingFacts", obj.optString("interestingFacts"));
                setField(bird, "photos", photos);
                setField(bird, "soundFile", obj.optString("soundFile"));
                setField(bird, "habitat", obj.optString("habitat"));
                setField(bird, "season", obj.optString("season"));
                birds.add(bird);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return birds;
    }

    private static void setField(Object obj, String fieldName, Object value) {
        try {
            Field field = obj.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(obj, value);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}