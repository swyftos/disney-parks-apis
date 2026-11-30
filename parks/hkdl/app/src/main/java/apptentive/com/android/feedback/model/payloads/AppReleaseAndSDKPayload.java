package apptentive.com.android.feedback.model.payloads;

import apptentive.com.android.feedback.Constants;
import apptentive.com.android.feedback.model.AppRelease;
import apptentive.com.android.feedback.model.SDK;
import apptentive.com.android.feedback.payload.PayloadType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ya.n;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0000\u0018\u0000 82\u00020\u0001:\u00018B±\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b \u0010!R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b$\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b%\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b&\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b'\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b(\u0010\u001dR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b)\u0010\u001dR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b*\u0010\u001dR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b.\u0010\u001dR\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010+\u001a\u0004\b/\u0010-R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010+\u001a\u0004\b0\u0010-R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\"\u001a\u0004\b1\u0010\u001dR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b2\u0010\u001dR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b3\u0010\u001dR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b7\u0010\u001d¨\u00069"}, d2 = {"Lapptentive/com/android/feedback/model/payloads/AppReleaseAndSDKPayload;", "Lapptentive/com/android/feedback/model/payloads/ConversationPayload;", "", "nonce", "sdkAuthorEmail", "sdkAuthorName", "sdkDistribution", "sdkDistributionVersion", "sdkPlatform", "sdkProgrammingLanguage", "sdkVersion", "appStore", "", "debug", "identifier", "inheritingStyles", "overridingStyles", "targetSdkVersion", "minSdkVersion", "type", "", "versionCode", "versionName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "Lua/n;", "getHttpMethod", "()Lua/n;", "getHttpPath", "()Ljava/lang/String;", "getJsonContainer", "Lapptentive/com/android/feedback/payload/PayloadType;", "getPayloadType", "()Lapptentive/com/android/feedback/payload/PayloadType;", "Ljava/lang/String;", "getSdkAuthorEmail", "getSdkAuthorName", "getSdkDistribution", "getSdkDistributionVersion", "getSdkPlatform", "getSdkProgrammingLanguage", "getSdkVersion", "getAppStore", "Z", "getDebug", "()Z", "getIdentifier", "getInheritingStyles", "getOverridingStyles", "getTargetSdkVersion", "getMinSdkVersion", "getType", "I", "getVersionCode", "()I", "getVersionName", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AppReleaseAndSDKPayload extends ConversationPayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String appStore;
    private final boolean debug;
    private final String identifier;
    private final boolean inheritingStyles;
    private final String minSdkVersion;
    private final boolean overridingStyles;
    private final String sdkAuthorEmail;
    private final String sdkAuthorName;
    private final String sdkDistribution;
    private final String sdkDistributionVersion;
    private final String sdkPlatform;
    private final String sdkProgrammingLanguage;
    private final String sdkVersion;
    private final String targetSdkVersion;
    private final String type;
    private final int versionCode;
    private final String versionName;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lapptentive/com/android/feedback/model/payloads/AppReleaseAndSDKPayload$Companion;", "", "()V", "buildPayload", "Lapptentive/com/android/feedback/model/payloads/AppReleaseAndSDKPayload;", "sdk", "Lapptentive/com/android/feedback/model/SDK;", "appRelease", "Lapptentive/com/android/feedback/model/AppRelease;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AppReleaseAndSDKPayload buildPayload(SDK sdk, AppRelease appRelease) {
            Intrinsics.checkNotNullParameter(sdk, "sdk");
            Intrinsics.checkNotNullParameter(appRelease, "appRelease");
            return new AppReleaseAndSDKPayload(null, sdk.getAuthorEmail(), sdk.getAuthorName(), sdk.getDistribution(), sdk.getDistributionVersion(), sdk.getPlatform(), null, sdk.getVersion(), appRelease.getAppStore(), appRelease.getDebug(), appRelease.getIdentifier(), appRelease.getInheritStyle(), appRelease.getOverrideStyle(), appRelease.getTargetSdkVersion(), appRelease.getMinSdkVersion(), appRelease.getType(), (int) appRelease.getVersionCode(), appRelease.getVersionName(), 65, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ AppReleaseAndSDKPayload(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, String str10, boolean z2, boolean z3, String str11, String str12, String str13, int i, String str14, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? n.a() : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, str6, (i2 & 64) != 0 ? null : str7, str8, (i2 & 256) != 0 ? null : str9, z, str10, z2, z3, str11, str12, str13, i, str14);
    }

    public final String getAppStore() {
        return this.appStore;
    }

    public final boolean getDebug() {
        return this.debug;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    protected ua.n getHttpMethod() {
        return ua.n.PUT;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    protected String getHttpPath() {
        return Constants.INSTANCE.buildHttpPath("app_release");
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final boolean getInheritingStyles() {
        return this.inheritingStyles;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    protected String getJsonContainer() {
        return "app_release";
    }

    public final String getMinSdkVersion() {
        return this.minSdkVersion;
    }

    public final boolean getOverridingStyles() {
        return this.overridingStyles;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    protected PayloadType getPayloadType() {
        return PayloadType.AppReleaseAndSDK;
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

    public final String getTargetSdkVersion() {
        return this.targetSdkVersion;
    }

    public final String getType() {
        return this.type;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppReleaseAndSDKPayload(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, String str10, boolean z2, boolean z3, String str11, String str12, String str13, int i, String str14) {
        super(str, null, 0.0d, 0, 14, null);
        Intrinsics.checkNotNullParameter(str, "nonce");
        Intrinsics.checkNotNullParameter(str6, "sdkPlatform");
        Intrinsics.checkNotNullParameter(str8, "sdkVersion");
        Intrinsics.checkNotNullParameter(str10, "identifier");
        Intrinsics.checkNotNullParameter(str11, "targetSdkVersion");
        Intrinsics.checkNotNullParameter(str12, "minSdkVersion");
        Intrinsics.checkNotNullParameter(str13, "type");
        Intrinsics.checkNotNullParameter(str14, "versionName");
        this.sdkAuthorEmail = str2;
        this.sdkAuthorName = str3;
        this.sdkDistribution = str4;
        this.sdkDistributionVersion = str5;
        this.sdkPlatform = str6;
        this.sdkProgrammingLanguage = str7;
        this.sdkVersion = str8;
        this.appStore = str9;
        this.debug = z;
        this.identifier = str10;
        this.inheritingStyles = z2;
        this.overridingStyles = z3;
        this.targetSdkVersion = str11;
        this.minSdkVersion = str12;
        this.type = str13;
        this.versionCode = i;
        this.versionName = str14;
    }
}
