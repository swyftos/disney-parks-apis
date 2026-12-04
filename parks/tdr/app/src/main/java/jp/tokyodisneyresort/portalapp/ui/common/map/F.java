package jp.tokyodisneyresort.portalapp.ui.common.map;

import U7.C1911O0;
import U7.N;
import U7.d1;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import io.realm.Z;
import java.io.IOException;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.domain.realm.AvatarImageRealmObject;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.z0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TdrMarkerIconCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\u00020\u0001:\u00025:B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00192\b\b\u0002\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010#J'\u0010&\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J/\u0010(\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b(\u0010)J7\u0010*\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019H\u0002¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b,\u0010-J-\u00102\u001a\u00020\u000f2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060.2\b\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b4\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R#\u0010G\u001a\n B*\u0004\u0018\u00010A0A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR#\u0010\t\u001a\n B*\u0004\u0018\u00010H0H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010KR#\u0010\n\u001a\n B*\u0004\u0018\u00010H0H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010D\u001a\u0004\bM\u0010KR\u0016\u0010O\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010?R#\u0010R\u001a\n B*\u0004\u0018\u00010A0A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010D\u001a\u0004\bQ\u0010FR#\u0010\u0013\u001a\n B*\u0004\u0018\u00010H0H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010D\u001a\u0004\bT\u0010KR\u0016\u0010V\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010?R#\u0010Y\u001a\n B*\u0004\u0018\u00010A0A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010D\u001a\u0004\bX\u0010FR#\u0010\\\u001a\n B*\u0004\u0018\u00010A0A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010D\u001a\u0004\b[\u0010FR#\u0010^\u001a\n B*\u0004\u0018\u00010H0H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010D\u001a\u0004\b]\u0010KR\u0016\u0010_\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010?R#\u0010a\u001a\n B*\u0004\u0018\u00010A0A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010D\u001a\u0004\b`\u0010FR#\u0010c\u001a\n B*\u0004\u0018\u00010A0A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010D\u001a\u0004\bb\u0010FR#\u0010e\u001a\n B*\u0004\u0018\u00010A0A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010D\u001a\u0004\bd\u0010FR\u0016\u0010f\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010?¨\u0006g"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/F;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "item", "", "standbyTime", "minWait", "", "textSize", "", "selected", "Ljp/tokyodisneyresort/portalapp/ui/common/map/F$b;", "z", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;Ljava/lang/String;Ljava/lang/String;FZ)Ljp/tokyodisneyresort/portalapp/ui/common/map/F$b;", "Ljava/util/Date;", "startAt", "o", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;Ljava/util/Date;Z)Ljp/tokyodisneyresort/portalapp/ui/common/map/F$b;", "isDetail", "r", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;ZZ)Ljp/tokyodisneyresort/portalapp/ui/common/map/F$b;", "", "iconResId", "t", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;ZIZ)Ljp/tokyodisneyresort/portalapp/ui/common/map/F$b;", "snapPhotoIconResId", "q", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;ZIIZ)Ljp/tokyodisneyresort/portalapp/ui/common/map/F$b;", "LP7/e;", "reservation", "w", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;LP7/e;Z)Ljp/tokyodisneyresort/portalapp/ui/common/map/F$b;", "LP7/c;", "mapItem", "x", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;ZLP7/c;)Ljp/tokyodisneyresort/portalapp/ui/common/map/F$b;", "v", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;ZLP7/c;I)Ljp/tokyodisneyresort/portalapp/ui/common/map/F$b;", "y", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;ZLP7/c;II)Ljp/tokyodisneyresort/portalapp/ui/common/map/F$b;", "n", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;Z)Ljp/tokyodisneyresort/portalapp/ui/common/map/F$b;", "Lw6/a;", "cluster", "LO7/N;", "parkType", "m", "(Lw6/a;LO7/N;Z)Ljp/tokyodisneyresort/portalapp/ui/common/map/F$b;", "p", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "LD6/b;", "b", "LD6/b;", "iconGenerator", "Landroid/view/View;", "c", "Landroid/view/View;", "standbyTimeItemView", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "d", "Lza/k;", "N", "()Landroid/widget/ImageView;", "standbyTimeBackground", "Landroid/widget/TextView;", "e", "M", "()Landroid/widget/TextView;", "f", "I", "g", "curtainTimeItemView", "h", "F", "curtainTimeBackground", "i", "O", "j", "reservationItemView", "k", "J", "reservationBackground", "l", "E", "avatar", "K", "reservationStartTime", "facilityIconItemView", "H", "facilityIconBackground", "G", "facilityIcon", "L", "smallIcon", "clusterView", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class F {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final D6.b iconGenerator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private View standbyTimeItemView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final p079za.k standbyTimeBackground;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final p079za.k standbyTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final p079za.k minWait;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private View curtainTimeItemView;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final p079za.k curtainTimeBackground;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final p079za.k startAt;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private View reservationItemView;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final p079za.k reservationBackground;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final p079za.k avatar;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final p079za.k reservationStartTime;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private View facilityIconItemView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final p079za.k facilityIconBackground;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final p079za.k facilityIcon;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final p079za.k smallIcon;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private View clusterView;

    /* JADX INFO: compiled from: TdrMarkerIconCreator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/F$a;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "f", "g", "h", "i", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public enum a {
        STANDBY_TIME,
        CURTAIN_TIME,
        FACILITY_SYMBOL,
        RESERVATION,
        CLUSTER,
        STANDBY_PASS,
        ENTRY_REQUEST,
        DISNEY_PREMIER_ACCESS,
        PRIORITY_PASS;

        private static final /* synthetic */ Ea.a k = Ea.b.a(a());
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.F$b, reason: from toString */
    /* JADX INFO: compiled from: TdrMarkerIconCreator.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/F$b;", "", "Landroid/graphics/Bitmap;", "icon", "Ljp/tokyodisneyresort/portalapp/ui/common/map/F$a;", "type", "<init>", "(Landroid/graphics/Bitmap;Ljp/tokyodisneyresort/portalapp/ui/common/map/F$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "Ljp/tokyodisneyresort/portalapp/ui/common/map/F$a;", "getType", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/F$a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class TdrMarkerIcon {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Bitmap icon;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final a type;

        public TdrMarkerIcon(Bitmap icon, a type) {
            C1346t.f(icon, "icon");
            C1346t.f(type, "type");
            this.icon = icon;
            this.type = type;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Bitmap getIcon() {
            return this.icon;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TdrMarkerIcon)) {
                return false;
            }
            TdrMarkerIcon tdrMarkerIcon = (TdrMarkerIcon) other;
            return C1346t.a(this.icon, tdrMarkerIcon.icon) && this.type == tdrMarkerIcon.type;
        }

        public int hashCode() {
            return (this.icon.hashCode() * 31) + this.type.hashCode();
        }

        public String toString() {
            return "TdrMarkerIcon(icon=" + this.icon + ", type=" + this.type + ")";
        }
    }

    public F(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        D6.b bVar = new D6.b(context);
        this.iconGenerator = bVar;
        this.standbyTimeBackground = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.common.map.u
            @Override // Ka.a
            public final Object invoke() {
                return F.T(this.a);
            }
        });
        this.standbyTime = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.common.map.x
            @Override // Ka.a
            public final Object invoke() {
                return F.U(this.a);
            }
        });
        this.minWait = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.common.map.y
            @Override // Ka.a
            public final Object invoke() {
                return F.P(this.a);
            }
        });
        this.curtainTimeBackground = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.common.map.z
            @Override // Ka.a
            public final Object invoke() {
                return F.B(this.a);
            }
        });
        this.startAt = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.common.map.A
            @Override // Ka.a
            public final Object invoke() {
                return F.V(this.a);
            }
        });
        this.reservationBackground = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.common.map.B
            @Override // Ka.a
            public final Object invoke() {
                return F.Q(this.a);
            }
        });
        this.avatar = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.common.map.C
            @Override // Ka.a
            public final Object invoke() {
                return F.l(this.a);
            }
        });
        this.reservationStartTime = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.common.map.D
            @Override // Ka.a
            public final Object invoke() {
                return F.R(this.a);
            }
        });
        this.facilityIconBackground = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.common.map.E
            @Override // Ka.a
            public final Object invoke() {
                return F.C(this.a);
            }
        });
        this.facilityIcon = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.common.map.v
            @Override // Ka.a
            public final Object invoke() {
                return F.D(this.a);
            }
        });
        this.smallIcon = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.common.map.w
            @Override // Ka.a
            public final Object invoke() {
                return F.S(this.a);
            }
        });
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.standbyTimeItemView = layoutInflaterFrom.inflate(R.layout.layout_cluster_item_standby_time, (ViewGroup) null);
        this.curtainTimeItemView = layoutInflaterFrom.inflate(R.layout.layout_cluster_item_curtain_time, (ViewGroup) null);
        this.reservationItemView = layoutInflaterFrom.inflate(R.layout.layout_cluster_item_reservation, (ViewGroup) null);
        this.facilityIconItemView = layoutInflaterFrom.inflate(R.layout.layout_cluster_item_facility_icon, (ViewGroup) null);
        this.clusterView = layoutInflaterFrom.inflate(R.layout.layout_cluster, (ViewGroup) null);
        bVar.e((Drawable) null);
    }

    static /* synthetic */ TdrMarkerIcon A(F f, TdrClusterItem tdrClusterItem, String str, String str2, float f2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = f.context.getString(R.string.label_min_wait);
        }
        String str3 = str2;
        if ((i & 8) != 0) {
            f2 = 18.0f;
        }
        return f.z(tdrClusterItem, str, str3, f2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView B(F f) {
        View view = f.curtainTimeItemView;
        if (view == null) {
            C1346t.w("curtainTimeItemView");
            view = null;
        }
        return (ImageView) view.findViewById(R.id.background);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView C(F f) {
        View view = f.facilityIconItemView;
        if (view == null) {
            C1346t.w("facilityIconItemView");
            view = null;
        }
        return (ImageView) view.findViewById(R.id.background);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView D(F f) {
        View view = f.facilityIconItemView;
        if (view == null) {
            C1346t.w("facilityIconItemView");
            view = null;
        }
        return (ImageView) view.findViewById(R.id.facility_icon);
    }

    private final ImageView E() {
        return (ImageView) this.avatar.getValue();
    }

    private final ImageView F() {
        return (ImageView) this.curtainTimeBackground.getValue();
    }

    private final ImageView G() {
        return (ImageView) this.facilityIcon.getValue();
    }

    private final ImageView H() {
        return (ImageView) this.facilityIconBackground.getValue();
    }

    private final TextView I() {
        return (TextView) this.minWait.getValue();
    }

    private final ImageView J() {
        return (ImageView) this.reservationBackground.getValue();
    }

    private final TextView K() {
        return (TextView) this.reservationStartTime.getValue();
    }

    private final ImageView L() {
        return (ImageView) this.smallIcon.getValue();
    }

    private final TextView M() {
        return (TextView) this.standbyTime.getValue();
    }

    private final ImageView N() {
        return (ImageView) this.standbyTimeBackground.getValue();
    }

    private final TextView O() {
        return (TextView) this.startAt.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView P(F f) {
        View view = f.standbyTimeItemView;
        if (view == null) {
            C1346t.w("standbyTimeItemView");
            view = null;
        }
        return (TextView) view.findViewById(R.id.min_wait);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView Q(F f) {
        View view = f.reservationItemView;
        if (view == null) {
            C1346t.w("reservationItemView");
            view = null;
        }
        return (ImageView) view.findViewById(R.id.background);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView R(F f) {
        View view = f.reservationItemView;
        if (view == null) {
            C1346t.w("reservationItemView");
            view = null;
        }
        return (TextView) view.findViewById(R.id.reservation_start_time);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView S(F f) {
        View view = f.facilityIconItemView;
        if (view == null) {
            C1346t.w("facilityIconItemView");
            view = null;
        }
        return (ImageView) view.findViewById(R.id.small_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView T(F f) {
        View view = f.standbyTimeItemView;
        if (view == null) {
            C1346t.w("standbyTimeItemView");
            view = null;
        }
        return (ImageView) view.findViewById(R.id.background);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView U(F f) {
        View view = f.standbyTimeItemView;
        if (view == null) {
            C1346t.w("standbyTimeItemView");
            view = null;
        }
        return (TextView) view.findViewById(R.id.standby_time);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView V(F f) {
        View view = f.curtainTimeItemView;
        if (view == null) {
            C1346t.w("curtainTimeItemView");
            view = null;
        }
        return (TextView) view.findViewById(R.id.start_at);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView l(F f) {
        View view = f.reservationItemView;
        if (view == null) {
            C1346t.w("reservationItemView");
            view = null;
        }
        return (ImageView) view.findViewById(R.id.avatar);
    }

    private final TdrMarkerIcon o(TdrClusterItem item, Date startAt, boolean selected) {
        int iA = selected ? N.a(item.getMapItem().K6()) : R.drawable.mappin_big_default;
        TextView textViewO = O();
        String string = this.context.getString(R.string.label_time_format_pin_from_only);
        C1346t.e(string, "getString(...)");
        textViewO.setText(M.a(startAt, string));
        int i = selected ? R.color.w1 : R.color.b4;
        TextView textViewO2 = O();
        C1346t.e(textViewO2, "<get-startAt>(...)");
        d1.d(textViewO2, i);
        F().setImageResource(iA);
        D6.b bVar = this.iconGenerator;
        View view = this.curtainTimeItemView;
        if (view == null) {
            C1346t.w("curtainTimeItemView");
            view = null;
        }
        bVar.g(view);
        Bitmap bitmapC = this.iconGenerator.c();
        C1346t.e(bitmapC, "makeIcon(...)");
        return new TdrMarkerIcon(bitmapC, a.CURTAIN_TIME);
    }

    private final TdrMarkerIcon q(TdrClusterItem item, boolean selected, int iconResId, int snapPhotoIconResId, boolean isDetail) {
        int iH;
        int selectedIconRes;
        if (selected) {
            selectedIconRes = (!isDetail && item.getIsSnapPhoto()) ? R.drawable.icon_disney_photo_02 : item.getSelectedIconRes();
            iH = N.h(item.getMapItem().K6());
        } else {
            if (isDetail) {
                iconResId = item.getIconRes();
            } else if (item.getIsSnapPhoto()) {
                iconResId = snapPhotoIconResId;
            }
            iH = R.drawable.mappin_small_default_wi;
            selectedIconRes = iconResId;
        }
        H().setImageResource(iH);
        G().setImageResource(selectedIconRes);
        D6.b bVar = this.iconGenerator;
        View view = this.facilityIconItemView;
        if (view == null) {
            C1346t.w("facilityIconItemView");
            view = null;
        }
        bVar.g(view);
        Bitmap bitmapC = this.iconGenerator.c();
        C1346t.e(bitmapC, "makeIcon(...)");
        return new TdrMarkerIcon(bitmapC, a.FACILITY_SYMBOL);
    }

    private final TdrMarkerIcon r(TdrClusterItem item, boolean selected, boolean isDetail) {
        return q(item, selected, item.getIconRes(), R.drawable.icon_disney_photo_01, isDetail);
    }

    static /* synthetic */ TdrMarkerIcon s(F f, TdrClusterItem tdrClusterItem, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        return f.r(tdrClusterItem, z, z2);
    }

    private final TdrMarkerIcon t(TdrClusterItem item, boolean selected, int iconResId, boolean isDetail) {
        return q(item, selected, iconResId, R.drawable.icon_24_online_photo_steel_gray, isDetail);
    }

    static /* synthetic */ TdrMarkerIcon u(F f, TdrClusterItem tdrClusterItem, boolean z, int i, boolean z2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        return f.t(tdrClusterItem, z, i, z2);
    }

    private final TdrMarkerIcon v(TdrClusterItem item, boolean selected, P7.c mapItem, int iconResId) {
        return y(item, selected, mapItem, iconResId, R.drawable.icon_24_online_photo_steel_gray);
    }

    private final TdrMarkerIcon w(TdrClusterItem item, P7.e reservation, boolean selected) throws IOException {
        Z zU0;
        byte[] bArrZm;
        int iA = selected ? N.a(item.getMapItem().K6()) : R.drawable.mappin_big_default;
        String strR = C1911O0.r(reservation, this.context);
        int iD = selected ? R.color.w1 : N.d(item.getMapItem().K6());
        TextView textViewK = K();
        C1346t.e(textViewK, "<get-reservationStartTime>(...)");
        d1.d(textViewK, iD);
        View view = null;
        if (Ua.s.i0(strR)) {
            strR = null;
        }
        if (strR != null) {
            TextView textViewK2 = K();
            C1346t.e(textViewK2, "<get-reservationStartTime>(...)");
            textViewK2.setVisibility(0);
            K().setText(this.context.getString(R.string.label_from, strR));
        } else {
            K().setText("");
        }
        J().setImageResource(iA);
        io.realm.M mC = z0.a.c();
        try {
            AvatarImageRealmObject avatarImageRealmObject = (AvatarImageRealmObject) mC.x1(AvatarImageRealmObject.class).x();
            if (avatarImageRealmObject != null) {
                zU0 = mC.U0(avatarImageRealmObject);
                p079za.G g = p079za.G.a;
            } else {
                zU0 = null;
            }
            Ia.b.a(mC, null);
            AvatarImageRealmObject avatarImageRealmObject2 = (AvatarImageRealmObject) zU0;
            if (avatarImageRealmObject2 == null || (bArrZm = avatarImageRealmObject2.Zm()) == null) {
                E().setImageResource(R.drawable.img_no_avatar_01);
            } else {
                E().setImageBitmap(BitmapFactory.decodeByteArray(bArrZm, 0, bArrZm.length));
            }
            D6.b bVar = this.iconGenerator;
            View view2 = this.reservationItemView;
            if (view2 == null) {
                C1346t.w("reservationItemView");
            } else {
                view = view2;
            }
            bVar.g(view);
            Bitmap bitmapC = this.iconGenerator.c();
            C1346t.e(bitmapC, "makeIcon(...)");
            return new TdrMarkerIcon(bitmapC, a.RESERVATION);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    private final TdrMarkerIcon x(TdrClusterItem item, boolean selected, P7.c mapItem) {
        return y(item, selected, mapItem, item.getIconRes(), R.drawable.icon_disney_photo_01);
    }

    private final TdrMarkerIcon y(TdrClusterItem item, boolean selected, P7.c mapItem, int iconResId, int snapPhotoIconResId) {
        p079za.q qVarA;
        if (!(mapItem instanceof AttractionV2) && !(mapItem instanceof Entertainment) && !(mapItem instanceof Greeting) && !(mapItem instanceof Restaurant) && !(mapItem instanceof Shop)) {
            qVarA = selected ? p079za.w.a(0, Integer.valueOf(N.h(item.getMapItem().K6()))) : p079za.w.a(0, Integer.valueOf(R.drawable.mappin_small_default_wi));
        } else if (selected) {
            qVarA = item.getIsSnapPhoto() ? p079za.w.a(Integer.valueOf(R.drawable.icon_disney_photo_02), Integer.valueOf(N.h(item.getMapItem().K6()))) : p079za.w.a(Integer.valueOf(item.getSelectedIconRes()), Integer.valueOf(N.h(item.getMapItem().K6())));
        } else {
            qVarA = item.getIsSnapPhoto() ? p079za.w.a(Integer.valueOf(snapPhotoIconResId), Integer.valueOf(R.drawable.mappin_small_default_wi)) : p079za.w.a(Integer.valueOf(iconResId), Integer.valueOf(R.drawable.mappin_small_default_wi));
        }
        int iIntValue = ((Number) qVarA.a()).intValue();
        H().setImageResource(((Number) qVarA.b()).intValue());
        G().setImageResource(iIntValue);
        L().setImageResource(R.drawable.mappin_small_icon_wi);
        D6.b bVar = this.iconGenerator;
        View view = this.facilityIconItemView;
        if (view == null) {
            C1346t.w("facilityIconItemView");
            view = null;
        }
        bVar.g(view);
        Bitmap bitmapC = this.iconGenerator.c();
        C1346t.e(bitmapC, "makeIcon(...)");
        return new TdrMarkerIcon(bitmapC, a.PRIORITY_PASS);
    }

    private final TdrMarkerIcon z(TdrClusterItem item, String standbyTime, String minWait, float textSize, boolean selected) {
        int iA = selected ? N.a(item.getMapItem().K6()) : R.drawable.mappin_big_default;
        int i = selected ? R.color.w1 : R.color.b4;
        TextView textViewM = M();
        C1346t.e(textViewM, "<get-standbyTime>(...)");
        d1.d(textViewM, i);
        TextView textViewI = I();
        C1346t.e(textViewI, "<get-minWait>(...)");
        d1.d(textViewI, i);
        M().setText(standbyTime);
        I().setText(minWait);
        M().setTextSize(1, textSize);
        N().setImageResource(iA);
        D6.b bVar = this.iconGenerator;
        View view = this.standbyTimeItemView;
        if (view == null) {
            C1346t.w("standbyTimeItemView");
            view = null;
        }
        bVar.g(view);
        Bitmap bitmapC = this.iconGenerator.c();
        C1346t.e(bitmapC, "makeIcon(...)");
        return new TdrMarkerIcon(bitmapC, a.STANDBY_TIME);
    }

    public final TdrMarkerIcon m(w6.a<TdrClusterItem> cluster, O7.N parkType, boolean selected) {
        C1346t.f(cluster, "cluster");
        this.clusterView.setBackgroundResource((!selected || parkType == null) ? R.drawable.mappin_clustered_default : N.c(parkType));
        TextView textView = (TextView) this.clusterView.findViewById(R.id.cluster_number);
        int i = selected ? R.color.w1 : R.color.b4;
        C1346t.c(textView);
        d1.d(textView, i);
        textView.setText(String.valueOf(cluster.d()));
        this.iconGenerator.g(this.clusterView);
        Bitmap bitmapC = this.iconGenerator.c();
        C1346t.e(bitmapC, "makeIcon(...)");
        return new TdrMarkerIcon(bitmapC, a.CLUSTER);
    }

    /* JADX WARN: Code duplicated, block: B:174:0x038a  */
    public final TdrMarkerIcon n(TdrClusterItem item, boolean selected) throws IOException {
        boolean z;
        Z zU0;
        byte[] bArrZm;
        C1346t.f(item, "item");
        AttractionV2 mapItem = item.getMapItem();
        Date date = new Date();
        L().setImageResource(0);
        if (mapItem instanceof AttractionV2) {
            AttractionV2 attractionV2 = mapItem;
            AbstractC1089b abstractC1089bB = C1088a.INSTANCE.b(item.getOpenState(), attractionV2, date);
            if (abstractC1089bB instanceof AbstractC1089b.CurtainTime) {
                return o(item, ((AbstractC1089b.CurtainTime) abstractC1089bB).getOperating().fn(), selected);
            }
            if (abstractC1089bB instanceof AbstractC1089b.StandbyTime) {
                return A(this, item, String.valueOf(((AbstractC1089b.StandbyTime) abstractC1089bB).getValidStandbyTime()), null, 22.0f, selected, 4, null);
            }
            if (C1346t.a(abstractC1089bB, AbstractC1089b.e.a)) {
                return s(this, item, selected, false, 4, null);
            }
            if (C1346t.a(abstractC1089bB, AbstractC1089b.f.a)) {
                return x(item, selected, mapItem);
            }
            if (C1346t.a(abstractC1089bB, AbstractC1089b.C0090b.a)) {
                return u(this, item, selected, attractionV2.fn(), false, 8, null);
            }
            if (C1346t.a(abstractC1089bB, AbstractC1089b.c.a)) {
                return v(item, selected, mapItem, attractionV2.fn());
            }
            throw new NoWhenBranchMatchedException();
        }
        if (mapItem instanceof Entertainment) {
            Entertainment entertainment = (Entertainment) mapItem;
            AbstractC1091d abstractC1091dC = C1090c.INSTANCE.c(item.getOpenState(), entertainment, date);
            if (C1346t.a(abstractC1091dC, AbstractC1091d.c.a)) {
                return s(this, item, selected, false, 4, null);
            }
            if (C1346t.a(abstractC1091dC, AbstractC1091d.C0091d.a)) {
                return x(item, selected, mapItem);
            }
            if (abstractC1091dC instanceof AbstractC1091d.CurtainTime) {
                return o(item, ((AbstractC1091d.CurtainTime) abstractC1091dC).getOperating().in(), selected);
            }
            if (C1346t.a(abstractC1091dC, AbstractC1091d.b.a)) {
                return u(this, item, selected, entertainment.fn(), false, 8, null);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (mapItem instanceof Greeting) {
            Greeting greeting = (Greeting) mapItem;
            AbstractC1093f abstractC1093fB = C1092e.INSTANCE.b(item.getOpenState(), greeting, date);
            if (abstractC1093fB instanceof AbstractC1093f.CurtainTime) {
                return o(item, ((AbstractC1093f.CurtainTime) abstractC1093fB).getOperating().fn(), selected);
            }
            if (abstractC1093fB instanceof AbstractC1093f.StandbyTime) {
                return A(this, item, String.valueOf(((AbstractC1093f.StandbyTime) abstractC1093fB).getValidStandbyTime()), null, 22.0f, selected, 4, null);
            }
            if (C1346t.a(abstractC1093fB, AbstractC1093f.e.a)) {
                return s(this, item, selected, false, 4, null);
            }
            if (C1346t.a(abstractC1093fB, AbstractC1093f.C0093f.a)) {
                return x(item, selected, mapItem);
            }
            if (C1346t.a(abstractC1093fB, AbstractC1093f.b.a)) {
                return u(this, item, selected, greeting.dn(), false, 8, null);
            }
            if (C1346t.a(abstractC1093fB, AbstractC1093f.c.a)) {
                return v(item, selected, mapItem, greeting.dn());
            }
            throw new NoWhenBranchMatchedException();
        }
        if (mapItem instanceof Restaurant) {
            Restaurant restaurant = (Restaurant) mapItem;
            AbstractC1095h abstractC1095hC = C1094g.INSTANCE.c(item.getOpenState(), restaurant, date);
            if (abstractC1095hC instanceof AbstractC1095h.CurtainTime) {
                return o(item, ((AbstractC1095h.CurtainTime) abstractC1095hC).getOperating().fn(), selected);
            }
            if (!(abstractC1095hC instanceof AbstractC1095h.StandbyTime)) {
                if (C1346t.a(abstractC1095hC, AbstractC1095h.e.a)) {
                    return s(this, item, selected, false, 4, null);
                }
                if (C1346t.a(abstractC1095hC, AbstractC1095h.f.a)) {
                    return x(item, selected, mapItem);
                }
                if (C1346t.a(abstractC1095hC, AbstractC1095h.b.a)) {
                    return u(this, item, selected, restaurant.en(), false, 8, null);
                }
                if (C1346t.a(abstractC1095hC, AbstractC1095h.c.a)) {
                    return v(item, selected, mapItem, restaurant.en());
                }
                throw new NoWhenBranchMatchedException();
            }
            AbstractC1095h.StandbyTime standbyTime = (AbstractC1095h.StandbyTime) abstractC1095hC;
            if (standbyTime.getStandbyTimeMin() != null && standbyTime.getStandbyTimeMax() != null) {
                if (C1346t.a(standbyTime.getStandbyTimeMin(), standbyTime.getStandbyTimeMax())) {
                    return A(this, item, standbyTime.getStandbyTimeMin().toString(), null, 22.0f, selected, 4, null);
                }
                String string = this.context.getString(R.string.label_from_to_d, standbyTime.getStandbyTimeMin(), standbyTime.getStandbyTimeMax());
                C1346t.e(string, "getString(...)");
                return A(this, item, string, null, 0.0f, selected, 12, null);
            }
            if (standbyTime.getStandbyTimeMin() != null) {
                String string2 = standbyTime.getStandbyTimeMin().toString();
                String string3 = this.context.getString(R.string.label_min_wait_more_than);
                C1346t.e(string3, "getString(...)");
                return z(item, string2, string3, 22.0f, selected);
            }
            if (standbyTime.getStandbyTimeMax() == null) {
                return s(this, item, selected, false, 4, null);
            }
            String string4 = this.context.getString(R.string.label_to_d, standbyTime.getStandbyTimeMax());
            C1346t.e(string4, "getString(...)");
            return A(this, item, string4, null, 0.0f, selected, 12, null);
        }
        if (mapItem instanceof Shop) {
            Shop shop = (Shop) mapItem;
            j jVarB = i.INSTANCE.b(item.getOpenState(), shop, date);
            if (jVarB instanceof j.CurtainTime) {
                return o(item, ((j.CurtainTime) jVarB).getOperating().fn(), selected);
            }
            if (jVarB instanceof j.StandbyTime) {
                return A(this, item, String.valueOf(((j.StandbyTime) jVarB).getValidStandbyTime()), null, 22.0f, selected, 4, null);
            }
            if (C1346t.a(jVarB, j.e.a)) {
                return s(this, item, selected, false, 4, null);
            }
            if (C1346t.a(jVarB, j.f.a)) {
                return x(item, selected, mapItem);
            }
            if (C1346t.a(jVarB, j.b.a)) {
                return u(this, item, selected, shop.en(), false, 8, null);
            }
            if (C1346t.a(jVarB, j.c.a)) {
                return v(item, selected, mapItem, shop.en());
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!(mapItem instanceof U7.c)) {
            if (!(mapItem instanceof SnapPhoto)) {
                return mapItem instanceof P7.e ? w(item, (P7.e) mapItem, selected) : s(this, item, selected, false, 4, null);
            }
            SnapPhoto snapPhoto = (SnapPhoto) mapItem;
            l lVarB = k.INSTANCE.b(item.getOpenState(), snapPhoto, date);
            if (lVarB instanceof l.CurtainTime) {
                return o(item, ((l.CurtainTime) lVarB).getOperating().dn(), selected);
            }
            if (lVarB instanceof l.StandbyTime) {
                return A(this, item, String.valueOf(((l.StandbyTime) lVarB).getValidStandbyTime()), null, 22.0f, selected, 4, null);
            }
            if (C1346t.a(lVarB, l.d.a)) {
                return s(this, item, selected, false, 4, null);
            }
            if (C1346t.a(lVarB, l.b.a)) {
                return u(this, item, selected, snapPhoto.cn(), false, 8, null);
            }
            throw new NoWhenBranchMatchedException();
        }
        U7.o oVar = (U7.c) mapItem;
        int iA = selected ? N.a(item.getMapItem().K6()) : R.drawable.mappin_big_default;
        if ((oVar instanceof U7.q) || (oVar instanceof h8.f)) {
            z = true;
        } else {
            if (oVar instanceof U7.o) {
                U7.o oVar2 = oVar;
                if (oVar2.b() == O7.p.d || oVar2.b() == O7.p.j || oVar2.b() == O7.p.e || oVar2.b() == O7.p.f) {
                    z = true;
                }
            }
            z = false;
        }
        String strR = C1911O0.r(oVar, this.context);
        int iD = selected ? R.color.w1 : N.d(item.getMapItem().K6());
        TextView textViewK = K();
        C1346t.e(textViewK, "<get-reservationStartTime>(...)");
        d1.d(textViewK, iD);
        TextView textViewK2 = K();
        C1346t.e(textViewK2, "<get-reservationStartTime>(...)");
        textViewK2.setVisibility(0);
        TextView textViewK3 = K();
        if (z) {
            strR = this.context.getString(R.string.label_from, strR);
        }
        textViewK3.setText(strR);
        J().setImageResource(iA);
        io.realm.M mC = z0.a.c();
        try {
            AvatarImageRealmObject avatarImageRealmObject = (AvatarImageRealmObject) mC.x1(AvatarImageRealmObject.class).x();
            View view = null;
            if (avatarImageRealmObject != null) {
                zU0 = mC.U0(avatarImageRealmObject);
                p079za.G g = p079za.G.a;
            } else {
                zU0 = null;
            }
            Ia.b.a(mC, null);
            AvatarImageRealmObject avatarImageRealmObject2 = (AvatarImageRealmObject) zU0;
            if (avatarImageRealmObject2 == null || (bArrZm = avatarImageRealmObject2.Zm()) == null) {
                E().setImageResource(R.drawable.img_no_avatar_01);
            } else {
                E().setImageBitmap(BitmapFactory.decodeByteArray(bArrZm, 0, bArrZm.length));
            }
            D6.b bVar = this.iconGenerator;
            View view2 = this.reservationItemView;
            if (view2 == null) {
                C1346t.w("reservationItemView");
            } else {
                view = view2;
            }
            bVar.g(view);
            Bitmap bitmapC = this.iconGenerator.c();
            C1346t.e(bitmapC, "makeIcon(...)");
            return new TdrMarkerIcon(bitmapC, a.RESERVATION);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final TdrMarkerIcon p(TdrClusterItem item, boolean selected) {
        C1346t.f(item, "item");
        return r(item, selected, true);
    }
}
