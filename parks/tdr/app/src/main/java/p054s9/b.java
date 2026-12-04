package p054s9;

import T7.h;
import U7.C1917c;
import U7.C1952v;
import U7.P0;
import U7.d1;
import U7.q1;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import g8.a;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import m0.d;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import x7.P6;

/* JADX INFO: compiled from: AttractionCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Ls9/b;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "attraction", "Lg8/a;", "openState", "", "isSnapPhoto", "Lza/G;", "H", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Lg8/a;Z)V", "Lx7/P6;", "y", "Lx7/P6;", "getBinding", "()Lx7/P6;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b extends ConstraintLayout {

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final P6 binding;

    public /* synthetic */ b(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void I(b bVar, AttractionV2 attractionV2, boolean z, View view) {
        Context context = bVar.getContext();
        C1346t.d(context, "null cannot be cast to non-null type android.app.Activity");
        androidx.core.app.b bVarA = androidx.core.app.b.a((Activity) context, new d[]{new d(bVar.binding.y.getIconContainer(), "image")});
        C1346t.e(bVarA, "makeSceneTransitionAnimation(...)");
        DetailActivity.Companion companion = DetailActivity.INSTANCE;
        Context context2 = bVar.getContext();
        C1346t.e(context2, "getContext(...)");
        q1.y(bVar, DetailActivity.Companion.b(companion, context2, attractionV2.getId(), h.b, z, null, false, false, new n.None(0, 1, null), 112, null), 1025, bVarA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H(final AttractionV2 attraction, a openState, final boolean isSnapPhoto) {
        C1346t.f(attraction, "attraction");
        C1346t.f(openState, "openState");
        boolean zM = C1952v.m(attraction, openState);
        this.binding.y.J(attraction.mh(), attraction.K6(), C1952v.i(attraction));
        this.binding.D.setText(attraction.getName());
        TextView textView = this.binding.C;
        if (isSnapPhoto) {
            textView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_photo_spot_03, 0, 0, 0);
            int i = R.dimen.size_4_dp;
            Context context = textView.getContext();
            C1346t.e(context, "getContext(...)");
            textView.setCompoundDrawablePadding(P0.c(i, context));
            C1346t.c(textView);
            Context context2 = textView.getContext();
            C1346t.e(context2, "getContext(...)");
            d1.j(textView, C1917c.w(attraction, context2, zM));
        } else {
            Context context3 = textView.getContext();
            C1346t.e(context3, "getContext(...)");
            textView.setText(C1917c.x(attraction, context3, zM));
            textView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_sbp_orange, 0, 0, 0);
            CharSequence text = textView.getText();
            C1346t.e(text, "getText(...)");
            if (text.length() > 0) {
                int i2 = R.dimen.size_4_dp;
                Context context4 = textView.getContext();
                C1346t.e(context4, "getContext(...)");
                textView.setCompoundDrawablePadding(P0.c(i2, context4));
            }
            C1346t.c(textView);
            textView.setVisibility(attraction.nn() ? 0 : 8);
        }
        TextView textView2 = this.binding.A;
        Context context5 = textView2.getContext();
        C1346t.e(context5, "getContext(...)");
        textView2.setText(C1917c.s(attraction, context5, zM));
        textView2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_dpa_orange, 0, 0, 0);
        CharSequence text2 = textView2.getText();
        C1346t.e(text2, "getText(...)");
        if (text2.length() > 0) {
            int i3 = R.dimen.size_4_dp;
            Context context6 = textView2.getContext();
            C1346t.e(context6, "getContext(...)");
            textView2.setCompoundDrawablePadding(P0.c(i3, context6));
        }
        C1346t.c(textView2);
        textView2.setVisibility(!isSnapPhoto && attraction.jn() ? 0 : 8);
        TextView textView3 = this.binding.B;
        Context context7 = textView3.getContext();
        C1346t.e(context7, "getContext(...)");
        textView3.setText(C1917c.t(attraction, context7, zM));
        textView3.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_pp_orange, 0, 0, 0);
        CharSequence text3 = textView3.getText();
        C1346t.e(text3, "getText(...)");
        if (text3.length() > 0) {
            int i4 = R.dimen.size_4_dp;
            Context context8 = textView3.getContext();
            C1346t.e(context8, "getContext(...)");
            textView3.setCompoundDrawablePadding(P0.c(i4, context8));
        }
        C1346t.c(textView3);
        textView3.setVisibility(!isSnapPhoto && attraction.kn() ? 0 : 8);
        TextView operation = this.binding.z;
        C1346t.e(operation, "operation");
        operation.setVisibility(8);
        if (zM) {
            Context context9 = getContext();
            C1346t.e(context9, "getContext(...)");
            String strI = C1917c.i(attraction, context9);
            if (strI == null) {
                strI = C1917c.k(attraction, true, null, 2, null);
            }
            TextView operation2 = this.binding.z;
            C1346t.e(operation2, "operation");
            d1.j(operation2, strI);
        }
        setOnClickListener(new View.OnClickListener() { // from class: s9.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.I(this.a, attraction, isSnapPhoto, view);
            }
        });
    }

    public final P6 getBinding() {
        return this.binding;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        P6 p6D = P6.D(LayoutInflater.from(context), this, true);
        C1346t.e(p6D, "inflate(...)");
        this.binding = p6D;
    }
}
