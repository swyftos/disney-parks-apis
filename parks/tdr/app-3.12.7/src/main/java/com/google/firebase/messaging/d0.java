package com.google.firebase.messaging;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.C2607l;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: TopicOperation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class d0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f32036d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f32039c;

    private d0(String str, String str2) {
        this.f32037a = d(str2, str);
        this.f32038b = str;
        this.f32039c = str + "!" + str2;
    }

    static d0 a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new d0(strArrSplit[0], strArrSplit[1]);
    }

    private static String d(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            Log.w("FirebaseMessaging", String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2));
            str = str.substring(8);
        }
        if (str == null || !f32036d.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    public static d0 f(String str) {
        return new d0("S", str);
    }

    public static d0 g(String str) {
        return new d0("U", str);
    }

    public String b() {
        return this.f32038b;
    }

    public String c() {
        return this.f32037a;
    }

    public String e() {
        return this.f32039c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f32037a.equals(d0Var.f32037a) && this.f32038b.equals(d0Var.f32038b);
    }

    public int hashCode() {
        return C2607l.b(this.f32038b, this.f32037a);
    }
}
