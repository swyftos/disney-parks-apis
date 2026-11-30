package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesComparator;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.data.EntitlementsDataEvent;
import com.disney.wdpro.ticketsandpasses.data.TicketCalendarDetails;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.exceptions.ServiceException;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.FriendsAndFamilyManager;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.TicketAndPassesServiceConstants;
import com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.tms.EntitlementRequestData;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.CalendarNameDetail;
import com.disney.wdpro.ticketsandpasses.service.model.DatedTicketOrders;
import com.disney.wdpro.ticketsandpasses.service.model.EntitlementDTO;
import com.disney.wdpro.ticketsandpasses.service.model.Name;
import com.disney.wdpro.ticketsandpasses.service.model.Ticket;
import com.disney.wdpro.ticketsandpasses.service.model.TicketOrder;
import com.disney.wdpro.ticketsandpasses.service.model.TicketOrders;
import com.disney.wdpro.ticketsandpasses.service.model.UsageType;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.ProductTypeRequest;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.ProductTypesResponse;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.disney.wdpro.ticketsandpasses.ui.listeners.FilterParkHours;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesStringUtils;
import com.disney.wdpro.transportation.car_finder_ui.util.StringUtilsKt;
import com.google.common.base.l;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes29.dex */
public abstract class BaseEntitlementsManager implements EntitlementsManager {
    private static final String AFFILIATION_PREMIER_PASSES_NAME = "Disney Premier Passport";
    private static final String AFFILIATION_TYPE_SHOW = "PASSHOLDER";
    private static final String MAX_DAYS_FILTER = "31";
    private static final String SOCAL_SELECT = "Southern California Select";
    private static final String TICKET_KEY_WDPRO_CART_PLUS_TICKET_ONLY_NAME = "WDPRO Cart Plus Ticket Only";
    private static final String TICKET_KEY_WDPRO_MOBILE_CAPTION = "wdproMobileCaption";
    private static final String TICKET_KEY_WDPRO_MOBILE_NAME = "wdproMobileName";
    private static final String TICKET_KEY_WDPRO_MOBILE_SUB_CAPTION = "wdproMobileSubCaption";
    static final String TICKET_NEW_PARAGRAPH_VALUE = "<br><br>";
    private static final int TIMEOUT = 30;
    private static final String XID = "xid";
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    protected final AuthenticationManager authenticationManager;
    protected final AvatarApiClient avatarApiClient;
    private final o crashHelper;
    private final FriendsAndFamilyManager friendsAndFamilyManager;
    protected Profile profile;
    protected final ProfileManager profileManager;
    private RemoteConfiguration remoteConfiguration;
    protected FetchResults result;
    protected final TicketsAndPassesApiClient ticketsAndPassesApiClient;
    protected final TicketsAndPassesConfiguration ticketsAndPassesConfiguration;
    private final TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient;
    protected x time;
    private final TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper;
    protected final UserApiClient userApiClient;

    protected class AllAvatarsFetchTask implements Runnable {
        FetchResults result;

