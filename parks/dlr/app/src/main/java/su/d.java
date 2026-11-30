package su;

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
import uu.HawkeyeReportingBandVersionInfo;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 )2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001cB\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\rJ'\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u0016J/\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ7\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010 \u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u001dJ/\u0010$\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\b¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010'\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lsu/d;", "Los/c;", "Los/a;", "Los/e;", "Lru/b;", "reporter", "<init>", "(Lru/b;)V", "", "guestId", "productCategory", "", "i", "(Ljava/lang/String;Ljava/lang/String;)V", "reason", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "d", "vid", "", "isBandPaired", "b", "(Ljava/lang/String;Ljava/lang/String;Z)V", "e", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "c", "xbandId", "productStateAction", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "f", "Luu/b;", "bandVersionInfo", "bandUpdateAvailable", "j", "(Ljava/lang/String;Ljava/lang/String;Luu/b;Ljava/lang/String;)V", "Lru/b;", "moduleName", "Ljava/lang/String;", "Companion", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeManageReporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageReporter.kt\ncom/disney/wdpro/hawkeye/ui/common/reporting/event_modules/HawkeyeManageReporter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,206:1\n1#2:207\n*E\n"})
public final class d implements os.c, os.a, os.e {

    @NotNull
    private static final String BAND_UPDATE_INFO_MESSAGE = "Band has update available";

    @NotNull
    private static final String ERROR_DESCRIPTION_PLACEHOLDER = "{errorDescription}";

    @NotNull
    private static final String EVENT_TYPE_BAND_UPDATE = "Band Update";

    @NotNull
    private static final String EVENT_TYPE_FETCH_PRODUCTS = "Fetch Products";

    @NotNull
    private static final String EVENT_TYPE_FETCH_PRODUCT_DETAILS = "Fetch Product Details";

    @NotNull
    private static final String EVENT_TYPE_UPDATE_PRODUCT_STATE = "Update Product State";

    @NotNull
    private static final String FETCH_PRODUCTS_BEGIN_MESSAGE = "Fetching Product Information";

    @NotNull
    private static final String FETCH_PRODUCTS_FAIL_MESSAGE_TEMPLATE = "Product service call failed with error: {errorDescription}";

    @NotNull
    private static final String FETCH_PRODUCTS_SUCCESS_MESSAGE = "Fetching products succeeded";

    @NotNull
    private static final String FETCH_PRODUCT_DETAILS_BEGIN_MESSAGE = "Fetching Product Details";

    @NotNull
    private static final String FETCH_PRODUCT_DETAILS_FAIL_MESSAGE_TEMPLATE = "Product Details service call failed with error: {errorDescription}";

    @NotNull
    private static final String FETCH_PRODUCT_DETAILS_SUCCESS_MESSAGE = "Fetching product details succeeded";

    @NotNull
    private static final String UPDATE_PRODUCT_STATE_BEGIN_MESSAGE = "Update Product State";

    @NotNull
    private static final String UPDATE_PRODUCT_STATE_FAIL_MESSAGE_TEMPLATE = "Product State service call failed with error: {errorDescription}";

    @NotNull
    private static final String UPDATE_PRODUCT_STATE_SUCCESS_MESSAGE = "Update Product State succeeded";

    @NotNull
    private final String moduleName;

    @NotNull
    private final ru.b reporter;
    public static final int $stable = 8;

