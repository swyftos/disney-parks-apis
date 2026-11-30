package apptentive.com.android.feedback.model;

import apptentive.com.android.feedback.utils.SensitiveDataUtils;
import com.apptentive.android.sdk.Version;
import eb.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JY\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\b\u0010 \u001a\u00020\u0003H\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006!"}, d2 = {"Lapptentive/com/android/feedback/model/SDK;", "", Version.TYPE, "", "platform", "distribution", "distributionVersion", "programmingLanguage", "authorName", "authorEmail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAuthorEmail", "()Ljava/lang/String;", "getAuthorName", "getDistribution", "getDistributionVersion", "getPlatform", "getProgrammingLanguage", "getVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SDK {

    @SensitiveDataKey
    @Nullable
    private final String authorEmail;

    @SensitiveDataKey
    @Nullable
    private final String authorName;

    @Nullable
    private final String distribution;

    @Nullable
    private final String distributionVersion;

    @NotNull
    private final String platform;

    @Nullable
    private final String programmingLanguage;

    @NotNull
    private final String version;

    public SDK(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        Intrinsics.checkNotNullParameter(str, Version.TYPE);
        Intrinsics.checkNotNullParameter(str2, "platform");
        this.version = str;
        this.platform = str2;
        this.distribution = str3;
        this.distributionVersion = str4;
        this.programmingLanguage = str5;
        this.authorName = str6;
        this.authorEmail = str7;
    }

    public static /* synthetic */ SDK copy$default(SDK sdk, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sdk.version;
        }
        if ((i & 2) != 0) {
            str2 = sdk.platform;
        }
        if ((i & 4) != 0) {
            str3 = sdk.distribution;
        }
        if ((i & 8) != 0) {
            str4 = sdk.distributionVersion;
        }
        if ((i & 16) != 0) {
            str5 = sdk.programmingLanguage;
        }
        if ((i & 32) != 0) {
            str6 = sdk.authorName;
        }
        if ((i & 64) != 0) {
            str7 = sdk.authorEmail;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return sdk.copy(str, str2, str11, str4, str10, str8, str9);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDistribution() {
        return this.distribution;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDistributionVersion() {
        return this.distributionVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProgrammingLanguage() {
        return this.programmingLanguage;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAuthorName() {
        return this.authorName;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAuthorEmail() {
        return this.authorEmail;
    }

    @NotNull
    public final SDK copy(@NotNull String version, @NotNull String platform, @Nullable String distribution, @Nullable String distributionVersion, @Nullable String programmingLanguage, @Nullable String authorName, @Nullable String authorEmail) {
        Intrinsics.checkNotNullParameter(version, Version.TYPE);
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new SDK(version, platform, distribution, distributionVersion, programmingLanguage, authorName, authorEmail);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDK)) {
            return false;
        }
        SDK sdk = (SDK) other;
        return Intrinsics.areEqual(this.version, sdk.version) && Intrinsics.areEqual(this.platform, sdk.platform) && Intrinsics.areEqual(this.distribution, sdk.distribution) && Intrinsics.areEqual(this.distributionVersion, sdk.distributionVersion) && Intrinsics.areEqual(this.programmingLanguage, sdk.programmingLanguage) && Intrinsics.areEqual(this.authorName, sdk.authorName) && Intrinsics.areEqual(this.authorEmail, sdk.authorEmail);
    }

    @Nullable
    public final String getAuthorEmail() {
        return this.authorEmail;
    }

    @Nullable
    public final String getAuthorName() {
        return this.authorName;
    }

    @Nullable
    public final String getDistribution() {
        return this.distribution;
    }

    @Nullable
    public final String getDistributionVersion() {
        return this.distributionVersion;
    }

    @NotNull
    public final String getPlatform() {
        return this.platform;
    }

    @Nullable
    public final String getProgrammingLanguage() {
        return this.programmingLanguage;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = ((this.version.hashCode() * 31) + this.platform.hashCode()) * 31;
        String str = this.distribution;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.distributionVersion;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.programmingLanguage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.authorName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.authorEmail;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return SensitiveDataUtils.INSTANCE.logWithSanitizeCheck$apptentive_feedback_release(SDK.class, a.a.d(this));
    }

    public /* synthetic */ SDK(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
    }
}
