package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.data.EntitlementsDataEvent;
import com.disney.wdpro.ticketsandpasses.data.TicketOrderBundle;
import com.disney.wdpro.ticketsandpasses.data.entitlements.DatedTicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TheatreTicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketOrderEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.exceptions.ServiceException;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.FriendsAndFamilyManager;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.DatedTicket;
import com.disney.wdpro.ticketsandpasses.service.model.DatedTicketOrders;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.Category;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.DiscountGroup;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.EntryItem;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.Policy;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.PriceGrid;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.ProductTypeRequest;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.ProductTypesResponse;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesStringUtils;
import com.google.common.base.p;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes29.dex */
public class ShanghaiEntitlementsManagerImpl extends BaseEntitlementsManager implements EntitlementsManager {
    private static final String AGE_GROUP_ADULT = "adult";
    private static final String AGE_GROUP_CHILD = "child";
    private static final String AGE_GROUP_SENIOR = "senior";
    private static final String CATEGORY_THEATRE_TICKET = "TheaterTickets";
    private static final String CATEGORY_THEME_PARK_TICKETS = "ThemePark";
    public static final String GMT_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm";
    private static final String MOBILE_THEME_PARK_HOW_TO_USE_NON_GOVID_INSTRUCTION = "mobile-theme-park-tickets-eticket-how-to-use-steps-nongovid";
    private static final String MOBILE_THEME_PARK_HOW_TO_USE_NON_GOVID_TITLE = "mobile-theme-park-tickets-eticket-how-to-use-steps-nongovid-title";
    private static final String MOBILE_THEME_PARK_ORDER_CONFIRMATION_GOVID_INSTRUCTION = "mobile-theme-park-tickets-orderconfirmation-eticket-instructions";
    private static final String MOBILE_THEME_PARK_ORDER_CONFIRMATION_GOVID_TITLE = "mobile-theme-park-tickets-orderconfirmation-eticket-instructions-title";
    private static final String PARAM_AFFILIATIONS = "STD_GST";
    private static final String PARAM_DESTINATION_ID = "shdr";
    private static final String PARAM_PRICE_GRID_TYPE = "regular";
    private static final String PARAM_SPECIAL_OFFER = "false";
    private static final String PARAM_STORE_ID = "shdr";
    private static final String PARAM_VIEW = "mobile";
    private static final String THEATER_HOW_TO_USE_STEPS = "theater-tickets-eticket-how-to-use-steps";
    private static final String THEATER_HOW_TO_USE_TITLE = "theater-tickets-eticket-how-to-use-title";
    private static final String THEATER_TICKET_DISCLAMER = "theater-tickets-eticket-disclaimer";
    private static final String THEME_PARK_FINEPRINT = "mobile-theme-park-tickets-orderconfirmation-fineprint";
    public static final String TICKET_NAME = "wdproMobileName";
    private static final Comparator<DatedTicketEntitlement> AGE_GROUP_COMPARATOR = new Comparator<DatedTicketEntitlement>() { // from class: com.disney.wdpro.ticketsandpasses.ui.managers.ShanghaiEntitlementsManagerImpl.1
        @Override // java.util.Comparator
        public int compare(DatedTicketEntitlement datedTicketEntitlement, DatedTicketEntitlement datedTicketEntitlement2) {
            String ageGroup = datedTicketEntitlement.getAgeGroup();
            String ageGroup2 = datedTicketEntitlement2.getAgeGroup();
            if (ageGroup.equalsIgnoreCase(ShanghaiEntitlementsManagerImpl.AGE_GROUP_SENIOR) && ageGroup2.equalsIgnoreCase(ShanghaiEntitlementsManagerImpl.AGE_GROUP_ADULT)) {
                return 1;
            }
            if (ageGroup.equalsIgnoreCase(ShanghaiEntitlementsManagerImpl.AGE_GROUP_CHILD) && ageGroup2.equalsIgnoreCase(ShanghaiEntitlementsManagerImpl.AGE_GROUP_ADULT)) {
                return 1;
            }
            return (ageGroup.equalsIgnoreCase(ShanghaiEntitlementsManagerImpl.AGE_GROUP_SENIOR) && ageGroup2.equalsIgnoreCase(ShanghaiEntitlementsManagerImpl.AGE_GROUP_CHILD)) ? 1 : -1;
        }
    };
    private static final Comparator<Entitlement> DURATION_COMPARATOR = new Comparator<Entitlement>() { // from class: com.disney.wdpro.ticketsandpasses.ui.managers.ShanghaiEntitlementsManagerImpl.2
        private int dayCount(Entitlement entitlement) {
            int i = AnonymousClass3.$SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[entitlement.getType().ordinal()];
            if (i == 1) {
                return ((DatedTicketEntitlement) entitlement).getNumOfDays();
            }
            if (i != 2) {
                return 1;
            }
            return ((TicketOrderEntitlement) entitlement).getNumOfDays();
        }

        @Override // java.util.Comparator
        public int compare(Entitlement entitlement, Entitlement entitlement2) {
            return Integer.valueOf(dayCount(entitlement)).compareTo(Integer.valueOf(dayCount(entitlement2)));
        }
    };

