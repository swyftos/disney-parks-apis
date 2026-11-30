package com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.CalendarDate;
import com.disney.wdpro.ticketcommerce.mvp.models.CalendarPricing;
import com.disney.wdpro.ticketcommerce.mvp.models.DayInformation;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductInformation;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.flutter.ui.TicketsAndPassesFlutterActivity;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB?\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/presenters/delegates/calendar/KCalendarDelegateImpl;", "Lcom/disney/wdpro/ticketcommerce/mvp/presenters/delegates/calendar/CalendarDelegateImpl;", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/CalendarInteractor;", "calendarInteractor", "Lcom/disney/wdpro/ticketcommerce/ui/util/provider/TicketCommerceResourceProvider;", "ticketCommerceResourceProvider", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "couchbaseResourceManager", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/ticketcommerce/mvp/interactors/CalendarInteractor;Lcom/disney/wdpro/ticketcommerce/ui/util/provider/TicketCommerceResourceProvider;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/ticketcommerce/mvp/presenters/delegates/calendar/CalendarParams;", TicketsAndPassesFlutterActivity.PARAMS_KEY, "Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;", TicketCommerceConstants.AGE_GROUP_OPTION_TYPE, "Lcom/disney/wdpro/ticketcommerce/mvp/models/CalendarPricing;", "getCalendarPricing", "(Lcom/disney/wdpro/ticketcommerce/mvp/presenters/delegates/calendar/CalendarParams;Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;)Lcom/disney/wdpro/ticketcommerce/mvp/models/CalendarPricing;", "", "Lcom/disney/wdpro/ticketcommerce/ui/model/PartyMixItem;", "getPartyMixItems", "(Lcom/disney/wdpro/ticketcommerce/mvp/presenters/delegates/calendar/CalendarParams;)Ljava/util/List;", "updatePartyMixItems", "Companion", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKCalendarDelegateImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KCalendarDelegateImpl.kt\ncom/disney/wdpro/ticketcommerce/mvp/presenters/delegates/calendar/KCalendarDelegateImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n216#2,2:111\n1869#3,2:113\n774#3:115\n865#3,2:116\n774#3:118\n865#3,2:119\n295#3,2:121\n*S KotlinDebug\n*F\n+ 1 KCalendarDelegateImpl.kt\ncom/disney/wdpro/ticketcommerce/mvp/presenters/delegates/calendar/KCalendarDelegateImpl\n*L\n32#1:111,2\n59#1:113,2\n84#1:115\n84#1:116,2\n98#1:118\n98#1:119,2\n100#1:121,2\n*E\n"})
public final class KCalendarDelegateImpl extends CalendarDelegateImpl {
    private static final int ONE_DAY = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public KCalendarDelegateImpl(@Nullable CalendarInteractor calendarInteractor, @Nullable TicketCommerceResourceProvider ticketCommerceResourceProvider, @Nullable x xVar, @NotNull CouchbaseResourceManager couchbaseResourceManager, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        super(calendarInteractor, ticketCommerceResourceProvider, xVar, couchbaseResourceManager, remoteConfiguration, aVar);
        Intrinsics.checkNotNullParameter(couchbaseResourceManager, "couchbaseResourceManager");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
    }

