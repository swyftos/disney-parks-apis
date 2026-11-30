package com.disney.wdpro.commons.config;

import android.content.Context;
import com.disney.wdpro.commons.s;
import com.disney.wdpro.commons.utils.y;
import com.disney.wdpro.facility.model.CacheTTLSection;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/commons/config/CacheTTlConfigUtil;", "", "Landroid/content/Context;", "appContext", "Lcom/disney/wdpro/commons/utils/y;", "sharedPreferenceUtilityWrapper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/utils/y;)V", "Lcom/disney/wdpro/facility/model/CacheTTLSection;", "getSavedCacheTTL", "()Lcom/disney/wdpro/facility/model/CacheTTLSection;", "cacheTtlSection", "", "saveCacheTTL", "(Lcom/disney/wdpro/facility/model/CacheTTLSection;)V", "", "getParkReservationRegionCache", "()Ljava/lang/String;", "getDefaultRegionCache", "", "expireAfterMinutes", "getRegionSpec", "(I)Ljava/lang/String;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/utils/y;", "Companion", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CacheTTlConfigUtil {
    private static final int DEFAULT_CACHE = 5;

    @NotNull
    private static final String SAVED_CACHE_KEY = "savedCacheTTLKey";

    @NotNull
    private final Context appContext;

    @NotNull
    private final y sharedPreferenceUtilityWrapper;

    @Inject
    public CacheTTlConfigUtil(@NotNull Context context, @NotNull y yVar) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(yVar, "sharedPreferenceUtilityWrapper");
        this.appContext = context;
        this.sharedPreferenceUtilityWrapper = yVar;
    }

    @NotNull
    public final String getDefaultRegionCache() {
        CacheTTLSection savedCacheTTL = getSavedCacheTTL();
        return getRegionSpec(savedCacheTTL != null ? savedCacheTTL.getDefaultTime() : 5);
    }

    @NotNull
    public final String getParkReservationRegionCache() {
        CacheTTLSection savedCacheTTL = getSavedCacheTTL();
        return getRegionSpec(savedCacheTTL != null ? savedCacheTTL.getParkReservations() : 5);
    }

    @NotNull
    public final String getRegionSpec(int expireAfterMinutes) {
        String string = this.appContext.getString(s.region_spec_expire_after_write, Integer.valueOf(expireAfterMinutes));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Nullable
    public final CacheTTLSection getSavedCacheTTL() {
        return (CacheTTLSection) this.sharedPreferenceUtilityWrapper.b(this.appContext, SAVED_CACHE_KEY, null, CacheTTLSection.class);
    }

    public final void saveCacheTTL(@NotNull CacheTTLSection cacheTtlSection) {
        Intrinsics.checkNotNullParameter(cacheTtlSection, "cacheTtlSection");
        this.sharedPreferenceUtilityWrapper.d(this.appContext, SAVED_CACHE_KEY, cacheTtlSection, CacheTTLSection.class);
    }
}
