package com.disney.wdpro.support.bottombar;

import androidx.lifecycle.s0;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/support/bottombar/d0;", "", "Landroidx/fragment/app/r;", "activity", "Landroidx/lifecycle/e0;", "lifecycleOwner", "<init>", "(Landroidx/fragment/app/r;Landroidx/lifecycle/e0;)V", "Lkotlin/Function1;", "", "", "onInsetChanged", "d", "(Lkotlin/jvm/functions/Function1;)V", "", "c", "()Z", "Landroidx/fragment/app/r;", "Landroidx/lifecycle/e0;", "Lcom/disney/wdpro/support/bottombar/e0;", "viewModel$delegate", "Lkotlin/Lazy;", "b", "()Lcom/disney/wdpro/support/bottombar/e0;", "viewModel", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d0 {
    public static final int $stable = 8;

    @NotNull
    private final androidx.fragment.app.r activity;

    @NotNull
    private final androidx.lifecycle.e0 lifecycleOwner;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    public d0(@NotNull androidx.fragment.app.r rVar, @NotNull androidx.lifecycle.e0 e0Var) {
        Intrinsics.checkNotNullParameter(rVar, "activity");
        Intrinsics.checkNotNullParameter(e0Var, "lifecycleOwner");
        this.activity = rVar;
        this.lifecycleOwner = e0Var;
        this.viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.bottombar.c0
            public final Object invoke() {
                return d0.e(this.a);
            }
        });
    }

    private final e0 b() {
        return (e0) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 e(d0 d0Var) {
        try {
            return e0.INSTANCE.a(d0Var.activity);
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean c() {
        return b() != null;
    }

    public final void d(@NotNull Function1<? super Integer, Unit> onInsetChanged) {
        androidx.lifecycle.m0<Integer> m0VarR;
        Intrinsics.checkNotNullParameter(onInsetChanged, "onInsetChanged");
        e0 e0VarB = b();
        if (e0VarB == null || (m0VarR = e0VarB.r()) == null) {
            return;
        }
        m0VarR.observe(this.lifecycleOwner, new a(onInsetChanged));
    }
}
