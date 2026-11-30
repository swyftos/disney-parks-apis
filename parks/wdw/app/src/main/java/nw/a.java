package nw;

import bt.d;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qt.e;
import qt.f;
import qt.g;
import uy.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0017B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u0019\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lnw/a;", "Lbt/d;", "Lev/b;", "newRelicReporter", "<init>", "(Lev/b;)V", "", "vid", c.GUEST_ID, "Lqt/g;", "deviceStatus", "Lbt/d$a;", "updateInformation", "", "d", "(Ljava/lang/String;Ljava/lang/String;Lqt/g;Lbt/d$a;)Ljava/util/Map;", "e", "()Lqt/g;", "mbpVid", "", "c", "(Ljava/lang/String;Ljava/lang/String;Lqt/g;Lbt/d$a;)V", "failureReason", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lqt/g;Lbt/d$a;)V", "b", "Lev/b;", "reporterModuleName", "Ljava/lang/String;", "Companion", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements d {

    @Deprecated
    @NotNull
    public static final String BAND_AMAZON_VERSION_KEY = "Band Amazon Version";

    @Deprecated
    @NotNull
    public static final String BAND_ASSET_VERSION_KEY = "Band Asset Version";

    @Deprecated
    @NotNull
    public static final String BAND_BATTERY_LEVEL_KEY = "Band Battery";

    @Deprecated
    @NotNull
    public static final String BAND_DESIRED_ASSET_VERSION_KEY = "Band Update Asset Version";

    @Deprecated
    @NotNull
    public static final String BAND_DESIRED_FIRMWARE_VERSION_KEY = "Band Update Firmware Version";

    @Deprecated
    @NotNull
    public static final String BAND_FIRMWARE_VERSION_KEY = "Band Disney Version";

    @Deprecated
    @NotNull
    public static final String OTA_EVENT_TYPE = "OTA Update";

    @Deprecated
    @NotNull
    public static final String UPDATE_TYPE_ATTRIBUTE_KEY = "Band Update Available";

    @NotNull
    private final ev.b newRelicReporter;

    @NotNull
    private final String reporterModuleName;

    @NotNull
    private static final C0190a Companion = new C0190a(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: nw.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"Lnw/a$a;", "", "<init>", "()V", "", "OTA_EVENT_TYPE", "Ljava/lang/String;", "BAND_BATTERY_LEVEL_KEY", "BAND_ASSET_VERSION_KEY", "BAND_FIRMWARE_VERSION_KEY", "BAND_AMAZON_VERSION_KEY", "BAND_DESIRED_ASSET_VERSION_KEY", "BAND_DESIRED_FIRMWARE_VERSION_KEY", "UPDATE_TYPE_ATTRIBUTE_KEY", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class C0190a {
        public /* synthetic */ C0190a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0190a() {
        }
    }

    @Inject
    public a(@NotNull ev.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "newRelicReporter");
        this.newRelicReporter = bVar;
        this.reporterModuleName = ev.a.OTA.getValue();
    }

    private final Map<String, String> d(String vid, String guestId, g deviceStatus, d.a updateInformation) {
        Pair pair = TuplesKt.to("VID", vid);
        Pair pair2 = TuplesKt.to("GuestId", guestId);
        Pair pair3 = TuplesKt.to(BAND_BATTERY_LEVEL_KEY, String.valueOf(deviceStatus.c().a()));
        Pair pair4 = TuplesKt.to(BAND_ASSET_VERSION_KEY, deviceStatus.f().b());
        Pair pair5 = TuplesKt.to(BAND_FIRMWARE_VERSION_KEY, deviceStatus.f().c());
        Pair pair6 = TuplesKt.to(BAND_AMAZON_VERSION_KEY, deviceStatus.f().a());
        Pair pair7 = TuplesKt.to(UPDATE_TYPE_ATTRIBUTE_KEY, updateInformation.c().name());
        String strA = updateInformation.a();
        if (strA == null) {
            strA = "";
        }
        Pair pair8 = TuplesKt.to(BAND_DESIRED_ASSET_VERSION_KEY, strA);
        String strB = updateInformation.b();
        return MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, TuplesKt.to(BAND_DESIRED_FIRMWARE_VERSION_KEY, strB != null ? strB : "")});
    }

    private final g e() {
        return new g("Empty", new e(-1, false), new g.b("Unknown", "Unknown", "Unknown"), new f(false, 0L), new g.a(false, false, false, false, false, false));
    }

    public void a(@NotNull String failureReason, @NotNull String guestId, @NotNull String mbpVid, @Nullable g deviceStatus, @NotNull d.a updateInformation) {
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        Intrinsics.checkNotNullParameter(guestId, c.GUEST_ID);
        Intrinsics.checkNotNullParameter(mbpVid, "mbpVid");
        Intrinsics.checkNotNullParameter(updateInformation, "updateInformation");
        if (deviceStatus == null) {
            deviceStatus = e();
        }
        this.newRelicReporter.reportCustomEvent(this.reporterModuleName, OTA_EVENT_TYPE, " OTA Update failed due to: " + failureReason, d(mbpVid, guestId, deviceStatus, updateInformation));
    }

    public void b(@NotNull String guestId, @NotNull String mbpVid, @Nullable g deviceStatus, @NotNull d.a updateInformation) {
        Intrinsics.checkNotNullParameter(guestId, c.GUEST_ID);
        Intrinsics.checkNotNullParameter(mbpVid, "mbpVid");
        Intrinsics.checkNotNullParameter(updateInformation, "updateInformation");
        ev.b bVar = this.newRelicReporter;
        String str = this.reporterModuleName;
        if (deviceStatus == null) {
            deviceStatus = e();
        }
        bVar.reportCustomEvent(str, OTA_EVENT_TYPE, " OTA Update Succeeded", d(mbpVid, guestId, deviceStatus, updateInformation));
    }

    public void c(@NotNull String guestId, @NotNull String mbpVid, @Nullable g deviceStatus, @NotNull d.a updateInformation) {
        Intrinsics.checkNotNullParameter(guestId, c.GUEST_ID);
        Intrinsics.checkNotNullParameter(mbpVid, "mbpVid");
        Intrinsics.checkNotNullParameter(updateInformation, "updateInformation");
        ev.b bVar = this.newRelicReporter;
        String str = this.reporterModuleName;
        if (deviceStatus == null) {
            deviceStatus = e();
        }
        bVar.reportCustomEvent(str, OTA_EVENT_TYPE, "Starting OTA Update", d(mbpVid, guestId, deviceStatus, updateInformation));
    }
}
