package jp.tokyodisneyresort.portalapp.ui.main.buy;

import L7.RecommendGoodsInfo;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.B2;

/* JADX INFO: compiled from: RecommendGoodsCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/buy/RecommendGoodsCardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Ljp/tokyodisneyresort/portalapp/ui/main/buy/b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LL7/o0;", "recommendGoodsInfo", "Lza/G;", "setData", "(LL7/o0;)V", "Lt7/B2;", "y", "Lt7/B2;", "binding", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecommendGoodsCardView extends ConstraintLayout implements b {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final B2 binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecommendGoodsCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    public void H(B2 b10, RecommendGoodsInfo recommendGoodsInfo) {
        b.a.a(this, b10, recommendGoodsInfo);
    }

    public final void setData(RecommendGoodsInfo recommendGoodsInfo) {
        C4448t.f(recommendGoodsInfo, "recommendGoodsInfo");
        H(this.binding, recommendGoodsInfo);
    }

    public void setListCardWidth(B2 b10) {
        b.a.b(this, b10);
    }

    public void setSingleCardWidth(B2 b10) {
        b.a.c(this, b10);
    }

    public /* synthetic */ RecommendGoodsCardView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendGoodsCardView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        B2 b2D = B2.D(LayoutInflater.from(context), this, true);
        C4448t.e(b2D, "inflate(...)");
        this.binding = b2D;
        setSingleCardWidth(b2D);
    }
}
