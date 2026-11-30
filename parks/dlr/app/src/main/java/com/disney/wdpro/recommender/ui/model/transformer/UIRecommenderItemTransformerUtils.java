package com.disney.wdpro.recommender.ui.model.transformer;

import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.utils.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.DateTimeRange;
import com.disney.wdpro.recommender.services.model.Guest;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.OnboardedParty;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import java.net.URLEncoder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u0011\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/ui/model/transformer/UIRecommenderItemTransformerUtils;", "", "itineraryAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "<init>", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;)V", "getItineraryAdapter", "()Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "generateParamsForCheckAvailabilityCTA", "", "", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "setTSRCheckAvailabilityCTA", "", "setAddToMustDoCTA", "removePrimaryCTA", "canCheckAvailabilityTSR", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class UIRecommenderItemTransformerUtils {
    public static final int $stable = 8;

    @NotNull
    private final ItineraryAdapter itineraryAdapter;

    public UIRecommenderItemTransformerUtils(@NotNull ItineraryAdapter itineraryAdapter) {
        Intrinsics.checkNotNullParameter(itineraryAdapter, "itineraryAdapter");
        this.itineraryAdapter = itineraryAdapter;
    }

    private final Map<String, Object> generateParamsForCheckAvailabilityCTA(UIRecommenderItem item) {
        String startDate;
        int length;
        Guest[] guests;
        String id;
        ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
        ItineraryItem itineraryItem = item.getItineraryItem();
        if (itineraryItem == null) {
            return MapsKt.emptyMap();
        }
        DateTimeRange arrivalTimeRange = itineraryItem.getArrivalTimeRange();
        String str = "";
        if (arrivalTimeRange == null || (startDate = arrivalTimeRange.getStartDate()) == null) {
            startDate = "";
        }
        String siteScheme = RecommenderItineraryUtils.Companion.getSiteScheme(itineraryAdapter.getDestinationCode());
        String themedString = itineraryAdapter.getRecommenderThemer().getThemedString("[site]://magicaccess/mygenieday?tab=day&displayDate=[date]", MapsKt.mapOf(new Pair[]{TuplesKt.to("site", siteScheme), TuplesKt.to(RecommenderServiceConstants.DATE, startDate)}));
        Pair pair = TuplesKt.to("site", siteScheme);
        Facility facility = item.getFacility();
        if (facility != null && (id = facility.getId()) != null) {
            str = id;
        }
        Pair pair2 = TuplesKt.to("facilityId", str);
        String[] guestIds = itineraryItem.getGuestIds();
        if (guestIds != null) {
            length = guestIds.length;
        } else {
            OnboardedParty onboardedParty = (OnboardedParty) this.itineraryAdapter.getOnboardingViewModel().earliestBookingParty$recommender_lib_release().getValue();
            length = (onboardedParty == null || (guests = onboardedParty.getGuests()) == null) ? 1 : guests.length;
        }
        return MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("partySize", Integer.valueOf(length)), TuplesKt.to("dateTime", startDate), TuplesKt.to("completionDeepLink", URLEncoder.encode(themedString, "UTF-8"))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setAddToMustDoCTA$lambda$0$0(UIRecommenderItemTransformerUtils uIRecommenderItemTransformerUtils, UIRecommenderItem uIRecommenderItem) {
        OldOnboardingViewModel onboardingViewModel = uIRecommenderItemTransformerUtils.itineraryAdapter.getOnboardingViewModel();
        String facilityId = uIRecommenderItem.getFacilityId();
        String id = uIRecommenderItem.getId();
        Facility facility = uIRecommenderItem.getFacility();
        onboardingViewModel.addMustDo$recommender_lib_release(facilityId, id, facility != null ? facility.getAncestorThemeParkId() : null);
        return Unit.INSTANCE;
    }

    public final boolean canCheckAvailabilityTSR() {
        Integer dineDaysUntilBookingEligible = this.itineraryAdapter.getOnboardingViewModel().getDineDaysUntilBookingEligible();
        return (dineDaysUntilBookingEligible != null ? dineDaysUntilBookingEligible.intValue() : 0) <= 0;
    }

    @NotNull
    public final ItineraryAdapter getItineraryAdapter() {
        return this.itineraryAdapter;
    }

    public final void removePrimaryCTA(@NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        item.setPrimaryCTALabel((String) null);
        item.setPrimaryDeepLink((DeepLinkNavigationEntry) null);
        item.setPrimaryCTAAction((Action) null);
    }

    public final void setAddToMustDoCTA(@NotNull final UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        item.setPrimaryCTALabel(this.itineraryAdapter.getRecommenderThemer().getString(MerlinStringType.ItineraryAddToMustDoCta));
        item.setPrimaryCTAAction(new Action.MethodCall(new Function0() { // from class: com.disney.wdpro.recommender.ui.model.transformer.c
            public final Object invoke() {
                return UIRecommenderItemTransformerUtils.setAddToMustDoCTA$lambda$0$0(this.a, item);
            }
        }));
    }

    public final void setTSRCheckAvailabilityCTA(@NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(itineraryAdapter.getRecommenderThemer().getThemedString("[site]://dining/reservation?id=[facilityId]&partySize=[partySize]&dateTime=[dateTime]&completionDeepLink=[completionDeepLink]", generateParamsForCheckAvailabilityCTA(item))).k();
        item.setPrimaryCTALabel(itineraryAdapter.getRecommenderThemer().getString(MerlinStringType.DinePlanCheckAvailabilityPrimaryCta));
        item.setPrimaryDeepLink(deepLinkNavigationEntryK);
    }
}
