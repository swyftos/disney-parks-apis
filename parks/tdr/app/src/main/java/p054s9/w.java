package p054s9;

import T7.h;
import U7.C1952v;
import U7.a1;
import U7.d1;
import U7.q1;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.b;
import androidx.databinding.f;
import g8.a;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import m0.d;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import x7.T6;

/* JADX INFO: compiled from: SnapPhotoCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Ls9/w;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;", "snapPhoto", "Lg8/a;", "openState", "Lza/G;", "H", "(Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;Lg8/a;)V", "Lx7/T6;", "y", "Lx7/T6;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class w extends ConstraintLayout {

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final T6 binding;

    public /* synthetic */ w(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void I(w wVar, SnapPhoto snapPhoto, View view) {
        Context context = wVar.getContext();
        C1346t.d(context, "null cannot be cast to non-null type android.app.Activity");
        b bVarA = b.a((Activity) context, new d[]{new d(wVar.binding.x.getIconContainer(), "image")});
        C1346t.e(bVarA, "makeSceneTransitionAnimation(...)");
        DetailActivity.Companion companion = DetailActivity.INSTANCE;
        Context context2 = wVar.getContext();
        C1346t.e(context2, "getContext(...)");
        q1.z(wVar, DetailActivity.Companion.b(companion, context2, snapPhoto.getId(), h.h, true, null, false, false, new n.None(0, 1, null), 112, null), bVarA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H(final SnapPhoto snapPhoto, a openState) {
        C1346t.f(snapPhoto, "snapPhoto");
        C1346t.f(openState, "openState");
        boolean zM = C1952v.m(snapPhoto, openState);
        T6 t6 = this.binding;
        t6.x.J(snapPhoto.mh(), snapPhoto.K6(), C1952v.i(snapPhoto));
        t6.A.setText(snapPhoto.getName());
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        String strL = a1.l(snapPhoto, context, zM);
        TextView snappphotoStatus = t6.y;
        C1346t.e(snappphotoStatus, "snappphotoStatus");
        d1.j(snappphotoStatus, strL);
        TextView status = t6.z;
        C1346t.e(status, "status");
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        d1.j(status, a1.f(snapPhoto, context2, zM, null, 4, null));
        setOnClickListener(new View.OnClickListener() { // from class: s9.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w.I(this.a, snapPhoto, view);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public w(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.binding = f.e(LayoutInflater.from(context), R.layout.list_item_card_snapphoto, this, true);
    }
}
