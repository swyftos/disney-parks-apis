package com.disney.wdpro.itinerary_cache.model.util;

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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/model/util/PreferencesUtils;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", "time", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ttl", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isTTLExpired", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;I)Z", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "saveTTL", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, PreferencesUtils.KEY_TTL, "Ljava/lang/String;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "NO_VALUE", "J", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PreferencesUtils {

    @NotNull
    public static final PreferencesUtils INSTANCE = new PreferencesUtils();

    @NotNull
    private static final String KEY_TTL = "KEY_TTL";
    private static final long NO_VALUE = -1;

    private PreferencesUtils() {
    }

    @JvmStatic
    public static final boolean isTTLExpired(@NotNull Context context, @NotNull x time, int ttl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        return TimeUnit.MILLISECONDS.toSeconds(time.i().getTime().getTime() - j.b(context).getLong(KEY_TTL, -1L)) > ((long) ttl);
    }

    @JvmStatic
    public static final void saveTTL(@NotNull Context context, @NotNull x time) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        j.b(context).edit().putLong(KEY_TTL, time.i().getTime().getTime()).apply();
    }
}
