package qq;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lqq/b;", "Lup/d;", "<init>", "()V", "Lrq/b;", "preCheckInFlowState", "", "H2", "(Lrq/b;)V", "G2", "()Lrq/b;", "", "layoutId", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Ldq/b;", "headerActions", "Ldq/b;", "E2", "()Ldq/b;", "setHeaderActions$dinecheckin_release", "(Ldq/b;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class b extends up.d {

    @Inject
    public dq.b headerActions;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F2(b bVar) {
        DinePreCheckInActivity activity = bVar.getActivity();
        DinePreCheckInActivity dinePreCheckInActivity = activity instanceof DinePreCheckInActivity ? activity : null;
        if (dinePreCheckInActivity != null) {
            dinePreCheckInActivity.T1();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void H2(rq.b preCheckInFlowState) throws NoWhenBranchMatchedException {
        if (preCheckInFlowState instanceof rq.b.C0123b) {
            E2().showTitle(false);
            E2().updateTitle("");
        } else if (preCheckInFlowState instanceof rq.b.c) {
            E2().showTitle(true);
            E2().updateTitle("");
        } else {
            if (!(preCheckInFlowState instanceof rq.b.a)) {
                throw new NoWhenBranchMatchedException();
            }
            E2().showTitle(true);
            E2().updateTitle("");
        }
    }

    public final dq.b E2() {
        dq.b bVar = this.headerActions;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    public abstract rq.b G2();

    public abstract int layoutId();

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(layoutId(), container, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        H2(G2());
        Context context = getContext();
        if (context != null) {
            gq.b.d(context, new Function0() { // from class: qq.a
                public final Object invoke() {
                    return b.F2(this.a);
                }
            });
        }
    }
}
