package so;

import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.looksery.sdk.touch.Gestures;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b+\u0018\u00002\u00020\u00012\u00020\u0002B±\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\u0012\b\u0002\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001b\u001a\u0004\b+\u0010\u001d\"\u0004\b,\u0010\u001fR$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010\u001fR*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u00104\u001a\u0004\b9\u00106R,\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b?\u0010\u001d\"\u0004\b@\u0010\u001fR$\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001b\u001a\u0004\bA\u0010\u001d\"\u0004\bB\u0010\u001f¨\u0006C"}, d2 = {"Lso/r;", "Lso/k;", "Ljava/io/Serializable;", "", "headerText", "headerIcon", "title", "subTitle", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "primaryImage", "primaryPlaceholderImage", "primaryPlaceholderImageBackgroundColor", "", "Lso/n;", "descriptionItems", "Lso/l;", "primaryCta", "secondaryCta", "Lkotlin/Lazy;", "moduleCta", "alertIcon", "alertText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lso/l;Lso/l;Lkotlin/Lazy;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "setHeaderText", "(Ljava/lang/String;)V", "g", "setHeaderIcon", "n", "setTitle", "m", "setSubTitle", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "i", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setPrimaryImage", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "j", "setPrimaryPlaceholderImage", "k", "setPrimaryPlaceholderImageBackgroundColor", "Ljava/util/List;", "f", "()Ljava/util/List;", "setDescriptionItems", "(Ljava/util/List;)V", "Lso/l;", "b", "()Lso/l;", "c", "(Lso/l;)V", "l", "Lkotlin/Lazy;", "a", "()Lkotlin/Lazy;", "setModuleCta", "(Lkotlin/Lazy;)V", "d", "setAlertIcon", "e", "setAlertText", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class r extends k implements Serializable {

    @Nullable
    private String alertIcon;

    @Nullable
    private String alertText;

    @Nullable
    private List<MapPinInfoModelDescriptionItem> descriptionItems;

    @Nullable
    private String headerIcon;

    @Nullable
    private String headerText;

    @Nullable
    private Lazy<MapPinCTA> moduleCta;

    @Nullable
    private MapPinCTA primaryCta;

    @Nullable
    private ImageDefinition primaryImage;

    @Nullable
    private String primaryPlaceholderImage;

    @Nullable
    private String primaryPlaceholderImageBackgroundColor;

    @Nullable
    private final MapPinCTA secondaryCta;

    @Nullable
    private String subTitle;

    @Nullable
    private String title;

    public r() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    @Override // so.k
    @Nullable
    public Lazy<MapPinCTA> a() {
        return this.moduleCta;
    }

    @Override // so.k
    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public MapPinCTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Override // so.k
    public void c(@Nullable MapPinCTA mapPinCTA) {
        this.primaryCta = mapPinCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getAlertIcon() {
        return this.alertIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getAlertText() {
        return this.alertText;
    }

    @Nullable
    public final List<MapPinInfoModelDescriptionItem> f() {
        return this.descriptionItems;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    public int getViewType() {
        return 4;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final ImageDefinition getPrimaryImage() {
        return this.primaryImage;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getPrimaryPlaceholderImage() {
        return this.primaryPlaceholderImage;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getPrimaryPlaceholderImageBackgroundColor() {
        return this.primaryPlaceholderImageBackgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public MapPinCTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public r(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable ImageDefinition imageDefinition, @Nullable String str5, @Nullable String str6, @Nullable List<MapPinInfoModelDescriptionItem> list, @Nullable MapPinCTA mapPinCTA, @Nullable MapPinCTA mapPinCTA2, @Nullable Lazy<MapPinCTA> lazy, @Nullable String str7, @Nullable String str8) {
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
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : imageDefinition, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & Gestures.TYPE_LONG_PRESS) != 0 ? null : list, (i & 256) != 0 ? null : mapPinCTA, (i & 512) != 0 ? null : mapPinCTA2, (i & 1024) != 0 ? null : lazy, (i & 2048) != 0 ? null : str7, (i & 4096) != 0 ? null : str8);
    }
}
