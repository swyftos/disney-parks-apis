package com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui;

import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementDetails;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
final /* synthetic */ class DasCancelPartyViewModel$initFlow$1$1 extends FunctionReferenceImpl implements Function1<MAEntitlementDetails, Unit> {
    DasCancelPartyViewModel$initFlow$1$1(Object obj) {
        super(1, obj, DasCancelPartyViewModel.class, "onItineraryEntitlementLoaded", "onItineraryEntitlementLoaded(Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetails;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((MAEntitlementDetails) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(MAEntitlementDetails mAEntitlementDetails) {
        Intrinsics.checkNotNullParameter(mAEntitlementDetails, "p0");
        ((DasCancelPartyViewModel) ((CallableReference) this).receiver).onItineraryEntitlementLoaded(mAEntitlementDetails);
    }
}
