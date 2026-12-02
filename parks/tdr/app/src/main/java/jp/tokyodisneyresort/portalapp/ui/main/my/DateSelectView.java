package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: DateSelectView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR.\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u001f\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010&\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R6\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000f0'2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0'8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/DateSelectView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lx7/p1;", "y", "Lx7/p1;", "binding", "Lkotlin/Function1;", "Ljava/util/Date;", "Lza/G;", "z", "LKa/l;", "getOnClickDateSelectListener", "()LKa/l;", "setOnClickDateSelectListener", "(LKa/l;)V", "onClickDateSelectListener", "value", "A", "Ljava/util/Date;", "getSelectedDate", "()Ljava/util/Date;", "setSelectedDate", "(Ljava/util/Date;)V", "selectedDate", "B", "I", "getSelectedDatePosition", "()I", "setSelectedDatePosition", "(I)V", "selectedDatePosition", "", "C", "Ljava/util/List;", "getSelectableDateList", "()Ljava/util/List;", "setSelectableDateList", "(Ljava/util/List;)V", "selectableDateList", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class DateSelectView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private Date selectedDate;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int selectedDatePosition;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private List<? extends Date> selectableDateList;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final x7.p1 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private Ka.l<? super Date, p079za.G> onClickDateSelectListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DateSelectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G H(Date it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    public final Ka.l<Date, p079za.G> getOnClickDateSelectListener() {
        return this.onClickDateSelectListener;
    }

    public final List<Date> getSelectableDateList() {
        return this.selectableDateList;
    }

    public final Date getSelectedDate() {
        return this.selectedDate;
    }

    public final int getSelectedDatePosition() {
        return this.selectedDatePosition;
    }

    public final void setOnClickDateSelectListener(Ka.l<? super Date, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickDateSelectListener = lVar;
    }

    public final void setSelectableDateList(List<? extends Date> value) {
        int iM;
        C1346t.f(value, "value");
        if (C1346t.a(this.selectableDateList, value)) {
            return;
        }
        this.selectableDateList = value;
        int i = this.selectedDatePosition;
        if (i < 0) {
            iM = 0;
        } else {
            iM = i > C1321q.m(value) ? C1321q.m(value) : this.selectedDatePosition;
        }
        setSelectedDate(value.get(iM));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setSelectedDate(Date date) {
        String strA;
        if (C1346t.a(this.selectedDate, date)) {
            return;
        }
        this.selectedDate = date;
        TextView textView = this.binding.x;
        if (date != null) {
            String string = getContext().getString(R.string.label_date_select_menu_date_format);
            C1346t.e(string, "getString(...)");
            strA = jp.tokyodisneyresort.portalapp.utils.M.a(date, string);
        } else {
            strA = null;
        }
        textView.setText(strA);
    }

    public final void setSelectedDatePosition(int i) {
        if (this.selectedDatePosition == i || i < 0 || C1321q.m(this.selectableDateList) < i) {
            return;
        }
        this.selectedDatePosition = i;
        setSelectedDate(this.selectableDateList.get(i));
    }

    public /* synthetic */ DateSelectView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DateSelectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.onClickDateSelectListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DateSelectView.H((Date) obj);
            }
        };
        this.selectableDateList = C1321q.k();
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_date_select_list, this, true);
    }
}