        public AllAvatarsFetchTask(FetchResults fetchResults) {
            this.result = fetchResults;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.result.avatarList = BaseEntitlementsManager.this.avatarApiClient.retrieveAvatarsSync().getEntries();
            } catch (Exception unused) {
            }
            CountDownLatch countDownLatch = this.result.ongoingDownloads;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    protected class EntitlementListFetchTask implements Runnable {
        DisneyThemePark disneyThemePark;
        boolean isMepTnPEnabled;
        FetchResults result;
        private final p sellableOnDate;
        String swid;

        protected EntitlementListFetchTask(FetchResults fetchResults, String str, DisneyThemePark disneyThemePark, p pVar, boolean z) {
            this.result = fetchResults;
            this.disneyThemePark = disneyThemePark;
            this.swid = str;
            this.sellableOnDate = pVar;
            this.isMepTnPEnabled = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.result.listOfEntitlementsResponse = BaseEntitlementsManager.this.ticketsAndPassesTmsApiClient.getListOfEntitlementsResponse(EntitlementRequestData.builder().ownerId(this.swid).storeId(this.disneyThemePark.getDisneyMobileStoreId()).contextId(this.disneyThemePark.getContextId()).destination(this.disneyThemePark.getDisneyThemeParkKey()).useEnv2(BaseEntitlementsManager.this.ticketsAndPassesConfiguration.useEnv2()).includeRenewalInformation(false).includeUpgradeInformation(false).includeReservations(true).includeMainEntrancePass(this.isMepTnPEnabled).sellableOnDate((Calendar) this.sellableOnDate.h()).numDaysToFilter(BaseEntitlementsManager.MAX_DAYS_FILTER).build());
            } catch (Exception e) {
                this.result.listOfEntitlementsResponse = null;
                BaseEntitlementsManager.this.handleUnexpectedError(e);
            } catch (JsonParseException unused) {
                this.result.listOfEntitlementsResponse = null;
            } catch (i0 e2) {
                this.result.listOfEntitlementsResponse = null;
                if (e2.getStatusCode() == 404) {
                    this.result.isEmptyAccount = true;
                } else {
                    e2.getStatusCode();
                }
            } catch (IOException unused2) {
                this.result.listOfEntitlementsResponse = null;
            }
            this.result.isContentComplete = true;
            BaseEntitlementsManager.this.tnPClientServicesNewRelicCrashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_FETCH_ENTITLEMENTS);
            CountDownLatch countDownLatch = this.result.ongoingDownloads;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    protected static final class FetchResults {
        List<Avatar> avatarList;
        DatedTicketOrders datedTicketOrders;
        List<EntitlementDTO> entitlementDTOs;
        ListOfEntitlementsResponse listOfEntitlementsResponse;
        CountDownLatch ongoingDownloads;
        ProductTypesResponse productTypesResponse;
        boolean isContentComplete = false;
        boolean isEmptyAccount = false;
        volatile int downloadRequestsCount = 0;

        protected FetchResults() {
        }
    }

    private class GuestAffiliationByLastName implements Comparable<GuestAffiliationByLastName> {
        private Entitlement entitlement;
        private String lastName;

        public Entitlement getEntitlement() {
            return this.entitlement;
        }

        public String getLastName() {
            return this.lastName;
        }

        private GuestAffiliationByLastName(String str, Entitlement entitlement) {
            s.t(str, "lastName is null");
            s.t(entitlement, "entitlement is null");
            this.lastName = str;
            this.entitlement = entitlement;
        }

        @Override // java.lang.Comparable
        public int compareTo(GuestAffiliationByLastName guestAffiliationByLastName) {
            return this.lastName.compareTo(guestAffiliationByLastName.getLastName());
        }
    }

    protected class GuestsAffiliationsFetchTask implements Runnable {
        DisneyThemePark disneyThemePark;
        ResultObjects result;
        String swid;

        public GuestsAffiliationsFetchTask(ResultObjects resultObjects, String str, DisneyThemePark disneyThemePark) {
            this.result = resultObjects;
            this.swid = str;
            this.disneyThemePark = disneyThemePark;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.result.managedGuestAffiliations = ((UserApiClient) BaseEntitlementsManager.this.userApiClient.noCache()).getManagedGuestsAffiliations(this.swid, this.disneyThemePark.getDisneyThemeParkKey());
                this.result.isGuestsAffiliationsContentComplete = true;
            } catch (IOException | JsonParseException unused) {
            } catch (Exception e) {
                BaseEntitlementsManager.this.handleUnexpectedError(e);
            }
            CountDownLatch countDownLatch = this.result.ongoingDownloads;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    protected class ProductTypesFetchTask implements Runnable {
        ProductTypeRequest request;
        FetchResults result;

        protected ProductTypesFetchTask(FetchResults fetchResults, ProductTypeRequest productTypeRequest) {
            this.result = fetchResults;
            this.request = productTypeRequest;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.result.productTypesResponse = BaseEntitlementsManager.this.ticketsAndPassesApiClient.fetchProductTypes(this.request);
            } catch (IOException unused) {
            } catch (Exception e) {
                BaseEntitlementsManager.this.handleUnexpectedError(e);
            }
            BaseEntitlementsManager.this.tnPClientServicesNewRelicCrashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_FETCH_PRODUCT_TYPES);
            CountDownLatch countDownLatch = this.result.ongoingDownloads;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    @Deprecated
    protected static final class ResultObjects {
        List<com.disney.wdpro.service.model.Avatar> avatarList;
        DatedTicketOrders datedTicketOrders;
        ListOfEntitlementsResponse listOfEntitlementsResponse;
        List<ManagedGuestAffiliation> managedGuestAffiliations;
        CountDownLatch ongoingDownloads;
        ProductTypesResponse productTypesResponse;
        TicketOrders ticketOrders;
        Affiliations userAffiliations;
        boolean isUserAffiliationsContentComplete = false;
        boolean isGuestsAffiliationsContentComplete = false;
        boolean isTicketsContentComplete = false;
        volatile int downloadRequestsCount = 0;
        Map<String, List<TicketCalendarDetails>> ticketCalendarDetailsMap = t1.t();
        Map<String, CalendarNameDetail> calendarNames = t1.t();

