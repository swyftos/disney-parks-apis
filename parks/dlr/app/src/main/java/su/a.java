package su;

import java.util.LinkedHashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uu.BandReportingInfo;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lsu/a;", "Lsu/c;", "Lru/b;", "reporter", "<init>", "(Lru/b;)V", "", "vid", "", "d", "(Ljava/lang/String;)V", "reason", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "e", "", "bandsAvailable", "guestId", "a", "(ILjava/lang/String;)V", "Luu/a;", "bandInfo", "b", "(Ljava/lang/String;Ljava/lang/String;Luu/a;)V", "Lru/b;", "moduleName", "Ljava/lang/String;", "Companion", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusReporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusReporter.kt\ncom/disney/wdpro/hawkeye/ui/common/reporting/event_modules/HawkeyeBandConnectionsReporterImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
public final class a implements c {

    @NotNull
    private static final String AVAILABLE_BANDS_EVENT_TYPE = "Available Bands";

    @NotNull
    private static final String AVAILABLE_BANDS_INFO_MESSAGE = "Available bands from Headless";

    @NotNull
    private static final String BAND_CONNECTED_EVENT_TYPE = "Band Connected";

    @NotNull
    private static final String BAND_CONNECTED_MESSAGE = "Band is now connected";

    @NotNull
    private static final String BAND_DISCONNECT_EVENT_TYPE = "Disconnect";

    @NotNull
    private static final String BAND_DISCONNECT_MESSAGE_TEMPLATE = "Band has disconnected due to error: {errorDescription}";

    @NotNull
    private static final String ERROR_DESCRIPTION_PLACEHOLDER = "{errorDescription}";

    @NotNull
    private static final String ESTABLISH_CONNECTION_BEGIN_MESSAGE = "Attempting to connect to band";

    @NotNull
    private static final String ESTABLISH_CONNECTION_EVENT_TYPE = "Establish Connection";

    @NotNull
    private static final String ESTABLISH_CONNECTION_FAIL_MESSAGE_TEMPLATE = "Failed to connect to band due to error: {errorDescription}";

    @NotNull
    private static final String ESTABLISH_CONNECTION_SUCCESS_MESSAGE = "Connection Established";

    @NotNull
    private final String moduleName;

    @NotNull
    private final ru.b reporter;
    public static final int $stable = 8;

    @Inject
    public a(@NotNull ru.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "reporter");
        this.reporter = bVar;
        this.moduleName = ru.a.CONNECTIONS.getValue();
    }

    @Override // su.c
    public void a(int bandsAvailable, @NotNull String guestId) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        this.reporter.reportCustomEvent(this.moduleName, AVAILABLE_BANDS_EVENT_TYPE, AVAILABLE_BANDS_INFO_MESSAGE, MapsKt.mapOf(new Pair[]{TuplesKt.to("GuestId", guestId), TuplesKt.to("BandsAvailable", String.valueOf(bandsAvailable))}));
    }

    @Override // su.c
    public void b(@NotNull String vid, @NotNull String guestId, @Nullable BandReportingInfo bandInfo) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("VID", vid);
        linkedHashMap.put("GuestId", guestId);
        if (bandInfo != null) {
            String bandBattery = bandInfo.getBandBattery();
            if (bandBattery != null) {
                linkedHashMap.put("BandBattery", bandBattery);
            }
            String bandAssetVersion = bandInfo.getBandAssetVersion();
            if (bandAssetVersion != null) {
                linkedHashMap.put("BandAssetVersion", bandAssetVersion);
            }
            String bandDisneyVersion = bandInfo.getBandDisneyVersion();
            if (bandDisneyVersion != null) {
                linkedHashMap.put("BandDisneyVersion", bandDisneyVersion);
            }
            String bandAmazonVersion = bandInfo.getBandAmazonVersion();
            if (bandAmazonVersion != null) {
                linkedHashMap.put("BandAmazonVersion", bandAmazonVersion);
            }
            Boolean isBandCharging = bandInfo.getIsBandCharging();
            if (isBandCharging != null) {
                linkedHashMap.put("BandCharging", String.valueOf(isBandCharging.booleanValue()));
            }
            Boolean isBandHapticsEnabled = bandInfo.getIsBandHapticsEnabled();
            if (isBandHapticsEnabled != null) {
                linkedHashMap.put("BandHaptics", String.valueOf(isBandHapticsEnabled.booleanValue()));
            }
            Boolean isBandInParkEnabled = bandInfo.getIsBandInParkEnabled();
            if (isBandInParkEnabled != null) {
                linkedHashMap.put("BandInPark", String.valueOf(isBandInParkEnabled.booleanValue()));
            }
            Boolean bandNeedsToken = bandInfo.getBandNeedsToken();
            if (bandNeedsToken != null) {
                linkedHashMap.put("BandNeedsToken", String.valueOf(bandNeedsToken.booleanValue()));
            }
            Boolean bandInParkExperienceEnabled = bandInfo.getBandInParkExperienceEnabled();
            if (bandInParkExperienceEnabled != null) {
                linkedHashMap.put("BandInParkExperience", String.valueOf(bandInParkExperienceEnabled.booleanValue()));
            }
            String bandMsUntilTokensStale = bandInfo.getBandMsUntilTokensStale();
            if (bandMsUntilTokensStale != null) {
                linkedHashMap.put("BandMsUntilTokenStale", bandMsUntilTokensStale);
            }
            Boolean bandGestureAccessibilityEnabled = bandInfo.getBandGestureAccessibilityEnabled();
            if (bandGestureAccessibilityEnabled != null) {
                linkedHashMap.put("BandGestureAccessibility", String.valueOf(bandGestureAccessibilityEnabled.booleanValue()));
            }
            Boolean bandLedsAreDisabled = bandInfo.getBandLedsAreDisabled();
            if (bandLedsAreDisabled != null) {
                linkedHashMap.put("BandLedsDisabled", String.valueOf(bandLedsAreDisabled.booleanValue()));
            }
            Boolean bandBrightnessEnabled = bandInfo.getBandBrightnessEnabled();
            if (bandBrightnessEnabled != null) {
                linkedHashMap.put("BandBrightnessReduced", String.valueOf(bandBrightnessEnabled.booleanValue()));
            }
        }
        this.reporter.reportCustomEvent(this.moduleName, BAND_CONNECTED_EVENT_TYPE, BAND_CONNECTED_MESSAGE, linkedHashMap);
    }

    @Override // su.c
    public void c(@NotNull String vid, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reporter.reportCustomEvent(this.moduleName, ESTABLISH_CONNECTION_EVENT_TYPE, StringsKt.replace$default(ESTABLISH_CONNECTION_FAIL_MESSAGE_TEMPLATE, ERROR_DESCRIPTION_PLACEHOLDER, reason, false, 4, (Object) null), MapsKt.mapOf(TuplesKt.to("VID", vid)));
    }

    @Override // su.c
    public void d(@NotNull String vid) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        this.reporter.reportCustomEvent(this.moduleName, ESTABLISH_CONNECTION_EVENT_TYPE, ESTABLISH_CONNECTION_BEGIN_MESSAGE, MapsKt.mapOf(TuplesKt.to("VID", vid)));
    }

    @Override // su.c
    public void e(@NotNull String vid) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        this.reporter.reportCustomEvent(this.moduleName, ESTABLISH_CONNECTION_EVENT_TYPE, ESTABLISH_CONNECTION_SUCCESS_MESSAGE, MapsKt.mapOf(TuplesKt.to("VID", vid)));
    }
}
