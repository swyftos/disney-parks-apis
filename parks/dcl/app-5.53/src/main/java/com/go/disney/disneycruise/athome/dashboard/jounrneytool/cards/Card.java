package com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards;

import com.go.disney.disneycruise.athome.data.secondarycard.AirCardModel;
import com.go.disney.disneycruise.athome.data.secondarycard.CardRules;
import com.go.disney.disneycruise.athome.data.secondarycard.DiningRotationModel;
import com.go.disney.disneycruise.athome.data.secondarycard.GetStartedCardRules;
import com.go.disney.disneycruise.athome.data.secondarycard.GroundTransferModel;
import com.go.disney.disneycruise.athome.data.secondarycard.PrepaidGratuityModel;
import com.go.disney.disneycruise.athome.data.secondarycard.SpecialRequestModel;
import com.go.disney.disneycruise.athome.data.secondarycard.VPPModel;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData.Builder;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public abstract class Card {
    private CardRules cardRules;

    public abstract int getCardType();

    public abstract int getTitle();

    public abstract int getViewLayout();

    private void setCardRules(CardRules cardRules) {
        this.cardRules = cardRules;
    }

    public final CardRules getCardRules() {
        return this.cardRules;
    }

    public final void buildCardRules(CustomCardData data, CustomCardData common, boolean cardAcknowledged, AtHomeAnalytics atHomeAnalytics, AtHomeConfigPreference atHomeConfigPreference) {
        Objects.requireNonNull(data);
        CardRules cardRulesBuildRules = buildRules(data.new Builder(common, atHomeAnalytics).setAcknowledged(cardAcknowledged), atHomeConfigPreference);
        if (cardRulesBuildRules != null) {
            setCardRules(cardRulesBuildRules);
            return;
        }
        throw new IllegalStateException("Card type " + getCardType() + " must have Card Rules");
    }

    private CardRules buildRules(CustomCardData.Builder builder, AtHomeConfigPreference atHomeConfigPreference) {
        int cardType = getCardType();
        if (cardType != 40) {
            switch (cardType) {
                case 13:
                    return new GetStartedCardRules(builder.build());
                case 14:
                    return new DiningRotationModel(builder.dineSeatingPreference().build(), Boolean.valueOf(atHomeConfigPreference.isDiningWaitlistFeatureEnabled()));
                case 15:
                    return new VPPModel(builder.vppModifiable().guestCount().vppCoveredGuestCount().vppPartialDecline().vppCanViewInsurance().build());
                case 16:
                    return new GroundTransferModel(builder.groundCoveredGuestCount().bookedGuestCount().guestCount().groundPartialDecline().groundModifiable().build());
                case 17:
                    return new AirCardModel(builder.freezeWindows().canViewFlight().build());
                case 18:
                    return new SpecialRequestModel(builder.dietaryRequestFiled().childAmenitiesFiled().celebrationRequestsFiled().dietaryRequestModifiable().childAmenitiesModifiable().specialRequestOrServices().celebrationRequestsModifiable().build());
                default:
                    return null;
            }
        }
        return new PrepaidGratuityModel(builder.prepaidGratuities().build());
    }
}
