package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.support.BrazeLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class h1 {
    public final Context a;
    public final String b;
    public final String c;
    public final SdkAuthenticationDataStoreProvider d;

    public h1(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = str;
        this.c = str2;
        this.d = new SdkAuthenticationDataStoreProvider(context, str, str2);
    }

    public final String a() {
        return String.valueOf(this.d.readData(DataStoreKey.SDK_AUTH, ResidentOffersDataFactory.EMPTY_STRING));
    }

    public final void b(final String str) {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ag.l2
            public final Object invoke() {
                return com.braze.storage.h1.a(str);
            }
        }, 6, (Object) null);
        SdkAuthenticationDataStoreProvider sdkAuthenticationDataStoreProvider = this.d;
        DataStoreKey dataStoreKey = DataStoreKey.SDK_AUTH;
        if (str == null) {
            str = ResidentOffersDataFactory.EMPTY_STRING;
        }
        sdkAuthenticationDataStoreProvider.writeData(dataStoreKey, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return Intrinsics.areEqual(this.a, h1Var.a) && Intrinsics.areEqual(this.b, h1Var.b) && Intrinsics.areEqual(this.c, h1Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "SdkAuthenticationCache(context=" + this.a + ", userId=" + this.b + ", apiKey=" + this.c + ")";
    }

    public static final String a(String str) {
        return "Setting signature to: " + str;
    }
}
