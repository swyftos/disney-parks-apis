package P8;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.R$style;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5051r3;
import p311xa.f1;
import p337za.G;

/* JADX INFO: compiled from: ContentTimeSelectItemView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R.\u00103\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010+8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R6\u00109\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u0010\u0014R.\u0010@\u001a\u0004\u0018\u00010\u00112\b\u0010,\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R*\u0010F\u001a\u00020\n2\u0006\u0010,\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010\f\"\u0004\bD\u0010E¨\u0006G"}, d2 = {"LP8/w;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "K", "()Z", "Lza/G;", "I", "()V", "", "LP8/c;", "rangeList", "J", "(Ljava/util/List;)V", "Lt7/r3;", "y", "Lt7/r3;", "getBinding", "()Lt7/r3;", "binding", "LP8/e;", "z", "LP8/e;", "getTimeRangeAdapter", "()LP8/e;", "setTimeRangeAdapter", "(LP8/e;)V", "timeRangeAdapter", "Lkotlin/Function0;", "A", "LKa/a;", "getOnRangeDisplay", "()LKa/a;", "setOnRangeDisplay", "(LKa/a;)V", "onRangeDisplay", "LP8/a;", "value", "B", "LP8/a;", "getAvailableTime", "()LP8/a;", "setAvailableTime", "(LP8/a;)V", "availableTime", "C", "Ljava/util/List;", "getTimeRange", "()Ljava/util/List;", "setTimeRange", "timeRange", "D", "LP8/c;", "getSelectedRange", "()LP8/c;", "setSelectedRange", "(LP8/c;)V", "selectedRange", "E", "Z", "getHasSelectedError", "setHasSelectedError", "(Z)V", "hasSelectedError", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onRangeDisplay;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private ContentTimeAvailableEntry availableTime;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private List<ContentTimeRangeEntry> timeRange;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private ContentTimeRangeEntry selectedRange;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private boolean hasSelectedError;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AbstractC5051r3 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private e timeRangeAdapter;

    public /* synthetic */ w(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void I() {
        String strA;
        Date targetDate;
        TextView textView = this.binding.f53980x;
        ContentTimeAvailableEntry contentTimeAvailableEntry = this.availableTime;
        if (contentTimeAvailableEntry == null || (targetDate = contentTimeAvailableEntry.getTargetDate()) == null) {
            strA = null;
        } else {
            String string = getContext().getString(R$string.label_content_time_from_half);
            C4448t.e(string, "getString(...)");
            strA = O.a(targetDate, string);
        }
        textView.setText(strA);
        this.binding.f53980x.setEnabled(K());
        TextView timeSelectHeader = this.binding.f53980x;
        C4448t.e(timeSelectHeader, "timeSelectHeader");
        f1.c(timeSelectHeader, K() ? R$style.B1B4 : R$style.B1G3);
        TextView timeSelectStatus = this.binding.f53981y;
        C4448t.e(timeSelectStatus, "timeSelectStatus");
        timeSelectStatus.setVisibility(!K() ? 0 : 8);
    }

    private final void J(List<ContentTimeRangeEntry> rangeList) {
        this.timeRangeAdapter.m(rangeList);
    }

    private final boolean K() {
        ContentTimeAvailableEntry contentTimeAvailableEntry = this.availableTime;
        return (contentTimeAvailableEntry != null ? contentTimeAvailableEntry.getAvailable() : false) && !this.hasSelectedError;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L() {
        return G.f62060a;
    }

    public final ContentTimeAvailableEntry getAvailableTime() {
        return this.availableTime;
    }

    public final AbstractC5051r3 getBinding() {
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
        if (C4448t.a(this.availableTime, contentTimeAvailableEntry)) {
            return;
        }
        this.availableTime = contentTimeAvailableEntry;
        I();
        J(this.timeRange);
        if (this.timeRange.isEmpty()) {
            return;
        }
        this.onRangeDisplay.invoke();
    }

    public final void setHasSelectedError(boolean z10) {
        if (this.hasSelectedError == z10) {
            return;
        }
        this.hasSelectedError = z10;
        I();
        if (z10) {
            J(C4423q.k());
        }
    }

    public final void setOnRangeDisplay(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onRangeDisplay = aVar;
    }

    public final void setSelectedRange(ContentTimeRangeEntry contentTimeRangeEntry) {
        if (C4448t.a(this.selectedRange, contentTimeRangeEntry)) {
            return;
        }
        this.selectedRange = contentTimeRangeEntry;
        this.timeRangeAdapter.w(contentTimeRangeEntry);
    }

    public final void setTimeRange(List<ContentTimeRangeEntry> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.timeRange, value)) {
            return;
        }
        this.timeRange = value;
        J(value);
        if (this.timeRange.isEmpty()) {
            return;
        }
        this.onRangeDisplay.invoke();
    }

    public final void setTimeRangeAdapter(e eVar) {
        C4448t.f(eVar, "<set-?>");
        this.timeRangeAdapter = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        AbstractC5051r3 abstractC5051r3D = AbstractC5051r3.D(LayoutInflater.from(context), this, true);
        C4448t.e(abstractC5051r3D, "inflate(...)");
        this.binding = abstractC5051r3D;
        this.timeRangeAdapter = new e();
        this.onRangeDisplay = new Ka.a() { // from class: P8.v
            @Override // Ka.a
            public final Object invoke() {
                return w.L();
            }
        };
        setPaddingRelative(0, 0, 0, getResources().getDimensionPixelSize(R$dimen.standby_pass_time_select_item_padding_bottom));
        RecyclerView.p layoutManager = abstractC5051r3D.f53979w.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.K2(1);
        }
        abstractC5051r3D.f53979w.setAdapter(this.timeRangeAdapter);
        this.timeRange = C4423q.k();
    }
}