        protected ResultObjects() {
        }
    }

    protected class UserAffiliationsFetchTask implements Runnable {
        DisneyThemePark disneyThemePark;
        ResultObjects result;
        String swid;

        public UserAffiliationsFetchTask(ResultObjects resultObjects, String str, DisneyThemePark disneyThemePark) {
            this.result = resultObjects;
            this.swid = str;
            this.disneyThemePark = disneyThemePark;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.result.userAffiliations = ((UserApiClient) BaseEntitlementsManager.this.userApiClient.noCache()).getAffiliations(this.swid, this.disneyThemePark.getDisneyThemeParkKey());
                this.result.isUserAffiliationsContentComplete = true;
            } catch (IOException | JsonParseException unused) {
            } catch (Exception e) {
                BaseEntitlementsManager.this.handleUnexpectedError(e);
            }
            CountDownLatch countDownLatch = this.result.ongoingDownloads;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    protected class UserDatedTicketsFetchTask implements Runnable {
        FetchResults result;
        String swid;

        protected UserDatedTicketsFetchTask(FetchResults fetchResults, String str) {
            this.result = fetchResults;
            this.swid = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.result.datedTicketOrders = BaseEntitlementsManager.this.ticketsAndPassesApiClient.fetchDatedTicketOrders(this.swid, true);
                this.result.isContentComplete = true;
            } catch (IOException | JsonParseException unused) {
            } catch (Exception e) {
                BaseEntitlementsManager.this.handleUnexpectedError(e);
            } catch (i0 e2) {
                if (e2.getStatusCode() == 404) {
                    this.result.isEmptyAccount = true;
                }
            }
            BaseEntitlementsManager.this.tnPClientServicesNewRelicCrashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_FETCH_DATED_TICKET_ORDERS);
            CountDownLatch countDownLatch = this.result.ongoingDownloads;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    protected class UserTicketsFetchTask implements Runnable {
        ResultObjects result;
        String swid;
        p ticketsSellableOnDate;

        public UserTicketsFetchTask(ResultObjects resultObjects, String str, p pVar) {
            this.result = resultObjects;
            this.swid = str;
            this.ticketsSellableOnDate = pVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.ticketsSellableOnDate.d()) {
                    Calendar calendar = (Calendar) this.ticketsSellableOnDate.c();
                    SimpleDateFormat simpleDateFormatG = new x().G();
                    simpleDateFormatG.setTimeZone(calendar.getTimeZone());
                    String str = simpleDateFormatG.format(calendar.getTime());
                    this.result.ticketOrders = BaseEntitlementsManager.this.ticketsAndPassesApiClient.fetchTickets(this.swid, str);
                } else {
                    this.result.ticketOrders = BaseEntitlementsManager.this.ticketsAndPassesApiClient.fetchTickets(this.swid);
                }
                this.result.isTicketsContentComplete = true;
            } catch (IOException e) {
                if ((e instanceof i0) && e.getStatusCode() == 404) {
                    this.result.isTicketsContentComplete = true;
                }
            } catch (Exception e2) {
                BaseEntitlementsManager.this.handleUnexpectedError(e2);
            } catch (JsonParseException unused) {
            }
            BaseEntitlementsManager.this.tnPClientServicesNewRelicCrashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_FETCH_TICKETS);
            CountDownLatch countDownLatch = this.result.ongoingDownloads;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    public BaseEntitlementsManager(UserApiClient userApiClient, ProfileManager profileManager, TicketsAndPassesApiClient ticketsAndPassesApiClient, TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, FriendsAndFamilyManager friendsAndFamilyManager, o oVar, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, x xVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, AvatarApiClient avatarApiClient, AuthenticationManager authenticationManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        this.userApiClient = userApiClient;
        this.profileManager = profileManager;
        this.ticketsAndPassesApiClient = ticketsAndPassesApiClient;
        this.ticketsAndPassesTmsApiClient = ticketsAndPassesTmsApiClient;
        this.friendsAndFamilyManager = friendsAndFamilyManager;
        this.time = xVar;
        this.crashHelper = oVar;
        this.ticketsAndPassesConfiguration = ticketsAndPassesConfiguration;
        this.tnPClientServicesNewRelicCrashHelper = tnPClientServicesNewRelicCrashHelper;
        this.avatarApiClient = avatarApiClient;
        this.authenticationManager = authenticationManager;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
    }

