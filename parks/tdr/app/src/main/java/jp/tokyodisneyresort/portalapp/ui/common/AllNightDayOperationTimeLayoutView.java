package jp.tokyodisneyresort.portalapp.ui.common;

import U7.d1;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.r;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import x7.b1;

/* JADX INFO: compiled from: AllNightDayOperationTimeLayoutView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0001\u0019B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R.\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\f¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/AllNightDayOperationTimeLayoutView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ljp/tokyodisneyresort/portalapp/ui/common/AllNightDayOperationTimeLayoutView$a;", "operationData", "Lza/G;", "setLayoutData", "(Ljp/tokyodisneyresort/portalapp/ui/common/AllNightDayOperationTimeLayoutView$a;)V", "Lx7/b1;", "y", "Lx7/b1;", "getBinding", "()Lx7/b1;", "binding", "value", "z", "Ljp/tokyodisneyresort/portalapp/ui/common/AllNightDayOperationTimeLayoutView$a;", "getOperationData", "()Ljp/tokyodisneyresort/portalapp/ui/common/AllNightDayOperationTimeLayoutView$a;", "setOperationData", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class AllNightDayOperationTimeLayoutView extends ConstraintLayout {

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final b1 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private AllNightDayOperationTimeLayoutDate operationData;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.AllNightDayOperationTimeLayoutView$a, reason: from toString */
    /* JADX INFO: compiled from: AllNightDayOperationTimeLayoutView.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u001c"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/AllNightDayOperationTimeLayoutView$a;", "", "Ljava/util/Date;", "startDayDate", "endDayDate", "", "isSunSet", "", "textColor", "<init>", "(Ljava/util/Date;Ljava/util/Date;ZI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "b", "()Ljava/util/Date;", "c", "Z", "d", "()Z", "I", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class AllNightDayOperationTimeLayoutDate {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Date startDayDate;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final Date endDayDate;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final boolean isSunSet;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final int textColor;

        public AllNightDayOperationTimeLayoutDate(Date startDayDate, Date date, boolean z, int i) {
            C1346t.f(startDayDate, "startDayDate");
            this.startDayDate = startDayDate;
            this.endDayDate = date;
            this.isSunSet = z;
            this.textColor = i;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Date getEndDayDate() {
            return this.endDayDate;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Date getStartDayDate() {
            return this.startDayDate;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getTextColor() {
            return this.textColor;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getIsSunSet() {
            return this.isSunSet;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AllNightDayOperationTimeLayoutDate)) {
                return false;
            }
            AllNightDayOperationTimeLayoutDate allNightDayOperationTimeLayoutDate = (AllNightDayOperationTimeLayoutDate) other;
            return C1346t.a(this.startDayDate, allNightDayOperationTimeLayoutDate.startDayDate) && C1346t.a(this.endDayDate, allNightDayOperationTimeLayoutDate.endDayDate) && this.isSunSet == allNightDayOperationTimeLayoutDate.isSunSet && this.textColor == allNightDayOperationTimeLayoutDate.textColor;
        }

        public int hashCode() {
            int iHashCode = this.startDayDate.hashCode() * 31;
            Date date = this.endDayDate;
            return ((((iHashCode + (date == null ? 0 : date.hashCode())) * 31) + Boolean.hashCode(this.isSunSet)) * 31) + Integer.hashCode(this.textColor);
        }

        public String toString() {
            return "AllNightDayOperationTimeLayoutDate(startDayDate=" + this.startDayDate + ", endDayDate=" + this.endDayDate + ", isSunSet=" + this.isSunSet + ", textColor=" + this.textColor + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AllNightDayOperationTimeLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
        this.binding = f.e(LayoutInflater.from(context), R.layout.custom_all_night_day_time, this, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setLayoutData(AllNightDayOperationTimeLayoutDate operationData) {
        Date startDayDate = operationData.getStartDayDate();
        TextView textView = this.binding.D;
        String string = getContext().getString(R.string.label_date_format_4);
        C1346t.e(string, "getString(...)");
        textView.setText(M.a(startDayDate, string));
        TextView textView2 = this.binding.E;
        String string2 = getContext().getString(R.string.label_time);
        C1346t.e(string2, "getString(...)");
        textView2.setText(M.a(startDayDate, string2));
        Date endDayDate = operationData.getEndDayDate();
        if (endDayDate != null) {
            TextView textView3 = this.binding.w;
            String string3 = getContext().getString(R.string.label_date_format_4);
            C1346t.e(string3, "getString(...)");
            textView3.setText(M.a(endDayDate, string3));
            TextView textView4 = this.binding.x;
            String string4 = getContext().getString(R.string.label_time);
            C1346t.e(string4, "getString(...)");
            textView4.setText(M.a(endDayDate, string4));
        } else {
            TextView textEndDay = this.binding.w;
            C1346t.e(textEndDay, "textEndDay");
            textEndDay.setVisibility(8);
            TextView textEndTime = this.binding.x;
            C1346t.e(textEndTime, "textEndTime");
            textEndTime.setVisibility(8);
            TextView textModifier = this.binding.z;
            C1346t.e(textModifier, "textModifier");
            textModifier.setVisibility(8);
        }
        if (operationData.getIsSunSet()) {
            TextView textModifier2 = this.binding.z;
            C1346t.e(textModifier2, "textModifier");
            textModifier2.setVisibility(0);
            CharSequence text = getContext().getText(R.string.end_time_sunset);
            C1346t.e(text, "getText(...)");
            SpannableString spannableString = new SpannableString(text);
            StyleSpan styleSpan = new StyleSpan(1);
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan((int) r.c(context, 12));
            spannableString.setSpan(styleSpan, 0, text.length(), 33);
            spannableString.setSpan(absoluteSizeSpan, 0, text.length(), 33);
            this.binding.x.setText(spannableString);
            TextView textEndTime2 = this.binding.x;
            C1346t.e(textEndTime2, "textEndTime");
            textEndTime2.setVisibility(0);
        }
        TextView textStartDay = this.binding.D;
        C1346t.e(textStartDay, "textStartDay");
        d1.d(textStartDay, operationData.getTextColor());
        TextView textStartTime = this.binding.E;
        C1346t.e(textStartTime, "textStartTime");
        d1.d(textStartTime, operationData.getTextColor());
        TextView textModifier3 = this.binding.z;
        C1346t.e(textModifier3, "textModifier");
        d1.d(textModifier3, operationData.getTextColor());
        TextView textEndDay2 = this.binding.w;
        C1346t.e(textEndDay2, "textEndDay");
        d1.d(textEndDay2, operationData.getTextColor());
        TextView textEndTime3 = this.binding.x;
        C1346t.e(textEndTime3, "textEndTime");
        d1.d(textEndTime3, operationData.getTextColor());
    }

    public final b1 getBinding() {
        return this.binding;
    }

    public final AllNightDayOperationTimeLayoutDate getOperationData() {
        return this.operationData;
    }

    public final void setOperationData(AllNightDayOperationTimeLayoutDate allNightDayOperationTimeLayoutDate) {
        if (C1346t.a(this.operationData, allNightDayOperationTimeLayoutDate)) {
            return;
        }
        this.operationData = allNightDayOperationTimeLayoutDate;
        if (allNightDayOperationTimeLayoutDate != null) {
            setLayoutData(allNightDayOperationTimeLayoutDate);
        }
    }
}
