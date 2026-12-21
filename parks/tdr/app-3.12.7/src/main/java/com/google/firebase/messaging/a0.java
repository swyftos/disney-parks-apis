package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SharedPreferencesQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f32013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f32015c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f32017e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ArrayDeque<String> f32016d = new ArrayDeque<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f32018f = false;

    private a0(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f32013a = sharedPreferences;
        this.f32014b = str;
        this.f32015c = str2;
        this.f32017e = executor;
    }

    private boolean c(boolean z10) {
        if (z10 && !this.f32018f) {
            j();
        }
        return z10;
    }

    static a0 d(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        a0 a0Var = new a0(sharedPreferences, str, str2, executor);
        a0Var.e();
        return a0Var;
    }

    private void e() {
        synchronized (this.f32016d) {
            try {
                this.f32016d.clear();
                String string = this.f32013a.getString(this.f32014b, "");
                if (!TextUtils.isEmpty(string) && string.contains(this.f32015c)) {
                    String[] strArrSplit = string.split(this.f32015c, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f32016d.add(str);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        synchronized (this.f32016d) {
            this.f32013a.edit().putString(this.f32014b, h()).commit();
        }
    }

    private void j() {
        this.f32017e.execute(new Runnable() { // from class: com.google.firebase.messaging.Z
            @Override // java.lang.Runnable
            public final void run() {
                this.f31991a.i();
            }
        });
    }

    public boolean b(String str) {
        boolean zC;
        if (TextUtils.isEmpty(str) || str.contains(this.f32015c)) {
            return false;
        }
        synchronized (this.f32016d) {
            zC = c(this.f32016d.add(str));
        }
        return zC;
    }

    public String f() {
        String strPeek;
        synchronized (this.f32016d) {
            strPeek = this.f32016d.peek();
        }
        return strPeek;
    }

    public boolean g(Object obj) {
        boolean zC;
        synchronized (this.f32016d) {
            zC = c(this.f32016d.remove(obj));
        }
        return zC;
    }

    public String h() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = this.f32016d.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(this.f32015c);
        }
        return sb2.toString();
    }
}
