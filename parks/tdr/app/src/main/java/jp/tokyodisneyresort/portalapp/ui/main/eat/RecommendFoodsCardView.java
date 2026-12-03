package jp.tokyodisneyresort.portalapp.ui.main.eat;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.z2;

/* JADX INFO: compiled from: RecommendFoodsCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/eat/RecommendFoodsCardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Ljp/tokyodisneyresort/portalapp/ui/main/eat/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "recommendFoodsInfo", "Lza/G;", "setData", "(Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;)V", "Lx7/z2;", "y", "Lx7/z2;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class RecommendFoodsCardView extends ConstraintLayout implements a {

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final z2 binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecommendFoodsCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    public void G(z2 z2Var, RecommendFoodsInfo recommendFoodsInfo) {
        a.C0124a.a(this, z2Var, recommendFoodsInfo);
    }

    public final void setData(RecommendFoodsInfo recommendFoodsInfo) {
        C1346t.f(recommendFoodsInfo, "recommendFoodsInfo");
        G(this.binding, recommendFoodsInfo);
    }

    public void setListCardWidth(z2 z2Var) {
        a.C0124a.b(this, z2Var);
    }

    public void setSingleCardWidth(z2 z2Var) {
        a.C0124a.c(this, z2Var);
    }

    public /* synthetic */ RecommendFoodsCardView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecommendFoodsCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        z2 z2VarD = z2.D(LayoutInflater.from(context), this, true);
        C1346t.e(z2VarD, "inflate(...)");
        this.binding = z2VarD;
        setSingleCardWidth(z2VarD);
    }
}