    private final CalendarPricing getCalendarPricing(CalendarParams params, AgeGroup ageGroup) {
        Object obj;
        Object next;
        List<DayInformation> dayInformationList;
        Object next2;
        CalendarDate startCalendarDate;
        List<CalendarPricing> pricesList;
        List<DayInformation> dayInformationList2;
        Object next3;
        CalendarDate startCalendarDate2;
        List<CalendarPricing> pricesList2;
        List<String> featureIds;
        List<ProductInformation> productInformationList = params.getSellableProduct().getProductInformationList();
        Intrinsics.checkNotNullExpressionValue(productInformationList, "getProductInformationList(...)");
        Iterator<T> it = productInformationList.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ProductInformation) next).getAgeGroup() != ageGroup);
        ProductInformation productInformation = (ProductInformation) next;
        if (params.getFacilityId() == null) {
            if (productInformation == null || (dayInformationList = productInformation.getDayInformationList()) == null) {
                return null;
            }
            Iterator<T> it2 = dayInformationList.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (((DayInformation) next2).getDayNumber() != params.getNumberOfDays());
            DayInformation dayInformation = (DayInformation) next2;
            if (dayInformation == null || (startCalendarDate = getStartCalendarDate(params.getNumberOfDays())) == null || (pricesList = startCalendarDate.getPricesList()) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : pricesList) {
                if (((CalendarPricing) obj2).getAgeGroup() == ageGroup) {
                    arrayList.add(obj2);
                }
            }
            for (Object obj3 : arrayList) {
                if (Intrinsics.areEqual(((CalendarPricing) obj3).getId(), dayInformation.getProductInstanceId())) {
                    obj = obj3;
                    break;
                }
            }
            return (CalendarPricing) obj;
        }
        if (productInformation == null || (dayInformationList2 = productInformation.getDayInformationList()) == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj4 : dayInformationList2) {
            if (((DayInformation) obj4).getDayNumber() == 1) {
                arrayList2.add(obj4);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
            DayInformation dayInformation2 = (DayInformation) next3;
            if (dayInformation2 != null && (featureIds = dayInformation2.getFeatureIds()) != null && featureIds.contains(params.getFacilityId())) {
                break;
            }
        }
        DayInformation dayInformation3 = (DayInformation) next3;
        if (dayInformation3 == null || (startCalendarDate2 = getStartCalendarDate(params.getNumberOfDays())) == null || (pricesList2 = startCalendarDate2.getPricesList()) == null) {
            return null;
        }
        for (Object obj5 : pricesList2) {
            if (Intrinsics.areEqual(((CalendarPricing) obj5).getId(), dayInformation3.getProductInstanceId())) {
                obj = obj5;
                break;
            }
        }
        return (CalendarPricing) obj;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl, com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    @NotNull
    public List<PartyMixItem> getPartyMixItems(@NotNull CalendarParams params) {
        Intrinsics.checkNotNullParameter(params, TicketsAndPassesFlutterActivity.PARAMS_KEY);
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        if (params.getDayItem() != null) {
            Map<AgeGroup, CalendarPricing> pricePerAgeGroup = getStartCalendarDateFromService(params.getDayItem().getNumberOfDays()).getPricePerAgeGroup();
            Intrinsics.checkNotNullExpressionValue(pricePerAgeGroup, "getPricePerAgeGroup(...)");
            for (Map.Entry<AgeGroup, CalendarPricing> entry : pricePerAgeGroup.entrySet()) {
                AgeGroup key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                CalendarPricing calendarPricing = getCalendarPricing(params, key);
                ProductPricing productPricing = calendarPricing != null ? calendarPricing.getProductPricing() : null;
                if (productPricing != null) {
                    PartyMixItem partyMixItem = new PartyMixItem(entry.getKey(), entry.getKey() == AgeGroup.ADULT ? this.couchbaseResourceManager.getSelectPartyString(CouchbaseResourceConstants.ADULT_AGE) : this.couchbaseResourceManager.getSelectPartyString(CouchbaseResourceConstants.CHILD_AGE), productPricing.getSubtotal(), productPricing, entry.getKey().getStartAge());
                    partyMixItem.setProductInstanceId(calendarPricing.getId());
                    Iterator<ProductInformation> it = params.getSellableProduct().getProductInformationList().iterator();
                    while (it.hasNext()) {
                        for (DayInformation dayInformation : it.next().getDayInformationList()) {
                            if (dayInformation.getDayNumber() == params.getDayItem().getNumberOfDays() && Intrinsics.areEqual(dayInformation.getProductInstanceId(), calendarPricing.getId())) {
                                partyMixItem.setSku(dayInformation.getSku());
                            }
                        }
                    }
                    arrayListI.add(partyMixItem);
                }
            }
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl, com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    @Nullable
    public List<PartyMixItem> updatePartyMixItems(@NotNull CalendarParams params) {
        Intrinsics.checkNotNullParameter(params, TicketsAndPassesFlutterActivity.PARAMS_KEY);
        List<PartyMixItem> partyMixItemList = params.getPartyMixItemList();
        getStartCalendarDateFromService(params.getNumberOfDays());
        Intrinsics.checkNotNull(partyMixItemList);
        for (PartyMixItem partyMixItem : partyMixItemList) {
            AgeGroup ageGroup = partyMixItem.getAgeGroup();
            Intrinsics.checkNotNullExpressionValue(ageGroup, "getAgeGroup(...)");
            CalendarPricing calendarPricing = getCalendarPricing(params, ageGroup);
            ProductPricing productPricing = calendarPricing != null ? calendarPricing.getProductPricing() : null;
            if (productPricing != null) {
                partyMixItem.setVisualPrice(productPricing.getSubtotal());
                partyMixItem.setProductPricing(productPricing);
                partyMixItem.setProductInstanceId(calendarPricing.getId());
                Iterator<ProductInformation> it = params.getSellableProduct().getProductInformationList().iterator();
                while (it.hasNext()) {
                    for (DayInformation dayInformation : it.next().getDayInformationList()) {
                        if (dayInformation.getDayNumber() == params.getNumberOfDays() && Intrinsics.areEqual(dayInformation.getProductInstanceId(), calendarPricing.getId())) {
                            partyMixItem.setSku(dayInformation.getSku());
                        }
                    }
                }
            }
        }
        return partyMixItemList;
    }
}
