package com.disney.wdpro.ma.das.ui.booking.party_selection.ui;

import com.disney.wdpro.ma.support.banner.MABannerAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class DasBookingPartyViewModel$retrieveGuestsEligibility$1$3$1 extends FunctionReferenceImpl implements Function1<MABannerAction, Unit> {
    DasBookingPartyViewModel$retrieveGuestsEligibility$1$3$1(Object obj) {
        super(1, obj, DasBookingPartyViewModel.class, "partyEligibilityBannerAction", "partyEligibilityBannerAction(Lcom/disney/wdpro/ma/support/banner/MABannerAction;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((MABannerAction) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(MABannerAction mABannerAction) {
        Intrinsics.checkNotNullParameter(mABannerAction, "p0");
        ((DasBookingPartyViewModel) ((CallableReference) this).receiver).partyEligibilityBannerAction(mABannerAction);
    }
}
