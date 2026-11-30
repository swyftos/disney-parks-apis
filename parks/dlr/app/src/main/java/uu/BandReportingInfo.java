package uu;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: uu.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b#\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b$\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b%\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b&\u0010\"R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b'\u0010\u0014R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b(\u0010\"R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b)\u0010\"R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b*\u0010\"¨\u0006+"}, d2 = {"Luu/a;", "", "", "bandBattery", "bandAssetVersion", "bandDisneyVersion", "bandAmazonVersion", "", "isBandCharging", "isBandHapticsEnabled", "isBandInParkEnabled", "bandNeedsToken", "bandInParkExperienceEnabled", "bandMsUntilTokensStale", "bandGestureAccessibilityEnabled", "bandLedsAreDisabled", "bandBrightnessEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "b", "e", "a", "Ljava/lang/Boolean;", "k", "()Ljava/lang/Boolean;", "l", "m", "j", "g", "i", "f", "h", "d", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BandReportingInfo {
    public static final int $stable = 0;

    @Nullable
    private final String bandAmazonVersion;

    @Nullable
    private final String bandAssetVersion;

    @Nullable
    private final String bandBattery;

    @Nullable
    private final Boolean bandBrightnessEnabled;

    @Nullable
    private final String bandDisneyVersion;

    @Nullable
    private final Boolean bandGestureAccessibilityEnabled;

    @Nullable
    private final Boolean bandInParkExperienceEnabled;

    @Nullable
    private final Boolean bandLedsAreDisabled;

    @Nullable
    private final String bandMsUntilTokensStale;

    @Nullable
    private final Boolean bandNeedsToken;

    @Nullable
    private final Boolean isBandCharging;

    @Nullable
    private final Boolean isBandHapticsEnabled;

    @Nullable
    private final Boolean isBandInParkEnabled;

    public BandReportingInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable String str5, @Nullable Boolean bool6, @Nullable Boolean bool7, @Nullable Boolean bool8) {
        this.bandBattery = str;
        this.bandAssetVersion = str2;
        this.bandDisneyVersion = str3;
        this.bandAmazonVersion = str4;
        this.isBandCharging = bool;
        this.isBandHapticsEnabled = bool2;
        this.isBandInParkEnabled = bool3;
        this.bandNeedsToken = bool4;
        this.bandInParkExperienceEnabled = bool5;
        this.bandMsUntilTokensStale = str5;
        this.bandGestureAccessibilityEnabled = bool6;
        this.bandLedsAreDisabled = bool7;
        this.bandBrightnessEnabled = bool8;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBandAmazonVersion() {
        return this.bandAmazonVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBandAssetVersion() {
        return this.bandAssetVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBandBattery() {
        return this.bandBattery;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getBandBrightnessEnabled() {
        return this.bandBrightnessEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getBandDisneyVersion() {
        return this.bandDisneyVersion;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BandReportingInfo)) {
            return false;
        }
        BandReportingInfo bandReportingInfo = (BandReportingInfo) other;
        return Intrinsics.areEqual(this.bandBattery, bandReportingInfo.bandBattery) && Intrinsics.areEqual(this.bandAssetVersion, bandReportingInfo.bandAssetVersion) && Intrinsics.areEqual(this.bandDisneyVersion, bandReportingInfo.bandDisneyVersion) && Intrinsics.areEqual(this.bandAmazonVersion, bandReportingInfo.bandAmazonVersion) && Intrinsics.areEqual(this.isBandCharging, bandReportingInfo.isBandCharging) && Intrinsics.areEqual(this.isBandHapticsEnabled, bandReportingInfo.isBandHapticsEnabled) && Intrinsics.areEqual(this.isBandInParkEnabled, bandReportingInfo.isBandInParkEnabled) && Intrinsics.areEqual(this.bandNeedsToken, bandReportingInfo.bandNeedsToken) && Intrinsics.areEqual(this.bandInParkExperienceEnabled, bandReportingInfo.bandInParkExperienceEnabled) && Intrinsics.areEqual(this.bandMsUntilTokensStale, bandReportingInfo.bandMsUntilTokensStale) && Intrinsics.areEqual(this.bandGestureAccessibilityEnabled, bandReportingInfo.bandGestureAccessibilityEnabled) && Intrinsics.areEqual(this.bandLedsAreDisabled, bandReportingInfo.bandLedsAreDisabled) && Intrinsics.areEqual(this.bandBrightnessEnabled, bandReportingInfo.bandBrightnessEnabled);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getBandGestureAccessibilityEnabled() {
        return this.bandGestureAccessibilityEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getBandInParkExperienceEnabled() {
        return this.bandInParkExperienceEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final Boolean getBandLedsAreDisabled() {
        return this.bandLedsAreDisabled;
    }

    public int hashCode() {
        String str = this.bandBattery;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bandAssetVersion;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bandDisneyVersion;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bandAmazonVersion;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isBandCharging;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isBandHapticsEnabled;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isBandInParkEnabled;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.bandNeedsToken;
        int iHashCode8 = (iHashCode7 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.bandInParkExperienceEnabled;
        int iHashCode9 = (iHashCode8 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        String str5 = this.bandMsUntilTokensStale;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool6 = this.bandGestureAccessibilityEnabled;
        int iHashCode11 = (iHashCode10 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.bandLedsAreDisabled;
        int iHashCode12 = (iHashCode11 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.bandBrightnessEnabled;
        return iHashCode12 + (bool8 != null ? bool8.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getBandMsUntilTokensStale() {
        return this.bandMsUntilTokensStale;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final Boolean getBandNeedsToken() {
        return this.bandNeedsToken;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final Boolean getIsBandCharging() {
        return this.isBandCharging;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final Boolean getIsBandHapticsEnabled() {
        return this.isBandHapticsEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final Boolean getIsBandInParkEnabled() {
        return this.isBandInParkEnabled;
    }

    @NotNull
    public String toString() {
        return "BandReportingInfo(bandBattery=" + this.bandBattery + ", bandAssetVersion=" + this.bandAssetVersion + ", bandDisneyVersion=" + this.bandDisneyVersion + ", bandAmazonVersion=" + this.bandAmazonVersion + ", isBandCharging=" + this.isBandCharging + ", isBandHapticsEnabled=" + this.isBandHapticsEnabled + ", isBandInParkEnabled=" + this.isBandInParkEnabled + ", bandNeedsToken=" + this.bandNeedsToken + ", bandInParkExperienceEnabled=" + this.bandInParkExperienceEnabled + ", bandMsUntilTokensStale=" + this.bandMsUntilTokensStale + ", bandGestureAccessibilityEnabled=" + this.bandGestureAccessibilityEnabled + ", bandLedsAreDisabled=" + this.bandLedsAreDisabled + ", bandBrightnessEnabled=" + this.bandBrightnessEnabled + ")";
    }
}
