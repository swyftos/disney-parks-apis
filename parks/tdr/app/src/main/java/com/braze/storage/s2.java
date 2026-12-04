package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.s2;
import com.braze.support.BrazeLogger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t2 f15297d;

    public s2(Context context, String str, String str2) {
        kotlin.jvm.internal.t.f(context, "context");
        this.f15294a = context;
        this.f15295b = str;
        this.f15296c = str2;
        this.f15297d = new t2(context, str, str2);
    }

    public final String a() {
        return String.valueOf(this.f15297d.readData(DataStoreKey.SDK_AUTH, ""));
    }

    public final void b(final String str) {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.U2
            public final Object invoke() {
                return s2.a(str);
            }
        }, 6, (Object) null);
        t2 t2Var = this.f15297d;
        DataStoreKey dataStoreKey = DataStoreKey.SDK_AUTH;
        if (str == null) {
            str = "";
        }
        t2Var.writeData(dataStoreKey, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s2)) {
            return false;
        }
        s2 s2Var = (s2) obj;
        return kotlin.jvm.internal.t.a(this.f15294a, s2Var.f15294a) && kotlin.jvm.internal.t.a(this.f15295b, s2Var.f15295b) && kotlin.jvm.internal.t.a(this.f15296c, s2Var.f15296c);
    }

    public final int hashCode() {
        int iHashCode = this.f15294a.hashCode() * 31;
        String str = this.f15295b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f15296c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "SdkAuthenticationCache(context=" + this.f15294a + ", userId=" + this.f15295b + ", apiKey=" + this.f15296c + ")";
    }

    public static final String a(String str) {
        return "Setting signature to: " + str;
    }
}
