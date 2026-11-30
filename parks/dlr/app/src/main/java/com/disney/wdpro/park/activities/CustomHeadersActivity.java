package com.disney.wdpro.park.activities;

import android.os.Bundle;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/park/activities/CustomHeadersActivity;", "Lcom/disney/wdpro/park/viewmodels/f;", "Lcom/disney/wdpro/park/viewmodels/a;", "<init>", "()V", "Landroidx/lifecycle/u1$c;", "factory", "Z", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/park/viewmodels/a;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CustomHeadersActivity extends com.disney.wdpro.park.viewmodels.f<com.disney.wdpro.park.viewmodels.a> {
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit a0(CustomHeadersActivity customHeadersActivity, c.b bVar) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(bVar, c.b.a.INSTANCE)) {
            ((com.disney.wdpro.commons.d) customHeadersActivity).navigator.v(com.disney.wdpro.park.fragments.g0.INSTANCE.a()).m().navigate();
        } else {
            if (!Intrinsics.areEqual(bVar, c.b.C0001b.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            ((com.disney.wdpro.commons.d) customHeadersActivity).navigator.u(com.disney.wdpro.park.fragments.v.INSTANCE.a()).navigate();
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.park.viewmodels.f
    @NotNull
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.viewmodels.a getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (com.disney.wdpro.park.viewmodels.a) v1.f(this, factory).a(com.disney.wdpro.park.viewmodels.a.class);
    }

    @Override // com.disney.wdpro.park.viewmodels.f
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getViewModel().t().observe(this, new b(new Function1() { // from class: com.disney.wdpro.park.activities.d
            public final Object invoke(Object obj) {
                return CustomHeadersActivity.a0(this.a, (c.b) obj);
            }
        }));
    }
}
