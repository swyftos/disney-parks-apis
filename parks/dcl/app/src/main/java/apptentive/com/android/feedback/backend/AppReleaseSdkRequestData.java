package apptentive.com.android.feedback.backend;

import androidx.annotation.Keep;
import apptentive.com.android.feedback.model.AppRelease;
import apptentive.com.android.feedback.model.SDK;
import apptentive.com.android.util.UUIDUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* JADX INFO: compiled from: ConversationFetchService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\b\n\u0002\b\u0003\b\u0083\b\u0018\u0000 J2\u00020\u0001:\u0001JB±\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\n\u0010\u0015\u001a\u00060\u0016j\u0002`\u0017\u0012\n\u0010\u0018\u001a\u00060\u0003j\u0002`\u0019¢\u0006\u0002\u0010\u001aJ\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u000eHÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u000eHÆ\u0003J\t\u00106\u001a\u00020\u000eHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\r\u0010:\u001a\u00060\u0016j\u0002`\u0017HÆ\u0003J\r\u0010;\u001a\u00060\u0003j\u0002`\u0019HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003JÛ\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\f\b\u0002\u0010\u0015\u001a\u00060\u0016j\u0002`\u00172\f\b\u0002\u0010\u0018\u001a\u00060\u0003j\u0002`\u0019HÆ\u0001J\u0013\u0010E\u001a\u00020\u000e2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020HHÖ\u0001J\t\u0010I\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u0015\u0010\u0015\u001a\u00060\u0016j\u0002`\u0017¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0015\u0010\u0018\u001a\u00060\u0003j\u0002`\u0019¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001c¨\u0006K"}, d2 = {"Lapptentive/com/android/feedback/backend/AppReleaseSdkRequestData;", "", "sdkNonce", "", "sdkAuthorEmail", "sdkAuthorName", "sdkDistribution", "sdkDistributionVersion", "sdkPlatform", "sdkProgrammingLanguage", "sdkVersion", "nonce", "appStore", "debug", "", "identifier", "inheritingStyles", "overridingStyles", "targetSdkVersion", "minSdkVersion", "type", "versionCode", "", "Lapptentive/com/android/feedback/utils/VersionCode;", "versionName", "Lapptentive/com/android/feedback/utils/VersionName;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getAppStore", "()Ljava/lang/String;", "getDebug", "()Z", "getIdentifier", "getInheritingStyles", "getMinSdkVersion", "getNonce", "getOverridingStyles", "getSdkAuthorEmail", "getSdkAuthorName", "getSdkDistribution", "getSdkDistributionVersion", "getSdkNonce", "getSdkPlatform", "getSdkProgrammingLanguage", "getSdkVersion", "getTargetSdkVersion", "getType", "getVersionCode", "()J", "getVersionName", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final /* data */ class AppReleaseSdkRequestData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String appStore;
    private final boolean debug;
    private final String identifier;
    private final boolean inheritingStyles;
    private final String minSdkVersion;
    private final String nonce;
    private final boolean overridingStyles;
    private final String sdkAuthorEmail;
    private final String sdkAuthorName;
    private final String sdkDistribution;
    private final String sdkDistributionVersion;
    private final String sdkNonce;
    private final String sdkPlatform;
    private final String sdkProgrammingLanguage;
    private final String sdkVersion;
    private final String targetSdkVersion;
    private final String type;
    private final long versionCode;
    private final String versionName;

    public static /* synthetic */ AppReleaseSdkRequestData copy$default(AppReleaseSdkRequestData appReleaseSdkRequestData, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, String str11, boolean z2, boolean z3, String str12, String str13, String str14, long j, String str15, int i, Object obj) {
        String str16;
        long j2;
        String str17 = (i & 1) != 0 ? appReleaseSdkRequestData.sdkNonce : str;
        String str18 = (i & 2) != 0 ? appReleaseSdkRequestData.sdkAuthorEmail : str2;
        String str19 = (i & 4) != 0 ? appReleaseSdkRequestData.sdkAuthorName : str3;
        String str20 = (i & 8) != 0 ? appReleaseSdkRequestData.sdkDistribution : str4;
        String str21 = (i & 16) != 0 ? appReleaseSdkRequestData.sdkDistributionVersion : str5;
        String str22 = (i & 32) != 0 ? appReleaseSdkRequestData.sdkPlatform : str6;
        String str23 = (i & 64) != 0 ? appReleaseSdkRequestData.sdkProgrammingLanguage : str7;
        String str24 = (i & 128) != 0 ? appReleaseSdkRequestData.sdkVersion : str8;
        String str25 = (i & 256) != 0 ? appReleaseSdkRequestData.nonce : str9;
        String str26 = (i & 512) != 0 ? appReleaseSdkRequestData.appStore : str10;
        boolean z4 = (i & 1024) != 0 ? appReleaseSdkRequestData.debug : z;
        String str27 = (i & 2048) != 0 ? appReleaseSdkRequestData.identifier : str11;
        boolean z5 = (i & 4096) != 0 ? appReleaseSdkRequestData.inheritingStyles : z2;
        boolean z6 = (i & 8192) != 0 ? appReleaseSdkRequestData.overridingStyles : z3;
        String str28 = str17;
        String str29 = (i & 16384) != 0 ? appReleaseSdkRequestData.targetSdkVersion : str12;
        String str30 = (i & 32768) != 0 ? appReleaseSdkRequestData.minSdkVersion : str13;
        String str31 = (i & 65536) != 0 ? appReleaseSdkRequestData.type : str14;
        String str32 = str29;
        long j3 = (i & PKIFailureInfo.unsupportedVersion) != 0 ? appReleaseSdkRequestData.versionCode : j;
        if ((i & PKIFailureInfo.transactionIdInUse) != 0) {
            j2 = j3;
            str16 = appReleaseSdkRequestData.versionName;
        } else {
            str16 = str15;
            j2 = j3;
        }
        return appReleaseSdkRequestData.copy(str28, str18, str19, str20, str21, str22, str23, str24, str25, str26, z4, str27, z5, z6, str32, str30, str31, j2, str16);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSdkNonce() {
        return this.sdkNonce;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAppStore() {
        return this.appStore;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getDebug() {
        return this.debug;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getInheritingStyles() {
        return this.inheritingStyles;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getOverridingStyles() {
        return this.overridingStyles;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getTargetSdkVersion() {
        return this.targetSdkVersion;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getMinSdkVersion() {
        return this.minSdkVersion;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final long getVersionCode() {
        return this.versionCode;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getVersionName() {
        return this.versionName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSdkAuthorEmail() {
        return this.sdkAuthorEmail;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSdkAuthorName() {
        return this.sdkAuthorName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSdkDistribution() {
        return this.sdkDistribution;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSdkDistributionVersion() {
        return this.sdkDistributionVersion;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSdkPlatform() {
        return this.sdkPlatform;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSdkProgrammingLanguage() {
        return this.sdkProgrammingLanguage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    public final AppReleaseSdkRequestData copy(String sdkNonce, String sdkAuthorEmail, String sdkAuthorName, String sdkDistribution, String sdkDistributionVersion, String sdkPlatform, String sdkProgrammingLanguage, String sdkVersion, String nonce, String appStore, boolean debug, String identifier, boolean inheritingStyles, boolean overridingStyles, String targetSdkVersion, String minSdkVersion, String type, long versionCode, String versionName) {
        Intrinsics.checkNotNullParameter(sdkNonce, "sdkNonce");
        Intrinsics.checkNotNullParameter(sdkPlatform, "sdkPlatform");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(targetSdkVersion, "targetSdkVersion");
        Intrinsics.checkNotNullParameter(minSdkVersion, "minSdkVersion");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        return new AppReleaseSdkRequestData(sdkNonce, sdkAuthorEmail, sdkAuthorName, sdkDistribution, sdkDistributionVersion, sdkPlatform, sdkProgrammingLanguage, sdkVersion, nonce, appStore, debug, identifier, inheritingStyles, overridingStyles, targetSdkVersion, minSdkVersion, type, versionCode, versionName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppReleaseSdkRequestData)) {
            return false;
        }
        AppReleaseSdkRequestData appReleaseSdkRequestData = (AppReleaseSdkRequestData) other;
        return Intrinsics.areEqual(this.sdkNonce, appReleaseSdkRequestData.sdkNonce) && Intrinsics.areEqual(this.sdkAuthorEmail, appReleaseSdkRequestData.sdkAuthorEmail) && Intrinsics.areEqual(this.sdkAuthorName, appReleaseSdkRequestData.sdkAuthorName) && Intrinsics.areEqual(this.sdkDistribution, appReleaseSdkRequestData.sdkDistribution) && Intrinsics.areEqual(this.sdkDistributionVersion, appReleaseSdkRequestData.sdkDistributionVersion) && Intrinsics.areEqual(this.sdkPlatform, appReleaseSdkRequestData.sdkPlatform) && Intrinsics.areEqual(this.sdkProgrammingLanguage, appReleaseSdkRequestData.sdkProgrammingLanguage) && Intrinsics.areEqual(this.sdkVersion, appReleaseSdkRequestData.sdkVersion) && Intrinsics.areEqual(this.nonce, appReleaseSdkRequestData.nonce) && Intrinsics.areEqual(this.appStore, appReleaseSdkRequestData.appStore) && this.debug == appReleaseSdkRequestData.debug && Intrinsics.areEqual(this.identifier, appReleaseSdkRequestData.identifier) && this.inheritingStyles == appReleaseSdkRequestData.inheritingStyles && this.overridingStyles == appReleaseSdkRequestData.overridingStyles && Intrinsics.areEqual(this.targetSdkVersion, appReleaseSdkRequestData.targetSdkVersion) && Intrinsics.areEqual(this.minSdkVersion, appReleaseSdkRequestData.minSdkVersion) && Intrinsics.areEqual(this.type, appReleaseSdkRequestData.type) && this.versionCode == appReleaseSdkRequestData.versionCode && Intrinsics.areEqual(this.versionName, appReleaseSdkRequestData.versionName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    /* JADX WARN: Type inference failed for: r0v27, types: [int] */
    /* JADX WARN: Type inference failed for: r1v23, types: [int] */
    /* JADX WARN: Type inference failed for: r1v27, types: [int] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = this.sdkNonce.hashCode() * 31;
        String str = this.sdkAuthorEmail;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sdkAuthorName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sdkDistribution;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sdkDistributionVersion;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.sdkPlatform.hashCode()) * 31;
        String str5 = this.sdkProgrammingLanguage;
        int iHashCode6 = (((((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.sdkVersion.hashCode()) * 31) + this.nonce.hashCode()) * 31;
        String str6 = this.appStore;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        boolean z = this.debug;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int iHashCode8 = (((iHashCode7 + r1) * 31) + this.identifier.hashCode()) * 31;
        boolean z2 = this.inheritingStyles;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i = (iHashCode8 + r2) * 31;
        boolean z3 = this.overridingStyles;
        return ((((((((((i + (z3 ? 1 : z3)) * 31) + this.targetSdkVersion.hashCode()) * 31) + this.minSdkVersion.hashCode()) * 31) + this.type.hashCode()) * 31) + Long.hashCode(this.versionCode)) * 31) + this.versionName.hashCode();
    }

    public String toString() {
        return "AppReleaseSdkRequestData(sdkNonce=" + this.sdkNonce + ", sdkAuthorEmail=" + this.sdkAuthorEmail + ", sdkAuthorName=" + this.sdkAuthorName + ", sdkDistribution=" + this.sdkDistribution + ", sdkDistributionVersion=" + this.sdkDistributionVersion + ", sdkPlatform=" + this.sdkPlatform + ", sdkProgrammingLanguage=" + this.sdkProgrammingLanguage + ", sdkVersion=" + this.sdkVersion + ", nonce=" + this.nonce + ", appStore=" + this.appStore + ", debug=" + this.debug + ", identifier=" + this.identifier + ", inheritingStyles=" + this.inheritingStyles + ", overridingStyles=" + this.overridingStyles + ", targetSdkVersion=" + this.targetSdkVersion + ", minSdkVersion=" + this.minSdkVersion + ", type=" + this.type + ", versionCode=" + this.versionCode + ", versionName=" + this.versionName + ')';
    }

    public AppReleaseSdkRequestData(String sdkNonce, String str, String str2, String str3, String str4, String sdkPlatform, String str5, String sdkVersion, String nonce, String str6, boolean z, String identifier, boolean z2, boolean z3, String targetSdkVersion, String minSdkVersion, String type, long j, String versionName) {
        Intrinsics.checkNotNullParameter(sdkNonce, "sdkNonce");
        Intrinsics.checkNotNullParameter(sdkPlatform, "sdkPlatform");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(targetSdkVersion, "targetSdkVersion");
        Intrinsics.checkNotNullParameter(minSdkVersion, "minSdkVersion");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        this.sdkNonce = sdkNonce;
        this.sdkAuthorEmail = str;
        this.sdkAuthorName = str2;
        this.sdkDistribution = str3;
        this.sdkDistributionVersion = str4;
        this.sdkPlatform = sdkPlatform;
        this.sdkProgrammingLanguage = str5;
        this.sdkVersion = sdkVersion;
        this.nonce = nonce;
        this.appStore = str6;
        this.debug = z;
        this.identifier = identifier;
        this.inheritingStyles = z2;
        this.overridingStyles = z3;
        this.targetSdkVersion = targetSdkVersion;
        this.minSdkVersion = minSdkVersion;
        this.type = type;
        this.versionCode = j;
        this.versionName = versionName;
    }

    public final String getSdkNonce() {
        return this.sdkNonce;
    }

    public final String getSdkAuthorEmail() {
        return this.sdkAuthorEmail;
    }

    public final String getSdkAuthorName() {
        return this.sdkAuthorName;
    }

    public final String getSdkDistribution() {
        return this.sdkDistribution;
    }

    public final String getSdkDistributionVersion() {
        return this.sdkDistributionVersion;
    }

    public final String getSdkPlatform() {
        return this.sdkPlatform;
    }

    public final String getSdkProgrammingLanguage() {
        return this.sdkProgrammingLanguage;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final String getNonce() {
        return this.nonce;
    }

    public final String getAppStore() {
        return this.appStore;
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final boolean getInheritingStyles() {
        return this.inheritingStyles;
    }

    public final boolean getOverridingStyles() {
        return this.overridingStyles;
    }

    public final String getTargetSdkVersion() {
        return this.targetSdkVersion;
    }

    public final String getMinSdkVersion() {
        return this.minSdkVersion;
    }

    public final String getType() {
        return this.type;
    }

    public final long getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    /* JADX INFO: compiled from: ConversationFetchService.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lapptentive/com/android/feedback/backend/AppReleaseSdkRequestData$Companion;", "", "()V", "from", "Lapptentive/com/android/feedback/backend/AppReleaseSdkRequestData;", "appRelease", "Lapptentive/com/android/feedback/model/AppRelease;", "sdk", "Lapptentive/com/android/feedback/model/SDK;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AppReleaseSdkRequestData from(AppRelease appRelease, SDK sdk) {
            Intrinsics.checkNotNullParameter(appRelease, "appRelease");
            Intrinsics.checkNotNullParameter(sdk, "sdk");
            return new AppReleaseSdkRequestData(UUIDUtils.generateUUID(), sdk.getAuthorEmail(), sdk.getAuthorName(), sdk.getDistribution(), sdk.getDistributionVersion(), sdk.getPlatform(), sdk.getProgrammingLanguage(), sdk.getVersion(), UUIDUtils.generateUUID(), appRelease.getAppStore(), appRelease.getDebug(), appRelease.getIdentifier(), appRelease.getInheritStyle(), appRelease.getOverrideStyle(), appRelease.getTargetSdkVersion(), appRelease.getMinSdkVersion(), appRelease.getType(), appRelease.getVersionCode(), appRelease.getVersionName());
        }
    }
}
