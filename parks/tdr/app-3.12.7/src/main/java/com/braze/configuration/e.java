package com.braze.configuration;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.f2;
import com.braze.support.BrazeLogger;
import com.braze.support.StringUtils;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f2 f23799a;

    public e(Context context) {
        C4448t.f(context, "context");
        this.f23799a = new f2(context);
    }

    public static final String c(String str) {
        return "Offline user storage provider was given user ID longer than 997. Rejecting. User ID: " + str;
    }

    public final String a() {
        String string = this.f23799a.readString(DataStoreKey.LAST_USER_ID, "");
        final String str = string != null ? string : "";
        if (StringUtils.getByteSize(str) <= 997) {
            return str;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: E2.z
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.configuration.e.a(str);
            }
        }, 6, (Object) null);
        String strTruncateToByteLength = StringUtils.truncateToByteLength(str, 997);
        b(strTruncateToByteLength);
        return strTruncateToByteLength;
    }

    public final void b(final String userId) {
        C4448t.f(userId, "userId");
        if (userId.length() == 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: E2.A
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.configuration.e.b();
                }
            }, 6, (Object) null);
        } else if (StringUtils.getByteSize(userId) > 997) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: E2.B
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.configuration.e.c(userId);
                }
            }, 6, (Object) null);
        } else {
            this.f23799a.writeData(DataStoreKey.LAST_USER_ID, userId);
        }
    }

    public static final String a(String str) {
        return "Stored user ID is longer than 997 bytes. Truncating. Original user ID: " + str;
    }

    public static final String b() {
        return "userId is empty in updateLastUserId. Rejecting.";
    }
}
