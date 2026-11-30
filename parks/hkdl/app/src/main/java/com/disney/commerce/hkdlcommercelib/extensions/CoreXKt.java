package com.disney.commerce.hkdlcommercelib.extensions;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0002\u001a\u00020\u0001*\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a6\u0010\u0011\u001a\u00020\u00102'\u0010\u000f\u001a#\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\t¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0016\u001a\u00020\u0001*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0018\u001a\u00020\u0001*\u00020\u0013H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0001*\u00020\u0013H\u0007¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u0015\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u0019\u001a\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u0004\u0018\u00010 2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b\u001e\u0010#¨\u0006$"}, d2 = {C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "toHKD", "(I)Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "decimalPlace", "(DLjava/lang/Integer;)Ljava/lang/String;", "readableDuration", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function2;", "Lkotlinx/coroutines/p0;", "Lkotlin/coroutines/Continuation;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/coroutines/f2;", "launchIOJob", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/f2;", "Ljava/util/Date;", "Landroid/content/Context;", "context", "yyyyMMdd", "(Ljava/util/Date;Landroid/content/Context;)Ljava/lang/String;", "HHmmHongKong", "(Ljava/util/Date;)Ljava/lang/String;", "hhmmHongKong", MethodChannelParams.DATE, "formatDateRequest", C4Constants.LogDomain.DEFAULT, "getEpochMillis", "(Ljava/util/Date;)Ljava/lang/Long;", "Ljava/time/LocalDateTime;", "Ljava/time/ZoneOffset;", "zoneOffset", "(Ljava/time/LocalDateTime;Ljava/time/ZoneOffset;)Ljava/lang/Long;", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CoreXKt {
    @SuppressLint({"SimpleDateFormat"})
    public static final String HHmmHongKong(Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Hong_Kong"));
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String formatDateRequest(Date date) {
        Intrinsics.checkNotNullParameter(date, MethodChannelParams.DATE);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08:00"));
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final Long getEpochMillis(Date date) {
        Instant instant;
        if (date == null || (instant = date.toInstant()) == null) {
            return null;
        }
        return Long.valueOf(instant.toEpochMilli());
    }

    public static /* synthetic */ Long getEpochMillis$default(LocalDateTime localDateTime, ZoneOffset zoneOffset, int i, Object obj) {
        if ((i & 1) != 0) {
            zoneOffset = ZoneOffset.ofHours(8);
            Intrinsics.checkNotNullExpressionValue(zoneOffset, "ofHours(...)");
        }
        return getEpochMillis(localDateTime, zoneOffset);
    }

    @SuppressLint({"SimpleDateFormat"})
    public static final String hhmmHongKong(Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("hh:mm");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08:00"));
        String str = simpleDateFormat.format(Integer.valueOf(date.getDate()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final f2 launchIOJob(Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(function2, "block");
        return kotlinx.coroutines.i.d(q0.a(g1.b()), (CoroutineContext) null, (r0) null, function2, 3, (Object) null);
    }

    public static final String readableDuration(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listSplit$default = StringsKt.split$default(str, new String[]{":"}, false, 0, 6, (Object) null);
        String str2 = (String) CollectionsKt.firstOrNull(listSplit$default);
        int i = str2 != null ? Integer.parseInt(str2) : 0;
        String str3 = (String) CollectionsKt.firstOrNull(CollectionsKt.drop(listSplit$default, 1));
        return String.valueOf((i * 60) + (str3 != null ? Integer.parseInt(str3) : 0));
    }

    public static final String toHKD(int i) {
        String str = String.format("%,d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ String toHKD$default(double d, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = 0;
        }
        return toHKD(d, num);
    }

    public static final String yyyyMMdd(Date date, Context context) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
        String str = new SimpleDateFormat(ViewXKt.getLocaleStringResource(context, locale, R.string.events_date_format), locale).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final Long getEpochMillis(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        Instant instant;
        Intrinsics.checkNotNullParameter(zoneOffset, "zoneOffset");
        if (localDateTime == null || (instant = localDateTime.toInstant(zoneOffset)) == null) {
            return null;
        }
        return Long.valueOf(instant.toEpochMilli());
    }

    public static final String toHKD(double d, Integer num) {
        String str = String.format("%." + num + "f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
