package jp.tokyodisneyresort.portalapp.ui.main.map.parkselect;

import Ka.l;
import L7.N;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.ParkSelectImageView;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: ParkSelectImageView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR.\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/ParkSelectImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function1;", "LL7/N;", "Lza/G;", "d", "LKa/l;", "getOnParkSelectListener", "()LKa/l;", "setOnParkSelectListener", "(LKa/l;)V", "onParkSelectListener", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ParkSelectImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private l<? super N, G> onParkSelectListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ParkSelectImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(ParkSelectImageView parkSelectImageView, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (motionEvent.getX() < view.getWidth() / 2.0f) {
                parkSelectImageView.onParkSelectListener.invoke(N.TDS);
            } else {
                parkSelectImageView.onParkSelectListener.invoke(N.TDL);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f(N it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    public final l<N, G> getOnParkSelectListener() {
        return this.onParkSelectListener;
    }

    public final void setOnParkSelectListener(l<? super N, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onParkSelectListener = lVar;
    }

    public /* synthetic */ ParkSelectImageView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParkSelectImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.onParkSelectListener = new l() { // from class: s9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkSelectImageView.f((N) obj);
            }
        };
        setOnTouchListener(new View.OnTouchListener() { // from class: s9.g
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ParkSelectImageView.e(this.f51587a, view, motionEvent);
            }
        });
    }
}
