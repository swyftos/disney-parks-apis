package lf0;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.launchdarkly.sdk.internal.fdv2.payloads.IntentCode;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class a {
    private static final Gson a = new GsonBuilder().registerTypeAdapter(IntentCode.class, new IntentCode.IntentCodeTypeAdapter()).create();

    public static Gson a() {
        return a;
    }
}