    @Inject
    public d(@NotNull ru.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "reporter");
        this.reporter = bVar;
        this.moduleName = ru.a.MANAGE.getValue();
    }

    public void a(@NotNull String guestId, @NotNull String xbandId, @NotNull String vid, @NotNull String productStateAction) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(xbandId, "xbandId");
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(productStateAction, "productStateAction");
        this.reporter.reportCustomEvent(this.moduleName, "Update Product State", "Update Product State", MapsKt.mapOf(new Pair[]{TuplesKt.to("GuestId", guestId), TuplesKt.to("XBandId", xbandId), TuplesKt.to("VID", vid), TuplesKt.to("ProductStateAction", productStateAction)}));
    }

    public void b(@NotNull String guestId, @NotNull String vid, boolean isBandPaired) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(vid, "vid");
        this.reporter.reportCustomEvent(this.moduleName, EVENT_TYPE_FETCH_PRODUCT_DETAILS, FETCH_PRODUCT_DETAILS_BEGIN_MESSAGE, MapsKt.mapOf(new Pair[]{TuplesKt.to("GuestId", guestId), TuplesKt.to("VID", vid), TuplesKt.to("BandPaired", String.valueOf(isBandPaired))}));
    }

    public void c(@NotNull String guestId, @NotNull String vid, boolean isBandPaired) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(vid, "vid");
        this.reporter.reportCustomEvent(this.moduleName, EVENT_TYPE_FETCH_PRODUCT_DETAILS, FETCH_PRODUCT_DETAILS_SUCCESS_MESSAGE, MapsKt.mapOf(new Pair[]{TuplesKt.to("GuestId", guestId), TuplesKt.to("VID", vid), TuplesKt.to("BandPaired", String.valueOf(isBandPaired))}));
    }

    public void d(@NotNull String guestId, @Nullable String productCategory) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("GuestId", guestId)});
        if (productCategory != null) {
            mapMutableMapOf.put("ProductCategory", productCategory);
        }
        this.reporter.reportCustomEvent(this.moduleName, EVENT_TYPE_FETCH_PRODUCTS, FETCH_PRODUCTS_SUCCESS_MESSAGE, mapMutableMapOf);
    }

    public void e(@NotNull String guestId, @NotNull String vid, boolean isBandPaired, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reporter.reportCustomEvent(this.moduleName, EVENT_TYPE_FETCH_PRODUCT_DETAILS, StringsKt.replace$default(FETCH_PRODUCT_DETAILS_FAIL_MESSAGE_TEMPLATE, ERROR_DESCRIPTION_PLACEHOLDER, reason, false, 4, (Object) null), MapsKt.mapOf(new Pair[]{TuplesKt.to("GuestId", guestId), TuplesKt.to("VID", vid), TuplesKt.to("BandPaired", String.valueOf(isBandPaired))}));
    }

    public void f(@NotNull String guestId, @NotNull String xbandId, @NotNull String vid, @NotNull String productStateAction) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(xbandId, "xbandId");
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(productStateAction, "productStateAction");
        this.reporter.reportCustomEvent(this.moduleName, "Update Product State", UPDATE_PRODUCT_STATE_SUCCESS_MESSAGE, MapsKt.mapOf(new Pair[]{TuplesKt.to("GuestId", guestId), TuplesKt.to("XBandId", xbandId), TuplesKt.to("VID", vid), TuplesKt.to("ProductStateAction", productStateAction)}));
    }

    public void g(@NotNull String guestId, @Nullable String productCategory, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        String strReplace$default = StringsKt.replace$default(FETCH_PRODUCTS_FAIL_MESSAGE_TEMPLATE, ERROR_DESCRIPTION_PLACEHOLDER, reason, false, 4, (Object) null);
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("GuestId", guestId)});
        if (productCategory != null) {
            mapMutableMapOf.put("ProductCategory", productCategory);
        }
        this.reporter.reportCustomEvent(this.moduleName, EVENT_TYPE_FETCH_PRODUCTS, strReplace$default, mapMutableMapOf);
    }

    public void h(@NotNull String guestId, @NotNull String xbandId, @NotNull String vid, @NotNull String productStateAction, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(xbandId, "xbandId");
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(productStateAction, "productStateAction");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reporter.reportCustomEvent(this.moduleName, "Update Product State", StringsKt.replace$default(UPDATE_PRODUCT_STATE_FAIL_MESSAGE_TEMPLATE, ERROR_DESCRIPTION_PLACEHOLDER, reason, false, 4, (Object) null), MapsKt.mapOf(new Pair[]{TuplesKt.to("GuestId", guestId), TuplesKt.to("XBandId", xbandId), TuplesKt.to("VID", vid), TuplesKt.to("ProductStateAction", productStateAction)}));
    }

    public void i(@NotNull String guestId, @Nullable String productCategory) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("GuestId", guestId)});
        if (productCategory != null) {
            mapMutableMapOf.put("ProductCategory", productCategory);
        }
        this.reporter.reportCustomEvent(this.moduleName, EVENT_TYPE_FETCH_PRODUCTS, FETCH_PRODUCTS_BEGIN_MESSAGE, mapMutableMapOf);
    }

    public final void j(@NotNull String vid, @NotNull String guestId, @Nullable HawkeyeReportingBandVersionInfo bandVersionInfo, @NotNull String bandUpdateAvailable) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(bandUpdateAvailable, "bandUpdateAvailable");
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("VID", vid), TuplesKt.to("GuestId", guestId)});
        if (bandVersionInfo != null) {
            String bandBattery = bandVersionInfo.getBandBattery();
            if (bandBattery != null) {
                mapMutableMapOf.put("BandBattery", bandBattery);
            }
            String bandAmazonVersion = bandVersionInfo.getBandAmazonVersion();
            if (bandAmazonVersion != null) {
                mapMutableMapOf.put("BandAmazonVersion", bandAmazonVersion);
            }
            String bandAssetVersion = bandVersionInfo.getBandAssetVersion();
            if (bandAssetVersion != null) {
                mapMutableMapOf.put("BandAssetVersion", bandAssetVersion);
            }
            String bandDisneyVersion = bandVersionInfo.getBandDisneyVersion();
            if (bandDisneyVersion != null) {
                mapMutableMapOf.put("BandDisneyVersion", bandDisneyVersion);
            }
        }
        mapMutableMapOf.put("BandUpdateAvailable", bandUpdateAvailable);
        this.reporter.reportCustomEvent(this.moduleName, EVENT_TYPE_BAND_UPDATE, BAND_UPDATE_INFO_MESSAGE, mapMutableMapOf);
    }
}
