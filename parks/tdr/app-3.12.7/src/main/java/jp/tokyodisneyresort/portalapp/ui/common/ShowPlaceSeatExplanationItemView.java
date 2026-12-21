package jp.tokyodisneyresort.portalapp.ui.common;

import R7.c;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$style;
import p088g8.f;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC4962h3;
import p311xa.K;
import p311xa.f1;
import p311xa.s1;

/* JADX INFO: compiled from: ShowPlaceSeatExplanationItemView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/ShowPlaceSeatExplanationItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "titleRes", "LR7/c;", "fastPassInfo", "Lza/G;", "a", "(ILR7/c;)V", "Lt7/h3;", "Lt7/h3;", "getBinding", "()Lt7/h3;", "binding", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShowPlaceSeatExplanationItemView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC4962h3 binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShowPlaceSeatExplanationItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    public final void a(int titleRes, c fastPassInfo) {
        C4448t.f(fastPassInfo, "fastPassInfo");
        this.binding.f53461y.setText(titleRes);
        boolean z10 = true;
        if (fastPassInfo instanceof f) {
            TextView placeText = this.binding.f53459w;
            C4448t.e(placeText, "placeText");
            f fVar = (f) fastPassInfo;
            f1.j(placeText, fVar.getPremierAccessAreaName());
            ImageView imageView = this.binding.f53460x;
            String premierAccessAreaDetailImageUrl = fVar.getPremierAccessAreaDetailImageUrl();
            String premierAccessAreaAllImageUrl = (premierAccessAreaDetailImageUrl == null || premierAccessAreaDetailImageUrl.length() <= 0) ? fVar.getPremierAccessAreaAllImageUrl() : fVar.getPremierAccessAreaDetailImageUrl();
            C4448t.c(imageView);
            K.i(imageView, premierAccessAreaAllImageUrl, R$drawable.image_showseat_noimage, null, null, false, 28, null);
            imageView.setVisibility(premierAccessAreaAllImageUrl != null && premierAccessAreaAllImageUrl.length() > 0 ? 0 : 8);
        }
        TextView placeText2 = this.binding.f53459w;
        C4448t.e(placeText2, "placeText");
        if (placeText2.getVisibility() != 0) {
            ImageView seatPositionImage = this.binding.f53460x;
            C4448t.e(seatPositionImage, "seatPositionImage");
            if (seatPositionImage.getVisibility() == 0) {
                ImageView seatPositionImage2 = this.binding.f53460x;
                C4448t.e(seatPositionImage2, "seatPositionImage");
                s1.q(seatPositionImage2, 0, 0, 0, 0);
            }
        }
        TextView placeText3 = this.binding.f53459w;
        C4448t.e(placeText3, "placeText");
        if (placeText3.getVisibility() != 0) {
            ImageView seatPositionImage3 = this.binding.f53460x;
            C4448t.e(seatPositionImage3, "seatPositionImage");
            if (seatPositionImage3.getVisibility() != 0) {
                z10 = false;
            }
        }
        setVisibility(z10 ? 0 : 8);
    }

    public final AbstractC4962h3 getBinding() {
        return this.binding;
    }

    public /* synthetic */ ShowPlaceSeatExplanationItemView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowPlaceSeatExplanationItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, R$style.ExplanationItemView);
        C4448t.f(context, "context");
        ViewDataBinding viewDataBindingE = androidx.databinding.f.e(LayoutInflater.from(context), R$layout.custom_show_place_seat_explanation_item, this, true);
        C4448t.e(viewDataBindingE, "inflate(...)");
        this.binding = (AbstractC4962h3) viewDataBindingE;
    }
}
