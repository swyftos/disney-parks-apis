package Q8;

import U7.d1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.t3;

/* JADX INFO: compiled from: ContentTimeSelectItemView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R.\u00103\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010+8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R6\u00109\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u0010\u0014R.\u0010@\u001a\u0004\u0018\u00010\u00112\b\u0010,\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R*\u0010F\u001a\u00020\n2\u0006\u0010,\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010\f\"\u0004\bD\u0010E¨\u0006G"}, d2 = {"LQ8/w;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "J", "()Z", "Lza/G;", "H", "()V", "", "LQ8/c;", "rangeList", "I", "(Ljava/util/List;)V", "Lx7/t3;", "y", "Lx7/t3;", "getBinding", "()Lx7/t3;", "binding", "LQ8/e;", "z", "LQ8/e;", "getTimeRangeAdapter", "()LQ8/e;", "setTimeRangeAdapter", "(LQ8/e;)V", "timeRangeAdapter", "Lkotlin/Function0;", "A", "LKa/a;", "getOnRangeDisplay", "()LKa/a;", "setOnRangeDisplay", "(LKa/a;)V", "onRangeDisplay", "LQ8/a;", "value", "B", "LQ8/a;", "getAvailableTime", "()LQ8/a;", "setAvailableTime", "(LQ8/a;)V", "availableTime", "C", "Ljava/util/List;", "getTimeRange", "()Ljava/util/List;", "setTimeRange", "timeRange", "D", "LQ8/c;", "getSelectedRange", "()LQ8/c;", "setSelectedRange", "(LQ8/c;)V", "selectedRange", "E", "Z", "getHasSelectedError", "setHasSelectedError", "(Z)V", "hasSelectedError", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class w extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private Ka.a<G> onRangeDisplay;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private ContentTimeAvailableEntry availableTime;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private List<ContentTimeRangeEntry> timeRange;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private ContentTimeRangeEntry selectedRange;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private boolean hasSelectedError;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final t3 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private e timeRangeAdapter;

    public /* synthetic */ w(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void H() {
        String strA;
        Date targetDate;
        TextView textView = this.binding.x;
        ContentTimeAvailableEntry contentTimeAvailableEntry = this.availableTime;
        if (contentTimeAvailableEntry == null || (targetDate = contentTimeAvailableEntry.getTargetDate()) == null) {
            strA = null;
        } else {
            String string = getContext().getString(R.string.label_content_time_from_half);
            C1346t.e(string, "getString(...)");
            strA = M.a(targetDate, string);
        }
        textView.setText(strA);
        this.binding.x.setEnabled(J());
        TextView timeSelectHeader = this.binding.x;
        C1346t.e(timeSelectHeader, "timeSelectHeader");
        d1.c(timeSelectHeader, J() ? R.style.B1B4 : R.style.B1G3);
        TextView timeSelectStatus = this.binding.y;
        C1346t.e(timeSelectStatus, "timeSelectStatus");
        timeSelectStatus.setVisibility(!J() ? 0 : 8);
    }

    private final void I(List<ContentTimeRangeEntry> rangeList) {
        this.timeRangeAdapter.m(rangeList);
    }

    private final boolean J() {
        ContentTimeAvailableEntry contentTimeAvailableEntry = this.availableTime;
        return (contentTimeAvailableEntry != null ? contentTimeAvailableEntry.getAvailable() : false) && !this.hasSelectedError;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K() {
        return G.a;
    }

    public final ContentTimeAvailableEntry getAvailableTime() {
        return this.availableTime;
    }

    public final t3 getBinding() {
        return this.binding;
    }

    public final boolean getHasSelectedError() {
        return this.hasSelectedError;
    }

    public final Ka.a<G> getOnRangeDisplay() {
        return this.onRangeDisplay;
    }

    public final ContentTimeRangeEntry getSelectedRange() {
        return this.selectedRange;
    }

    public final List<ContentTimeRangeEntry> getTimeRange() {
        return this.timeRange;
    }

    public final e getTimeRangeAdapter() {
        return this.timeRangeAdapter;
    }

    public final void setAvailableTime(ContentTimeAvailableEntry contentTimeAvailableEntry) {
        if (C1346t.a(this.availableTime, contentTimeAvailableEntry)) {
            return;
        }
        this.availableTime = contentTimeAvailableEntry;
        H();
        I(this.timeRange);
        if (this.timeRange.isEmpty()) {
            return;
        }
        this.onRangeDisplay.invoke();
    }

    public final void setHasSelectedError(boolean z) {
        if (this.hasSelectedError == z) {
            return;
        }
        this.hasSelectedError = z;
        H();
        if (z) {
            I(C1321q.k());
        }
    }

    public final void setOnRangeDisplay(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onRangeDisplay = aVar;
    }

    public final void setSelectedRange(ContentTimeRangeEntry contentTimeRangeEntry) {
        if (C1346t.a(this.selectedRange, contentTimeRangeEntry)) {
            return;
        }
        this.selectedRange = contentTimeRangeEntry;
        this.timeRangeAdapter.w(contentTimeRangeEntry);
    }

    public final void setTimeRange(List<ContentTimeRangeEntry> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.timeRange, value)) {
            return;
        }
        this.timeRange = value;
        I(value);
        if (this.timeRange.isEmpty()) {
            return;
        }
        this.onRangeDisplay.invoke();
    }

    public final void setTimeRangeAdapter(e eVar) {
        C1346t.f(eVar, "<set-?>");
        this.timeRangeAdapter = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public w(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        t3 t3VarD = t3.D(LayoutInflater.from(context), this, true);
        C1346t.e(t3VarD, "inflate(...)");
        this.binding = t3VarD;
        this.timeRangeAdapter = new e();
        this.onRangeDisplay = new Ka.a() { // from class: Q8.v
            @Override // Ka.a
            public final Object invoke() {
                return w.K();
            }
        };
        setPaddingRelative(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.standby_pass_time_select_item_padding_bottom));
        LinearLayoutManager layoutManager = t3VarD.w.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.K2(1);
        }
        t3VarD.w.setAdapter(this.timeRangeAdapter);
        this.timeRange = C1321q.k();
    }
}
