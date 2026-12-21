package jp.tokyodisneyresort.portalapp.ui.common;

import K8.E;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$style;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.H2;
import p311xa.f1;

/* JADX INFO: compiled from: ReservationExplanationItemView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\rB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\u000fB5\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0006\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\b\u0010\u0014J+\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010\n\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0018\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/ReservationExplanationItemView;", "LK8/E;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "titleRes", "", "item", "(Landroid/content/Context;ILjava/lang/String;)V", "title", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "", "items", "", "isShowOptionNote", "(Landroid/content/Context;ILjava/util/List;Z)V", "Lza/G;", "c", "(ILjava/lang/String;Z)V", "d", "(Ljava/lang/String;Ljava/lang/String;Z)V", "g", "(Ljava/lang/String;Ljava/util/List;Z)V", "Lt7/H2;", "a", "Lt7/H2;", "getBinding", "()Lt7/H2;", "binding", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReservationExplanationItemView extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final H2 binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReservationExplanationItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    public static /* synthetic */ void e(ReservationExplanationItemView reservationExplanationItemView, int i10, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        reservationExplanationItemView.c(i10, str, z10);
    }

    public static /* synthetic */ void f(ReservationExplanationItemView reservationExplanationItemView, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        reservationExplanationItemView.d(str, str2, z10);
    }

    public static /* synthetic */ void h(ReservationExplanationItemView reservationExplanationItemView, String str, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        reservationExplanationItemView.g(str, list, z10);
    }

    public final void c(int titleRes, String item, boolean isShowOptionNote) {
        d(getContext().getString(titleRes), item, isShowOptionNote);
    }

    public final void d(String title, String item, boolean isShowOptionNote) {
        TextView titleText = this.binding.f52155y;
        C4448t.e(titleText, "titleText");
        f1.j(titleText, title);
        this.binding.f52153w.removeAllViews();
        LinearLayout itemLayout = this.binding.f52153w;
        C4448t.e(itemLayout, "itemLayout");
        E.b(this, itemLayout, C4423q.o(item), 0, 4, null);
        TextView optionNoteText = this.binding.f52154x;
        C4448t.e(optionNoteText, "optionNoteText");
        optionNoteText.setVisibility(isShowOptionNote ? 0 : 8);
    }

    public final void g(String title, List<String> items, boolean isShowOptionNote) {
        C4448t.f(title, "title");
        this.binding.f52155y.setText(title);
        this.binding.f52153w.removeAllViews();
        LinearLayout itemLayout = this.binding.f52153w;
        C4448t.e(itemLayout, "itemLayout");
        E.b(this, itemLayout, items, 0, 4, null);
        TextView optionNoteText = this.binding.f52154x;
        C4448t.e(optionNoteText, "optionNoteText");
        optionNoteText.setVisibility(isShowOptionNote ? 0 : 8);
    }

    public final H2 getBinding() {
        return this.binding;
    }

    public /* synthetic */ ReservationExplanationItemView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReservationExplanationItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, R$style.ExplanationItemView);
        C4448t.f(context, "context");
        ViewDataBinding viewDataBindingE = f.e(LayoutInflater.from(context), R$layout.custom_reservation_explanation_item, this, true);
        C4448t.e(viewDataBindingE, "inflate(...)");
        this.binding = (H2) viewDataBindingE;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReservationExplanationItemView(Context context, int i10, String str) {
        this(context, null, 0, 6, null);
        C4448t.f(context, "context");
        this.binding.f52155y.setText(context.getString(i10));
        LinearLayout itemLayout = this.binding.f52153w;
        C4448t.e(itemLayout, "itemLayout");
        E.b(this, itemLayout, C4423q.o(str), 0, 4, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReservationExplanationItemView(Context context, String title, String str) {
        this(context, null, 0, 6, null);
        C4448t.f(context, "context");
        C4448t.f(title, "title");
        this.binding.f52155y.setText(title);
        LinearLayout itemLayout = this.binding.f52153w;
        C4448t.e(itemLayout, "itemLayout");
        E.b(this, itemLayout, C4423q.o(str), 0, 4, null);
    }

    public /* synthetic */ ReservationExplanationItemView(Context context, int i10, List list, boolean z10, int i11, C4440k c4440k) {
        this(context, i10, list, (i11 & 8) != 0 ? false : z10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReservationExplanationItemView(Context context, int i10, List<String> list, boolean z10) {
        this(context, null, 0, 6, null);
        C4448t.f(context, "context");
        this.binding.f52155y.setText(context.getString(i10));
        LinearLayout itemLayout = this.binding.f52153w;
        C4448t.e(itemLayout, "itemLayout");
        E.b(this, itemLayout, list, 0, 4, null);
        TextView optionNoteText = this.binding.f52154x;
        C4448t.e(optionNoteText, "optionNoteText");
        optionNoteText.setVisibility(z10 ? 0 : 8);
    }
}