    /* JADX INFO: renamed from: com.disney.wdpro.ticketsandpasses.ui.managers.ShanghaiEntitlementsManagerImpl$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type;

        static {
            int[] iArr = new int[Entitlement.Type.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type = iArr;
            try {
                iArr[Entitlement.Type.DATED_THEME_TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[Entitlement.Type.TICKET_ORDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class ProductInstanceIdToProductTypeInfo {
        private String ageGroup;
        private String categoryId;
        private Map<String, String> keyToText;
        private String ticketName;

        public ProductInstanceIdToProductTypeInfo(String str, String str2, Map<String, String> map, String str3) {
            this.categoryId = str;
            this.ageGroup = str2;
            this.keyToText = map;
            this.ticketName = str3;
        }

        public String getAgeGroup() {
            return this.ageGroup;
        }

        public String getCategoryId() {
            return this.categoryId;
        }

        public Map<String, String> getKeyToText() {
            return this.keyToText;
        }

        public String getTicketName() {
            return this.ticketName;
        }
    }

    @Inject
    public ShanghaiEntitlementsManagerImpl(UserApiClient userApiClient, ProfileManager profileManager, TicketsAndPassesApiClient ticketsAndPassesApiClient, TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, FriendsAndFamilyManager friendsAndFamilyManager, o oVar, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, x xVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, AvatarApiClient avatarApiClient, AuthenticationManager authenticationManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        super(userApiClient, profileManager, ticketsAndPassesApiClient, ticketsAndPassesTmsApiClient, friendsAndFamilyManager, oVar, ticketsAndPassesConfiguration, xVar, tnPClientServicesNewRelicCrashHelper, avatarApiClient, authenticationManager, remoteConfiguration, aVar);
    }

    private SimpleDateFormat getDateFormat(String str) {
        if (str.equalsIgnoreCase(CATEGORY_THEATRE_TICKET)) {
            return Locale.getDefault().getLanguage().equalsIgnoreCase(Locale.CHINA.getLanguage()) ? new SimpleDateFormat("yyyy年MM月dd日EEEE, HH:mm") : new SimpleDateFormat("EEE MMM dd, yyyy, HH:mm");
        }
        return Locale.getDefault().getLanguage().equalsIgnoreCase(Locale.CHINA.getLanguage()) ? new SimpleDateFormat("yyyy年MM月dd日EEEE") : new SimpleDateFormat("EEEE, MMMM d, yyyy");
    }

    private String getDateString(Calendar calendar, Calendar calendar2, int i, SimpleDateFormat simpleDateFormat) {
        String str = simpleDateFormat.format(calendar.getTime());
        if (i <= 1) {
            return str;
        }
        return str + TicketsAndPassesStringUtils.VALID_NEW_LINE + simpleDateFormat.format(calendar2.getTime());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ticketsandpasses.exceptions.ServiceException */
    private void getDatedTicketFetched(DatedTicketOrders datedTicketOrders, ProductTypesResponse productTypesResponse, List<Entitlement> list) throws ServiceException, ParseException {
        String str;
        String str2;
        String str3;
        ArrayList arrayList;
        ShanghaiEntitlementsManagerImpl shanghaiEntitlementsManagerImpl = this;
        Map<String, ProductInstanceIdToProductTypeInfo> mapMakeProductInstanceIdToProductTypeInfo = shanghaiEntitlementsManagerImpl.makeProductInstanceIdToProductTypeInfo(productTypesResponse);
        ArrayList arrayListI = q1.i();
        ArrayList arrayListI2 = q1.i();
        ArrayList arrayListI3 = q1.i();
        ArrayList arrayListI4 = q1.i();
        LinkedHashMap linkedHashMapX = t1.x();
        Iterator<Map.Entry<String, List<DatedTicket>>> it = datedTicketOrders.getTickets().entrySet().iterator();
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String string = null;
        String str7 = null;
        boolean z = false;
        while (it.hasNext()) {
            for (DatedTicket datedTicket : it.next().getValue()) {
                String productInstanceId = datedTicket.getProductInstanceId();
                boolean z2 = z;
                if (productInstanceId == null || mapMakeProductInstanceIdToProductTypeInfo.get(productInstanceId) == null) {
                    Map<String, ProductInstanceIdToProductTypeInfo> map = mapMakeProductInstanceIdToProductTypeInfo;
                    ArrayList arrayList2 = arrayListI;
                    ArrayList arrayList3 = arrayListI3;
                    ArrayList arrayList4 = arrayListI4;
                    LinkedHashMap linkedHashMap = linkedHashMapX;
                    SimpleDateFormat dateFormat = shanghaiEntitlementsManagerImpl.getDateFormat("ThemePark");
                    Calendar formattedCalendar = shanghaiEntitlementsManagerImpl.getFormattedCalendar(datedTicket.getStartDateTime());
                    Calendar formattedCalendar2 = shanghaiEntitlementsManagerImpl.getFormattedCalendar(datedTicket.getEndDateTime());
                    int numberOfDays = shanghaiEntitlementsManagerImpl.getNumberOfDays(formattedCalendar, formattedCalendar2);
                    arrayList3.add(new DatedTicketEntitlement.Builder().setAgeGroup(AGE_GROUP_SENIOR).setStartDate(formattedCalendar).setEndDate(formattedCalendar2).setDate(shanghaiEntitlementsManagerImpl.getDateString(formattedCalendar, formattedCalendar2, numberOfDays, dateFormat)).setNumOfDays(numberOfDays).setPolicyContent("").setFinePrint("").setPolicyTitle("").setEntitlementId(datedTicket.getVisualId().d() ? (String) datedTicket.getVisualId().c() : "").setStatus(datedTicket.getStatus()).build());
                    shanghaiEntitlementsManagerImpl = this;
                    z = z2;
                    mapMakeProductInstanceIdToProductTypeInfo = map;
                    arrayListI3 = arrayList3;
                    linkedHashMapX = linkedHashMap;
                    arrayListI4 = arrayList4;
                    arrayListI = arrayList2;
                } else {
                    ProductInstanceIdToProductTypeInfo productInstanceIdToProductTypeInfo = mapMakeProductInstanceIdToProductTypeInfo.get(productInstanceId);
                    Iterator<Map.Entry<String, String>> it2 = productInstanceIdToProductTypeInfo.getKeyToText().entrySet().iterator();
                    String str8 = str4;
                    String string2 = str6;
                    String str9 = null;
                    while (true) {
                        if (it2.hasNext()) {
                            Map.Entry<String, String> next = it2.next();
                            String value = next.getValue();
                            String lowerCase = next.getKey().toLowerCase();
                            lowerCase.getClass();
                            switch (lowerCase) {
                                case "theater-tickets-eticket-disclaimer":
                                case "mobile-theme-park-tickets-orderconfirmation-fineprint":
                                    str9 = value;
                                    break;
                                case "mobile-theme-park-tickets-eticket-how-to-use-steps-nongovid-title":
                                    string = TicketsAndPassesStringUtils.getTextforHtml(value).toString();
                                    break;
                                case "mobile-theme-park-tickets-orderconfirmation-eticket-instructions-title":
                                case "theater-tickets-eticket-how-to-use-title":
                                    string2 = TicketsAndPassesStringUtils.getTextforHtml(value).toString();
                                    break;
                                case "theater-tickets-eticket-how-to-use-steps":
                                case "mobile-theme-park-tickets-orderconfirmation-eticket-instructions":
                                    str8 = value;
                                    break;
                                case "mobile-theme-park-tickets-eticket-how-to-use-steps-nongovid":
                                    str5 = value;
                                    break;
                            }
                        } else {
                            String guestName = datedTicket.getGuest().d() ? ((DatedTicket.Guest) datedTicket.getGuest().c()).getGuestName() : y.e(str7);
                            boolean z3 = datedTicket.getVisualId() == null ? true : z2;
                            String string3 = TicketsAndPassesStringUtils.getTextforHtml(productInstanceIdToProductTypeInfo.getTicketName()).toString();
                            String categoryId = productInstanceIdToProductTypeInfo.getCategoryId();
                            String status = datedTicket.getStatus();
                            if (datedTicket.getGovernmentIdLinked()) {
                                String orderConfirmationNumber = datedTicket.getOrderConfirmationNumber();
                                if (!linkedHashMapX.containsKey(orderConfirmationNumber)) {
                                    Profile profile = shanghaiEntitlementsManagerImpl.profileManager.getProfile();
                                    SimpleDateFormat dateFormat2 = shanghaiEntitlementsManagerImpl.getDateFormat(categoryId);
                                    Calendar formattedCalendar3 = shanghaiEntitlementsManagerImpl.getFormattedCalendar(datedTicket.getStartDateTime());
                                    Calendar formattedCalendar4 = shanghaiEntitlementsManagerImpl.getFormattedCalendar(datedTicket.getEndDateTime());
                                    int numberOfDays2 = shanghaiEntitlementsManagerImpl.getNumberOfDays(formattedCalendar3, formattedCalendar4);
                                    linkedHashMapX.put(orderConfirmationNumber, new TicketOrderBundle(datedTicket.getOrderConfirmationNumber(), formattedCalendar3, formattedCalendar4, shanghaiEntitlementsManagerImpl.getDateString(formattedCalendar3, formattedCalendar4, numberOfDays2, dateFormat2), numberOfDays2, (String) profile.getName().getFirstName().g(""), (String) profile.getName().getLastName().g(""), string3, str8, string2, str9, status));
                                }
                                String ageGroup = productInstanceIdToProductTypeInfo.getAgeGroup();
                                ageGroup.getClass();
                                switch (ageGroup) {
                                    case "senior":
                                        ((TicketOrderBundle) linkedHashMapX.get(orderConfirmationNumber)).incrementSenior();
                                        break;
                                    case "adult":
                                        ((TicketOrderBundle) linkedHashMapX.get(orderConfirmationNumber)).incrementAdult();
                                        break;
                                    case "child":
                                        ((TicketOrderBundle) linkedHashMapX.get(orderConfirmationNumber)).incrementChild();
                                        break;
                                }
                                arrayList = arrayListI3;
                                str = str5;
                                str2 = string;
                                str3 = guestName;
                            } else {
                                String str10 = str5;
                                String str11 = string;
                                String str12 = datedTicket.getVisualId().d() ? (String) datedTicket.getVisualId().c() : "";
                                SimpleDateFormat dateFormat3 = shanghaiEntitlementsManagerImpl.getDateFormat(categoryId);
                                Calendar formattedCalendar5 = shanghaiEntitlementsManagerImpl.getFormattedCalendar(datedTicket.getStartDateTime());
                                Calendar formattedCalendar6 = shanghaiEntitlementsManagerImpl.getFormattedCalendar(datedTicket.getEndDateTime());
                                int numberOfDays3 = shanghaiEntitlementsManagerImpl.getNumberOfDays(formattedCalendar5, formattedCalendar6);
                                String dateString = shanghaiEntitlementsManagerImpl.getDateString(formattedCalendar5, formattedCalendar6, numberOfDays3, dateFormat3);
                                if (categoryId.equalsIgnoreCase(CATEGORY_THEATRE_TICKET)) {
                                    str = str10;
                                    str2 = str11;
                                    str3 = guestName;
                                    arrayListI2.add(shanghaiEntitlementsManagerImpl.makeTheaterEntitlement(datedTicket, str12, str8, string2, str9, string3, formattedCalendar5, dateString, status));
                                    arrayList = arrayListI3;
                                } else {
                                    str = str10;
                                    str2 = str11;
                                    str3 = guestName;
                                    arrayList = arrayListI3;
                                    arrayList.add(new DatedTicketEntitlement.Builder().setFullName(str3).setAgeGroup(productInstanceIdToProductTypeInfo.getAgeGroup()).setStartDate(formattedCalendar5).setEndDate(formattedCalendar6).setDate(dateString).setNumOfDays(numberOfDays3).setPolicyContent(str).setFinePrint(str9).setPolicyTitle(str2).setEntitlementName(string3).setDetailedName(string3).setEntitlementId(str12).setStatus(status).build());
                                }
                            }
                            arrayListI3 = arrayList;
                            str5 = str;
                            str7 = str3;
                            string = str2;
                            linkedHashMapX = linkedHashMapX;
                            arrayListI4 = arrayListI4;
                            arrayListI = arrayListI;
                            str4 = str8;
                            str6 = string2;
                            z = z3;
                            mapMakeProductInstanceIdToProductTypeInfo = mapMakeProductInstanceIdToProductTypeInfo;
                        }
                    }
                }
            }
            boolean z4 = z;
            Map<String, ProductInstanceIdToProductTypeInfo> map2 = mapMakeProductInstanceIdToProductTypeInfo;
            ArrayList arrayList5 = arrayListI;
            ArrayList arrayList6 = arrayListI3;
            ArrayList arrayList7 = arrayListI4;
            LinkedHashMap linkedHashMap2 = linkedHashMapX;
            for (TicketOrderBundle ticketOrderBundle : linkedHashMap2.values()) {
                arrayList5.add(new TicketOrderEntitlement.Builder().setFirstName(ticketOrderBundle.getFirstName()).setLastName(ticketOrderBundle.getLastName()).setConfirmationNumber(ticketOrderBundle.getOrderConfirmationNumber()).setStartDate(ticketOrderBundle.getStartDate()).setEndDate(ticketOrderBundle.getEndDate()).setNumOfDays(ticketOrderBundle.getNumOfDays()).setDate(ticketOrderBundle.getDate()).setAdult(ticketOrderBundle.getAdult()).setChild(ticketOrderBundle.getChild()).setSenior(ticketOrderBundle.getSenior()).setPolicyContent(ticketOrderBundle.getPolicy()).setPolicyTitle(ticketOrderBundle.getPolicyTitle()).setFinePrint(ticketOrderBundle.getTicketFinePrint()).setDetailedName(ticketOrderBundle.getTicketName()).setEntitlementName(ticketOrderBundle.getTicketName()).setStatus(ticketOrderBundle.getStatus()).build());
            }
            linkedHashMap2.clear();
            Collections.sort(arrayList6, AGE_GROUP_COMPARATOR);
            Comparator<Entitlement> comparator = DURATION_COMPARATOR;
            Collections.sort(arrayList6, comparator);
            Collections.sort(arrayList5, comparator);
            arrayList7.addAll(arrayList5);
            arrayList5.clear();
            arrayList7.addAll(arrayList6);
            arrayList6.clear();
            arrayList7.addAll(arrayListI2);
            arrayListI2.clear();
            z = z4;
            mapMakeProductInstanceIdToProductTypeInfo = map2;
            arrayListI4 = arrayList7;
            arrayListI3 = arrayList6;
            arrayListI = arrayList5;
            linkedHashMapX = linkedHashMap2;
            shanghaiEntitlementsManagerImpl = this;
        }
        list.addAll(arrayListI4);
        if (z) {
            throw new ServiceException("Service has returned at least one ticket with null barcode");
        }
    }

