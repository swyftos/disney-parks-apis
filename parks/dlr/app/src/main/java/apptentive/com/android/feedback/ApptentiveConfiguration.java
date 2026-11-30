package apptentive.com.android.feedback;

import fb.e;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\bR\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010$\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0018\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR\"\u0010'\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010\u001a\"\u0004\b)\u0010\u001cR\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00101\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0014\u001a\u0004\b2\u0010\b\"\u0004\b3\u00104R\"\u00105\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u000f\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R(\u0010A\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bA\u0010\u0014\u0012\u0004\bD\u0010E\u001a\u0004\bB\u0010\b\"\u0004\bC\u00104R(\u0010F\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bF\u0010\u0014\u0012\u0004\bI\u0010E\u001a\u0004\bG\u0010\b\"\u0004\bH\u00104¨\u0006J"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveConfiguration;", "", "", "apptentiveKey", "apptentiveSignature", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lapptentive/com/android/feedback/ApptentiveConfiguration;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getApptentiveKey", "getApptentiveSignature", "shouldInheritAppTheme", "Z", "getShouldInheritAppTheme", "()Z", "setShouldInheritAppTheme", "(Z)V", "Lfb/e;", "logLevel", "Lfb/e;", "getLogLevel", "()Lfb/e;", "setLogLevel", "(Lfb/e;)V", "shouldSanitizeLogMessages", "getShouldSanitizeLogMessages", "setShouldSanitizeLogMessages", "shouldEncryptStorage", "getShouldEncryptStorage", "setShouldEncryptStorage", "", "ratingInteractionThrottleLength", "J", "getRatingInteractionThrottleLength", "()J", "setRatingInteractionThrottleLength", "(J)V", "customAppStoreURL", "getCustomAppStoreURL", "setCustomAppStoreURL", "(Ljava/lang/String;)V", "perSessionInteractionLimit", "I", "getPerSessionInteractionLimit$apptentive_feedback_release", "setPerSessionInteractionLimit$apptentive_feedback_release", "(I)V", "Lapptentive/com/android/feedback/ApptentiveRegion;", "region", "Lapptentive/com/android/feedback/ApptentiveRegion;", "getRegion", "()Lapptentive/com/android/feedback/ApptentiveRegion;", "setRegion", "(Lapptentive/com/android/feedback/ApptentiveRegion;)V", "distributionName", "getDistributionName", "setDistributionName", "getDistributionName$annotations", "()V", "distributionVersion", "getDistributionVersion", "setDistributionVersion", "getDistributionVersion$annotations", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ApptentiveConfiguration {

    @NotNull
    private final String apptentiveKey;

    @NotNull
    private final String apptentiveSignature;

    @Nullable
    private String customAppStoreURL;

    @NotNull
    private String distributionName;

    @NotNull
    private String distributionVersion;

    @NotNull
    private e logLevel;
    private int perSessionInteractionLimit;
    private long ratingInteractionThrottleLength;

    @NotNull
    private ApptentiveRegion region;
    private boolean shouldEncryptStorage;
    private boolean shouldInheritAppTheme;
    private boolean shouldSanitizeLogMessages;

    public ApptentiveConfiguration(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "apptentiveKey");
        Intrinsics.checkNotNullParameter(str2, "apptentiveSignature");
        this.apptentiveKey = str;
        this.apptentiveSignature = str2;
        this.shouldInheritAppTheme = true;
        this.logLevel = e.Info;
        this.shouldSanitizeLogMessages = true;
        this.ratingInteractionThrottleLength = TimeUnit.DAYS.toMillis(7L);
        this.perSessionInteractionLimit = 1;
        this.region = ApptentiveRegion.US.INSTANCE;
        this.distributionName = "Default";
        this.distributionVersion = Constants.SDK_VERSION;
        if (str.length() <= 0) {
            throw new IllegalArgumentException("apptentiveKey is null or empty");
        }
        if (str2.length() <= 0) {
            throw new IllegalArgumentException("apptentiveSignature is null or empty");
        }
    }

    public static /* synthetic */ ApptentiveConfiguration copy$default(ApptentiveConfiguration apptentiveConfiguration, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = apptentiveConfiguration.apptentiveKey;
        }
        if ((i & 2) != 0) {
            str2 = apptentiveConfiguration.apptentiveSignature;
        }
        return apptentiveConfiguration.copy(str, str2);
    }

    public static /* synthetic */ void getDistributionName$annotations() {
    }

    public static /* synthetic */ void getDistributionVersion$annotations() {
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApptentiveKey() {
        return this.apptentiveKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getApptentiveSignature() {
        return this.apptentiveSignature;
    }

    @NotNull
    public final ApptentiveConfiguration copy(@NotNull String apptentiveKey, @NotNull String apptentiveSignature) {
        Intrinsics.checkNotNullParameter(apptentiveKey, "apptentiveKey");
        Intrinsics.checkNotNullParameter(apptentiveSignature, "apptentiveSignature");
        return new ApptentiveConfiguration(apptentiveKey, apptentiveSignature);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApptentiveConfiguration)) {
            return false;
        }
        ApptentiveConfiguration apptentiveConfiguration = (ApptentiveConfiguration) other;
        return Intrinsics.areEqual(this.apptentiveKey, apptentiveConfiguration.apptentiveKey) && Intrinsics.areEqual(this.apptentiveSignature, apptentiveConfiguration.apptentiveSignature);
    }

    @NotNull
    public final String getApptentiveKey() {
        return this.apptentiveKey;
    }

    @NotNull
    public final String getApptentiveSignature() {
        return this.apptentiveSignature;
    }

    @Nullable
    public final String getCustomAppStoreURL() {
        return this.customAppStoreURL;
    }

    @NotNull
    public final String getDistributionName() {
        return this.distributionName;
    }

    @NotNull
    public final String getDistributionVersion() {
        return this.distributionVersion;
    }

    @NotNull
    public final e getLogLevel() {
        return this.logLevel;
    }

    /* JADX INFO: renamed from: getPerSessionInteractionLimit$apptentive_feedback_release, reason: from getter */
    public final int getPerSessionInteractionLimit() {
        return this.perSessionInteractionLimit;
    }

    public final long getRatingInteractionThrottleLength() {
        return this.ratingInteractionThrottleLength;
    }

    @NotNull
    public final ApptentiveRegion getRegion() {
        return this.region;
    }

    public final boolean getShouldEncryptStorage() {
        return this.shouldEncryptStorage;
    }

    public final boolean getShouldInheritAppTheme() {
        return this.shouldInheritAppTheme;
    }

    public final boolean getShouldSanitizeLogMessages() {
        return this.shouldSanitizeLogMessages;
    }

    public int hashCode() {
        return (this.apptentiveKey.hashCode() * 31) + this.apptentiveSignature.hashCode();
    }

    public final void setCustomAppStoreURL(@Nullable String str) {
        this.customAppStoreURL = str;
    }

    public final void setDistributionName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.distributionName = str;
    }

    public final void setDistributionVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.distributionVersion = str;
    }

    public final void setLogLevel(@NotNull e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.logLevel = eVar;
    }

    public final void setPerSessionInteractionLimit$apptentive_feedback_release(int i) {
        this.perSessionInteractionLimit = i;
    }

    public final void setRatingInteractionThrottleLength(long j) {
        this.ratingInteractionThrottleLength = j;
    }

    public final void setRegion(@NotNull ApptentiveRegion apptentiveRegion) {
        Intrinsics.checkNotNullParameter(apptentiveRegion, "<set-?>");
        this.region = apptentiveRegion;
    }

    public final void setShouldEncryptStorage(boolean z) {
        this.shouldEncryptStorage = z;
    }

    public final void setShouldInheritAppTheme(boolean z) {
        this.shouldInheritAppTheme = z;
    }

    public final void setShouldSanitizeLogMessages(boolean z) {
        this.shouldSanitizeLogMessages = z;
    }

    @NotNull
    public String toString() {
        return "ApptentiveConfiguration(apptentiveKey=" + this.apptentiveKey + ", apptentiveSignature=" + this.apptentiveSignature + ')';
    }
}
