package com.disney.wdpro.mmdp.data.dynamic_data.config;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010(\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001dJ~\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001d¨\u00060"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpConfigDocument;", "", "version", "", "name", "preCachingEligibility", "Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpPreCachingEligibility;", "digitalPassFlowEnabled", "", "maxPartySelectedSizeAndroid", "minEnabledAppVersionAndroid", "visibleThemeIdsAndroid", "", "ftueEnabledAndroid", "viewGooglePassesCTAEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpPreCachingEligibility;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getVersion", "()Ljava/lang/String;", "getName", "getPreCachingEligibility", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpPreCachingEligibility;", "getDigitalPassFlowEnabled", "()Z", "getMaxPartySelectedSizeAndroid", "getMinEnabledAppVersionAndroid", "getVisibleThemeIdsAndroid", "()Ljava/util/List;", "getFtueEnabledAndroid", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getViewGooglePassesCTAEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpPreCachingEligibility;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpConfigDocument;", "equals", "other", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpConfigDocument {
    private final boolean digitalPassFlowEnabled;

    @Nullable
    private final Boolean ftueEnabledAndroid;

    @Nullable
    private final String maxPartySelectedSizeAndroid;

    @Nullable
    private final String minEnabledAppVersionAndroid;

    @Nullable
    private final String name;

    @Nullable
    private final MmdpPreCachingEligibility preCachingEligibility;

    @Nullable
    private final String version;

    @Nullable
    private final Boolean viewGooglePassesCTAEnabled;

    @Nullable
    private final List<String> visibleThemeIdsAndroid;

    public MmdpConfigDocument(@Nullable String str, @Nullable String str2, @Nullable MmdpPreCachingEligibility mmdpPreCachingEligibility, boolean z, @Nullable String str3, @Nullable String str4, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2) {
        this.version = str;
        this.name = str2;
        this.preCachingEligibility = mmdpPreCachingEligibility;
        this.digitalPassFlowEnabled = z;
        this.maxPartySelectedSizeAndroid = str3;
        this.minEnabledAppVersionAndroid = str4;
        this.visibleThemeIdsAndroid = list;
        this.ftueEnabledAndroid = bool;
        this.viewGooglePassesCTAEnabled = bool2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MmdpConfigDocument copy$default(MmdpConfigDocument mmdpConfigDocument, String str, String str2, MmdpPreCachingEligibility mmdpPreCachingEligibility, boolean z, String str3, String str4, List list, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mmdpConfigDocument.version;
        }
        if ((i & 2) != 0) {
            str2 = mmdpConfigDocument.name;
        }
        if ((i & 4) != 0) {
            mmdpPreCachingEligibility = mmdpConfigDocument.preCachingEligibility;
        }
        if ((i & 8) != 0) {
            z = mmdpConfigDocument.digitalPassFlowEnabled;
        }
        if ((i & 16) != 0) {
            str3 = mmdpConfigDocument.maxPartySelectedSizeAndroid;
        }
        if ((i & 32) != 0) {
            str4 = mmdpConfigDocument.minEnabledAppVersionAndroid;
        }
        if ((i & 64) != 0) {
            list = mmdpConfigDocument.visibleThemeIdsAndroid;
        }
        if ((i & 128) != 0) {
            bool = mmdpConfigDocument.ftueEnabledAndroid;
        }
        if ((i & 256) != 0) {
            bool2 = mmdpConfigDocument.viewGooglePassesCTAEnabled;
        }
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        String str5 = str4;
        List list2 = list;
        String str6 = str3;
        MmdpPreCachingEligibility mmdpPreCachingEligibility2 = mmdpPreCachingEligibility;
        return mmdpConfigDocument.copy(str, str2, mmdpPreCachingEligibility2, z, str6, str5, list2, bool3, bool4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MmdpPreCachingEligibility getPreCachingEligibility() {
        return this.preCachingEligibility;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDigitalPassFlowEnabled() {
        return this.digitalPassFlowEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMaxPartySelectedSizeAndroid() {
        return this.maxPartySelectedSizeAndroid;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMinEnabledAppVersionAndroid() {
        return this.minEnabledAppVersionAndroid;
    }

    @Nullable
    public final List<String> component7() {
        return this.visibleThemeIdsAndroid;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getFtueEnabledAndroid() {
        return this.ftueEnabledAndroid;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getViewGooglePassesCTAEnabled() {
        return this.viewGooglePassesCTAEnabled;
    }

    @NotNull
    public final MmdpConfigDocument copy(@Nullable String version, @Nullable String name, @Nullable MmdpPreCachingEligibility preCachingEligibility, boolean digitalPassFlowEnabled, @Nullable String maxPartySelectedSizeAndroid, @Nullable String minEnabledAppVersionAndroid, @Nullable List<String> visibleThemeIdsAndroid, @Nullable Boolean ftueEnabledAndroid, @Nullable Boolean viewGooglePassesCTAEnabled) {
        return new MmdpConfigDocument(version, name, preCachingEligibility, digitalPassFlowEnabled, maxPartySelectedSizeAndroid, minEnabledAppVersionAndroid, visibleThemeIdsAndroid, ftueEnabledAndroid, viewGooglePassesCTAEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpConfigDocument)) {
            return false;
        }
        MmdpConfigDocument mmdpConfigDocument = (MmdpConfigDocument) other;
        return Intrinsics.areEqual(this.version, mmdpConfigDocument.version) && Intrinsics.areEqual(this.name, mmdpConfigDocument.name) && Intrinsics.areEqual(this.preCachingEligibility, mmdpConfigDocument.preCachingEligibility) && this.digitalPassFlowEnabled == mmdpConfigDocument.digitalPassFlowEnabled && Intrinsics.areEqual(this.maxPartySelectedSizeAndroid, mmdpConfigDocument.maxPartySelectedSizeAndroid) && Intrinsics.areEqual(this.minEnabledAppVersionAndroid, mmdpConfigDocument.minEnabledAppVersionAndroid) && Intrinsics.areEqual(this.visibleThemeIdsAndroid, mmdpConfigDocument.visibleThemeIdsAndroid) && Intrinsics.areEqual(this.ftueEnabledAndroid, mmdpConfigDocument.ftueEnabledAndroid) && Intrinsics.areEqual(this.viewGooglePassesCTAEnabled, mmdpConfigDocument.viewGooglePassesCTAEnabled);
    }

    public final boolean getDigitalPassFlowEnabled() {
        return this.digitalPassFlowEnabled;
    }

    @Nullable
    public final Boolean getFtueEnabledAndroid() {
        return this.ftueEnabledAndroid;
    }

    @Nullable
    public final String getMaxPartySelectedSizeAndroid() {
        return this.maxPartySelectedSizeAndroid;
    }

    @Nullable
    public final String getMinEnabledAppVersionAndroid() {
        return this.minEnabledAppVersionAndroid;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final MmdpPreCachingEligibility getPreCachingEligibility() {
        return this.preCachingEligibility;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    @Nullable
    public final Boolean getViewGooglePassesCTAEnabled() {
        return this.viewGooglePassesCTAEnabled;
    }

    @Nullable
    public final List<String> getVisibleThemeIdsAndroid() {
        return this.visibleThemeIdsAndroid;
    }

    public int hashCode() {
        String str = this.version;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        MmdpPreCachingEligibility mmdpPreCachingEligibility = this.preCachingEligibility;
        int iHashCode3 = (((iHashCode2 + (mmdpPreCachingEligibility == null ? 0 : mmdpPreCachingEligibility.hashCode())) * 31) + Boolean.hashCode(this.digitalPassFlowEnabled)) * 31;
        String str3 = this.maxPartySelectedSizeAndroid;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.minEnabledAppVersionAndroid;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.visibleThemeIdsAndroid;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.ftueEnabledAndroid;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.viewGooglePassesCTAEnabled;
        return iHashCode7 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MmdpConfigDocument(version=" + this.version + ", name=" + this.name + ", preCachingEligibility=" + this.preCachingEligibility + ", digitalPassFlowEnabled=" + this.digitalPassFlowEnabled + ", maxPartySelectedSizeAndroid=" + this.maxPartySelectedSizeAndroid + ", minEnabledAppVersionAndroid=" + this.minEnabledAppVersionAndroid + ", visibleThemeIdsAndroid=" + this.visibleThemeIdsAndroid + ", ftueEnabledAndroid=" + this.ftueEnabledAndroid + ", viewGooglePassesCTAEnabled=" + this.viewGooglePassesCTAEnabled + ")";
    }
}