    private String findAvatarImage(String str, List<com.disney.wdpro.service.model.Avatar> list) {
        if (str == null || list == null) {
            return "";
        }
        for (com.disney.wdpro.service.model.Avatar avatar : list) {
            if (avatar != null && str.equalsIgnoreCase(avatar.getId())) {
                return avatar.getImageAvatar();
            }
        }
        return "";
    }

    private String getPassType(Affiliations.Affiliation affiliation) {
        String passType = affiliation.getPassType();
        String passName = affiliation.getPassName();
        return (FilterParkHours.SOCAL.toString().equals(passType) && passName != null && passName.contains(SOCAL_SELECT)) ? FilterParkHours.SOCAL_SELECT.toString() : passType;
    }

    private String getPolicy(List<Ticket.Policy> list) {
        Iterator<Ticket.Policy> it = list.iterator();
        String text = "";
        String str = "";
        while (it.hasNext()) {
            for (Ticket.Description description : it.next().getDescriptions()) {
                p<UsageType> usageType = description.getUsageType();
                if (usageType.d() && usageType.c() == UsageType.WDPRO_MOBILE) {
                    text = description.getText();
                } else if (usageType.d() && usageType.c() == UsageType.WDPRO_MOBILE_MAGIC_MORNING) {
                    str = TICKET_NEW_PARAGRAPH_VALUE + description.getText();
                }
            }
        }
        return text + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUnexpectedError(Throwable th) {
        this.crashHelper.logHandledException(th);
    }

    private boolean isAffiliationValidForDisplay(Affiliations.Affiliation affiliation) {
        return (affiliation == null || affiliation.isExpired() || !AFFILIATION_TYPE_SHOW.equalsIgnoreCase(affiliation.getAffiliationType())) ? false : true;
    }

    private void sortByLastName(List<GuestAffiliationByLastName> list, List<Entitlement> list2) {
        Collections.sort(list);
        Iterator<GuestAffiliationByLastName> it = list.iterator();
        while (it.hasNext()) {
            list2.add(it.next().getEntitlement());
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.EntitlementsManager
    public void clearRequests() {
        this.result = null;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.EntitlementsManager
    public final EntitlementsDataEvent fetchEntitlementsSynchronously(String str, p pVar, DisneyThemePark disneyThemePark) {
        FetchResults fetchResults = new FetchResults();
        this.result = fetchResults;
        List<Runnable> runnables = getRunnables(str, pVar, fetchResults, disneyThemePark);
        this.result.ongoingDownloads = new CountDownLatch(this.result.downloadRequestsCount);
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(this.result.downloadRequestsCount);
        for (int i = 0; i < this.result.downloadRequestsCount; i++) {
            executorServiceNewFixedThreadPool.execute(runnables.get(i));
        }
        try {
            return !this.result.ongoingDownloads.await(30L, TimeUnit.SECONDS) ? new EntitlementsDataEvent.Builder().setError(new Throwable("TimeOut!")).build() : getDataEvent(((EntitlementListFetchTask) runnables.get(0)).result);
        } catch (InterruptedException e) {
            return new EntitlementsDataEvent.Builder().setError(e).build();
        }
    }

    public abstract EntitlementsDataEvent getDataEvent(FetchResults fetchResults);

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ticketsandpasses.exceptions.ServiceException */
    protected void getEntitlements(List<Entitlement> list, Profile profile, Affiliations affiliations, List<ManagedGuestAffiliation> list2, List<com.disney.wdpro.service.model.Avatar> list3) throws ServiceException {
        String str = profile.getName() != null ? (String) profile.getName().getFirstName().g("") : "";
        String str2 = profile.getName() != null ? (String) profile.getName().getLastName().g("") : "";
        boolean z = false;
        if (affiliations != null && affiliations.getAffiliationsList() != null && !affiliations.getAffiliationsList().isEmpty()) {
            String imageAvatar = profile.getAvatar() != null ? profile.getAvatar().getImageAvatar() : null;
            for (Affiliations.Affiliation affiliation : affiliations.getAffiliationsList()) {
                if (isAffiliationValidForDisplay(affiliation)) {
                    list.add(parseAffiliation(affiliation, str, str2, imageAvatar));
                    if (affiliation.getEntitlementId() == null) {
                        z = true;
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        if (list2 != null && !list2.isEmpty()) {
            String firstName = "";
            String lastName = firstName;
            String strFindAvatarImage = lastName;
            for (ManagedGuestAffiliation managedGuestAffiliation : list2) {
                if (managedGuestAffiliation != null && managedGuestAffiliation.getAffiliations() != null && !managedGuestAffiliation.getAffiliations().isEmpty()) {
                    ManagedGuestAffiliation.ManagedGuestProfile profile2 = managedGuestAffiliation.getProfile();
                    if (profile2 != null) {
                        strFindAvatarImage = findAvatarImage(profile2.getAvatarId(), list3);
                        if (profile2.getManagedGuestProfileName() != null) {
                            firstName = profile2.getManagedGuestProfileName().getFirstName();
                            lastName = profile2.getManagedGuestProfileName().getLastName();
                        }
                    }
                    for (Affiliations.Affiliation affiliation2 : managedGuestAffiliation.getAffiliations()) {
                        if (isAffiliationValidForDisplay(affiliation2)) {
                            Entitlement affiliation3 = parseAffiliation(affiliation2, firstName, lastName, strFindAvatarImage);
                            if (lastName == null) {
                                lastName = "";
                            }
                            arrayList.add(new GuestAffiliationByLastName(lastName, affiliation3));
                            if (affiliation2.getEntitlementId() == null) {
                                z = true;
                            }
                        }
                    }
                }
            }
        }
        sortByLastName(arrayList, list);
        if (z) {
            throw new ServiceException("Service has returned at least one affiliation with null barcode");
        }
    }

    public abstract List<Runnable> getRunnables(String str, p pVar, FetchResults fetchResults, DisneyThemePark disneyThemePark);

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ticketsandpasses.exceptions.ServiceException */
    protected void getTicketsFetched(List<Entitlement> list, Profile profile, TicketOrders ticketOrders) throws ServiceException {
        boolean z;
        String strTrim;
        String str;
        String str2 = StringUtilsKt.DELIMITER;
        String str3 = "";
        String strTrim2 = (profile == null || profile.getName() == null) ? "" : l.k(StringUtilsKt.DELIMITER).l().g(profile.getName().getFirstName().g(""), profile.getName().getLastName().g(""), new Object[0]).trim();
        ArrayList arrayListI = q1.i();
        String strTrim3 = "";
        String str4 = strTrim3;
        boolean z2 = false;
        for (TicketOrder ticketOrder : ticketOrders.getTicketOrders()) {
            arrayListI.clear();
            boolean z3 = z2;
            String policy = str4;
            for (Ticket ticket : ticketOrder.getTickets()) {
                Map<String, Name> names = ticket.getNames();
                Name name = names.get(TICKET_KEY_WDPRO_MOBILE_CAPTION);
                Name name2 = names.get("wdproMobileName");
                Name name3 = names.get(TICKET_KEY_WDPRO_MOBILE_SUB_CAPTION);
                String str5 = str2;
                Name name4 = names.get(TICKET_KEY_WDPRO_CART_PLUS_TICKET_ONLY_NAME);
                String ticketName = TicketsAndPassesStringUtils.getTicketName(name);
                String ticketName2 = TicketsAndPassesStringUtils.getTicketName(name2);
                String ticketName3 = TicketsAndPassesStringUtils.getTicketName(name3);
                String str6 = str3;
                String strTrim4 = l.k(str5).l().g(ticketName, TicketsAndPassesStringUtils.VALID_NEW_LINE, new Object[]{ticketName2}).trim();
                String strTrim5 = l.k(str5).l().g(ticketName, ticketName2, new Object[]{ticketName3}).trim();
                String ticketName4 = TicketsAndPassesStringUtils.getTicketName(name4);
                p<TicketOrder.Name> name5 = ticketOrder.getName();
                if (name5.d()) {
                    z = false;
                    strTrim = l.k(str5).l().g(((TicketOrder.Name) name5.c()).getFirstName(), ((TicketOrder.Name) name5.c()).getLastNanme(), new Object[0]).trim();
                } else {
                    z = false;
                    strTrim = null;
                }
                if (this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.WDW) {
                    policy = getPolicy(ticket.getPolicies());
                }
                String strTrim6 = y.e((String) ticket.getCalendarId().h()).trim();
                for (Ticket.Barcode barcode : ticket.getBarcode()) {
                    if (barcode != null) {
                        strTrim3 = y.e((String) barcode.getGuestName().h()).trim();
                        if (!y.b(strTrim3)) {
                            str = strTrim3;
                        } else if (y.b(strTrim)) {
                            str = !y.b(strTrim2) ? strTrim2 : str6;
                        } else {
                            str = strTrim;
                        }
                        String id = barcode.getId();
                        if (id == null) {
                            z3 = true;
                        }
                        arrayListI.add(new TicketEntitlement.Builder().setOwnerName(str).setPolicyContent(policy).setPolicyTitle(strTrim5).setCalendarId(strTrim6).setEntitlementName(strTrim4).setDetailedName(ticketName4).setEntitlementId(id).build());
                    }
                    strTrim = strTrim;
                    z = false;
                }
                str2 = str5;
                str3 = str6;
                strTrim2 = strTrim2;
            }
            String str7 = str2;
            String str8 = str3;
            String str9 = strTrim2;
            String str10 = strTrim3;
            Collections.sort(arrayListI, new TicketsAndPassesComparator(this.time, this.authenticationManager.getUserSwid(), str10, this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.WDW, isTep3Enabled(), arrayListI));
            list.addAll(arrayListI);
            strTrim3 = str10;
            z2 = z3;
            str4 = policy;
            str2 = str7;
            str3 = str8;
            strTrim2 = str9;
        }
        if (z2) {
            throw new ServiceException("Service has returned at least one ticket with null barcode");
        }
    }

    protected boolean isTep3Enabled() {
        return this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTEP3", String.class), false);
    }

    protected Entitlement parseAffiliation(Affiliations.Affiliation affiliation, String str, String str2, String str3) {
        String barCode = affiliation.getBarCode();
        if (barCode == null) {
            barCode = affiliation.getEntitlementId();
        }
        return new AnnualPassEntitlement.Builder().setFirstName(str).setLastName(str2).setPassType(getPassType(affiliation)).setAffiliationType(affiliation.getAffiliationType()).setValidStartDate(affiliation.getValidityStartDate()).setValidEndDate(affiliation.getValidityEndDate()).setAvatarImageUrl(str3).setEntitlementName(FilterParkHours.PREMIER.toString().equalsIgnoreCase(affiliation.getPassType()) ? AFFILIATION_PREMIER_PASSES_NAME : affiliation.getPassName()).setEntitlementId(barCode).build();
    }
}
