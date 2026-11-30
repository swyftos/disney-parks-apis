package com.disney.wdpro.dine.mvvm.booking.confirm.review;

import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.service.manager.SubmitDineOrderModel;
import com.disney.wdpro.service.business.dining.DineOrderConfirmation;
import com.disney.wdpro.service.model.dining.DiningOrderAddOns;
import com.disney.wdpro.service.model.dining.Prepaid;
import com.disney.wdpro.service.model.itinerary.Allergy;
import com.disney.wdpro.service.model.itinerary.Link;
import com.disney.wdpro.service.model.itinerary.SpecialRequest;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001Bw\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001a¨\u0006'"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/ItineraryCacheDiningModel;", "", "submitDineOrderModel", "Lcom/disney/wdpro/dine/service/manager/SubmitDineOrderModel;", CBDineDetailConstants.CONFIRMATION_NUMBER, "", "confirmationLinks", "", "Lcom/disney/wdpro/service/model/itinerary/Link;", "diningOrderAddOns", "Lcom/disney/wdpro/service/model/dining/DiningOrderAddOns;", "allergies", "", "Lcom/disney/wdpro/service/model/itinerary/Allergy;", "specialRequests", "Lcom/disney/wdpro/service/model/itinerary/SpecialRequest;", "prepaid", "Lcom/disney/wdpro/service/model/dining/Prepaid;", "preOrder", "Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation$PreOrder;", "dineEventFacilityId", "<init>", "(Lcom/disney/wdpro/dine/service/manager/SubmitDineOrderModel;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/service/model/dining/DiningOrderAddOns;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/service/model/dining/Prepaid;Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation$PreOrder;Ljava/lang/String;)V", "getSubmitDineOrderModel", "()Lcom/disney/wdpro/dine/service/manager/SubmitDineOrderModel;", "getConfirmationNumber", "()Ljava/lang/String;", "getConfirmationLinks", "()Ljava/util/Map;", "getDiningOrderAddOns", "()Lcom/disney/wdpro/service/model/dining/DiningOrderAddOns;", "getAllergies", "()Ljava/util/List;", "getSpecialRequests", "getPrepaid", "()Lcom/disney/wdpro/service/model/dining/Prepaid;", "getPreOrder", "()Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation$PreOrder;", "getDineEventFacilityId", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ItineraryCacheDiningModel {

    @Nullable
    private final List<Allergy> allergies;

    @Nullable
    private final Map<String, Link> confirmationLinks;

    @NotNull
    private final String confirmationNumber;

    @Nullable
    private final String dineEventFacilityId;

    @Nullable
    private final DiningOrderAddOns diningOrderAddOns;

    @Nullable
    private final DineOrderConfirmation.PreOrder preOrder;

    @Nullable
    private final Prepaid prepaid;

    @Nullable
    private final List<SpecialRequest> specialRequests;

    @Nullable
    private final SubmitDineOrderModel submitDineOrderModel;

    public ItineraryCacheDiningModel(@Nullable SubmitDineOrderModel submitDineOrderModel, @NotNull String str, @Nullable Map<String, ? extends Link> map, @Nullable DiningOrderAddOns diningOrderAddOns, @Nullable List<? extends Allergy> list, @Nullable List<? extends SpecialRequest> list2, @Nullable Prepaid prepaid, @Nullable DineOrderConfirmation.PreOrder preOrder, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, CBDineDetailConstants.CONFIRMATION_NUMBER);
        this.submitDineOrderModel = submitDineOrderModel;
        this.confirmationNumber = str;
        this.confirmationLinks = map;
        this.diningOrderAddOns = diningOrderAddOns;
        this.allergies = list;
        this.specialRequests = list2;
        this.prepaid = prepaid;
        this.preOrder = preOrder;
        this.dineEventFacilityId = str2;
    }

    @Nullable
    public final List<Allergy> getAllergies() {
        return this.allergies;
    }

    @Nullable
    public final Map<String, Link> getConfirmationLinks() {
        return this.confirmationLinks;
    }

    @NotNull
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    public final String getDineEventFacilityId() {
        return this.dineEventFacilityId;
    }

    @Nullable
    public final DiningOrderAddOns getDiningOrderAddOns() {
        return this.diningOrderAddOns;
    }

    @Nullable
    public final DineOrderConfirmation.PreOrder getPreOrder() {
        return this.preOrder;
    }

    @Nullable
    public final Prepaid getPrepaid() {
        return this.prepaid;
    }

    @Nullable
    public final List<SpecialRequest> getSpecialRequests() {
        return this.specialRequests;
    }

    @Nullable
    public final SubmitDineOrderModel getSubmitDineOrderModel() {
        return this.submitDineOrderModel;
    }
}
