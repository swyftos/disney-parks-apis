package com.disney.wdpro.profile_ui.adapters;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MembershipLinksDelegateAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* synthetic */ class MembershipLinksDelegateAdapter$LinkItemsViewHolder$layouts$2 extends FunctionReferenceImpl implements Function0<Unit> {
    MembershipLinksDelegateAdapter$LinkItemsViewHolder$layouts$2(Object obj) {
        super(0, obj, MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener.class, "onLinkMainEntrancePassClick", "onLinkMainEntrancePassClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener) this.receiver).onLinkMainEntrancePassClick();
    }
}
