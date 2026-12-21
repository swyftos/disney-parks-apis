package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5014n1;

/* JADX INFO: compiled from: DateSelectView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR.\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u001f\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010&\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R6\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000f0'2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0'8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/DateSelectView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lt7/n1;", "y", "Lt7/n1;", "binding", "Lkotlin/Function1;", "Ljava/util/Date;", "Lza/G;", "z", "LKa/l;", "getOnClickDateSelectListener", "()LKa/l;", "setOnClickDateSelectListener", "(LKa/l;)V", "onClickDateSelectListener", "value", "A", "Ljava/util/Date;", "getSelectedDate", "()Ljava/util/Date;", "setSelectedDate", "(Ljava/util/Date;)V", "selectedDate", "B", "I", "getSelectedDatePosition", "()I", "setSelectedDatePosition", "(I)V", "selectedDatePosition", "", "C", "Ljava/util/List;", "getSelectableDateList", "()Ljava/util/List;", "setSelectableDateList", "(Ljava/util/List;)V", "selectableDateList", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DateSelectView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private Date selectedDate;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private int selectedDatePosition;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private List<? extends Date> selectableDateList;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AbstractC5014n1 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super Date, p337za.G> onClickDateSelectListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DateSelectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G I(Date it) {
        C4448t.f(it, "it");
        return p337za.G.f62060a;
    }

    public final Ka.l<Date, p337za.G> getOnClickDateSelectListener() {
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

    public final void setOnClickDateSelectListener(Ka.l<? super Date, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickDateSelectListener = lVar;
    }

    public final void setSelectableDateList(List<? extends Date> value) {
        int iM;
        C4448t.f(value, "value");
        if (C4448t.a(this.selectableDateList, value)) {
            return;
        }
        this.selectableDateList = value;
        int i10 = this.selectedDatePosition;
        if (i10 < 0) {
            iM = 0;
        } else {
            iM = i10 > C4423q.m(value) ? C4423q.m(value) : this.selectedDatePosition;
        }
        setSelectedDate(value.get(iM));
    }

    public final void setSelectedDate(Date date) {
        String strA;
        if (C4448t.a(this.selectedDate, date)) {
            return;
        }
        this.selectedDate = date;
        TextView textView = this.binding.f53765x;
        if (date != null) {
            String string = getContext().getString(R$string.label_date_select_menu_date_format);
            C4448t.e(string, "getString(...)");
            strA = jp.tokyodisneyresort.portalapp.utils.O.a(date, string);
        } else {
            strA = null;
        }
        textView.setText(strA);
    }

    public final void setSelectedDatePosition(int i10) {
        if (this.selectedDatePosition == i10 || i10 < 0 || C4423q.m(this.selectableDateList) < i10) {
            return;
        }
        this.selectedDatePosition = i10;
        setSelectedDate(this.selectableDateList.get(i10));
    }

    public /* synthetic */ DateSelectView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateSelectView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.onClickDateSelectListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DateSelectView.I((Date) obj);
            }
        };
        this.selectableDateList = C4423q.k();
        this.binding = (AbstractC5014n1) androidx.databinding.f.e(LayoutInflater.from(context), R$layout.custom_date_select_list, this, true);
    }
}
