package com.disney.wdpro.ma.das.ui.booking.party_selection.ui;

import com.disney.wdpro.ma.support.banner.MABannerAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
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
