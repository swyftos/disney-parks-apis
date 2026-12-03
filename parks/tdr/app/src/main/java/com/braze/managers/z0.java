package com.braze.managers;

import android.content.Context;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DataStoreKey;
import com.braze.support.BrazeLogger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class z0 implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BrazeConfigurationProvider f14761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a1 f14762b;

    public z0(Context context, BrazeConfigurationProvider brazeConfigurationProvider) {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(brazeConfigurationProvider, "configurationProvider");
        this.f14761a = brazeConfigurationProvider;
        this.f14762b = new a1(context);
    }

    public static final String a(Integer num, int i5) {
        return "Stored push registration ID version code " + num + " does not match live version code " + i5 + ". Not returning saved registration ID.";
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        if (r0 != r2.intValue()) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized String b() {
        try {
            if (this.f14761a.isFirebaseCloudMessagingRegistrationEnabled() || this.f14761a.isAdmMessagingRegistrationEnabled()) {
                a1 a1Var = this.f14762b;
                DataStoreKey dataStoreKey = DataStoreKey.PUSH_REGISTRATION_VERSION_CODE;
                if (a1Var.contains(dataStoreKey)) {
                    final int versionCode = this.f14761a.getVersionCode();
                    final Integer num = this.f14762b.readInt(dataStoreKey, Integer.MIN_VALUE);
                    if (num != null) {
                    }
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.Z3
                        public final Object invoke() {
                            return com.braze.managers.z0.a(num, versionCode);
                        }
                    }, 6, (Object) null);
                    return null;
                }
            }
            a1 a1Var2 = this.f14762b;
            DataStoreKey dataStoreKey2 = DataStoreKey.PUSH_REGISTRATION_PERSISTENT_DEVICE_ID;
            if (a1Var2.contains(dataStoreKey2)) {
                if (!kotlin.jvm.internal.t.a(String.valueOf(722989291), this.f14762b.readString(dataStoreKey2, ""))) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.a4
                        public final Object invoke() {
                            return com.braze.managers.z0.a();
                        }
                    }, 6, (Object) null);
                    return null;
                }
            }
            return this.f14762b.readString(DataStoreKey.PUSH_REGISTRATION_ID_KEY, null);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static final String a() {
        return "Device identifier differs from saved device identifier. Returning null token.";
    }

    public final synchronized void a(String str) {
        try {
            if (str != null) {
                this.f14762b.writeData(DataStoreKey.PUSH_REGISTRATION_ID_KEY, str);
                this.f14762b.writeData(DataStoreKey.PUSH_REGISTRATION_VERSION_CODE, Integer.valueOf(this.f14761a.getVersionCode()));
                this.f14762b.writeData(DataStoreKey.PUSH_REGISTRATION_PERSISTENT_DEVICE_ID, String.valueOf(722989291));
            } else {
                throw new NullPointerException("Provided push token is null. Cannot set null push token.");
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
