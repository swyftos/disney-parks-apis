package com.android.volley.toolbox;

import android.os.Handler;
import android.os.Looper;
import com.android.volley.o;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class j {
    private final o a;
    private final a c;
    private int b = 100;
    private final HashMap<String, Object> d = new HashMap<>();
    private final HashMap<String, Object> e = new HashMap<>();
    private final Handler f = new Handler(Looper.getMainLooper());

    public interface a {
    }

    public j(o oVar, a aVar) {
        this.a = oVar;
        this.c = aVar;
    }
}
