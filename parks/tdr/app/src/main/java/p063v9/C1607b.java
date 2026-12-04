package p063v9;

import T7.h;
import U7.C1917c;
import U7.C1952v;
import U7.P0;
import U7.d1;
import U7.q1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import g8.a;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import x7.J6;

/* JADX INFO: renamed from: v9.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AttractionListItemView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R*\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lv9/b;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "attraction", "Lg8/a;", "openState", "statusMaxLinesIntRes", "", "isPhotoSnap", "Lza/G;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Lg8/a;IZ)V", "Lx7/J6;", "a", "Lx7/J6;", "getBinding", "()Lx7/J6;", "binding", "value", "Z", "isShowDivider", "()Z", "setShowDivider", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1607b extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final J6 binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean isShowDivider;

    public /* synthetic */ C1607b(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static /* synthetic */ void c(C1607b c1607b, AttractionV2 attractionV2, a aVar, int i, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        c1607b.b(attractionV2, aVar, i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(C1607b c1607b, AttractionV2 attractionV2, boolean z, View view) {
        DetailActivity.Companion companion = DetailActivity.INSTANCE;
        Context context = c1607b.getContext();
        C1346t.e(context, "getContext(...)");
        q1.w(c1607b, DetailActivity.Companion.b(companion, context, attractionV2.getId(), h.b, z, null, false, false, n.e.b, 112, null), 1025);
    }

    public final void b(final AttractionV2 attraction, a openState, int statusMaxLinesIntRes, final boolean isPhotoSnap) {
        C1346t.f(attraction, "attraction");
        C1346t.f(openState, "openState");
        boolean zM = C1952v.m(attraction, openState);
        this.binding.x.J(attraction.mh(), attraction.K6(), C1952v.i(attraction));
        this.binding.C.setText(attraction.getName());
        TextView textView = this.binding.B;
        if (isPhotoSnap) {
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
        TextView textView2 = this.binding.z;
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
        textView2.setVisibility(!isPhotoSnap && attraction.jn() ? 0 : 8);
        TextView textView3 = this.binding.A;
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
        textView3.setVisibility(!isPhotoSnap && attraction.kn() ? 0 : 8);
        TextView operation = this.binding.y;
        C1346t.e(operation, "operation");
        operation.setVisibility(8);
        if (zM) {
            Context context9 = getContext();
            C1346t.e(context9, "getContext(...)");
            String strI = C1917c.i(attraction, context9);
            if (strI != null) {
                TextView operation2 = this.binding.y;
                C1346t.e(operation2, "operation");
                d1.j(operation2, strI);
                this.binding.y.setMaxLines(Integer.MAX_VALUE);
            } else {
                TextView operation3 = this.binding.y;
                C1346t.e(operation3, "operation");
                d1.j(operation3, C1917c.k(attraction, true, null, 2, null));
                this.binding.y.setMaxLines(getResources().getInteger(statusMaxLinesIntRes));
            }
        }
        setOnClickListener(new View.OnClickListener() { // from class: v9.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1607b.d(this.a, attraction, isPhotoSnap, view);
            }
        });
    }

    public final J6 getBinding() {
        return this.binding;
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
    public C1607b(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        J6 j6D = J6.D(LayoutInflater.from(context), this, true);
        C1346t.e(j6D, "inflate(...)");
        this.binding = j6D;
        this.isShowDivider = true;
    }
}
