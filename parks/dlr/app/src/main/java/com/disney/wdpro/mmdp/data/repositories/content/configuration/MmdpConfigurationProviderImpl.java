package com.disney.wdpro.mmdp.data.repositories.content.configuration;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.config.MmdpConfigDocument;
import com.disney.wdpro.mmdp.data.dynamic_data.config.MmdpPreCachingEligibility;
import com.disney.wdpro.mmdp.data.model.configuration.MmdpEnrollmentStatusPreCachingConfiguration;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u001e\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProviderImpl;", "Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpConfigDocument;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpConfigDynamicData;", "configDynamicData", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;Lcom/disney/wdpro/analytics/o;)V", "", "getMaxPartySizeForSelection", "()I", "Lcom/disney/wdpro/mmdp/data/model/configuration/MmdpEnrollmentStatusPreCachingConfiguration;", "getEnrollmentStatusPreCachingConfiguration", "()Lcom/disney/wdpro/mmdp/data/model/configuration/MmdpEnrollmentStatusPreCachingConfiguration;", "", "getMinAppVersionForDigitalPass", "()Ljava/lang/String;", "", "isEnrollmentStatusApiEnabled", "()Ljava/lang/Boolean;", "isViewGooglePassesCtaEnabled", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Lcom/disney/wdpro/analytics/o;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpConfigurationProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpConfigurationProvider.kt\ncom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProviderImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
public final class MmdpConfigurationProviderImpl implements MmdpConfigurationProvider {

    @NotNull
    private final MmdpDynamicData<MmdpConfigDocument> configDynamicData;

    @NotNull
    private final o crashHelper;

    @Inject
    public MmdpConfigurationProviderImpl(@NotNull MmdpDynamicData<MmdpConfigDocument> mmdpDynamicData, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(mmdpDynamicData, "configDynamicData");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.configDynamicData = mmdpDynamicData;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider
    @NotNull
    public MmdpEnrollmentStatusPreCachingConfiguration getEnrollmentStatusPreCachingConfiguration() {
        MmdpPreCachingEligibility preCachingEligibility;
        this.configDynamicData.refreshDocument();
        MmdpConfigDocument document = this.configDynamicData.getDocument();
        Long lValueOf = null;
        if (document == null || (preCachingEligibility = document.getPreCachingEligibility()) == null) {
            return new MmdpEnrollmentStatusPreCachingConfiguration(false, null);
        }
        Boolean boolIsEnabled = preCachingEligibility.isEnabled();
        boolean zBooleanValue = boolIsEnabled != null ? boolIsEnabled.booleanValue() : false;
        Long ttlInSeconds = preCachingEligibility.getTtlInSeconds();
        if (ttlInSeconds != null) {
            if (ttlInSeconds.longValue() <= 0) {
                ttlInSeconds = null;
            }
            if (ttlInSeconds != null) {
                lValueOf = Long.valueOf(TimeUnit.SECONDS.toMillis(ttlInSeconds.longValue()));
            }
        }
        return new MmdpEnrollmentStatusPreCachingConfiguration(zBooleanValue, lValueOf);
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider
    public int getMaxPartySizeForSelection() {
        String maxPartySelectedSizeAndroid;
        try {
            MmdpConfigDocument document = this.configDynamicData.getDocument();
            Integer numValueOf = (document == null || (maxPartySelectedSizeAndroid = document.getMaxPartySelectedSizeAndroid()) == null) ? null : Integer.valueOf(Integer.parseInt(maxPartySelectedSizeAndroid));
            if (numValueOf == null || numValueOf.intValue() <= 0) {
                return 12;
            }
            return numValueOf.intValue();
        } catch (Exception e) {
            this.crashHelper.recordHandledException(e);
            return 12;
        }
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider
    @NotNull
    public String getMinAppVersionForDigitalPass() {
        String minEnabledAppVersionAndroid;
        this.configDynamicData.refreshDocument();
        MmdpConfigDocument document = this.configDynamicData.getDocument();
        if (document == null || (minEnabledAppVersionAndroid = document.getMinEnabledAppVersionAndroid()) == null) {
            return "6.11";
        }
        if (minEnabledAppVersionAndroid.length() <= 0) {
            minEnabledAppVersionAndroid = null;
        }
        return minEnabledAppVersionAndroid == null ? "6.11" : minEnabledAppVersionAndroid;
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider
    @Nullable
    public Boolean isEnrollmentStatusApiEnabled() {
        this.configDynamicData.refreshDocument();
        MmdpConfigDocument document = this.configDynamicData.getDocument();
        if (document != null) {
            return document.getFtueEnabledAndroid();
        }
        return null;
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider
    @Nullable
    public Boolean isViewGooglePassesCtaEnabled() {
        MmdpConfigDocument document = this.configDynamicData.getDocument();
        if (document != null) {
            return document.getViewGooglePassesCTAEnabled();
        }
        return null;
    }
}
