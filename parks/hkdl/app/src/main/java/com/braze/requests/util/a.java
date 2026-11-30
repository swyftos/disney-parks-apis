package com.braze.requests.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.support.DateTimeUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a {
    public final SharedPreferences a;

    public a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("persistent.com.braze.requests.metadata.last_req_at", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.a = sharedPreferences;
    }

    public final long a(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "target");
        String str = "uri-" + cVar.a().hashCode();
        long j = this.a.getLong(str, 0L);
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        this.a.edit().putLong(str, jNowInMilliseconds).apply();
        return Math.min(jNowInMilliseconds - j, 7200000L);
    }

    public final long b(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "target");
        String strA = a(cVar.a);
        long j = this.a.getLong(strA, 1L);
        this.a.edit().putLong(strA, 1 + j).apply();
        return j;
    }

    public final void c(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "target");
        this.a.edit().putLong(a(cVar.a), 1L).apply();
    }

    public static String a(String str) {
        return "uri-at-" + str.hashCode();
    }
}
