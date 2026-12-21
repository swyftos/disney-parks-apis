package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.s2;
import com.braze.support.BrazeLogger;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t2 f24775d;

    public s2(Context context, String str, String str2) {
        C4448t.f(context, "context");
        this.f24772a = context;
        this.f24773b = str;
        this.f24774c = str2;
        this.f24775d = new t2(context, str, str2);
    }

    public final String a() {
        return String.valueOf(this.f24775d.readData(DataStoreKey.SDK_AUTH, ""));
    }

    public final void b(final String str) {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: a3.U2
            @Override // Ka.a
            public final Object invoke() {
                return s2.a(str);
            }
        }, 6, (Object) null);
        t2 t2Var = this.f24775d;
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
        return C4448t.a(this.f24772a, s2Var.f24772a) && C4448t.a(this.f24773b, s2Var.f24773b) && C4448t.a(this.f24774c, s2Var.f24774c);
    }

    public final int hashCode() {
        int iHashCode = this.f24772a.hashCode() * 31;
        String str = this.f24773b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f24774c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "SdkAuthenticationCache(context=" + this.f24772a + ", userId=" + this.f24773b + ", apiKey=" + this.f24774c + ")";
    }

    public static final String a(String str) {
        return "Setting signature to: " + str;
    }
}
