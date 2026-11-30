package com.disney.cruise.disneycruise.fragments;

import androidx.lifecycle.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinderTabFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class FinderTabFragment$onCreate$4$1 implements Observer, FunctionAdapter {
    final /* synthetic */ FinderTabFragment $tmp0;

    FinderTabFragment$onCreate$4$1(FinderTabFragment finderTabFragment) {
        this.$tmp0 = finderTabFragment;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.$tmp0, FinderTabFragment.class, "onGuestStateChanged", "onGuestStateChanged(Ljava/lang/Enum;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Enum<?> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.$tmp0.onGuestStateChanged(p0);
    }
}
