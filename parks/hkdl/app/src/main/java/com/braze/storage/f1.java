package com.braze.storage;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.StringUtils;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f1 {
    public static final long b = TimeUnit.DAYS.toSeconds(45);
    public final SharedPreferences a;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public f1(Context context, String str, String str2) throws NoWhenBranchMatchedException, NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.braze.storage.push_identifier_storage" + StringUtils.getCacheFileSuffix(context, str2, str), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.a = sharedPreferences;
        a();
    }

    public static final String b() {
        return "Push dedupe id is blank. Returning true.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(final String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "pushId");
        if (StringsKt.isBlank(str)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: vf.j2
                public final Object invoke() {
                    return com.braze.storage.f1.b();
                }
            }, 7, (Object) null);
            return true;
        }
        Intrinsics.checkNotNullParameter(str, "pushId");
        if (this.a.contains(str)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: vf.k2
                public final Object invoke() {
                    return com.braze.storage.f1.b(str);
                }
            }, 7, (Object) null);
            return false;
        }
        a();
        Intrinsics.checkNotNullParameter(str, "pushId");
        this.a.edit().putLong(str, DateTimeUtils.nowInSeconds()).apply();
        return true;
    }

    public static final String b(String str) {
        return "Push dedupe id " + str + " has already been seen. Returning false.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a() throws NoWhenBranchMatchedException {
        final long jNowInSeconds = DateTimeUtils.nowInSeconds() - b;
        SharedPreferences.Editor editorEdit = this.a.edit();
        Map<String, ?> all = this.a.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        for (final Map.Entry<String, ?> entry : all.entrySet()) {
            Long l = (Long) entry.getValue();
            if (l == null || l.longValue() < jNowInSeconds) {
                f1 f1Var = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f1Var, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: vf.i2
                    public final Object invoke() {
                        return com.braze.storage.f1.a(entry, jNowInSeconds);
                    }
                }, 6, (Object) null);
                editorEdit.remove(entry.getKey());
                this = f1Var;
            }
        }
        editorEdit.apply();
    }

    public static final String a(Map.Entry entry, long j) {
        return "Evicting push id key " + entry + " based on cutoff: " + j;
    }
}
