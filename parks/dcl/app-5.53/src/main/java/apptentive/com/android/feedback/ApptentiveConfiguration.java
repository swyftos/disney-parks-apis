package apptentive.com.android.feedback;

import apptentive.com.android.util.LogLevel;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApptentiveConfiguration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u001d\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u00101\u001a\u00020#2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0011\u0010\fR$\u0010\u0012\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\fR\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u001a\u0010+\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'¨\u00066"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveConfiguration;", "", "apptentiveKey", "", "apptentiveSignature", "(Ljava/lang/String;Ljava/lang/String;)V", "getApptentiveKey", "()Ljava/lang/String;", "getApptentiveSignature", "customAppStoreURL", "getCustomAppStoreURL", "setCustomAppStoreURL", "(Ljava/lang/String;)V", "distributionName", "getDistributionName$annotations", "()V", "getDistributionName", "setDistributionName", "distributionVersion", "getDistributionVersion$annotations", "getDistributionVersion", "setDistributionVersion", "logLevel", "Lapptentive/com/android/util/LogLevel;", "getLogLevel", "()Lapptentive/com/android/util/LogLevel;", "setLogLevel", "(Lapptentive/com/android/util/LogLevel;)V", "ratingInteractionThrottleLength", "", "getRatingInteractionThrottleLength", "()J", "setRatingInteractionThrottleLength", "(J)V", "shouldEncryptStorage", "", "getShouldEncryptStorage", "()Z", "setShouldEncryptStorage", "(Z)V", "shouldInheritAppTheme", "getShouldInheritAppTheme", "setShouldInheritAppTheme", "shouldSanitizeLogMessages", "getShouldSanitizeLogMessages", "setShouldSanitizeLogMessages", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ApptentiveConfiguration {
    private final String apptentiveKey;
    private final String apptentiveSignature;
    private String customAppStoreURL;
    private String distributionName;
    private String distributionVersion;
    private LogLevel logLevel;
    private long ratingInteractionThrottleLength;
    private boolean shouldEncryptStorage;
    private boolean shouldInheritAppTheme;
    private boolean shouldSanitizeLogMessages;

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

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApptentiveKey() {
        return this.apptentiveKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getApptentiveSignature() {
        return this.apptentiveSignature;
    }

    public final ApptentiveConfiguration copy(String apptentiveKey, String apptentiveSignature) {
        Intrinsics.checkNotNullParameter(apptentiveKey, "apptentiveKey");
        Intrinsics.checkNotNullParameter(apptentiveSignature, "apptentiveSignature");
        return new ApptentiveConfiguration(apptentiveKey, apptentiveSignature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApptentiveConfiguration)) {
            return false;
        }
        ApptentiveConfiguration apptentiveConfiguration = (ApptentiveConfiguration) other;
        return Intrinsics.areEqual(this.apptentiveKey, apptentiveConfiguration.apptentiveKey) && Intrinsics.areEqual(this.apptentiveSignature, apptentiveConfiguration.apptentiveSignature);
    }

    public int hashCode() {
        return (this.apptentiveKey.hashCode() * 31) + this.apptentiveSignature.hashCode();
    }

    public String toString() {
        return "ApptentiveConfiguration(apptentiveKey=" + this.apptentiveKey + ", apptentiveSignature=" + this.apptentiveSignature + ')';
    }

    public ApptentiveConfiguration(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "apptentiveKey");
        Intrinsics.checkNotNullParameter(str2, "apptentiveSignature");
        this.apptentiveKey = str;
        this.apptentiveSignature = str2;
        this.shouldInheritAppTheme = true;
        this.logLevel = LogLevel.Info;
        this.shouldSanitizeLogMessages = true;
        this.ratingInteractionThrottleLength = TimeUnit.DAYS.toMillis(7L);
        this.distributionName = "Default";
        this.distributionVersion = Constants.SDK_VERSION;
        if (str.length() <= 0) {
            throw new IllegalArgumentException("apptentiveKey is null or empty");
        }
        if (str2.length() <= 0) {
            throw new IllegalArgumentException("apptentiveSignature is null or empty");
        }
    }

    public final String getApptentiveKey() {
        return this.apptentiveKey;
    }

    public final String getApptentiveSignature() {
        return this.apptentiveSignature;
    }

    public final boolean getShouldInheritAppTheme() {
        return this.shouldInheritAppTheme;
    }

    public final void setShouldInheritAppTheme(boolean z) {
        this.shouldInheritAppTheme = z;
    }

    public final LogLevel getLogLevel() {
        return this.logLevel;
    }

    public final void setLogLevel(LogLevel logLevel) {
        Intrinsics.checkNotNullParameter(logLevel, "<set-?>");
        this.logLevel = logLevel;
    }

    public final boolean getShouldSanitizeLogMessages() {
        return this.shouldSanitizeLogMessages;
    }

    public final void setShouldSanitizeLogMessages(boolean z) {
        this.shouldSanitizeLogMessages = z;
    }

    public final boolean getShouldEncryptStorage() {
        return this.shouldEncryptStorage;
    }

    public final void setShouldEncryptStorage(boolean z) {
        this.shouldEncryptStorage = z;
    }

    public final long getRatingInteractionThrottleLength() {
        return this.ratingInteractionThrottleLength;
    }

    public final void setRatingInteractionThrottleLength(long j) {
        this.ratingInteractionThrottleLength = j;
    }

    public final String getCustomAppStoreURL() {
        return this.customAppStoreURL;
    }

    public final void setCustomAppStoreURL(String str) {
        this.customAppStoreURL = str;
    }

    public final String getDistributionName() {
        return this.distributionName;
    }

    public final void setDistributionName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.distributionName = str;
    }

    public final String getDistributionVersion() {
        return this.distributionVersion;
    }

    public final void setDistributionVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.distributionVersion = str;
    }
}
