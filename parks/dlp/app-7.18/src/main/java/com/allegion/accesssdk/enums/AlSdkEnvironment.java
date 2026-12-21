package com.allegion.accesssdk.enums;

import androidx.test.internal.runner.listener.InstrumentationResultPrinter;
import com.allegion.accesssdk.BuildConfig;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DEV' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0015B'\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0002\u0010\tR\u0014\u0010\b\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0016"}, d2 = {"Lcom/allegion/accesssdk/enums/AlSdkEnvironment;", "", "Lcom/allegion/accesssdk/enums/IAlSdkEnvironment;", "baseAccessHubUrl", "", "baseApiManagementUrl", "trackCrashes", "", "appCenterAppId", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getAppCenterAppId", "()Ljava/lang/String;", "getBaseAccessHubUrl", "getBaseApiManagementUrl", "getTrackCrashes", "()Z", "DEV", "QA", "BETA", "PILOT", "PRODUCTION", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlSdkEnvironment implements IAlSdkEnvironment {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AlSdkEnvironment[] $VALUES;
    public static final AlSdkEnvironment BETA;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final AlSdkEnvironment DEV;
    public static final AlSdkEnvironment PILOT;
    public static final AlSdkEnvironment PRODUCTION;
    public static final AlSdkEnvironment QA;

    @NotNull
    private static IAlSdkEnvironment current;

    @NotNull
    private final String appCenterAppId;

    @NotNull
    private final String baseAccessHubUrl;

    @NotNull
    private final String baseApiManagementUrl;
    private final boolean trackCrashes;

    private static final /* synthetic */ AlSdkEnvironment[] $values() {
        return new AlSdkEnvironment[]{DEV, QA, BETA, PILOT, PRODUCTION};
    }

    @NotNull
    public static final IAlSdkEnvironment getCurrent() {
        return INSTANCE.getCurrent();
    }

    @NotNull
    public static EnumEntries<AlSdkEnvironment> getEntries() {
        return $ENTRIES;
    }

    public static final void setCurrent(@NotNull IAlSdkEnvironment iAlSdkEnvironment) {
        INSTANCE.setCurrent(iAlSdkEnvironment);
    }

    public static AlSdkEnvironment valueOf(String str) {
        return (AlSdkEnvironment) Enum.valueOf(AlSdkEnvironment.class, str);
    }

    public static AlSdkEnvironment[] values() {
        return (AlSdkEnvironment[]) $VALUES.clone();
    }

    private AlSdkEnvironment(String str, int i, String str2, String str3, boolean z, String str4) {
        super(str, i);
        this.baseAccessHubUrl = str2;
        this.baseApiManagementUrl = str3;
        this.trackCrashes = z;
        this.appCenterAppId = str4;
    }

    @Override // com.allegion.accesshub.interfaces.IAlMAHEnvironment
    @NotNull
    public String getBaseAccessHubUrl() {
        return this.baseAccessHubUrl;
    }

    @Override // com.allegion.accesshub.interfaces.IAlMAHEnvironment
    @NotNull
    public String getBaseApiManagementUrl() {
        return this.baseApiManagementUrl;
    }

    @Override // com.allegion.accesssdk.enums.IAlSdkEnvironment
    public boolean getTrackCrashes() {
        return this.trackCrashes;
    }

    @Override // com.allegion.accesssdk.enums.IAlSdkEnvironment
    @NotNull
    public String getAppCenterAppId() {
        return this.appCenterAppId;
    }

    static {
        Boolean bool = BuildConfig.Dev.TRACKCRASHES;
        Intrinsics.checkNotNullExpressionValue(bool, "TRACKCRASHES");
        DEV = new AlSdkEnvironment("DEV", 0, "https://api.securewebserv.com/dev/mobileaccess/", "https://api.securewebserv.com", bool.booleanValue(), BuildConfig.Dev.APPCENTERAPPID);
        Boolean bool2 = BuildConfig.Qa.TRACKCRASHES;
        Intrinsics.checkNotNullExpressionValue(bool2, "TRACKCRASHES");
        QA = new AlSdkEnvironment("QA", 1, "https://api.securewebserv.com/test/mobileaccess/", "https://api.securewebserv.com", bool2.booleanValue(), BuildConfig.Qa.APPCENTERAPPID);
        Boolean bool3 = BuildConfig.Beta.TRACKCRASHES;
        Intrinsics.checkNotNullExpressionValue(bool3, "TRACKCRASHES");
        BETA = new AlSdkEnvironment("BETA", 2, "https://api.securewebserv.com/mobileaccess/", "https://api.securewebserv.com", bool3.booleanValue(), BuildConfig.Beta.APPCENTERAPPID);
        Boolean bool4 = BuildConfig.Pilot.TRACKCRASHES;
        Intrinsics.checkNotNullExpressionValue(bool4, "TRACKCRASHES");
        PILOT = new AlSdkEnvironment("PILOT", 3, "https://api.allegion.com/pilot/mobileaccess/", "https://api.allegion.com/", bool4.booleanValue(), BuildConfig.Pilot.APPCENTERAPPID);
        Boolean bool5 = BuildConfig.Production.TRACKCRASHES;
        Intrinsics.checkNotNullExpressionValue(bool5, "TRACKCRASHES");
        AlSdkEnvironment alSdkEnvironment = new AlSdkEnvironment("PRODUCTION", 4, "https://api.allegion.com/mobileaccess/", "https://api.allegion.com/", bool5.booleanValue(), BuildConfig.Production.APPCENTERAPPID);
        PRODUCTION = alSdkEnvironment;
        AlSdkEnvironment[] alSdkEnvironmentArr$values = $values();
        $VALUES = alSdkEnvironmentArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(alSdkEnvironmentArr$values);
        INSTANCE = new Companion(null);
        current = alSdkEnvironment;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/allegion/accesssdk/enums/AlSdkEnvironment$Companion;", "", "()V", InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT, "Lcom/allegion/accesssdk/enums/IAlSdkEnvironment;", "getCurrent$annotations", "getCurrent", "()Lcom/allegion/accesssdk/enums/IAlSdkEnvironment;", "setCurrent", "(Lcom/allegion/accesssdk/enums/IAlSdkEnvironment;)V", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getCurrent$annotations() {
        }

        private Companion() {
        }

        @NotNull
        public final IAlSdkEnvironment getCurrent() {
            return AlSdkEnvironment.current;
        }

        public final void setCurrent(@NotNull IAlSdkEnvironment iAlSdkEnvironment) {
            Intrinsics.checkNotNullParameter(iAlSdkEnvironment, "<set-?>");
            AlSdkEnvironment.current = iAlSdkEnvironment;
        }
    }
}
