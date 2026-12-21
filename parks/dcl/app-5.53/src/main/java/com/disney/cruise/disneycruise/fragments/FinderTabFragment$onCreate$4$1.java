package com.disney.cruise.disneycruise.fragments;

import androidx.lifecycle.Observer;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinderTabFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.$tmp0, FinderTabFragment.class, "onGuestStateChanged", "onGuestStateChanged(Ljava/lang/Enum;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    public final void onChanged(Enum<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "p0");
        this.$tmp0.onGuestStateChanged(r2);
    }
}
