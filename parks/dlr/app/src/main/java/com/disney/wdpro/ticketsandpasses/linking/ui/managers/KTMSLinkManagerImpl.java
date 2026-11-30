package com.disney.wdpro.ticketsandpasses.linking.ui.managers;

import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConstants;
import com.disney.wdpro.ticketsandpasses.linking.data.EntitlementInfoDataEvent;
import com.disney.wdpro.ticketsandpasses.linking.data.GuestData;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkEntitlementDataEvent;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingAnnualPass;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingEntitlement;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingHardMedia;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingTicket;
import com.disney.wdpro.ticketsandpasses.service.FailureReason;
import com.disney.wdpro.ticketsandpasses.service.TicketAndPassesServiceConstants;
import com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClientImpl;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.ModelConstants;
import com.disney.wdpro.ticketsandpasses.service.model.Name;
import com.disney.wdpro.ticketsandpasses.service.model.tms.AssignedGuest;
import com.disney.wdpro.ticketsandpasses.service.model.tms.EntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.tms.EntitlementResponse;
import com.disney.wdpro.ticketsandpasses.service.model.tms.GuestShareRequestContext;
import com.disney.wdpro.ticketsandpasses.service.model.tms.GuestShareResponseContext;
import com.disney.wdpro.ticketsandpasses.service.model.tms.LinkEntitlementGuestRequest;
import com.disney.wdpro.ticketsandpasses.service.model.tms.Supplement;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.google.common.base.l;
import com.google.common.base.p;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 -2\u00020\u0001:\u0001-B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u000bH\u0002J&\u0010\u001c\u001a\u00020\u00182\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001e2\u0006\u0010 \u001a\u00020\u0018H\u0002J\u0012\u0010\u001c\u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\u001fH\u0002J\u0018\u0010\"\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J,\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u00182\b\u0010'\u001a\u0004\u0018\u00010\u0018H\u0016J\u001e\u0010(\u001a\u0004\u0018\u00010)2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\b\u0010*\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010+\u001a\u00020,2\b\u0010*\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KTMSLinkManagerImpl;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;", "ticketsAndPassesTmsApiClient", "Lcom/disney/wdpro/ticketsandpasses/service/api/tms/TicketsAndPassesTmsApiClient;", "crashHelper", "Lcom/disney/wdpro/ticketsandpasses/service/util/TnPClientServicesNewRelicCrashHelper;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "<init>", "(Lcom/disney/wdpro/ticketsandpasses/service/api/tms/TicketsAndPassesTmsApiClient;Lcom/disney/wdpro/ticketsandpasses/service/util/TnPClientServicesNewRelicCrashHelper;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", ModelConstants.ENTITLEMENT_RESPONSE, "Lcom/disney/wdpro/ticketsandpasses/service/model/tms/EntitlementResponse;", "processPrimaryGuestTicketLinking", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkEntitlementDataEvent;", "entitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;", "guestData", "Lcom/disney/wdpro/ticketsandpasses/linking/data/GuestData;", "processEntitlementLinking", "processSharedEntitlementLinking", "getDataEventBasedOnErrorStatusCode", "errorStatusCode", "", "getEntitlementCategoryId", "", "constructTicketEntitlement", TicketsAndPassesConstants.KEY_ENTITLEMENT_ID, "constructAnnualPassEntitlement", "getEntitlementName", "nameMap", "", "Lcom/disney/wdpro/ticketsandpasses/service/model/Name;", "categoryId", "name", "linkEntitlement", "reassignEntitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager$TicketTransferEvent;", "loggedUserSwid", "selectedGuestXid", "assignedGuestXid", "unlinkEntitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager$UnlinkingEvent;", TicketsAndPassesApiClientImpl.SWID, "fetchEntitlementInfo", "Lcom/disney/wdpro/ticketsandpasses/linking/data/EntitlementInfoDataEvent;", "Companion", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
@SourceDebugExtension({"SMAP\nKTMSLinkManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KTMSLinkManagerImpl.kt\ncom/disney/wdpro/ticketsandpasses/linking/ui/managers/KTMSLinkManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,413:1\n1056#2:414\n1563#2:415\n1634#2,3:416\n1056#2:419\n1563#2:420\n1634#2,3:421\n106#3:424\n78#3,22:425\n*S KotlinDebug\n*F\n+ 1 KTMSLinkManagerImpl.kt\ncom/disney/wdpro/ticketsandpasses/linking/ui/managers/KTMSLinkManagerImpl\n*L\n196#1:414\n196#1:415\n196#1:416,3\n245#1:419\n245#1:420\n245#1:421,3\n272#1:424\n272#1:425,22\n*E\n"})
public final class KTMSLinkManagerImpl implements KLinkManager {

    @NotNull
    private static final String ERROR_GETTING_ENTITLEMENT_INFO = "Error getting Entitlement Information";

    @NotNull
    private static final String NAME_KEY_STANDARD_NAME = "standardName";

    @NotNull
    private static final String NAME_KEY_WDPRO_CART_PLUS_TICKET_ONLY = "WDPRO Cart Plus Ticket Only";

    @NotNull
    private static final String NAME_KEY_WDPRO_MOBILE_NAME = "wdproMobileName";

    @NotNull
    private static final String TICKET_KEY_WDPRO_MOBILE_CAPTION = "wdproMobileCaption";

    @NotNull
    private static final String TICKET_KEY_WDPRO_MOBILE_SUB_CAPTION = "wdproMobileSubCaption";

    @NotNull
    private final TnPClientServicesNewRelicCrashHelper crashHelper;

    @Nullable
    private EntitlementResponse entitlementResponse;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient;

    @Inject
    public KTMSLinkManagerImpl(@NotNull TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, @NotNull TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, @NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(ticketsAndPassesTmsApiClient, "ticketsAndPassesTmsApiClient");
        Intrinsics.checkNotNullParameter(tnPClientServicesNewRelicCrashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        this.ticketsAndPassesTmsApiClient = ticketsAndPassesTmsApiClient;
        this.crashHelper = tnPClientServicesNewRelicCrashHelper;
        this.profileManager = profileManager;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0064  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:58:0x010f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0164  */
    private final LinkingEntitlement constructAnnualPassEntitlement(String entitlementId, EntitlementResponse entitlementResponse) {
        String entitlementName;
        String str;
        String str2;
        Exception exc;
        String str3;
        String str4;
        String str5;
        p lastName;
        String str6;
        PersonName name;
        p firstName;
        String str7;
        EntitlementData entitlement;
        List mutableList;
        p<List<Supplement>> supplements;
        List list;
        List listSortedWith;
        String entitlementCategoryId = getEntitlementCategoryId(entitlementResponse);
        if (entitlementResponse.getProductInstance() == null || entitlementResponse.getProductInstance().getNames() == null) {
            entitlementName = "";
        } else {
            Map<String, Name> names = entitlementResponse.getProductInstance().getNames();
            Intrinsics.checkNotNull(names);
            entitlementName = getEntitlementName(names, EntitlementLinkingConstants.CATEGORY_ANNUAL_PASS);
        }
        if (entitlementResponse.getEntitlement().getPrimaryGuest().d()) {
            Object objC = entitlementResponse.getEntitlement().getPrimaryGuest().c();
            Intrinsics.checkNotNullExpressionValue(objC, "get(...)");
            if (((CharSequence) objC).length() == 0) {
                str = "get(...)";
                str2 = "";
            } else {
                str2 = (String) entitlementResponse.getEntitlement().getPrimaryGuest().c();
                str = "get(...)";
            }
        } else {
            str = "get(...)";
            str2 = "";
        }
        if (entitlementResponse.getEntitlement().getAssignedGuest().d()) {
            AssignedGuest assignedGuest = (AssignedGuest) entitlementResponse.getEntitlement().getAssignedGuest().c();
            if (assignedGuest.getFirstName().d()) {
                Object objC2 = assignedGuest.getFirstName().c();
                Intrinsics.checkNotNullExpressionValue(objC2, str);
                str4 = (String) objC2;
            } else {
                str4 = "";
            }
            if (assignedGuest.getLastName().d()) {
                Object objC3 = assignedGuest.getLastName().c();
                Intrinsics.checkNotNullExpressionValue(objC3, str);
                str6 = (String) objC3;
                str5 = str6;
            } else {
                str5 = "";
            }
        } else {
            try {
                Profile aggregatedProfile = this.profileManager.getAggregatedProfile();
                str4 = (aggregatedProfile == null || (name = aggregatedProfile.getName()) == null || (firstName = name.getFirstName()) == null || (str7 = (String) firstName.g("")) == null) ? "" : str7;
                if (aggregatedProfile != null) {
                    try {
                        PersonName name2 = aggregatedProfile.getName();
                        if (name2 == null || (lastName = name2.getLastName()) == null || (str6 = (String) lastName.g("")) == null) {
                            str6 = "";
                        }
                    } catch (Exception e) {
                        exc = e;
                        str3 = "";
                        exc.getMessage();
                        str5 = str3;
                        String str8 = str4;
                        String productTypeId = entitlementResponse.getEntitlement().getProductTypeId() != null ? entitlementResponse.getEntitlement().getProductTypeId() : "";
                        entitlement = entitlementResponse.getEntitlement();
                        if (entitlement != null) {
                            mutableList = null;
                        } else {
                            mutableList = null;
                        }
                        return new LinkingAnnualPass(entitlementId, entitlementName, str2, productTypeId, entitlementCategoryId, entitlementCategoryId, str8, str5, mutableList);
                    }
                } else {
                    str6 = "";
                }
                try {
                    Unit unit = Unit.INSTANCE;
                    str5 = str6;
                } catch (Exception e2) {
                    str3 = str6;
                    exc = e2;
                    exc.getMessage();
                    str5 = str3;
                }
            } catch (Exception e3) {
                exc = e3;
                str3 = "";
                str4 = str3;
            }
        }
        String str9 = str4;
        String productTypeId2 = entitlementResponse.getEntitlement().getProductTypeId() != null ? entitlementResponse.getEntitlement().getProductTypeId() : "";
        entitlement = entitlementResponse.getEntitlement();
        if (entitlement != null || (supplements = entitlement.getSupplements()) == null || (list = (List) supplements.h()) == null || (listSortedWith = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.disney.wdpro.ticketsandpasses.linking.ui.managers.KTMSLinkManagerImpl$constructAnnualPassEntitlement$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((Supplement) t).getName(), ((Supplement) t2).getName());
            }
        })) == null) {
            mutableList = null;
        } else {
            List list2 = listSortedWith;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((Supplement) it.next()).getName());
            }
            mutableList = CollectionsKt.toMutableList(arrayList);
        }
        return new LinkingAnnualPass(entitlementId, entitlementName, str2, productTypeId2, entitlementCategoryId, entitlementCategoryId, str9, str5, mutableList);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0063  */
    private final LinkingEntitlement constructTicketEntitlement(String entitlementId, EntitlementResponse entitlementResponse) {
        String entitlementName;
        String str;
        String str2;
        Exception exc;
        String str3;
        String str4;
        String str5;
        String str6;
        p lastName;
        String str7;
        PersonName name;
        p firstName;
        String str8;
        List mutableList;
        p<List<Supplement>> supplements;
        List list;
        List listSortedWith;
        String entitlementCategoryId = getEntitlementCategoryId(entitlementResponse);
        String str9 = "";
        if (entitlementResponse.getProductInstance() == null || entitlementResponse.getProductInstance().getNames() == null) {
            entitlementName = "";
        } else {
            Map<String, Name> names = entitlementResponse.getProductInstance().getNames();
            Intrinsics.checkNotNull(names);
            entitlementName = getEntitlementName(names, EntitlementLinkingConstants.CATEGORY_THEME_PARK_TICKET);
        }
        if (entitlementResponse.getEntitlement().getPrimaryGuest().d()) {
            Object objC = entitlementResponse.getEntitlement().getPrimaryGuest().c();
            Intrinsics.checkNotNullExpressionValue(objC, "get(...)");
            if (((CharSequence) objC).length() > 0) {
                str2 = (String) entitlementResponse.getEntitlement().getPrimaryGuest().c();
                str = "get(...)";
            } else {
                str = "get(...)";
                str2 = "";
            }
        } else {
            str = "get(...)";
            str2 = "";
        }
        String productTypeId = entitlementResponse.getEntitlement().getProductTypeId() != null ? entitlementResponse.getEntitlement().getProductTypeId() : "";
        if (entitlementResponse.getEntitlement().getAssignedGuest().d()) {
            AssignedGuest assignedGuest = (AssignedGuest) entitlementResponse.getEntitlement().getAssignedGuest().c();
            if (assignedGuest.getFirstName().d()) {
                Object objC2 = assignedGuest.getFirstName().c();
                Intrinsics.checkNotNullExpressionValue(objC2, str);
                str6 = (String) objC2;
            } else {
                str6 = "";
            }
            if (assignedGuest.getLastName().d()) {
                Object objC3 = assignedGuest.getLastName().c();
                Intrinsics.checkNotNullExpressionValue(objC3, str);
                str9 = (String) objC3;
            }
        } else {
            try {
                Profile aggregatedProfile = this.profileManager.getAggregatedProfile();
                str6 = (aggregatedProfile == null || (name = aggregatedProfile.getName()) == null || (firstName = name.getFirstName()) == null || (str8 = (String) firstName.g("")) == null) ? "" : str8;
                if (aggregatedProfile != null) {
                    try {
                        PersonName name2 = aggregatedProfile.getName();
                        if (name2 != null && (lastName = name2.getLastName()) != null && (str7 = (String) lastName.g("")) != null) {
                            str9 = str7;
                        }
                    } catch (Exception e) {
                        exc = e;
                        str3 = str9;
                        str9 = str6;
                        exc.getMessage();
                        str4 = str3;
                        str5 = str9;
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Exception e2) {
                exc = e2;
                str3 = "";
            }
        }
        str4 = str9;
        str5 = str6;
        EntitlementData entitlement = entitlementResponse.getEntitlement();
        if (entitlement == null || (supplements = entitlement.getSupplements()) == null || (list = (List) supplements.h()) == null || (listSortedWith = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.disney.wdpro.ticketsandpasses.linking.ui.managers.KTMSLinkManagerImpl$constructTicketEntitlement$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((Supplement) t).getName(), ((Supplement) t2).getName());
            }
        })) == null) {
            mutableList = null;
        } else {
            List list2 = listSortedWith;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((Supplement) it.next()).getName());
            }
            mutableList = CollectionsKt.toMutableList(arrayList);
        }
        return new LinkingTicket(entitlementId, entitlementName, str2, productTypeId, entitlementCategoryId, entitlementCategoryId, str5, str4, mutableList);
    }

    private final LinkEntitlementDataEvent getDataEventBasedOnErrorStatusCode(int errorStatusCode) {
        if (errorStatusCode == 400) {
            return new LinkEntitlementDataEvent(FailureReason.ALREADY_LINKED);
        }
        if (errorStatusCode == 403) {
            return new LinkEntitlementDataEvent(FailureReason.TOO_MANY_FAILED_ATTEMPTS);
        }
        if (errorStatusCode == 500) {
            return new LinkEntitlementDataEvent(FailureReason.SERVICE_ERROR);
        }
        if (errorStatusCode != 409) {
            return errorStatusCode != 410 ? new LinkEntitlementDataEvent(FailureReason.SERVICE_ERROR) : new LinkEntitlementDataEvent(FailureReason.INELIGIBLE_TICKET);
        }
        return new LinkEntitlementDataEvent(FailureReason.SHARES_LIMIT_REACHED);
    }

    private final String getEntitlementCategoryId(EntitlementResponse entitlementResponse) {
        if (entitlementResponse.getEntitlement() == null || entitlementResponse.getEntitlement().getCategory() == null || entitlementResponse.getEntitlement().getCategory().getId() == null) {
            return "";
        }
        String id = entitlementResponse.getEntitlement().getCategory().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return id;
    }

    private final String getEntitlementName(Map<String, ? extends Name> nameMap, String categoryId) {
        Name name;
        if (Intrinsics.areEqual(categoryId, EntitlementLinkingConstants.CATEGORY_ANNUAL_PASS)) {
            if (nameMap.containsKey(NAME_KEY_WDPRO_CART_PLUS_TICKET_ONLY) || nameMap.containsKey(NAME_KEY_WDPRO_MOBILE_NAME)) {
                Name name2 = nameMap.get(NAME_KEY_WDPRO_CART_PLUS_TICKET_ONLY);
                name = name2 == null ? nameMap.get(NAME_KEY_WDPRO_MOBILE_NAME) : name2;
            } else {
                name = nameMap.get(NAME_KEY_STANDARD_NAME);
            }
            return getEntitlementName(name);
        }
        if (!nameMap.containsKey(NAME_KEY_WDPRO_CART_PLUS_TICKET_ONLY) && !nameMap.containsKey(NAME_KEY_WDPRO_MOBILE_NAME)) {
            return getEntitlementName(nameMap.get(NAME_KEY_STANDARD_NAME));
        }
        Name name3 = nameMap.get(TICKET_KEY_WDPRO_MOBILE_CAPTION);
        Name name4 = nameMap.get(NAME_KEY_WDPRO_CART_PLUS_TICKET_ONLY);
        if (name4 == null) {
            name4 = nameMap.get(NAME_KEY_WDPRO_MOBILE_NAME);
        }
        String strG = l.k(TicketsAndPassesConstants.SINGLE_SPACE).l().g(getEntitlementName(name3), getEntitlementName(name4), new Object[]{getEntitlementName(nameMap.get(TICKET_KEY_WDPRO_MOBILE_SUB_CAPTION))});
        Intrinsics.checkNotNullExpressionValue(strG, "join(...)");
        int length = strG.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare(strG.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return strG.subSequence(i, length + 1).toString();
    }

    private final LinkEntitlementDataEvent processEntitlementLinking(LinkingEntitlement entitlement, GuestData guestData) throws IOException {
        GuestShareResponseContext guestShareResponseContextLinkEntitlement = this.ticketsAndPassesTmsApiClient.linkEntitlement(entitlement.getEntitlementId(), new GuestShareRequestContext.Builder().withGuestType(guestData.isLinkAsPrimary() ? GuestShareRequestContext.GuestType.PRIMARY : GuestShareRequestContext.GuestType.SHARED).withProfileId(guestData.getSwid()).build());
        if (guestShareResponseContextLinkEntitlement == null || guestShareResponseContextLinkEntitlement.getProfileId() == null || !Intrinsics.areEqual(guestShareResponseContextLinkEntitlement.getProfileId(), guestData.getSwid())) {
            return new LinkEntitlementDataEvent(FailureReason.SERVICE_ERROR);
        }
        LinkEntitlementDataEvent linkEntitlementDataEvent = new LinkEntitlementDataEvent(true);
        linkEntitlementDataEvent.setEntitlementResponse(this.entitlementResponse);
        return linkEntitlementDataEvent;
    }

    private final LinkEntitlementDataEvent processPrimaryGuestTicketLinking(LinkingEntitlement entitlement, GuestData guestData) throws IOException {
        if (this.ticketsAndPassesTmsApiClient.checkDirtyWordsNickname(l.k(TicketsAndPassesConstants.SINGLE_SPACE).g(guestData.getTicketFirstName(), guestData.getTicketLastName(), new Object[0])).isDirtyWordFound()) {
            return new LinkEntitlementDataEvent(FailureReason.DIRTY_NICKNAME);
        }
        LinkEntitlementDataEvent linkEntitlementDataEvent = new LinkEntitlementDataEvent(this.ticketsAndPassesTmsApiClient.linkEntitlementPrimaryGuest(LinkEntitlementGuestRequest.builder().visualId(entitlement.getEntitlementId()).firstName(guestData.getTicketFirstName()).lastName(guestData.getTicketLastName()).guestType(LinkEntitlementGuestRequest.GuestType.PRIMARY).profileId(guestData.getSwid()).build(), entitlement.getEntitlementId()));
        linkEntitlementDataEvent.setEntitlementResponse(this.entitlementResponse);
        return linkEntitlementDataEvent;
    }

    private final LinkEntitlementDataEvent processSharedEntitlementLinking(LinkingEntitlement entitlement, GuestData guestData) throws IOException {
        LinkEntitlementDataEvent linkEntitlementDataEvent = new LinkEntitlementDataEvent(this.ticketsAndPassesTmsApiClient.linkEntitlementPrimaryGuest(LinkEntitlementGuestRequest.builder().visualId(entitlement.getEntitlementId()).guestType(LinkEntitlementGuestRequest.GuestType.SHARED).profileId(guestData.getSwid()).build(), entitlement.getEntitlementId()));
        linkEntitlementDataEvent.setEntitlementResponse(this.entitlementResponse);
        return linkEntitlementDataEvent;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0126  */
    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager
    @NotNull
    public EntitlementInfoDataEvent fetchEntitlementInfo(@Nullable String swid, @NotNull String entitlementId) {
        EntitlementInfoDataEvent entitlementInfoDataEventBuild;
        Intrinsics.checkNotNullParameter(entitlementId, TicketsAndPassesConstants.KEY_ENTITLEMENT_ID);
        try {
            if (StringsKt.isBlank(entitlementId)) {
                EntitlementInfoDataEvent entitlementInfoDataEventBuild2 = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withFailedReason(FailureReason.INVALID_INPUT).build();
                Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild2, "build(...)");
                return entitlementInfoDataEventBuild2;
            }
            EntitlementResponse entitlement = this.ticketsAndPassesTmsApiClient.getEntitlement(entitlementId);
            this.entitlementResponse = entitlement;
            if (entitlement != null) {
                EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder entitlementInfoDataEventBuilder = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder();
                EntitlementResponse entitlementResponse = this.entitlementResponse;
                Intrinsics.checkNotNull(entitlementResponse);
                if (Intrinsics.areEqual(getEntitlementCategoryId(entitlementResponse), EntitlementLinkingConstants.CATEGORY_ANNUAL_PASS)) {
                    EntitlementResponse entitlementResponse2 = this.entitlementResponse;
                    Intrinsics.checkNotNull(entitlementResponse2);
                    entitlementInfoDataEventBuild = entitlementInfoDataEventBuilder.withValidatedEntitlement(constructAnnualPassEntitlement(entitlementId, entitlementResponse2)).build();
                    Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild, "build(...)");
                } else {
                    EntitlementResponse entitlementResponse3 = this.entitlementResponse;
                    Intrinsics.checkNotNull(entitlementResponse3);
                    entitlementInfoDataEventBuild = entitlementInfoDataEventBuilder.withValidatedEntitlement(constructTicketEntitlement(entitlementId, entitlementResponse3)).build();
                    Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild, "build(...)");
                }
            } else {
                entitlementInfoDataEventBuild = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withFailedReason(FailureReason.SERVICE_ERROR).build();
                Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild, "build(...)");
            }
            this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_GET_ENTITLEMENT);
            return entitlementInfoDataEventBuild;
        } catch (j0 e) {
            int statusCode = e.getStatusCode();
            if (statusCode == 400) {
                entitlementInfoDataEventBuild = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withFailedReason(FailureReason.INVALID_INPUT).build();
                Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild, "build(...)");
            } else if (statusCode == 500) {
                entitlementInfoDataEventBuild = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withFailedReason(FailureReason.SERVICE_ERROR).build();
                Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild, "build(...)");
            } else if (statusCode == 403) {
                entitlementInfoDataEventBuild = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withFailedReason(FailureReason.TOO_MANY_FAILED_ATTEMPTS).build();
                Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild, "build(...)");
            } else if (statusCode == 404) {
                entitlementInfoDataEventBuild = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withFailedReason(FailureReason.INVALID_INPUT).build();
                Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild, "build(...)");
            } else if (statusCode == 409) {
                entitlementInfoDataEventBuild = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withFailedReason(FailureReason.SHARES_LIMIT_REACHED).build();
                Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild, "build(...)");
            } else if (statusCode != 410) {
                entitlementInfoDataEventBuild = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withFailedReason(FailureReason.SERVICE_ERROR).build();
                Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild, "build(...)");
            } else {
                entitlementInfoDataEventBuild = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withFailedReason(FailureReason.INELIGIBLE_TICKET).build();
                Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild, "build(...)");
            }
        } catch (IOException e2) {
            entitlementInfoDataEventBuild = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withErrorInfo(e2).build();
            Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild, "build(...)");
        } catch (JsonParseException e3) {
            entitlementInfoDataEventBuild = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withErrorInfo(e3).build();
            Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild, "build(...)");
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager
    @NotNull
    public LinkEntitlementDataEvent linkEntitlement(@NotNull LinkingEntitlement entitlement, @NotNull GuestData guestData) {
        LinkEntitlementDataEvent dataEventBasedOnErrorStatusCode;
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        try {
            if ((entitlement instanceof LinkingAnnualPass) || (entitlement instanceof LinkingHardMedia)) {
                dataEventBasedOnErrorStatusCode = processEntitlementLinking(entitlement, guestData);
            } else {
                dataEventBasedOnErrorStatusCode = guestData.isLinkAsPrimary() ? processPrimaryGuestTicketLinking(entitlement, guestData) : processSharedEntitlementLinking(entitlement, guestData);
            }
        } catch (IOException unused) {
            dataEventBasedOnErrorStatusCode = new LinkEntitlementDataEvent(FailureReason.SERVICE_ERROR);
        } catch (JsonParseException unused2) {
            dataEventBasedOnErrorStatusCode = new LinkEntitlementDataEvent(FailureReason.JSON_PARSER_ERROR);
        } catch (j0 e) {
            dataEventBasedOnErrorStatusCode = getDataEventBasedOnErrorStatusCode(e.getStatusCode());
        }
        this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_LINK_ENTITLEMENT);
        this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_CHECK_DIRTY_WORDS_NICKNAME);
        this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_LINK_ENTITLEMENT_PRIMARY_GUEST);
        return dataEventBasedOnErrorStatusCode;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager
    @Nullable
    public KLinkManager.TicketTransferEvent reassignEntitlement(@NotNull String loggedUserSwid, @NotNull String entitlementId, @NotNull String selectedGuestXid, @Nullable String assignedGuestXid) {
        Intrinsics.checkNotNullParameter(loggedUserSwid, "loggedUserSwid");
        Intrinsics.checkNotNullParameter(entitlementId, TicketsAndPassesConstants.KEY_ENTITLEMENT_ID);
        Intrinsics.checkNotNullParameter(selectedGuestXid, "selectedGuestXid");
        return null;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager
    @Nullable
    public KLinkManager.UnlinkingEvent unlinkEntitlement(@Nullable String entitlementId, @Nullable String swid) {
        KLinkManager.UnlinkingEvent unlinkingEvent = new KLinkManager.UnlinkingEvent();
        try {
            this.ticketsAndPassesTmsApiClient.unlinkEntitlement(entitlementId, swid);
            unlinkingEvent.setResult(true);
        } catch (IOException e) {
            unlinkingEvent.setException(e);
        }
        this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_UNLINK_ENTITLEMENT);
        return unlinkingEvent;
    }

    private final String getEntitlementName(Name name) {
        if (name == null) {
            return "";
        }
        String text = name.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }
}
