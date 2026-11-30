package ql0;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class n {
    private final Context b;
    public ConcurrentHashMap<JSONObject, byte[]> c = new ConcurrentHashMap<>();
    private final l0 a = new a();

    private class a extends l0 {
        public a() {
        }
    }

    n(Context context) {
        this.b = context;
    }
}
