package com.braze.managers;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DataStoreKey;
import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class u0 implements l0 {
    public final BrazeConfigurationProvider a;
    public final v0 b;

    public u0(Context context, BrazeConfigurationProvider brazeConfigurationProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
        this.a = brazeConfigurationProvider;
        this.b = new v0(context);
    }

    public static final String a(Integer num, int i) {
        return "Stored push registration ID version code " + num + " does not match live version code " + i + ". Not returning saved registration ID.";
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (r0 != r2.intValue()) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized String b() {
        try {
            if (this.a.isFirebaseCloudMessagingRegistrationEnabled() || this.a.isAdmMessagingRegistrationEnabled()) {
                v0 v0Var = this.b;
                DataStoreKey dataStoreKey = DataStoreKey.PUSH_REGISTRATION_VERSION_CODE;
                if (v0Var.contains(g5.i.e(dataStoreKey.getKey()))) {
                    final int versionCode = this.a.getVersionCode();
                    final Integer num = this.b.readInt(dataStoreKey, Integer.valueOf(LinearLayoutManager.INVALID_OFFSET));
                    if (num != null) {
                    }
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ff.c7
                        public final Object invoke() {
                            return com.braze.managers.u0.a(num, versionCode);
                        }
                    }, 6, (Object) null);
                    return null;
                }
            }
            v0 v0Var2 = this.b;
            DataStoreKey dataStoreKey2 = DataStoreKey.PUSH_REGISTRATION_PERSISTENT_DEVICE_ID;
            if (v0Var2.contains(g5.i.g(dataStoreKey2.getKey()))) {
                if (!Intrinsics.areEqual(String.valueOf(722989291), this.b.readString(dataStoreKey2, ""))) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ff.d7
                        public final Object invoke() {
                            return com.braze.managers.u0.a();
                        }
                    }, 6, (Object) null);
                    return null;
                }
            }
            return this.b.readString(DataStoreKey.PUSH_REGISTRATION_ID_KEY, null);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static final String a() {
        return "Device identifier differs from saved device identifier. Returning null token.";
    }

    public final synchronized void a(String str) {
        try {
            if (str != null) {
                this.b.writeData(DataStoreKey.PUSH_REGISTRATION_ID_KEY, str);
                this.b.writeData(DataStoreKey.PUSH_REGISTRATION_VERSION_CODE, Integer.valueOf(this.a.getVersionCode()));
                this.b.writeData(DataStoreKey.PUSH_REGISTRATION_PERSISTENT_DEVICE_ID, String.valueOf(722989291));
            } else {
                throw new NullPointerException("Provided push token is null. Cannot set null push token.");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
