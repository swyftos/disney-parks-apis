package disney.com.stickies.lib.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import disney.com.stickies.lib.beans.Emo;
import disney.com.stickies.lib.beans.EmoLibrary;
import disney.com.stickies.lib.parser.EmoTypeAdapter;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class EmoLibraryLoader {
    public static EmoLibrary readFromFile(Context context, String str) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.openFileInput(str)));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                } else {
                    saveConfiguration(context, sb.toString());
                    return getLibraryObject(sb.toString());
                }
            }
        } catch (FileNotFoundException e) {
            LogInstrumentation.e("EmoLibraryLoader", "Error Library Loader. File not found", e);
            return null;
        } catch (IOException e2) {
            LogInstrumentation.e("EmoLibraryLoader", "Error Library Loader. IO exception", e2);
            return null;
        }
    }

    private static void saveConfiguration(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("emoLibraryPreferences", 0).edit();
        editorEdit.putString("libraryPreferences", str);
        editorEdit.commit();
    }

    public static String getSavedConfiguration(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("emoLibraryPreferences", 0);
        LogInstrumentation.d("EmoLibraryLoader", "Getting configuration from Shared Preferences...");
        return sharedPreferences.getString("libraryPreferences", null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    public static EmoLibrary getLibraryObject(String str) {
        try {
            JsonElement jsonElement = new JsonParser().parse(str).getAsJsonObject().get("stickyConfiguration");
            if (jsonElement == null) {
                throw new JsonParseException("No sticky configuration found");
            }
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(Emo.class, new EmoTypeAdapter());
            Gson gsonCreate = gsonBuilder.create();
            return (EmoLibrary) (gsonCreate == null ? gsonCreate.fromJson(jsonElement, EmoLibrary.class) : GsonInstrumentation.fromJson(gsonCreate, jsonElement, EmoLibrary.class));
        } catch (JsonParseException e) {
            LogInstrumentation.e("EmoLibraryLoader", "Error Library Loader. JSON Parse exception", e);
            return null;
        }
    }
}
