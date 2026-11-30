package com.disney.wdpro.profile_ui.adapters;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class MembershipLinksDelegateAdapter$LinkItemsViewHolder$layouts$2 extends FunctionReferenceImpl implements Function0<Unit> {
    MembershipLinksDelegateAdapter$LinkItemsViewHolder$layouts$2(Object obj) {
        super(0, obj, MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener.class, "onLinkMainEntrancePassClick", "onLinkMainEntrancePassClick()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m494invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m494invoke() {
        ((MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener) ((CallableReference) this).receiver).onLinkMainEntrancePassClick();
    }
}
