package su;

import java.util.LinkedHashMap;
import java.util.Map;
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

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u0000  2\u00020\u0001:\u0001\u001cB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u000bJ1\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lsu/f;", "", "Lru/b;", "reporter", "<init>", "(Lru/b;)V", "", "vid", "guestId", "", "g", "(Ljava/lang/String;Ljava/lang/String;)V", "c", "reason", "", "skippedPairingError", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "", "batteryPercentage", "Lct/f$b;", "versions", "f", "(Ljava/lang/String;Ljava/lang/String;ILct/f$b;)V", "gesture", "bandBattery", "b", "(Ljava/lang/String;Ljava/lang/Integer;)V", "a", "Lru/b;", "moduleName", "Ljava/lang/String;", "Companion", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyePairingReporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePairingReporter.kt\ncom/disney/wdpro/hawkeye/ui/common/reporting/event_modules/HawkeyePairingReporter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
public final class f {

    @NotNull
    private static final String AUTO_ASSET_UPDATE_COMPLETED = "Completed";

    @NotNull
    private static final String ERROR_DESCRIPTION_PLACEHOLDER = "{errorDescription}";

    @NotNull
    private static final String EVENT_TYPE_BLUETOOTH_GESTURE = "Bluetooth Gesture";

    @NotNull
    public static final String EVENT_TYPE_BLUETOOTH_PAIRING = "Bluetooth Pairing";

    @NotNull
    private static final String EVENT_TYPE_PAIRING_AUTO_ASSET_UPDATE = "Pairing Auto-Asset Update";

    @NotNull
    private static final String GESTURE_PLACEHOLDER = "{gesture}";

    @NotNull
    private static final String PAIRING_COMPLETED_MESSAGE = "Pairing completed";

    @NotNull
    private static final String PAIRING_FAILED_ERROR_TEMPLATE = "Pairing failed due to error: {errorDescription}";

    @NotNull
    private static final String PAIRING_INITIALIZED_MESSAGE = "Initializing Pairing";

    @NotNull
    private static final String PAIRING_PERMISSIONS_NEEDED_MESSAGE = "Permissions Needed";

    @NotNull
    private static final String USER_MADE_GESTURE_TEMPLATE = "User has made a gesture: {gesture}";

    @NotNull
    private static final String USER_SKIPPED_PAIRING_MESSAGE = "User has skipped the Pairing";

    @NotNull
    private final String moduleName;

    @NotNull
    private final ru.b reporter;
    public static final int $stable = 8;

    @Inject
    public f(@NotNull ru.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "reporter");
        this.reporter = bVar;
        this.moduleName = ru.a.PAIRING.getValue();
    }

    public static /* synthetic */ void e(f fVar, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        fVar.d(str, str2, str3, z);
    }

    public final void a(@NotNull String vid, @NotNull String guestId) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        this.reporter.reportCustomEvent(this.moduleName, EVENT_TYPE_PAIRING_AUTO_ASSET_UPDATE, "", MapsKt.toMap(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("VID", vid), TuplesKt.to("GuestId", guestId)})));
    }

    public final void b(@NotNull String gesture, @Nullable Integer bandBattery) {
        Intrinsics.checkNotNullParameter(gesture, "gesture");
        String strReplace$default = StringsKt.replace$default(USER_MADE_GESTURE_TEMPLATE, GESTURE_PLACEHOLDER, gesture, false, 4, (Object) null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (bandBattery != null) {
            linkedHashMap.put("BandBattery", String.valueOf(bandBattery.intValue()));
        }
        this.reporter.reportCustomEvent(this.moduleName, EVENT_TYPE_BLUETOOTH_GESTURE, strReplace$default, linkedHashMap);
    }

    public final void c(@NotNull String vid, @NotNull String guestId) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        this.reporter.reportCustomEvent(this.moduleName, EVENT_TYPE_BLUETOOTH_PAIRING, PAIRING_INITIALIZED_MESSAGE, MapsKt.mapOf(new Pair[]{TuplesKt.to("VID", vid), TuplesKt.to("GuestId", guestId)}));
    }

    public final void d(@NotNull String vid, @NotNull String guestId, @Nullable String reason, boolean skippedPairingError) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        if (skippedPairingError) {
            strReplace$default = USER_SKIPPED_PAIRING_MESSAGE;
        } else {
            if (reason == null) {
                reason = "";
            }
            strReplace$default = StringsKt.replace$default(PAIRING_FAILED_ERROR_TEMPLATE, ERROR_DESCRIPTION_PLACEHOLDER, reason, false, 4, (Object) null);
        }
        this.reporter.reportCustomEvent(this.moduleName, EVENT_TYPE_BLUETOOTH_PAIRING, strReplace$default, MapsKt.mapOf(new Pair[]{TuplesKt.to("VID", vid), TuplesKt.to("GuestId", guestId)}));
    }

    public final void f(@NotNull String vid, @NotNull String guestId, int batteryPercentage, @NotNull ct.f.b versions) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(versions, "versions");
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("VID", vid), TuplesKt.to("GuestId", guestId)});
        String strValueOf = String.valueOf(batteryPercentage);
        String strB = versions.b();
        String strA = versions.a();
        String strC = versions.c();
        if (strValueOf != null) {
            mapMutableMapOf.put("BandBattery", strValueOf);
        }
        if (strA != null) {
            mapMutableMapOf.put("BandAmazonVersion", strA);
        }
        if (strB != null) {
            mapMutableMapOf.put("BandAssetVersion", strB);
        }
        if (strC != null) {
            mapMutableMapOf.put("BandDisneyVersion", strC);
        }
        this.reporter.reportCustomEvent(this.moduleName, EVENT_TYPE_BLUETOOTH_PAIRING, PAIRING_COMPLETED_MESSAGE, mapMutableMapOf);
    }

    public final void g(@NotNull String vid, @NotNull String guestId) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        this.reporter.reportCustomEvent(this.moduleName, EVENT_TYPE_BLUETOOTH_PAIRING, PAIRING_PERMISSIONS_NEEDED_MESSAGE, MapsKt.mapOf(new Pair[]{TuplesKt.to("VID", vid), TuplesKt.to("GuestId", guestId)}));
    }
}
