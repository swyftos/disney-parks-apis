package p015fa;

import T7.h;
import U7.C1952v;
import U7.P0;
import U7.a1;
import U7.d1;
import U7.q1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import g8.a;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import x7.T7;

/* JADX INFO: compiled from: SnapPhotoListItemView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R*\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lfa/k;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;", "snapPhoto", "Lg8/a;", "openState", "Lza/G;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;Lg8/a;)V", "Lx7/T7;", "a", "Lx7/T7;", "binding", "", "value", "Z", "isShowDivider", "()Z", "setShowDivider", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class k extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private T7 binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean isShowDivider;

    public /* synthetic */ k(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(k kVar, SnapPhoto snapPhoto, View view) {
        DetailActivity.Companion companion = DetailActivity.INSTANCE;
        Context context = kVar.getContext();
        C1346t.e(context, "getContext(...)");
        q1.v(kVar, DetailActivity.Companion.b(companion, context, snapPhoto.getId(), h.h, false, null, false, false, n.e.b, 120, null));
    }

    public final void b(final SnapPhoto snapPhoto, a openState) {
        C1346t.f(snapPhoto, "snapPhoto");
        C1346t.f(openState, "openState");
        boolean zM = C1952v.m(snapPhoto, openState);
        this.binding.x.J(snapPhoto.mh(), snapPhoto.K6(), C1952v.i(snapPhoto));
        this.binding.A.setText(snapPhoto.getName());
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        String strL = a1.l(snapPhoto, context, zM);
        TextView snapPhotoStatus = this.binding.y;
        C1346t.e(snapPhotoStatus, "snapPhotoStatus");
        d1.j(snapPhotoStatus, strL);
        TextView status = this.binding.z;
        C1346t.e(status, "status");
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        d1.j(status, a1.f(snapPhoto, context2, zM, null, 4, null));
        setOnClickListener(new View.OnClickListener() { // from class: fa.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                k.c(this.a, snapPhoto, view);
            }
        });
    }

    public final void setShowDivider(boolean z) {
        if (this.isShowDivider == z) {
            return;
        }
        this.isShowDivider = z;
        if (z) {
            this.binding.w.setBackgroundResource(R.drawable.divider_line);
            return;
        }
        ConstraintLayout constraintLayout = this.binding.w;
        int i = R.color.w1;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        constraintLayout.setBackgroundColor(P0.a(i, context));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.isShowDivider = true;
        this.binding = f.e(LayoutInflater.from(context), R.layout.list_item_snapphoto, this, true);
    }
}