    private Calendar getFormattedCalendar(String str) throws ParseException {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new SimpleDateFormat(GMT_DATE_FORMAT).parse(str));
        calendar.setTimeZone(DisneyThemePark.SHDR.getTimeZone());
        return calendar;
    }

    private int getNumberOfDays(Calendar calendar, Calendar calendar2) {
        return ((int) TimeUnit.DAYS.convert(calendar2.getTime().getTime() - calendar.getTime().getTime(), TimeUnit.MILLISECONDS)) + 1;
    }

    private Map<String, ProductInstanceIdToProductTypeInfo> makeProductInstanceIdToProductTypeInfo(ProductTypesResponse productTypesResponse) {
        ConcurrentMap concurrentMapR = t1.r();
        if (productTypesResponse != null && productTypesResponse.getEntries() != null) {
            for (EntryItem entryItem : productTypesResponse.getEntries()) {
                p<Map<String, Policy>> policies = entryItem.getPolicies();
                ConcurrentMap concurrentMapR2 = t1.r();
                if (policies.d()) {
                    for (Map.Entry entry : ((Map) policies.c()).entrySet()) {
                        concurrentMapR2.put((String) entry.getKey(), ((Policy) entry.getValue()).getDescriptions().entrySet().iterator().next().getValue().getText());
                    }
                }
                Category category = entryItem.getCategory();
                if (entryItem.getDiscountGroups().d()) {
                    for (DiscountGroup discountGroup : (List) entryItem.getDiscountGroups().c()) {
                        if (discountGroup.getPriceGrids().d()) {
                            for (PriceGrid priceGrid : (List) discountGroup.getPriceGrids().c()) {
                                concurrentMapR.put(priceGrid.getProductInstanceId(), new ProductInstanceIdToProductTypeInfo(category.getId(), priceGrid.getAgeGroup(), concurrentMapR2, priceGrid.getNames().get(TICKET_NAME).getHtml()));
                            }
                        }
                    }
                }
            }
        }
        return concurrentMapR;
    }

    private Entitlement makeTheaterEntitlement(DatedTicket datedTicket, String str, String str2, String str3, String str4, String str5, Calendar calendar, String str6, String str7) {
        String str8;
        String str9;
        String str10;
        if (datedTicket.getRowName().d() && datedTicket.getSeatName().d() && datedTicket.getSectionName().d()) {
            str8 = (String) datedTicket.getSectionName().c();
            str10 = (String) datedTicket.getRowName().c();
            str9 = (String) datedTicket.getSeatName().c();
        } else {
            str8 = "";
            str9 = "";
            str10 = str9;
        }
        return new TheatreTicketEntitlement.Builder().setSectionName(str8).setRowName(str10).setSeatName(str9).setPlayDate(calendar).setFormattedPlayDate(str6).setPolicyTitle(str3).setPolicyContent(str2).setFinePrint(str4).setEntitlementName(str5).setDetailedName(str5).setStatus(str7).setEntitlementId(str).build();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ticketsandpasses.exceptions.ServiceException */
    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.BaseEntitlementsManager
    public EntitlementsDataEvent getDataEvent(BaseEntitlementsManager.FetchResults fetchResults) {
        if (fetchResults.isEmptyAccount) {
            return new EntitlementsDataEvent.Builder().setIsEmptyAccount(true).setEntitlements(q1.i()).build();
        }
        if (!fetchResults.isContentComplete) {
            return new EntitlementsDataEvent.Builder().setError(new Throwable("No fetches successful")).build();
        }
        ArrayList arrayListI = q1.i();
        DatedTicketOrders datedTicketOrders = fetchResults.datedTicketOrders;
        if (datedTicketOrders != null) {
            try {
                getDatedTicketFetched(datedTicketOrders, fetchResults.productTypesResponse, arrayListI);
            } catch (ParseException e) {
                fetchResults.isContentComplete = false;
                e.getMessage();
            } catch (ServiceException e2) {
                fetchResults.isContentComplete = false;
                e2.getMessage();
            }
        }
        return new EntitlementsDataEvent.Builder().setEntitlements(arrayListI).setIsContentComplete(fetchResults.isContentComplete).build();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.BaseEntitlementsManager
    public List<Runnable> getRunnables(String str, p pVar, BaseEntitlementsManager.FetchResults fetchResults, DisneyThemePark disneyThemePark) {
        ArrayList arrayListI = q1.i();
        BaseEntitlementsManager.UserDatedTicketsFetchTask userDatedTicketsFetchTask = new BaseEntitlementsManager.UserDatedTicketsFetchTask(fetchResults, str);
        fetchResults.downloadRequestsCount++;
        arrayListI.add(userDatedTicketsFetchTask);
        BaseEntitlementsManager.ProductTypesFetchTask productTypesFetchTask = new BaseEntitlementsManager.ProductTypesFetchTask(fetchResults, new ProductTypeRequest(PARAM_PRICE_GRID_TYPE, PARAM_SPECIAL_OFFER, PARAM_AFFILIATIONS, "shdr", PARAM_VIEW, "shdr"));
        fetchResults.downloadRequestsCount++;
        arrayListI.add(productTypesFetchTask);
        return arrayListI;
    }
}
