package com.disney.wdpro.park.activities;

import android.os.Bundle;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/park/activities/CustomHeadersActivity;", "Lc30/f;", "Lc30/a;", "<init>", "()V", "Landroidx/lifecycle/u1$c;", "factory", "Y1", "(Landroidx/lifecycle/u1$c;)Lc30/a;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class CustomHeadersActivity extends c30.f<c30.a> {
    public static final int $stable = 8;

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    static final class b implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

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
    public static final Unit Z1(CustomHeadersActivity customHeadersActivity, c.b bVar) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(bVar, c.b.a.INSTANCE)) {
            ((com.disney.wdpro.commons.d) customHeadersActivity).navigator.v(com.disney.wdpro.park.fragments.g0.INSTANCE.a()).m().navigate();
        } else {
            if (!Intrinsics.areEqual(bVar, c.b.C0021b.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            ((com.disney.wdpro.commons.d) customHeadersActivity).navigator.u(com.disney.wdpro.park.fragments.v.INSTANCE.a()).navigate();
        }
        return Unit.INSTANCE;
    }

    @Override // c30.f
    /* JADX INFO: renamed from: Y1, reason: merged with bridge method [inline-methods] */
    public c30.a P1(u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (c30.a) v1.d(this, factory).a(c30.a.class);
    }

    @Override // c30.f
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        S1().G().observe(this, new b(new Function1() { // from class: com.disney.wdpro.park.activities.d
            public final Object invoke(Object obj) {
                return CustomHeadersActivity.Z1(this.a, (c.b) obj);
            }
        }));
    }
}
