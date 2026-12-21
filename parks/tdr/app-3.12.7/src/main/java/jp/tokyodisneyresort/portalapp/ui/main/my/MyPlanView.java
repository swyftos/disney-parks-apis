package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.ScheduleLayoutView;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: MyPlanView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR6\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R6\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#¨\u0006)"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/MyPlanView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LM7/e;", "reservation", "Lza/G;", "setReservation", "(LM7/e;)V", "L", "()V", "Ljp/tokyodisneyresort/portalapp/ui/main/my/ShineAnimationLayout;", "y", "Lza/k;", "getShineLayout", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/ShineAnimationLayout;", "shineLayout", "Ljp/tokyodisneyresort/portalapp/ui/common/ScheduleLayoutView;", "z", "getScheduleLayout", "()Ljp/tokyodisneyresort/portalapp/ui/common/ScheduleLayoutView;", "scheduleLayout", "Lkotlin/Function0;", "value", "A", "LKa/a;", "getOnClickView", "()LKa/a;", "setOnClickView", "(LKa/a;)V", "onClickView", "B", "getOnClickAction", "setOnClickAction", "onClickAction", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyPlanView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private Ka.a<p337za.G> onClickView;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private Ka.a<p337za.G> onClickAction;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final p337za.k shineLayout;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final p337za.k scheduleLayout;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyPlanView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G J() {
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G K() {
        return p337za.G.f62060a;
    }

    private final ScheduleLayoutView getScheduleLayout() {
        return (ScheduleLayoutView) this.scheduleLayout.getValue();
    }

    private final ShineAnimationLayout getShineLayout() {
        return (ShineAnimationLayout) this.shineLayout.getValue();
    }

    public final void L() {
        getShineLayout().H();
        p311xa.s1.F(getScheduleLayout(), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
    }

    public final Ka.a<p337za.G> getOnClickAction() {
        return this.onClickAction;
    }

    public final Ka.a<p337za.G> getOnClickView() {
        return this.onClickView;
    }

    public final void setOnClickAction(Ka.a<p337za.G> value) {
        C4448t.f(value, "value");
        this.onClickAction = value;
        getScheduleLayout().setOnClickAction(value);
    }

    public final void setOnClickView(Ka.a<p337za.G> value) {
        C4448t.f(value, "value");
        this.onClickView = value;
        getScheduleLayout().setOnClickView(value);
    }

    public final void setReservation(M7.e reservation) {
        C4448t.f(reservation, "reservation");
        getScheduleLayout().setReservationData(reservation);
    }

    public /* synthetic */ MyPlanView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPlanView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.shineLayout = C4382l.e(this, R$id.shine_layout);
        this.scheduleLayout = C4382l.e(this, R$id.schedule_layout);
        this.onClickView = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.E
            @Override // Ka.a
            public final Object invoke() {
                return MyPlanView.K();
            }
        };
        this.onClickAction = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.F
            @Override // Ka.a
            public final Object invoke() {
                return MyPlanView.J();
            }
        };
        View.inflate(context, R$layout.custom_my_plan, this);
        setClipChildren(false);
        setClipToPadding(false);
    }
}
