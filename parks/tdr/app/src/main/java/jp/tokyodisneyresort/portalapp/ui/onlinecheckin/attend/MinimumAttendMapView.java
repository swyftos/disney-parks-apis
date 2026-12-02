package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.MinimumAttendMapView;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.k;

/* JADX INFO: compiled from: MinimumAttendMapView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/MinimumAttendMapView;", "Landroid/widget/HorizontalScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "l", "t", "oldl", "oldt", "Lza/G;", "onScrollChanged", "(IIII)V", "Landroid/widget/ImageView;", "a", "Lza/k;", "getHotelMap", "()Landroid/widget/ImageView;", "hotelMap", "b", "Ljava/lang/Integer;", "getEndScrollPoint", "()Ljava/lang/Integer;", "setEndScrollPoint", "(Ljava/lang/Integer;)V", "endScrollPoint", "Lkotlin/Function0;", "c", "LKa/a;", "getOnScrollEndListener", "()LKa/a;", "setOnScrollEndListener", "(LKa/a;)V", "onScrollEndListener", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class MinimumAttendMapView extends HorizontalScrollView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final k hotelMap;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Integer endScrollPoint;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Ka.a<G> onScrollEndListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MinimumAttendMapView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b() {
        return G.a;
    }

    public final Integer getEndScrollPoint() {
        return this.endScrollPoint;
    }

    public final ImageView getHotelMap() {
        return (ImageView) this.hotelMap.getValue();
    }

    public final Ka.a<G> getOnScrollEndListener() {
        return this.onScrollEndListener;
    }

    @Override // android.view.View
    protected void onScrollChanged(int l, int t, int oldl, int oldt) {
        super.onScrollChanged(l, t, oldl, oldt);
        if (this.endScrollPoint != null) {
            this.onScrollEndListener.invoke();
            this.endScrollPoint = null;
        }
    }

    public final void setEndScrollPoint(Integer num) {
        this.endScrollPoint = num;
    }

    public final void setOnScrollEndListener(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onScrollEndListener = aVar;
    }

    public /* synthetic */ MinimumAttendMapView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.style.ScrollBarNone : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MinimumAttendMapView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.hotelMap = C1287j.e(this, R.id.image_hotel_map);
        this.onScrollEndListener = new Ka.a() { // from class: E9.p
            @Override // Ka.a
            public final Object invoke() {
                return MinimumAttendMapView.b();
            }
        };
        View.inflate(context, R.layout.custom_minimum_attend_map, this);
    }
}
