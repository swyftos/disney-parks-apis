package com.adobe.marketing.mobile.analytics.internal;

import com.adobe.marketing.mobile.MobilePrivacyStatus;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/a;", "", "<init>", "()V", "", "", "b", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "MAP_TO_CONTEXT_DATA_KEYS", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class a {

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Map<String, String> MAP_TO_CONTEXT_DATA_KEYS = MapsKt.mapOf(new Pair[]{TuplesKt.to("advertisingidentifier", "a.adid"), TuplesKt.to("appid", "a.AppID"), TuplesKt.to("carriername", "a.CarrierName"), TuplesKt.to("crashevent", "a.CrashEvent"), TuplesKt.to("dailyenguserevent", "a.DailyEngUserEvent"), TuplesKt.to("dayofweek", "a.DayOfWeek"), TuplesKt.to("dayssincefirstuse", "a.DaysSinceFirstUse"), TuplesKt.to("dayssincelastuse", "a.DaysSinceLastUse"), TuplesKt.to("dayssincelastupgrade", "a.DaysSinceLastUpgrade"), TuplesKt.to("devicename", "a.DeviceName"), TuplesKt.to("resolution", "a.Resolution"), TuplesKt.to("hourofday", "a.HourOfDay"), TuplesKt.to("ignoredsessionlength", "a.ignoredSessionLength"), TuplesKt.to("installdate", "a.InstallDate"), TuplesKt.to("installevent", "a.InstallEvent"), TuplesKt.to("launchevent", "a.LaunchEvent"), TuplesKt.to("launches", "a.Launches"), TuplesKt.to("launchessinceupgrade", "a.LaunchesSinceUpgrade"), TuplesKt.to("locale", "a.locale"), TuplesKt.to("systemlocale", "a.systemLocale"), TuplesKt.to("monthlyenguserevent", "a.MonthlyEngUserEvent"), TuplesKt.to("osversion", "a.OSVersion"), TuplesKt.to("prevsessionlength", "a.PrevSessionLength"), TuplesKt.to("runmode", "a.RunMode"), TuplesKt.to("upgradeevent", "a.UpgradeEvent"), TuplesKt.to("previousosversion", "a.OSVersion"), TuplesKt.to("previousappid", "a.AppID")});

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.analytics.internal.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/a$a;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/MobilePrivacyStatus;", "b", "Lcom/adobe/marketing/mobile/MobilePrivacyStatus;", "a", "()Lcom/adobe/marketing/mobile/MobilePrivacyStatus;", "DEFAULT_PRIVACY_STATUS", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class C0017a {

        @NotNull
        public static final C0017a a = new C0017a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private static final MobilePrivacyStatus DEFAULT_PRIVACY_STATUS = MobilePrivacyStatus.OPT_IN;

        private C0017a() {
        }

        @NotNull
        public final MobilePrivacyStatus a() {
            return DEFAULT_PRIVACY_STATUS;
        }
    }

    private a() {
    }

    @NotNull
    public final Map<String, String> a() {
        return MAP_TO_CONTEXT_DATA_KEYS;
    }
}
