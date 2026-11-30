package com.disney.wdpro.commons.config;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.commons.Mockable;
import com.disney.wdpro.commons.R;
import com.disney.wdpro.commons.utils.SharedPreferenceUtilityWrapper;
import com.disney.wdpro.facility.model.CacheTTLSection;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CacheTTlConfigUtil.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Mockable
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commons/config/CacheTTlConfigUtil;", "", "appContext", "Landroid/content/Context;", "sharedPreferenceUtilityWrapper", "Lcom/disney/wdpro/commons/utils/SharedPreferenceUtilityWrapper;", "(Landroid/content/Context;Lcom/disney/wdpro/commons/utils/SharedPreferenceUtilityWrapper;)V", "getDefaultRegionCache", "", "getParkReservationRegionCache", "getRegionSpec", "expireAfterMinutes", "", "getSavedCacheTTL", "Lcom/disney/wdpro/facility/model/CacheTTLSection;", "saveCacheTTL", "", "cacheTtlSection", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public class CacheTTlConfigUtil {
    private static final int DEFAULT_CACHE = 5;
    private static final String SAVED_CACHE_KEY = "savedCacheTTLKey";
    private final Context appContext;
    private final SharedPreferenceUtilityWrapper sharedPreferenceUtilityWrapper;

    @Inject
    public CacheTTlConfigUtil(Context context, SharedPreferenceUtilityWrapper sharedPreferenceUtilityWrapper) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(sharedPreferenceUtilityWrapper, "sharedPreferenceUtilityWrapper");
        this.appContext = context;
        this.sharedPreferenceUtilityWrapper = sharedPreferenceUtilityWrapper;
    }

    public CacheTTLSection getSavedCacheTTL() {
        return (CacheTTLSection) this.sharedPreferenceUtilityWrapper.getObject(this.appContext, SAVED_CACHE_KEY, null, CacheTTLSection.class);
    }

    public void saveCacheTTL(CacheTTLSection cacheTtlSection) {
        Intrinsics.checkNotNullParameter(cacheTtlSection, "cacheTtlSection");
        this.sharedPreferenceUtilityWrapper.putObject(this.appContext, SAVED_CACHE_KEY, cacheTtlSection, CacheTTLSection.class);
    }

    public String getParkReservationRegionCache() {
        CacheTTLSection savedCacheTTL = getSavedCacheTTL();
        return getRegionSpec(savedCacheTTL != null ? savedCacheTTL.getParkReservations() : 5);
    }

    public String getDefaultRegionCache() {
        CacheTTLSection savedCacheTTL = getSavedCacheTTL();
        return getRegionSpec(savedCacheTTL != null ? savedCacheTTL.getDefaultTime() : 5);
    }

    public String getRegionSpec(int expireAfterMinutes) {
        String string = this.appContext.getString(R.string.region_spec_expire_after_write, Integer.valueOf(expireAfterMinutes));
        Intrinsics.checkNotNullExpressionValue(string, "appContext.getString(R.s…rite, expireAfterMinutes)");
        return string;
    }
}
