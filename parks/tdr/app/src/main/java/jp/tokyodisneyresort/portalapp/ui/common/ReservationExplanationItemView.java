package jp.tokyodisneyresort.portalapp.ui.common;

import L8.E;
import U7.d1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.f;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.J2;

/* JADX INFO: compiled from: ReservationExplanationItemView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\rB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\u000fB5\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0006\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\b\u0010\u0014J+\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010\n\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0018\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/ReservationExplanationItemView;", "LL8/E;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "titleRes", "", "item", "(Landroid/content/Context;ILjava/lang/String;)V", "title", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "", "items", "", "isShowOptionNote", "(Landroid/content/Context;ILjava/util/List;Z)V", "Lza/G;", "c", "(ILjava/lang/String;Z)V", "d", "(Ljava/lang/String;Ljava/lang/String;Z)V", "g", "(Ljava/lang/String;Ljava/util/List;Z)V", "Lx7/J2;", "a", "Lx7/J2;", "getBinding", "()Lx7/J2;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ReservationExplanationItemView extends E {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final J2 binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReservationExplanationItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    public static /* synthetic */ void e(ReservationExplanationItemView reservationExplanationItemView, int i, String str, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        reservationExplanationItemView.c(i, str, z);
    }

    public static /* synthetic */ void f(ReservationExplanationItemView reservationExplanationItemView, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        reservationExplanationItemView.d(str, str2, z);
    }

    public static /* synthetic */ void h(ReservationExplanationItemView reservationExplanationItemView, String str, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        reservationExplanationItemView.g(str, list, z);
    }

    public final void c(int titleRes, String item, boolean isShowOptionNote) {
        d(getContext().getString(titleRes), item, isShowOptionNote);
    }

    public final void d(String title, String item, boolean isShowOptionNote) {
        TextView titleText = this.binding.y;
        C1346t.e(titleText, "titleText");
        d1.j(titleText, title);
        this.binding.w.removeAllViews();
        LinearLayout itemLayout = this.binding.w;
        C1346t.e(itemLayout, "itemLayout");
        E.b(this, itemLayout, C1321q.o(item), 0, 4, null);
        TextView optionNoteText = this.binding.x;
        C1346t.e(optionNoteText, "optionNoteText");
        optionNoteText.setVisibility(isShowOptionNote ? 0 : 8);
    }

    public final void g(String title, List<String> items, boolean isShowOptionNote) {
        C1346t.f(title, "title");
        this.binding.y.setText(title);
        this.binding.w.removeAllViews();
        LinearLayout itemLayout = this.binding.w;
        C1346t.e(itemLayout, "itemLayout");
        E.b(this, itemLayout, items, 0, 4, null);
        TextView optionNoteText = this.binding.x;
        C1346t.e(optionNoteText, "optionNoteText");
        optionNoteText.setVisibility(isShowOptionNote ? 0 : 8);
    }

    public final J2 getBinding() {
        return this.binding;
    }

    public /* synthetic */ ReservationExplanationItemView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReservationExplanationItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, R.style.ExplanationItemView);
        C1346t.f(context, "context");
        J2 j2E = f.e(LayoutInflater.from(context), R.layout.custom_reservation_explanation_item, this, true);
        C1346t.e(j2E, "inflate(...)");
        this.binding = j2E;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReservationExplanationItemView(Context context, int i, String str) {
        this(context, null, 0, 6, null);
        C1346t.f(context, "context");
        this.binding.y.setText(context.getString(i));
        LinearLayout itemLayout = this.binding.w;
        C1346t.e(itemLayout, "itemLayout");
        E.b(this, itemLayout, C1321q.o(str), 0, 4, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReservationExplanationItemView(Context context, String title, String str) {
        this(context, null, 0, 6, null);
        C1346t.f(context, "context");
        C1346t.f(title, "title");
        this.binding.y.setText(title);
        LinearLayout itemLayout = this.binding.w;
        C1346t.e(itemLayout, "itemLayout");
        E.b(this, itemLayout, C1321q.o(str), 0, 4, null);
    }

    public /* synthetic */ ReservationExplanationItemView(Context context, int i, List list, boolean z, int i2, C1338k c1338k) {
        this(context, i, list, (i2 & 8) != 0 ? false : z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReservationExplanationItemView(Context context, int i, List<String> list, boolean z) {
        this(context, null, 0, 6, null);
        C1346t.f(context, "context");
        this.binding.y.setText(context.getString(i));
        LinearLayout itemLayout = this.binding.w;
        C1346t.e(itemLayout, "itemLayout");
        E.b(this, itemLayout, list, 0, 4, null);
        TextView optionNoteText = this.binding.x;
        C1346t.e(optionNoteText, "optionNoteText");
        optionNoteText.setVisibility(z ? 0 : 8);
    }
}
