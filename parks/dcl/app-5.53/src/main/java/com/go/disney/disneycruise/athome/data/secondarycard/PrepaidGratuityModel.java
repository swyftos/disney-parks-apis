package com.go.disney.disneycruise.athome.data.secondarycard;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.fragment.MyPlansFragment;
import com.go.disney.disneycruise.athome.model.reservation.ContentCardDetail;
import com.go.disney.disneycruise.athome.model.reservation.PrepaidGratuities;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrepaidGratuityModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\u000bH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0017J\n\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/athome/data/secondarycard/PrepaidGratuityModel;", "Lcom/go/disney/disneycruise/athome/data/secondarycard/CardRules;", "attrs", "Lcom/go/disney/disneycruise/athome/model/secondarycard/CustomCardData;", "<init>", "(Lcom/go/disney/disneycruise/athome/model/secondarycard/CustomCardData;)V", "getAttrs", "()Lcom/go/disney/disneycruise/athome/model/secondarycard/CustomCardData;", "prepaidGratuities", "Lcom/go/disney/disneycruise/athome/model/reservation/PrepaidGratuities;", "getActionStrings", "", "getCloseString", "", "getOpenString", "getTitleStatus", MyPlansFragment.IS_CLOSED, "", "getDescription", "getOpenAcknowledgedData", "getConfirmationNo", "", "isPrepaidGratuityCard", "getDashboardCardDetails", "Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;", "getAcknowledgedCardDetails", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PrepaidGratuityModel implements CardRules {
    public static final int $stable = 8;
    private final CustomCardData attrs;
    private PrepaidGratuities prepaidGratuities;

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int[] getActionStrings() {
        return new int[0];
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int[] getOpenAcknowledgedData() {
        return new int[0];
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public boolean isPrepaidGratuityCard() {
        return true;
    }

    public PrepaidGratuityModel(CustomCardData customCardData) {
        Intrinsics.checkNotNullParameter(customCardData, "attrs");
        this.attrs = customCardData;
        this.prepaidGratuities = customCardData.getPrepaidGratuities();
    }

    public final CustomCardData getAttrs() {
        return this.attrs;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getCloseString() {
        return CardRules.NIL;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getOpenString() {
        return CardRules.NIL;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getTitleStatus() {
        return CardRules.NIL;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public boolean isClosed() {
        return this.attrs.isFreezeWindow() || this.attrs.isAcknowledged();
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getDescription() {
        return CardRules.NIL;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public String getConfirmationNo() {
        String confirmationNo = this.attrs.getConfirmationNo();
        Intrinsics.checkNotNullExpressionValue(confirmationNo, "getConfirmationNo(...)");
        return confirmationNo;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public ContentCardDetail getDashboardCardDetails() {
        PrepaidGratuities prepaidGratuities = this.prepaidGratuities;
        if (prepaidGratuities != null) {
            return prepaidGratuities.getDashboardCard();
        }
        return null;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public ContentCardDetail getAcknowledgedCardDetails() {
        PrepaidGratuities prepaidGratuities = this.prepaidGratuities;
        if (prepaidGratuities != null) {
            return prepaidGratuities.getAcknowledgedCard();
        }
        return null;
    }
}
