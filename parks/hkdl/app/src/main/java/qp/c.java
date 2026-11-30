package qp;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.r;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.dinecheckin.checkin.CheckInActivity;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0018\u001a\u00020\u00178\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u001e8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lqp/c;", "Lup/d;", "<init>", "()V", "Lsp/b;", "checkInFlowState", "", "L2", "(Lsp/b;)V", "G2", "()Lsp/b;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lqp/j;", "activityViewModel$delegate", "Lkotlin/Lazy;", "H2", "()Lqp/j;", "activityViewModel", "Ldq/b;", "headerActions", "Ldq/b;", "J2", "()Ldq/b;", "setHeaderActions$dinecheckin_release", "(Ldq/b;)V", "Lpu/i;", "activityViewModelFactory", "Lpu/i;", "I2", "()Lpu/i;", "setActivityViewModelFactory$dinecheckin_release", "(Lpu/i;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseCheckInFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCheckInFragment.kt\ncom/disney/wdpro/dinecheckin/checkin/BaseCheckInFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,67:1\n19#2,3:68\n22#2:72\n19#3:71\n*S KotlinDebug\n*F\n+ 1 BaseCheckInFragment.kt\ncom/disney/wdpro/dinecheckin/checkin/BaseCheckInFragment\n*L\n25#1:68,3\n25#1:72\n25#1:71\n*E\n"})
public abstract class c extends up.d {

    /* JADX INFO: renamed from: activityViewModel$delegate, reason: from kotlin metadata */
    private final Lazy activityViewModel = gq.e.c(new Function0() { // from class: qp.b
        public final Object invoke() {
            return c.F2(this.a);
        }
    });

    @Inject
    public dq.b headerActions;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[hq.b.values().length];
            try {
                iArr[hq.b.CHECK_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[hq.b.WALK_UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j F2(c cVar) {
        r rVarRequireActivity = cVar.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        cVar.I2();
        return (j) v1.d(rVarRequireActivity, (u1.c) null).a(j.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K2(c cVar) {
        CheckInActivity activity = cVar.getActivity();
        CheckInActivity checkInActivity = activity instanceof CheckInActivity ? activity : null;
        if (checkInActivity != null) {
            checkInActivity.T1();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void L2(sp.b checkInFlowState) throws NoWhenBranchMatchedException {
        String strC0 = null;
        if (checkInFlowState instanceof sp.b.c) {
            int i = a.$EnumSwitchMapping$0[H2().d0().ordinal()];
            if (i != 1 && i != 2) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (checkInFlowState instanceof sp.b.a) {
            int i2 = a.$EnumSwitchMapping$0[H2().d0().ordinal()];
            if (i2 != 1 && i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            if (!(checkInFlowState instanceof sp.b.C0128b)) {
                throw new NoWhenBranchMatchedException();
            }
            int i3 = a.$EnumSwitchMapping$0[H2().d0().ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                strC0 = H2().c0();
            }
        }
        H2().p0(checkInFlowState);
        J2().updateTitle(strC0);
    }

    public abstract sp.b G2();

    public final j H2() {
        return (j) this.activityViewModel.getValue();
    }

    public final pu.i<j> I2() {
        Intrinsics.throwUninitializedPropertyAccessException("activityViewModelFactory");
        return null;
    }

    public final dq.b J2() {
        dq.b bVar = this.headerActions;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        L2(G2());
        Context context = getContext();
        if (context != null) {
            gq.b.d(context, new Function0() { // from class: qp.a
                public final Object invoke() {
                    return c.K2(this.a);
                }
            });
        }
    }
}
