package com.google.firebase.abt.component;

import A5.b;
import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AbtComponent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a {
    private final Map<String, b> a = new HashMap();
    private final Context b;
    private final p008d6.b<C5.a> c;

    protected a(Context context, p008d6.b<C5.a> bVar) {
        this.b = context;
        this.c = bVar;
    }

    protected b a(String str) {
        return new b(this.b, this.c, str);
    }

    public synchronized b b(String str) {
        try {
            if (!this.a.containsKey(str)) {
                this.a.put(str, a(str));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a.get(str);
    }
}
