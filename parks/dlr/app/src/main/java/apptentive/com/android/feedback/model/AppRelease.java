package apptentive.com.android.feedback.model;

import apptentive.com.android.feedback.utils.StreamSearcher;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007\u0012\n\u0010\b\u001a\u00060\u0003j\u0002`\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\r\u0010%\u001a\u00060\u0006j\u0002`\u0007HÆ\u0003J\r\u0010&\u001a\u00060\u0003j\u0002`\tHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\u0083\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\f\b\u0002\u0010\u0005\u001a\u00060\u0006j\u0002`\u00072\f\b\u0002\u0010\b\u001a\u00060\u0003j\u0002`\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010-\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0015\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\b\u001a\u00060\u0003j\u0002`\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014¨\u00062"}, d2 = {"Lapptentive/com/android/feedback/model/AppRelease;", "", "type", "", "identifier", "versionCode", "", "Lapptentive/com/android/feedback/utils/VersionCode;", "versionName", "Lapptentive/com/android/feedback/utils/VersionName;", "targetSdkVersion", "minSdkVersion", "debug", "", "inheritStyle", "overrideStyle", "appStore", "customAppStoreURL", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;)V", "getAppStore", "()Ljava/lang/String;", "getCustomAppStoreURL", "getDebug", "()Z", "getIdentifier", "getInheritStyle", "getMinSdkVersion", "getOverrideStyle", "getTargetSdkVersion", "getType", "getVersionCode", "()J", "getVersionName", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AppRelease {

    @Nullable
    private final String appStore;

    @Nullable
    private final String customAppStoreURL;
    private final boolean debug;

    @NotNull
    private final String identifier;
    private final boolean inheritStyle;

    @NotNull
    private final String minSdkVersion;
    private final boolean overrideStyle;

    @NotNull
    private final String targetSdkVersion;

    @NotNull
    private final String type;
    private final long versionCode;

    @NotNull
    private final String versionName;

    public AppRelease(@NotNull String str, @NotNull String str2, long j, @NotNull String str3, @NotNull String str4, @NotNull String str5, boolean z, boolean z2, boolean z3, @Nullable String str6, @Nullable String str7) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, "identifier");
        Intrinsics.checkNotNullParameter(str3, "versionName");
        Intrinsics.checkNotNullParameter(str4, "targetSdkVersion");
        Intrinsics.checkNotNullParameter(str5, "minSdkVersion");
        this.type = str;
        this.identifier = str2;
        this.versionCode = j;
        this.versionName = str3;
        this.targetSdkVersion = str4;
        this.minSdkVersion = str5;
        this.debug = z;
        this.inheritStyle = z2;
        this.overrideStyle = z3;
        this.appStore = str6;
        this.customAppStoreURL = str7;
    }

    public static /* synthetic */ AppRelease copy$default(AppRelease appRelease, String str, String str2, long j, String str3, String str4, String str5, boolean z, boolean z2, boolean z3, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appRelease.type;
        }
        if ((i & 2) != 0) {
            str2 = appRelease.identifier;
        }
        if ((i & 4) != 0) {
            j = appRelease.versionCode;
        }
        if ((i & 8) != 0) {
            str3 = appRelease.versionName;
        }
        if ((i & 16) != 0) {
            str4 = appRelease.targetSdkVersion;
        }
        if ((i & 32) != 0) {
            str5 = appRelease.minSdkVersion;
        }
        if ((i & 64) != 0) {
            z = appRelease.debug;
        }
        if ((i & 128) != 0) {
            z2 = appRelease.inheritStyle;
        }
        if ((i & 256) != 0) {
            z3 = appRelease.overrideStyle;
        }
        if ((i & 512) != 0) {
            str6 = appRelease.appStore;
        }
        if ((i & StreamSearcher.MAX_PATTERN_LENGTH) != 0) {
            str7 = appRelease.customAppStoreURL;
        }
        String str8 = str6;
        String str9 = str7;
        boolean z4 = z2;
        boolean z5 = z3;
        long j2 = j;
        return appRelease.copy(str, str2, j2, str3, str4, str5, z, z4, z5, str8, str9);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAppStore() {
        return this.appStore;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCustomAppStoreURL() {
        return this.customAppStoreURL;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getVersionCode() {
        return this.versionCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVersionName() {
        return this.versionName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTargetSdkVersion() {
        return this.targetSdkVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMinSdkVersion() {
        return this.minSdkVersion;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getDebug() {
        return this.debug;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getInheritStyle() {
        return this.inheritStyle;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getOverrideStyle() {
        return this.overrideStyle;
    }

    @NotNull
    public final AppRelease copy(@NotNull String type, @NotNull String identifier, long versionCode, @NotNull String versionName, @NotNull String targetSdkVersion, @NotNull String minSdkVersion, boolean debug, boolean inheritStyle, boolean overrideStyle, @Nullable String appStore, @Nullable String customAppStoreURL) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(targetSdkVersion, "targetSdkVersion");
        Intrinsics.checkNotNullParameter(minSdkVersion, "minSdkVersion");
        return new AppRelease(type, identifier, versionCode, versionName, targetSdkVersion, minSdkVersion, debug, inheritStyle, overrideStyle, appStore, customAppStoreURL);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppRelease)) {
            return false;
        }
        AppRelease appRelease = (AppRelease) other;
        return Intrinsics.areEqual(this.type, appRelease.type) && Intrinsics.areEqual(this.identifier, appRelease.identifier) && this.versionCode == appRelease.versionCode && Intrinsics.areEqual(this.versionName, appRelease.versionName) && Intrinsics.areEqual(this.targetSdkVersion, appRelease.targetSdkVersion) && Intrinsics.areEqual(this.minSdkVersion, appRelease.minSdkVersion) && this.debug == appRelease.debug && this.inheritStyle == appRelease.inheritStyle && this.overrideStyle == appRelease.overrideStyle && Intrinsics.areEqual(this.appStore, appRelease.appStore) && Intrinsics.areEqual(this.customAppStoreURL, appRelease.customAppStoreURL);
    }

    @Nullable
    public final String getAppStore() {
        return this.appStore;
    }

    @Nullable
    public final String getCustomAppStoreURL() {
        return this.customAppStoreURL;
    }

    public final boolean getDebug() {
        return this.debug;
    }

    @NotNull
    public final String getIdentifier() {
        return this.identifier;
    }

    public final boolean getInheritStyle() {
        return this.inheritStyle;
    }

    @NotNull
    public final String getMinSdkVersion() {
        return this.minSdkVersion;
    }

    public final boolean getOverrideStyle() {
        return this.overrideStyle;
    }

    @NotNull
    public final String getTargetSdkVersion() {
        return this.targetSdkVersion;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final long getVersionCode() {
        return this.versionCode;
    }

    @NotNull
    public final String getVersionName() {
        return this.versionName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    public int hashCode() {
        int iHashCode = ((((((((((this.type.hashCode() * 31) + this.identifier.hashCode()) * 31) + Long.hashCode(this.versionCode)) * 31) + this.versionName.hashCode()) * 31) + this.targetSdkVersion.hashCode()) * 31) + this.minSdkVersion.hashCode()) * 31;
        boolean z = this.debug;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.inheritStyle;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i2 = (i + r2) * 31;
        boolean z3 = this.overrideStyle;
        int i3 = (i2 + (z3 ? 1 : z3)) * 31;
        String str = this.appStore;
        int iHashCode2 = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.customAppStoreURL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AppRelease(type=" + this.type + ", identifier=" + this.identifier + ", versionCode=" + this.versionCode + ", versionName=" + this.versionName + ", targetSdkVersion=" + this.targetSdkVersion + ", minSdkVersion=" + this.minSdkVersion + ", debug=" + this.debug + ", inheritStyle=" + this.inheritStyle + ", overrideStyle=" + this.overrideStyle + ", appStore=" + this.appStore + ", customAppStoreURL=" + this.customAppStoreURL + ')';
    }

    public /* synthetic */ AppRelease(String str, String str2, long j, String str3, String str4, String str5, boolean z, boolean z2, boolean z3, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, str3, str4, str5, (i & 64) != 0 ? false : z, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? false : z3, (i & 512) != 0 ? null : str6, (i & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? null : str7);
    }
}
