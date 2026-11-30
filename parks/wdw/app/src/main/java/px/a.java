package px;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uu.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001aJ%\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001aJ%\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001aJ%\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 ¨\u0006!"}, d2 = {"Lpx/a;", "", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "settingName", "", SelfEncodeViewModel.ENCODE_STATUS, "", "numberOfUsers", "positionOfUser", "", "h", "(Ljava/lang/String;ZII)V", "a", "(II)Ljava/lang/String;", "isPrimary", "productsString", "c", "(ZLjava/lang/String;)V", "b", "(ZLjava/lang/String;II)V", "d", "(ZII)V", "g", "i", "e", "f", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String callingClass;

    @Inject
    public a(@MACallingClass @NotNull String str, @NotNull k kVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.analyticsHelper = kVar;
    }

    private final String a(int numberOfUsers, int positionOfUser) {
        return positionOfUser + ":" + numberOfUsers;
    }

    private final void h(String settingName, boolean status, int numberOfUsers, int positionOfUser) {
        this.analyticsHelper.b(status ? "Settings_ToggleOn" : "Settings_ToggleOff", MapsKt.mapOf(new Pair[]{TuplesKt.to("view.type", "MagicBandPlus"), TuplesKt.to(OlciAnalyticsUtils.PAGE_DETAIL_NAME_KEY, settingName), TuplesKt.to("imageorder", a(numberOfUsers, positionOfUser)), TuplesKt.to(OlciAnalyticsUtils.LINK_CATEGORY_KEY, "MBandMoreDetails")}));
    }

    public final void b(boolean isPrimary, @NotNull String productsString, int numberOfUsers, int positionOfUser) {
        Intrinsics.checkNotNullParameter(productsString, "productsString");
        c.a aVar = c.Companion;
        this.analyticsHelper.b("Settings_Close", MapsKt.mapOf(new Pair[]{TuplesKt.to("view.type", "MagicBandPlus"), TuplesKt.to("participant", aVar.k(isPrimary)), TuplesKt.to(OlciAnalyticsUtils.LINK_CATEGORY_KEY, "MBandMoreDetails"), TuplesKt.to("&&events", aVar.e(isPrimary, 1)), TuplesKt.to("&&products", productsString), TuplesKt.to("imageorder", a(numberOfUsers, positionOfUser))}));
    }

    public final void c(boolean isPrimary, @NotNull String productsString) {
        Intrinsics.checkNotNullParameter(productsString, "productsString");
        this.analyticsHelper.d("tools/magicbandsandmore/managedetails/magicbandplus/settings", this.callingClass, MapsKt.mapOf(new Pair[]{TuplesKt.to("view.type", "MagicBandPlus"), TuplesKt.to("participant", c.Companion.k(isPrimary)), TuplesKt.to("&&products", productsString)}));
    }

    public final void d(boolean status, int numberOfUsers, int positionOfUser) {
        h("Band Light", status, numberOfUsers, positionOfUser);
    }

    public final void e(boolean status, int numberOfUsers, int positionOfUser) {
        h("Increase Motion Recognition", status, numberOfUsers, positionOfUser);
    }

    public final void f(boolean status, int numberOfUsers, int positionOfUser) {
        h("Park Experiences", status, numberOfUsers, positionOfUser);
    }

    public final void g(boolean status, int numberOfUsers, int positionOfUser) {
        h("Reduce Brightness", status, numberOfUsers, positionOfUser);
    }

    public final void i(boolean status, int numberOfUsers, int positionOfUser) {
        h("Vibration", status, numberOfUsers, positionOfUser);
    }
}
