package com.disney.wdpro.ma.das.domain.repositories.eligibility.cache;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.ma.das.cms.dynamicdata.FdsConfigDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.di.DasSharedPreferences;
import com.disney.wdpro.ma.das.domain.model.FdsUserEligibilityResponse;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.time.Duration;
import java.time.LocalDateTime;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB-\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\u0010\t\u001a\f\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u001e\u0010\t\u001a\f\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsConfigDocument;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsConfigDynamicData;", "configDynamicData", "<init>", "(Landroid/content/SharedPreferences;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getTTLForEligibilityCache", "()J", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "invalidate", "()V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "Lcom/disney/wdpro/ma/das/domain/model/FdsUserEligibilityResponse;", "getCachedEligibility", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/das/domain/model/FdsUserEligibilityResponse;", "eligibilityResponse", "storeResponse", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/domain/model/FdsUserEligibilityResponse;)V", "Landroid/content/SharedPreferences;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Companion", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FdsUserEligibilityCache {

    @NotNull
    private static final String FDS_ELIGIBILITY = "FDS_ELIGIBILITY";

    @NotNull
    private static final String FDS_ELIGIBLE_PARK = "FDS_ELIGIBLE_PARK";

    @NotNull
    private static final String FDS_LAST_CHECKED_LOCAL_DATE_TIME = "FDS_LAST_CHECKED_LOCAL_DATE_TIME";

    @NotNull
    private static final String FDS_LAST_CHECKED_SWID = "FDS_LAST_CHECKED_SWID";

    @NotNull
    private final MagicAccessDynamicData<FdsConfigDocument> configDynamicData;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final x time;

    @Inject
    public FdsUserEligibilityCache(@DasSharedPreferences @NotNull SharedPreferences sharedPreferences, @NotNull x xVar, @NotNull MagicAccessDynamicData<FdsConfigDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "configDynamicData");
        this.sharedPreferences = sharedPreferences;
        this.time = xVar;
        this.configDynamicData = magicAccessDynamicData;
    }

    private final long getTTLForEligibilityCache() {
        FdsConfigDocument fdsConfigDocument = (FdsConfigDocument) this.configDynamicData.getDocument();
        if (fdsConfigDocument != null) {
            return fdsConfigDocument.getEligibilityCacheTimeInSeconds();
        }
        return 0L;
    }

    @Nullable
    public final synchronized FdsUserEligibilityResponse getCachedEligibility(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID);
        FdsUserEligibilityResponse fdsUserEligibilityResponse = null;
        if (!Intrinsics.areEqual(swid, this.sharedPreferences.getString(FDS_LAST_CHECKED_SWID, ItineraryCacheAnalyticsUtils.EMPTY_FIELD))) {
            return null;
        }
        String string = this.sharedPreferences.getString(FDS_LAST_CHECKED_LOCAL_DATE_TIME, null);
        if (string != null) {
            LocalDateTime localDateTime = LocalDateTime.parse(string);
            long millis = Duration.between(localDateTime, TimeExtensionsKt.toLocalDateTime(this.time)).toMillis();
            if (Intrinsics.areEqual(localDateTime.toLocalDate(), TimeExtensionsKt.toLocalDate(this.time)) && millis < Duration.ofSeconds(getTTLForEligibilityCache()).toMillis()) {
                fdsUserEligibilityResponse = new FdsUserEligibilityResponse(this.sharedPreferences.getBoolean(FDS_ELIGIBILITY, false), this.sharedPreferences.getString(FDS_ELIGIBLE_PARK, null));
            }
        }
        return fdsUserEligibilityResponse;
    }

    @SuppressLint({"ApplySharedPref"})
    public final synchronized void invalidate() {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.remove(FDS_LAST_CHECKED_SWID);
        editorEdit.remove(FDS_LAST_CHECKED_LOCAL_DATE_TIME);
        editorEdit.remove(FDS_ELIGIBILITY);
        editorEdit.remove(FDS_ELIGIBLE_PARK);
        editorEdit.commit();
    }

    @SuppressLint({"ApplySharedPref"})
    public final synchronized void storeResponse(@NotNull String swid, @NotNull FdsUserEligibilityResponse eligibilityResponse) {
        Intrinsics.checkNotNullParameter(swid, ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID);
        Intrinsics.checkNotNullParameter(eligibilityResponse, "eligibilityResponse");
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString(FDS_LAST_CHECKED_SWID, swid);
        editorEdit.putString(FDS_LAST_CHECKED_LOCAL_DATE_TIME, TimeExtensionsKt.toLocalDateTime(this.time).toString());
        editorEdit.putBoolean(FDS_ELIGIBILITY, eligibilityResponse.getEligible());
        editorEdit.putString(FDS_ELIGIBLE_PARK, eligibilityResponse.getParkId());
        editorEdit.commit();
    }
}
