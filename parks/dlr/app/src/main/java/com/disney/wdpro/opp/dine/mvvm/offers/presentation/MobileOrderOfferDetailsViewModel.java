package com.disney.wdpro.opp.dine.mvvm.offers.presentation;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.opp.dine.analytics.OfferDetailsScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.PromoDetails;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.offers.di.MobileOrderOfferDetailsModule;
import com.disney.wdpro.opp.dine.ui.model.OfferDetailsDisclaimerRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OfferDetailsItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OfferDetailsNameRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OfferDetailsViewModel;
import com.disney.wdpro.opp.dine.util.OppStringUtils;
import fb.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000  2\u00020\u0001:\u0002 !B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/opp/dine/analytics/OfferDetailsScreenAnalyticsManager;", "analyticsManager", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "mobileOrderCopyProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/analytics/OfferDetailsScreenAnalyticsManager;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setOfferDetailsCopy", "()V", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;", "promoDetails", "Lcom/disney/wdpro/opp/dine/ui/model/OfferDetailsViewModel;", "mapPromoDetailsToViewModel", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;)Lcom/disney/wdpro/opp/dine/ui/model/OfferDetailsViewModel;", "setOfferDetails", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "promoUuid", "trackStateOfferDetailsAnalytics", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/analytics/OfferDetailsScreenAnalyticsManager;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsViewModel$MobileOrderOfferDetailsState;", "offerDetailsStateMutable", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getOfferDetailsState", "()Landroidx/lifecycle/m0;", "offerDetailsState", "Companion", "MobileOrderOfferDetailsState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderOfferDetailsViewModel extends r1 {

    @NotNull
    private static final String DEFAULT_DESCRIPTION_SEPARATOR = "\n\n";

    @NotNull
    private final OfferDetailsScreenAnalyticsManager analyticsManager;

    @NotNull
    private final MobileOrderCopyProvider mobileOrderCopyProvider;

    @NotNull
    private final r0<MobileOrderOfferDetailsState> offerDetailsStateMutable;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsViewModel$MobileOrderOfferDetailsState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Init", "ShowOfferDetails", "Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsViewModel$MobileOrderOfferDetailsState$Init;", "Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsViewModel$MobileOrderOfferDetailsState$ShowOfferDetails;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderOfferDetailsState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsViewModel$MobileOrderOfferDetailsState$Init;", "Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsViewModel$MobileOrderOfferDetailsState;", "header", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Init extends MobileOrderOfferDetailsState {
            public static final int $stable = 0;

            @NotNull
            private final String header;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Init(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "header");
                this.header = str;
            }

            @NotNull
            public final String getHeader() {
                return this.header;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsViewModel$MobileOrderOfferDetailsState$ShowOfferDetails;", "Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsViewModel$MobileOrderOfferDetailsState;", "offerDetails", "Lcom/disney/wdpro/opp/dine/ui/model/OfferDetailsViewModel;", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/model/OfferDetailsViewModel;)V", "getOfferDetails", "()Lcom/disney/wdpro/opp/dine/ui/model/OfferDetailsViewModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowOfferDetails extends MobileOrderOfferDetailsState {
            public static final int $stable = 8;

            @NotNull
            private final OfferDetailsViewModel offerDetails;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowOfferDetails(@NotNull OfferDetailsViewModel offerDetailsViewModel) {
                super(null);
                Intrinsics.checkNotNullParameter(offerDetailsViewModel, "offerDetails");
                this.offerDetails = offerDetailsViewModel;
            }

            @NotNull
            public final OfferDetailsViewModel getOfferDetails() {
                return this.offerDetails;
            }
        }

        public /* synthetic */ MobileOrderOfferDetailsState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderOfferDetailsState() {
        }
    }

    @Inject
    public MobileOrderOfferDetailsViewModel(@Named(MobileOrderOfferDetailsModule.MO_OFFER_DETAILS_ANALYTICS_MANAGER_PROVIDER) @NotNull OfferDetailsScreenAnalyticsManager offerDetailsScreenAnalyticsManager, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(offerDetailsScreenAnalyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "mobileOrderCopyProvider");
        this.analyticsManager = offerDetailsScreenAnalyticsManager;
        this.mobileOrderCopyProvider = mobileOrderCopyProvider;
        this.offerDetailsStateMutable = new r0<>();
    }

    private final OfferDetailsViewModel mapPromoDetailsToViewModel(PromoDetails promoDetails) {
        ArrayList arrayList;
        String description = promoDetails.getDescription();
        OfferDetailsDisclaimerRecyclerModel offerDetailsDisclaimerRecyclerModel = null;
        if (m.b(description)) {
            List string = OppStringUtils.parseString(description, DEFAULT_DESCRIPTION_SEPARATOR);
            arrayList = new ArrayList(string.size());
            Iterator it = string.iterator();
            while (it.hasNext()) {
                arrayList.add(new OfferDetailsItemRecyclerModel((String) it.next()));
            }
        } else {
            arrayList = null;
        }
        String disclaimer = promoDetails.getDisclaimer();
        OfferDetailsNameRecyclerModel offerDetailsNameRecyclerModel = new OfferDetailsNameRecyclerModel(promoDetails.getShortDescription());
        if (disclaimer != null && disclaimer.length() != 0) {
            offerDetailsDisclaimerRecyclerModel = new OfferDetailsDisclaimerRecyclerModel(disclaimer);
        }
        return new OfferDetailsViewModel(offerDetailsNameRecyclerModel, arrayList, offerDetailsDisclaimerRecyclerModel);
    }

    private final void setOfferDetailsCopy() {
        this.offerDetailsStateMutable.setValue(new MobileOrderOfferDetailsState.Init(this.mobileOrderCopyProvider.getOfferDetailsHeader()));
    }

    @NotNull
    public final m0<MobileOrderOfferDetailsState> getOfferDetailsState() {
        return this.offerDetailsStateMutable;
    }

    public final void setOfferDetails(@NotNull PromoDetails promoDetails) {
        Intrinsics.checkNotNullParameter(promoDetails, "promoDetails");
        setOfferDetailsCopy();
        this.offerDetailsStateMutable.postValue(new MobileOrderOfferDetailsState.ShowOfferDetails(mapPromoDetailsToViewModel(promoDetails)));
    }

    public final void trackStateOfferDetailsAnalytics(@NotNull String promoUuid) {
        Intrinsics.checkNotNullParameter(promoUuid, "promoUuid");
        this.analyticsManager.trackStatePromotionDetails(promoUuid);
    }
}
