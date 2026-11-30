package com.braze.configuration;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.support.BrazeLogger;
import com.braze.support.StringUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class e {
    public final SharedPreferences a;

    public e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.offline.storagemap", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.a = sharedPreferences;
    }

    public static final String c(String str) {
        return "Offline user storage provider was given user ID longer than 997. Rejecting. User ID: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String a() throws NoWhenBranchMatchedException {
        SharedPreferences sharedPreferences = this.a;
        final String str = ResidentOffersDataFactory.EMPTY_STRING;
        String string = sharedPreferences.getString("last_user", ResidentOffersDataFactory.EMPTY_STRING);
        if (string != null) {
            str = string;
        }
        if (StringUtils.getByteSize(str) <= 997) {
            return str;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: ef.z
            public final Object invoke() {
                return com.braze.configuration.e.a(str);
            }
        }, 6, (Object) null);
        String strTruncateToByteLength = StringUtils.truncateToByteLength(str, 997);
        b(strTruncateToByteLength);
        return strTruncateToByteLength;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(final String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "userId");
        if (str.length() == 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: ef.a0
                public final Object invoke() {
                    return com.braze.configuration.e.b();
                }
            }, 6, (Object) null);
        } else {
            if (StringUtils.getByteSize(str) > 997) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: ef.b0
                    public final Object invoke() {
                        return com.braze.configuration.e.c(str);
                    }
                }, 6, (Object) null);
                return;
            }
            SharedPreferences.Editor editorEdit = this.a.edit();
            editorEdit.putString("last_user", str);
            editorEdit.apply();
        }
    }

    public static final String a(String str) {
        return "Stored user ID is longer than 997 bytes. Truncating. Original user ID: " + str;
    }

    public static final String b() {
        return "userId is empty in updateLastUserId. Rejecting.";
    }
}
