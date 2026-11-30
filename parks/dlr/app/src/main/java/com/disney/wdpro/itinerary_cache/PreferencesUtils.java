package com.disney.wdpro.itinerary_cache;

import android.content.Context;
import androidx.preference.j;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/PreferencesUtils;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "Landroid/content/Context;", "context", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "resetTTLs", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/commons/x;", "time", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ttl", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isMyPlansTtlExpired", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;I)Z", "vqTtl", "isVqTtlExpired", "saveMyPlansTTL", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;)V", "saveVqTTL", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, PreferencesUtils.KEY_TTL, "Ljava/lang/String;", PreferencesUtils.KEY_VQ_TTL, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "NO_VALUE", "J", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PreferencesUtils {

    @NotNull
    public static final PreferencesUtils INSTANCE = new PreferencesUtils();

    @NotNull
    private static final String KEY_TTL = "KEY_TTL";

    @NotNull
    private static final String KEY_VQ_TTL = "KEY_VQ_TTL";
    private static final long NO_VALUE = -1;

    private PreferencesUtils() {
    }

    @JvmStatic
    public static final boolean isMyPlansTtlExpired(@NotNull Context context, @NotNull x time, int ttl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        return TimeUnit.MILLISECONDS.toSeconds(time.i().getTime().getTime() - j.b(context).getLong(KEY_TTL, -1L)) > ((long) ttl);
    }

    @JvmStatic
    public static final boolean isVqTtlExpired(@NotNull Context context, @NotNull x time, int vqTtl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        return TimeUnit.MILLISECONDS.toSeconds(time.i().getTime().getTime() - j.b(context).getLong(KEY_VQ_TTL, -1L)) > ((long) vqTtl);
    }

    @JvmStatic
    public static final void resetTTLs(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        j.b(context).edit().remove(KEY_TTL).apply();
        j.b(context).edit().remove(KEY_VQ_TTL).apply();
    }

    @JvmStatic
    public static final void saveMyPlansTTL(@NotNull Context context, @NotNull x time) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        j.b(context).edit().putLong(KEY_TTL, time.i().getTime().getTime()).apply();
    }

    @JvmStatic
    public static final void saveVqTTL(@NotNull Context context, @NotNull x time) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        j.b(context).edit().putLong(KEY_VQ_TTL, time.i().getTime().getTime()).apply();
    }
}
