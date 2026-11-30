package ts;

import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.google.android.gms.vision.barcode.Barcode;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b+\u0018\u00002\u00020\u00012\u00020\u0002B±\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\u0012\b\u0002\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001b\u001a\u0004\b+\u0010\u001d\"\u0004\b,\u0010\u001fR$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010\u001fR*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u00104\u001a\u0004\b9\u00106R,\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b?\u0010\u001d\"\u0004\b@\u0010\u001fR$\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001b\u001a\u0004\bA\u0010\u001d\"\u0004\bB\u0010\u001f¨\u0006C"}, d2 = {"Lts/r;", "Lts/k;", "Ljava/io/Serializable;", "", "headerText", "headerIcon", "title", "subTitle", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "primaryImage", "primaryPlaceholderImage", "primaryPlaceholderImageBackgroundColor", "", "Lts/n;", "descriptionItems", "Lts/l;", "primaryCta", "secondaryCta", "Lkotlin/Lazy;", "moduleCta", "alertIcon", "alertText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lts/l;Lts/l;Lkotlin/Lazy;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "setHeaderText", "(Ljava/lang/String;)V", "g", "setHeaderIcon", "n", "setTitle", "m", "setSubTitle", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "i", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setPrimaryImage", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "j", "setPrimaryPlaceholderImage", "k", "setPrimaryPlaceholderImageBackgroundColor", "Ljava/util/List;", "f", "()Ljava/util/List;", "setDescriptionItems", "(Ljava/util/List;)V", "Lts/l;", "b", "()Lts/l;", "c", "(Lts/l;)V", "l", "Lkotlin/Lazy;", "a", "()Lkotlin/Lazy;", "setModuleCta", "(Lkotlin/Lazy;)V", "d", "setAlertIcon", "e", "setAlertText", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class r extends k implements Serializable {
    private String alertIcon;
    private String alertText;
    private List<MapPinInfoModelDescriptionItem> descriptionItems;
    private String headerIcon;
    private String headerText;
    private Lazy<MapPinCTA> moduleCta;
    private MapPinCTA primaryCta;
    private ImageDefinition primaryImage;
    private String primaryPlaceholderImage;
    private String primaryPlaceholderImageBackgroundColor;
    private final MapPinCTA secondaryCta;
    private String subTitle;
    private String title;

    public r() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    @Override // ts.k
    public Lazy<MapPinCTA> a() {
        return this.moduleCta;
    }

    @Override // ts.k
    /* JADX INFO: renamed from: b, reason: from getter */
    public MapPinCTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Override // ts.k
    public void c(MapPinCTA mapPinCTA) {
        this.primaryCta = mapPinCTA;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getAlertIcon() {
        return this.alertIcon;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getAlertText() {
        return this.alertText;
    }

    public final List<MapPinInfoModelDescriptionItem> f() {
        return this.descriptionItems;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 4;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final ImageDefinition getPrimaryImage() {
        return this.primaryImage;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getPrimaryPlaceholderImage() {
        return this.primaryPlaceholderImage;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getPrimaryPlaceholderImageBackgroundColor() {
        return this.primaryPlaceholderImageBackgroundColor;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public MapPinCTA getSecondaryCta() {
        return this.secondaryCta;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public r(String str, String str2, String str3, String str4, ImageDefinition imageDefinition, String str5, String str6, List<MapPinInfoModelDescriptionItem> list, MapPinCTA mapPinCTA, MapPinCTA mapPinCTA2, Lazy<MapPinCTA> lazy, String str7, String str8) {
        super(null);
        this.headerText = str;
        this.headerIcon = str2;
        this.title = str3;
        this.subTitle = str4;
        this.primaryImage = imageDefinition;
        this.primaryPlaceholderImage = str5;
        this.primaryPlaceholderImageBackgroundColor = str6;
        this.descriptionItems = list;
        this.primaryCta = mapPinCTA;
        this.secondaryCta = mapPinCTA2;
        this.moduleCta = lazy;
        this.alertIcon = str7;
        this.alertText = str8;
    }

    public /* synthetic */ r(String str, String str2, String str3, String str4, ImageDefinition imageDefinition, String str5, String str6, List list, MapPinCTA mapPinCTA, MapPinCTA mapPinCTA2, Lazy lazy, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : imageDefinition, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & Barcode.ITF) != 0 ? null : list, (i & 256) != 0 ? null : mapPinCTA, (i & Barcode.UPC_A) != 0 ? null : mapPinCTA2, (i & Barcode.UPC_E) != 0 ? null : lazy, (i & Barcode.PDF417) != 0 ? null : str7, (i & Barcode.AZTEC) != 0 ? null : str8);
    }
}
