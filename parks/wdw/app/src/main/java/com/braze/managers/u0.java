package com.braze.managers;

import android.content.Context;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DataStoreKey;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.lang.String b() {
        /*
            r9 = this;
            monitor-enter(r9)
            com.braze.configuration.BrazeConfigurationProvider r0 = r9.a     // Catch: java.lang.Throwable -> L13
            boolean r0 = r0.isFirebaseCloudMessagingRegistrationEnabled()     // Catch: java.lang.Throwable -> L13
            r8 = 0
            if (r0 != 0) goto L16
            com.braze.configuration.BrazeConfigurationProvider r0 = r9.a     // Catch: java.lang.Throwable -> L13
            boolean r0 = r0.isAdmMessagingRegistrationEnabled()     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L58
            goto L16
        L13:
            r0 = move-exception
            goto L9c
        L16:
            com.braze.managers.v0 r0 = r9.b     // Catch: java.lang.Throwable -> L13
            com.braze.enums.DataStoreKey r2 = com.braze.enums.DataStoreKey.PUSH_REGISTRATION_VERSION_CODE     // Catch: java.lang.Throwable -> L13
            java.lang.String r3 = r2.getKey()     // Catch: java.lang.Throwable -> L13
            k5.f$a r3 = k5.i.e(r3)     // Catch: java.lang.Throwable -> L13
            boolean r0 = r0.contains(r3)     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L58
            com.braze.configuration.BrazeConfigurationProvider r0 = r9.a     // Catch: java.lang.Throwable -> L13
            int r0 = r0.getVersionCode()     // Catch: java.lang.Throwable -> L13
            com.braze.managers.v0 r3 = r9.b     // Catch: java.lang.Throwable -> L13
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L13
            java.lang.Integer r2 = r3.readInt(r2, r4)     // Catch: java.lang.Throwable -> L13
            if (r2 != 0) goto L3d
            goto L43
        L3d:
            int r3 = r2.intValue()     // Catch: java.lang.Throwable -> L13
            if (r0 == r3) goto L58
        L43:
            com.braze.support.BrazeLogger r3 = com.braze.support.BrazeLogger.INSTANCE     // Catch: java.lang.Throwable -> L13
            com.braze.support.BrazeLogger$Priority r4 = com.braze.support.BrazeLogger.Priority.V     // Catch: java.lang.Throwable -> L13
            lf.c7 r5 = new lf.c7     // Catch: java.lang.Throwable -> L13
            r5.<init>()     // Catch: java.lang.Throwable -> L13
            r6 = 6
            r7 = 0
            r0 = r3
            r3 = 0
            r2 = r4
            r4 = 0
            r1 = r9
            com.braze.support.BrazeLogger.brazelog$default(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r9)
            return r8
        L58:
            com.braze.managers.v0 r0 = r9.b     // Catch: java.lang.Throwable -> L13
            com.braze.enums.DataStoreKey r2 = com.braze.enums.DataStoreKey.PUSH_REGISTRATION_PERSISTENT_DEVICE_ID     // Catch: java.lang.Throwable -> L13
            java.lang.String r3 = r2.getKey()     // Catch: java.lang.Throwable -> L13
            k5.f$a r3 = k5.i.g(r3)     // Catch: java.lang.Throwable -> L13
            boolean r0 = r0.contains(r3)     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L92
            com.braze.managers.v0 r0 = r9.b     // Catch: java.lang.Throwable -> L13
            java.lang.String r3 = ""
            java.lang.String r0 = r0.readString(r2, r3)     // Catch: java.lang.Throwable -> L13
            r2 = 722989291(0x2b17f0eb, float:5.398032E-13)
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L13
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L92
            com.braze.support.BrazeLogger r0 = com.braze.support.BrazeLogger.INSTANCE     // Catch: java.lang.Throwable -> L13
            com.braze.support.BrazeLogger$Priority r2 = com.braze.support.BrazeLogger.Priority.I     // Catch: java.lang.Throwable -> L13
            lf.d7 r5 = new lf.d7     // Catch: java.lang.Throwable -> L13
            r5.<init>()     // Catch: java.lang.Throwable -> L13
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            r1 = r9
            com.braze.support.BrazeLogger.brazelog$default(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r9)
            return r8
        L92:
            com.braze.managers.v0 r0 = r9.b     // Catch: java.lang.Throwable -> L13
            com.braze.enums.DataStoreKey r2 = com.braze.enums.DataStoreKey.PUSH_REGISTRATION_ID_KEY     // Catch: java.lang.Throwable -> L13
            java.lang.String r0 = r0.readString(r2, r8)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r9)
            return r0
        L9c:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L13
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.managers.u0.b():java.lang.String");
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
