package jp.tokyodisneyresort.portalapp.ui.main.map.parkselect;

import Ka.l;
import O7.N;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.ParkSelectImageView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: ParkSelectImageView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR.\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/ParkSelectImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function1;", "LO7/N;", "Lza/G;", "d", "LKa/l;", "getOnParkSelectListener", "()LKa/l;", "setOnParkSelectListener", "(LKa/l;)V", "onParkSelectListener", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ParkSelectImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private l<? super N, G> onParkSelectListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ParkSelectImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(ParkSelectImageView parkSelectImageView, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (motionEvent.getX() < view.getWidth() / 2.0f) {
                parkSelectImageView.onParkSelectListener.invoke(N.c);
            } else {
                parkSelectImageView.onParkSelectListener.invoke(N.b);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f(N it) {
        C1346t.f(it, "it");
        return G.a;
    }

    public final l<N, G> getOnParkSelectListener() {
        return this.onParkSelectListener;
    }

    public final void setOnParkSelectListener(l<? super N, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onParkSelectListener = lVar;
    }

    public /* synthetic */ ParkSelectImageView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ParkSelectImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.onParkSelectListener = new l() { // from class: t9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkSelectImageView.f((N) obj);
            }
        };
        setOnTouchListener(new View.OnTouchListener() { // from class: t9.g
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ParkSelectImageView.e(this.a, view, motionEvent);
            }
        });
    }
}
