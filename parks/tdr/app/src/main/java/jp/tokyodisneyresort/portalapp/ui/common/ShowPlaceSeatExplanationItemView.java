package jp.tokyodisneyresort.portalapp.ui.common;

import U7.J;
import U7.c;
import U7.d1;
import U7.q1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import h8.f;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.j3;

/* JADX INFO: compiled from: ShowPlaceSeatExplanationItemView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/ShowPlaceSeatExplanationItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "titleRes", "LU7/c;", "fastPassInfo", "Lza/G;", "a", "(ILU7/c;)V", "Lx7/j3;", "Lx7/j3;", "getBinding", "()Lx7/j3;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ShowPlaceSeatExplanationItemView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final j3 binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShowPlaceSeatExplanationItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    public final void a(int titleRes, c fastPassInfo) {
        C1346t.f(fastPassInfo, "fastPassInfo");
        this.binding.y.setText(titleRes);
        boolean z = true;
        if (fastPassInfo instanceof f) {
            TextView placeText = this.binding.w;
            C1346t.e(placeText, "placeText");
            f fVar = (f) fastPassInfo;
            d1.j(placeText, fVar.j());
            ImageView imageView = this.binding.x;
            String strG = fVar.g();
            String strF = (strG == null || strG.length() <= 0) ? fVar.f() : fVar.g();
            C1346t.c(imageView);
            J.i(imageView, strF, R.drawable.image_showseat_noimage, null, null, false, 28, null);
            imageView.setVisibility(strF != null && strF.length() > 0 ? 0 : 8);
        }
        TextView placeText2 = this.binding.w;
        C1346t.e(placeText2, "placeText");
        if (placeText2.getVisibility() != 0) {
            ImageView seatPositionImage = this.binding.x;
            C1346t.e(seatPositionImage, "seatPositionImage");
            if (seatPositionImage.getVisibility() == 0) {
                ImageView seatPositionImage2 = this.binding.x;
                C1346t.e(seatPositionImage2, "seatPositionImage");
                q1.q(seatPositionImage2, 0, 0, 0, 0);
            }
        }
        TextView placeText3 = this.binding.w;
        C1346t.e(placeText3, "placeText");
        if (placeText3.getVisibility() != 0) {
            ImageView seatPositionImage3 = this.binding.x;
            C1346t.e(seatPositionImage3, "seatPositionImage");
            if (seatPositionImage3.getVisibility() != 0) {
                z = false;
            }
        }
        setVisibility(z ? 0 : 8);
    }

    public final j3 getBinding() {
        return this.binding;
    }

    public /* synthetic */ ShowPlaceSeatExplanationItemView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowPlaceSeatExplanationItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, R.style.ExplanationItemView);
        C1346t.f(context, "context");
        j3 j3VarE = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_show_place_seat_explanation_item, this, true);
        C1346t.e(j3VarE, "inflate(...)");
        this.binding = j3VarE;
    }
}
