package com.braze.managers;

import android.content.Context;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DataStoreKey;
import com.braze.support.BrazeLogger;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class z0 implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BrazeConfigurationProvider f24239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a1 f24240b;

    public z0(Context context, BrazeConfigurationProvider configurationProvider) {
        C4448t.f(context, "context");
        C4448t.f(configurationProvider, "configurationProvider");
        this.f24239a = configurationProvider;
        this.f24240b = new a1(context);
    }

    public static final String a(Integer num, int i10) {
        return "Stored push registration ID version code " + num + " does not match live version code " + i10 + ". Not returning saved registration ID.";
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        if (r0 != r2.intValue()) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized String b() {
        try {
            if (this.f24239a.isFirebaseCloudMessagingRegistrationEnabled() || this.f24239a.isAdmMessagingRegistrationEnabled()) {
                a1 a1Var = this.f24240b;
                DataStoreKey dataStoreKey = DataStoreKey.PUSH_REGISTRATION_VERSION_CODE;
                if (a1Var.contains(dataStoreKey)) {
                    final int versionCode = this.f24239a.getVersionCode();
                    final Integer num = this.f24240b.readInt(dataStoreKey, Integer.MIN_VALUE);
                    if (num != null) {
                    }
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.Z3
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.z0.a(num, versionCode);
                        }
                    }, 6, (Object) null);
                    return null;
                }
            }
            a1 a1Var2 = this.f24240b;
            DataStoreKey dataStoreKey2 = DataStoreKey.PUSH_REGISTRATION_PERSISTENT_DEVICE_ID;
            if (a1Var2.contains(dataStoreKey2)) {
                if (!C4448t.a(String.valueOf(722989291), this.f24240b.readString(dataStoreKey2, ""))) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: L2.a4
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.z0.a();
                        }
                    }, 6, (Object) null);
                    return null;
                }
            }
            return this.f24240b.readString(DataStoreKey.PUSH_REGISTRATION_ID_KEY, null);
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
                this.f24240b.writeData(DataStoreKey.PUSH_REGISTRATION_ID_KEY, str);
                this.f24240b.writeData(DataStoreKey.PUSH_REGISTRATION_VERSION_CODE, Integer.valueOf(this.f24239a.getVersionCode()));
                this.f24240b.writeData(DataStoreKey.PUSH_REGISTRATION_PERSISTENT_DEVICE_ID, String.valueOf(722989291));
            } else {
                throw new NullPointerException("Provided push token is null. Cannot set null push token.");
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
