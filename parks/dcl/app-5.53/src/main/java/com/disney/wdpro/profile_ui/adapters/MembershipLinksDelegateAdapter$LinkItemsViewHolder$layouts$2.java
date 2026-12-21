package com.disney.wdpro.profile_ui.adapters;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MembershipLinksDelegateAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
/* synthetic */ class MembershipLinksDelegateAdapter$LinkItemsViewHolder$layouts$2 extends FunctionReferenceImpl implements Function0<Unit> {
    MembershipLinksDelegateAdapter$LinkItemsViewHolder$layouts$2(Object obj) {
        super(0, obj, MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener.class, "onLinkMainEntrancePassClick", "onLinkMainEntrancePassClick()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m1132invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m1132invoke() {
        ((MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener) ((CallableReference) this).receiver).onLinkMainEntrancePassClick();
    }
}
