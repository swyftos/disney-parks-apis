package jp.tokyodisneyresort.portalapp.ui.common;

import K8.E;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$style;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConfirmUseTimeAndTicketView;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC4980j3;
import p311xa.K;
import p311xa.f1;

/* JADX INFO: compiled from: ShowSeatExplanationItemView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\b\u0010\rB9\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\b\u0010\u0010J+\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010\u0011\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/ShowSeatExplanationItemView;", "LK8/E;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "item", "seatImageUrl", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "title", "note", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "titleRes", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$a;", "showArea", "seatNumbers", "Lza/G;", "c", "(ILjp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmUseTimeAndTicketView$a;Ljava/lang/String;)V", "Lt7/j3;", "a", "Lt7/j3;", "getBinding", "()Lt7/j3;", "binding", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShowSeatExplanationItemView extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC4980j3 binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShowSeatExplanationItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (C4440k) null);
        C4448t.f(context, "context");
    }

    public final void c(int titleRes, PremierAccessConfirmUseTimeAndTicketView.ShowArea showArea, String seatNumbers) {
        if (showArea != null) {
            TextView titleText = this.binding.f53538z;
            C4448t.e(titleText, "titleText");
            f1.j(titleText, getContext().getString(titleRes));
            this.binding.f53535w.removeAllViews();
            if (seatNumbers != null) {
                LinearLayout itemLayout = this.binding.f53535w;
                C4448t.e(itemLayout, "itemLayout");
                E.b(this, itemLayout, C4423q.o(seatNumbers), 0, 4, null);
            } else {
                LinearLayout itemLayout2 = this.binding.f53535w;
                C4448t.e(itemLayout2, "itemLayout");
                E.b(this, itemLayout2, C4423q.o(showArea.getShowAreaName()), 0, 4, null);
            }
            ImageView seatPositionImage = this.binding.f53537y;
            C4448t.e(seatPositionImage, "seatPositionImage");
            K.i(seatPositionImage, showArea.getShowDetailImageUrl(), R$drawable.image_showseat_noimage, null, null, false, 28, null);
            setVisibility(0);
            return;
        }
        if (seatNumbers == null) {
            setVisibility(8);
            return;
        }
        TextView titleText2 = this.binding.f53538z;
        C4448t.e(titleText2, "titleText");
        f1.j(titleText2, getContext().getString(titleRes));
        this.binding.f53535w.removeAllViews();
        LinearLayout itemLayout3 = this.binding.f53535w;
        C4448t.e(itemLayout3, "itemLayout");
        E.b(this, itemLayout3, C4423q.o(seatNumbers), 0, 4, null);
        ImageView seatPositionImage2 = this.binding.f53537y;
        C4448t.e(seatPositionImage2, "seatPositionImage");
        seatPositionImage2.setVisibility(8);
        LinearLayout notesLayout = this.binding.f53536x;
        C4448t.e(notesLayout, "notesLayout");
        notesLayout.setVisibility(8);
        setVisibility(0);
    }

    public final AbstractC4980j3 getBinding() {
        return this.binding;
    }

    public /* synthetic */ ShowSeatExplanationItemView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowSeatExplanationItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, R$style.ExplanationItemView);
        C4448t.f(context, "context");
        ViewDataBinding viewDataBindingE = f.e(LayoutInflater.from(context), R$layout.custom_show_seat_explanation_item, this, true);
        C4448t.e(viewDataBindingE, "inflate(...)");
        this.binding = (AbstractC4980j3) viewDataBindingE;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShowSeatExplanationItemView(Context context, String str, String str2) {
        this(context, (AttributeSet) null, 0, 6, (C4440k) null);
        C4448t.f(context, "context");
        LinearLayout itemLayout = this.binding.f53535w;
        C4448t.e(itemLayout, "itemLayout");
        E.b(this, itemLayout, C4423q.o(str), 0, 4, null);
        ImageView seatPositionImage = this.binding.f53537y;
        C4448t.e(seatPositionImage, "seatPositionImage");
        K.i(seatPositionImage, str2, R$drawable.image_showseat_noimage, null, null, false, 28, null);
        setVisibility(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShowSeatExplanationItemView(Context context, String str, String str2, String str3, String str4) {
        this(context, (AttributeSet) null, 0, 6, (C4440k) null);
        C4448t.f(context, "context");
        TextView titleText = this.binding.f53538z;
        C4448t.e(titleText, "titleText");
        f1.j(titleText, str);
        LinearLayout itemLayout = this.binding.f53535w;
        C4448t.e(itemLayout, "itemLayout");
        E.b(this, itemLayout, C4423q.o(str2), 0, 4, null);
        ImageView seatPositionImage = this.binding.f53537y;
        C4448t.e(seatPositionImage, "seatPositionImage");
        K.i(seatPositionImage, str3, R$drawable.image_showseat_noimage, null, null, false, 28, null);
        if (str4 != null) {
            LinearLayout notesLayout = this.binding.f53536x;
            C4448t.e(notesLayout, "notesLayout");
            a(notesLayout, C4423q.e(str4), R$layout.layout_explanation_note_text);
        } else {
            LinearLayout notesLayout2 = this.binding.f53536x;
            C4448t.e(notesLayout2, "notesLayout");
            notesLayout2.setVisibility(8);
        }
        setVisibility(0);
    }
}
