package br.com.rsmarques.flutter_branch_sdk;

import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class BranchJsonConfig {
    private static final String DEBUG_NAME = "FlutterBranchSDK";
    public final String apiUrl;
    public final String apiUrlAndroid;
    public final String apiUrlIOS;
    public final String branchKey;
    public final Boolean enableLogging;
    public final Integer installReferrerTimeout;
    public final String liveKey;
    public final String logLevel;
    public final String testKey;
    public final Boolean useTestInstance;

    private BranchJsonConfig(JSONObject jSONObject) {
        this.apiUrl = jSONObject.optString("apiUrl", "");
        this.apiUrlAndroid = jSONObject.optString("apiUrlAndroid", "");
        this.apiUrlIOS = jSONObject.optString("apiUrlIOS", "");
        this.branchKey = jSONObject.optString("branchKey", "");
        this.liveKey = jSONObject.optString("liveKey", "");
        this.testKey = jSONObject.optString("testKey", "");
        this.enableLogging = Boolean.valueOf(jSONObject.has("enableLogging") && jSONObject.optBoolean("enableLogging"));
        this.logLevel = jSONObject.optString("logLevel", "VERBOSE");
        this.useTestInstance = Boolean.valueOf(jSONObject.has("useTestInstance") && jSONObject.optBoolean("useTestInstance"));
        int iOptInt = jSONObject.optInt("installReferrerTimeout", -1);
        this.installReferrerTimeout = iOptInt >= 0 ? Integer.valueOf(iOptInt) : null;
    }

    public static BranchJsonConfig loadFromFile(Context context, FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(flutterPluginBinding.getFlutterAssets().getAssetFilePathByName("assets/branch-config.json"));
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                }
                BranchJsonConfig branchJsonConfig = new BranchJsonConfig(new JSONObject(sb.toString()));
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return branchJsonConfig;
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException unused) {
            return null;
        } catch (JSONException e) {
            LogUtils.debug(DEBUG_NAME, "Failed to decode 'assets/branch-config.json'. Check if the JSON is valid. Error: " + e);
            return null;
        }
    }
}
