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
import org.json.JSONException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class v0 {
    public static final long b = TimeUnit.DAYS.toMillis(7);
    public final SharedPreferences a;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public v0(Context context, String str, String str2) throws NoWhenBranchMatchedException, NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "apiKey");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.storage.event_data_validator" + StringUtils.getCacheFileSuffix(context, str, str2), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.a = sharedPreferences;
        a();
    }

    public static final String b(com.braze.models.k kVar) {
        return "Event already seen in cache. Ignoring duplicate: " + kVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(final com.braze.models.k kVar) throws JSONException, NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(kVar, "event");
        if (((com.braze.models.outgoing.event.b) kVar).a != com.braze.enums.c.PUSH_CLICKED) {
            return true;
        }
        a();
        String strA = u0.a(kVar);
        if (this.a.contains(strA)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: vf.o5
                public final Object invoke() {
                    return com.braze.storage.v0.b(kVar);
                }
            }, 7, (Object) null);
            return false;
        }
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds() + b;
        Intrinsics.checkNotNullParameter(strA, "eventKey");
        this.a.edit().putLong(strA, jNowInMilliseconds).apply();
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a() throws NoWhenBranchMatchedException {
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        for (final Map.Entry<String, ?> entry : this.a.getAll().entrySet()) {
            try {
                Object value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Long");
                if (jNowInMilliseconds >= ((Long) value).longValue()) {
                    String key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    this.a.edit().remove(key).apply();
                }
            } catch (Exception e) {
                v0 v0Var = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) v0Var, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.p5
                    public final Object invoke() {
                        return com.braze.storage.v0.a(entry);
                    }
                }, 4, (Object) null);
                String key2 = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                v0Var.a.edit().remove(key2).apply();
                this = v0Var;
            }
        }
    }

    public static final String a(Map.Entry entry) {
        return "Failed to get expiration time. Deleting entry: " + entry;
    }
}
