package com.disney.wdpro.ticketsandpasses.linking.ui.managers;

import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.k0;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConstants;
import com.disney.wdpro.ticketsandpasses.linking.data.EntitlementInfoDataEvent;
import com.disney.wdpro.ticketsandpasses.linking.data.GuestData;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkEntitlementDataEvent;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingEntitlement;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingHardMedia;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingTicket;
import com.disney.wdpro.ticketsandpasses.service.FailureReason;
import com.disney.wdpro.ticketsandpasses.service.TicketAndPassesServiceConstants;
import com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClientImpl;
import com.disney.wdpro.ticketsandpasses.service.model.EntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.LinkedTicket;
import com.disney.wdpro.ticketsandpasses.service.model.Product;
import com.disney.wdpro.ticketsandpasses.service.model.TickeratorSession;
import com.disney.wdpro.ticketsandpasses.service.model.TicketPassEntitlementCount;
import com.disney.wdpro.ticketsandpasses.service.model.TicketTransfer;
import com.disney.wdpro.ticketsandpasses.service.model.TicketTransferResponse;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesAssignEntitlement;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesValidateEntitlement;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.Category;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.Name;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.ProductNames;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.google.common.base.p;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 32\u00020\u0001:\u00013B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00160\u0011H\u0002J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001c\u001a\u00020\u0012H\u0002J\u0012\u0010\u001d\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u0010\u001f\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u0014H\u0002J\u0018\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020'H\u0016J,\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010\u0012H\u0016J\u001e\u0010.\u001a\u0004\u0018\u00010/2\b\u0010+\u001a\u0004\u0018\u00010\u00122\b\u00100\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u00101\u001a\u0002022\b\u00100\u001a\u0004\u0018\u00010\u00122\u0006\u0010+\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010 \u001a\u0004\u0018\u00010\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u00064"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KSFLinkManagerImpl;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;", "ticketsAndPassesApiClient", "Lcom/disney/wdpro/ticketsandpasses/service/api/TicketsAndPassesApiClient;", "ticketsAndPassesConfiguration", "Lcom/disney/wdpro/ticketsandpasses/linking/EntitlementLinkingConfiguration;", "crashHelper", "Lcom/disney/wdpro/ticketsandpasses/service/util/TnPClientServicesNewRelicCrashHelper;", "<init>", "(Lcom/disney/wdpro/ticketsandpasses/service/api/TicketsAndPassesApiClient;Lcom/disney/wdpro/ticketsandpasses/linking/EntitlementLinkingConfiguration;Lcom/disney/wdpro/ticketsandpasses/service/util/TnPClientServicesNewRelicCrashHelper;)V", "tickeratorSession", "Lcom/disney/wdpro/ticketsandpasses/service/model/TickeratorSession;", "constructEntitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;", "entitlementData", "Lcom/disney/wdpro/ticketsandpasses/service/model/EntitlementData;", "getEntitlementDesc", "", "", "retrieveProductInformationFromBarcode", "Lcom/disney/wdpro/ticketsandpasses/service/model/Product;", "links", "Lcom/disney/wdpro/ticketsandpasses/service/model/EntitlementData$Link;", "retrieveProductInformationFromVid", "ticketList", "", "Lcom/disney/wdpro/ticketsandpasses/service/model/LinkedTicket;", "retrieveProductInformation", "link", "retrieveProductName", "productInfo", "retrieveCategoryId", "tickeratorSessionId", "getTickeratorSessionId", "()Ljava/lang/String;", "linkEntitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkEntitlementDataEvent;", "entitlement", "guestData", "Lcom/disney/wdpro/ticketsandpasses/linking/data/GuestData;", "reassignEntitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager$TicketTransferEvent;", "loggedUserSwid", "entitlementId", "selectedGuestXid", "assignedGuestXid", "unlinkEntitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager$UnlinkingEvent;", TicketsAndPassesApiClientImpl.SWID, "fetchEntitlementInfo", "Lcom/disney/wdpro/ticketsandpasses/linking/data/EntitlementInfoDataEvent;", "Companion", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
@SourceDebugExtension({"SMAP\nKSFLinkManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KSFLinkManagerImpl.kt\ncom/disney/wdpro/ticketsandpasses/linking/ui/managers/KSFLinkManagerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,375:1\n1#2:376\n*E\n"})
public final class KSFLinkManagerImpl implements KLinkManager {

    @NotNull
    private static final String KEY_ENTITLEMENT_CATEGORY_ID = "categoryId";

    @NotNull
    private static final String KEY_ENTITLEMENT_ID = "entitlementId";

    @NotNull
    private static final String KEY_ENTITLEMENT_NAME = "entitlementName";

    @NotNull
    private static final String KEY_ENTITLEMENT_TICKET_CODE = "ticketCode";

    @NotNull
    private static final String KEY_ENTITLEMENT_TICKET_TYPE = "ticketType";

    @NotNull
    private static final String KEY_PRODUCT_LINK = "wdproProduct";
    private static final char MAGICBAND_PREFIX = 'B';
    private static final char MAGICCARD_PREFIX = 'C';
    private static final char SLAPBAND_PREFIX = 'S';

    @NotNull
    private static final String TYPE = "type";

    @NotNull
    private static final String VALUE = "value";

    @NotNull
    private static final String XID = "xid";

    @NotNull
    private final TnPClientServicesNewRelicCrashHelper crashHelper;

    @Nullable
    private TickeratorSession tickeratorSession;

    @NotNull
    private final TicketsAndPassesApiClient ticketsAndPassesApiClient;

    @NotNull
    private final EntitlementLinkingConfiguration ticketsAndPassesConfiguration;

    @Metadata(k = 3, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TicketTransferResponse.TransferStatus.values().length];
            try {
                iArr[TicketTransferResponse.TransferStatus.TRANSFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TicketTransferResponse.TransferStatus.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public KSFLinkManagerImpl(@NotNull TicketsAndPassesApiClient ticketsAndPassesApiClient, @NotNull EntitlementLinkingConfiguration entitlementLinkingConfiguration, @NotNull TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        Intrinsics.checkNotNullParameter(ticketsAndPassesApiClient, "ticketsAndPassesApiClient");
        Intrinsics.checkNotNullParameter(entitlementLinkingConfiguration, "ticketsAndPassesConfiguration");
        Intrinsics.checkNotNullParameter(tnPClientServicesNewRelicCrashHelper, "crashHelper");
        this.ticketsAndPassesApiClient = ticketsAndPassesApiClient;
        this.ticketsAndPassesConfiguration = entitlementLinkingConfiguration;
        this.crashHelper = tnPClientServicesNewRelicCrashHelper;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00f5  */
    private final LinkingEntitlement constructEntitlement(EntitlementData entitlementData) {
        boolean z;
        String entitlementId = entitlementData.getEntitlementId();
        String str = entitlementData.getTicketCode().d() ? (String) entitlementData.getTicketCode().c() : "";
        String str2 = entitlementData.getTicketType().d() ? (String) entitlementData.getTicketType().c() : "";
        String str3 = entitlementData.getGuestId().d() ? (String) entitlementData.getGuestId().c() : "";
        Map<String, String> entitlementDesc = getEntitlementDesc(entitlementData);
        String str4 = !y.b(entitlementDesc.get(KEY_ENTITLEMENT_NAME)) ? entitlementDesc.get(KEY_ENTITLEMENT_NAME) : "";
        if (!y.b(entitlementDesc.get("entitlementId"))) {
            entitlementId = entitlementDesc.get("entitlementId");
        }
        String str5 = entitlementId;
        if (!y.b(entitlementDesc.get(KEY_ENTITLEMENT_TICKET_CODE))) {
            str = entitlementDesc.get(KEY_ENTITLEMENT_TICKET_CODE);
        }
        String str6 = str;
        if (!y.b(entitlementDesc.get(KEY_ENTITLEMENT_TICKET_TYPE))) {
            str2 = entitlementDesc.get(KEY_ENTITLEMENT_TICKET_TYPE);
        }
        String str7 = str2;
        String str8 = y.b(entitlementDesc.get(KEY_ENTITLEMENT_CATEGORY_ID)) ? "" : entitlementDesc.get(KEY_ENTITLEMENT_CATEGORY_ID);
        Intrinsics.checkNotNull(str6);
        Locale locale = Locale.ROOT;
        String upperCase = str6.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        boolean z2 = upperCase.charAt(0) == 'C';
        String upperCase2 = str6.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        if (upperCase2.charAt(0) != 'B') {
            String upperCase3 = str6.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
            z = upperCase3.charAt(0) == 'S';
        }
        if (z2 || z) {
            return new LinkingHardMedia(str5, str4, str3, str6, z2, z, str7, str8);
        }
        if (y.b(str4) && entitlementData.getTicketDesc().d()) {
            str4 = (String) entitlementData.getTicketDesc().c();
        }
        return new LinkingTicket(str5, str4, str3, str6, str7, str8, "", "", null);
    }

    private final Map<String, String> getEntitlementDesc(EntitlementData entitlementData) {
        String str;
        String strRetrieveCategoryId;
        String ticketCode;
        HashMap mapT = q1.t();
        Intrinsics.checkNotNullExpressionValue(mapT, "newHashMap(...)");
        String entitlementId = entitlementData.getEntitlementId();
        String ticketType = "";
        if (entitlementData.getLinkedTickets().d()) {
            List<? extends LinkedTicket> list = (List) entitlementData.getLinkedTickets().c();
            Intrinsics.checkNotNull(list);
            Product productRetrieveProductInformationFromVid = retrieveProductInformationFromVid(list);
            String strRetrieveProductName = retrieveProductName(productRetrieveProductInformationFromVid);
            strRetrieveCategoryId = retrieveCategoryId(productRetrieveProductInformationFromVid);
            if (d.a(list)) {
                str = "";
                ticketCode = str;
            } else {
                if (y.b(strRetrieveProductName)) {
                    LinkedTicket linkedTicket = list.get(0);
                    Intrinsics.checkNotNull(linkedTicket);
                    if (!y.b(linkedTicket.getTicketDesc())) {
                        LinkedTicket linkedTicket2 = list.get(0);
                        Intrinsics.checkNotNull(linkedTicket2);
                        strRetrieveProductName = linkedTicket2.getTicketDesc();
                        Intrinsics.checkNotNullExpressionValue(strRetrieveProductName, "getTicketDesc(...)");
                    }
                }
                LinkedTicket linkedTicket3 = list.get(0);
                Intrinsics.checkNotNull(linkedTicket3);
                if (y.b(linkedTicket3.getTicketCode())) {
                    ticketCode = "";
                } else {
                    LinkedTicket linkedTicket4 = list.get(0);
                    Intrinsics.checkNotNull(linkedTicket4);
                    ticketCode = linkedTicket4.getTicketCode();
                    Intrinsics.checkNotNullExpressionValue(ticketCode, "getTicketCode(...)");
                }
                LinkedTicket linkedTicket5 = list.get(0);
                Intrinsics.checkNotNull(linkedTicket5);
                if (!y.b(linkedTicket5.getTicketType())) {
                    LinkedTicket linkedTicket6 = list.get(0);
                    Intrinsics.checkNotNull(linkedTicket6);
                    ticketType = linkedTicket6.getTicketType();
                    Intrinsics.checkNotNullExpressionValue(ticketType, "getTicketType(...)");
                }
                str = ticketType;
            }
            ticketType = strRetrieveProductName;
        } else if (entitlementData.getLinks().d()) {
            Object objC = entitlementData.getLinks().c();
            Intrinsics.checkNotNullExpressionValue(objC, "get(...)");
            Product productRetrieveProductInformationFromBarcode = retrieveProductInformationFromBarcode((Map) objC);
            String strRetrieveProductName2 = retrieveProductName(productRetrieveProductInformationFromBarcode);
            strRetrieveCategoryId = retrieveCategoryId(productRetrieveProductInformationFromBarcode);
            str = "";
            ticketType = strRetrieveProductName2;
            ticketCode = str;
        } else {
            str = "";
            strRetrieveCategoryId = str;
            ticketCode = strRetrieveCategoryId;
        }
        mapT.put(KEY_ENTITLEMENT_NAME, ticketType);
        mapT.put("entitlementId", entitlementId);
        mapT.put(KEY_ENTITLEMENT_TICKET_CODE, ticketCode);
        mapT.put(KEY_ENTITLEMENT_TICKET_TYPE, str);
        mapT.put(KEY_ENTITLEMENT_CATEGORY_ID, strRetrieveCategoryId);
        return mapT;
    }

    private final String getTickeratorSessionId() {
        TickeratorSession tickeratorSession = this.tickeratorSession;
        if (tickeratorSession == null) {
            return null;
        }
        Intrinsics.checkNotNull(tickeratorSession);
        if (tickeratorSession.getSessionId() == null) {
            return null;
        }
        TickeratorSession tickeratorSession2 = this.tickeratorSession;
        Intrinsics.checkNotNull(tickeratorSession2);
        return tickeratorSession2.getSessionId();
    }

    private final String retrieveCategoryId(Product productInfo) {
        Category category;
        String id;
        return (productInfo == null || (category = productInfo.getCategory()) == null || (id = category.getId()) == null) ? "" : id;
    }

    private final Product retrieveProductInformation(String link) {
        try {
            return this.ticketsAndPassesApiClient.retrieveProductInformation(k0.s(link).l(TYPE), k0.s(link).l(VALUE));
        } catch (IOException e) {
            e.getMessage();
            return null;
        }
    }

    private final Product retrieveProductInformationFromBarcode(Map<String, ? extends EntitlementData.Link> links) {
        EntitlementData.Link link;
        if (links == null || (link = links.get(KEY_PRODUCT_LINK)) == null) {
            return null;
        }
        String href = link.getHref();
        Intrinsics.checkNotNullExpressionValue(href, "getHref(...)");
        return retrieveProductInformation(href);
    }

    private final Product retrieveProductInformationFromVid(List<? extends LinkedTicket> ticketList) {
        LinkedTicket linkedTicket = ticketList.get(0);
        Intrinsics.checkNotNull(linkedTicket);
        if (!linkedTicket.getLinks().d()) {
            return null;
        }
        LinkedTicket linkedTicket2 = ticketList.get(0);
        Intrinsics.checkNotNull(linkedTicket2);
        LinkedTicket.Link link = (LinkedTicket.Link) ((Map) linkedTicket2.getLinks().c()).get(KEY_PRODUCT_LINK);
        if (link == null) {
            return null;
        }
        String href = link.getHref();
        Intrinsics.checkNotNullExpressionValue(href, "getHref(...)");
        return retrieveProductInformation(href);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    private final String retrieveProductName(Product productInfo) {
        String text;
        if (productInfo == null) {
            return "";
        }
        if (productInfo.getNames() == null || !productInfo.getNames().d()) {
            text = "";
        } else {
            ProductNames productNames = (ProductNames) productInfo.getNames().c();
            if (productNames.getWdproCartPlusTicketOnly() != null && productNames.getWdproCartPlusTicketOnly().d()) {
                text = ((Name) productNames.getWdproCartPlusTicketOnly().c()).getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            } else if (productNames.getStandardName() != null) {
                text = productNames.getStandardName().getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            } else {
                text = "";
            }
        }
        if (!y.b(text)) {
            return text;
        }
        String name = productInfo.getName();
        return name == null ? "" : name;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager
    @NotNull
    public EntitlementInfoDataEvent fetchEntitlementInfo(@Nullable String swid, @NotNull String entitlementId) {
        EntitlementInfoDataEvent entitlementInfoDataEventBuild;
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        try {
            if (StringsKt.isBlank(entitlementId)) {
                EntitlementInfoDataEvent entitlementInfoDataEventBuild2 = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withFailedReason(FailureReason.INVALID_INPUT).build();
                Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild2, "build(...)");
                return entitlementInfoDataEventBuild2;
            }
            this.tickeratorSession = this.ticketsAndPassesApiClient.createSession(swid, this.ticketsAndPassesConfiguration.getThemePark().getDisneyThemeParkKey());
            String tickeratorSessionId = getTickeratorSessionId();
            if (tickeratorSessionId == null) {
                EntitlementInfoDataEvent entitlementInfoDataEventBuild3 = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withErrorInfo(new Throwable("tickeratorSession or SessionId cannot be null!")).build();
                Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild3, "build(...)");
                return entitlementInfoDataEventBuild3;
            }
            TicketsAndPassesValidateEntitlement ticketsAndPassesValidateEntitlementValidateEntitlement = this.ticketsAndPassesApiClient.validateEntitlement(tickeratorSessionId, entitlementId, this.ticketsAndPassesConfiguration.getThemePark().getDisneyThemeParkKey(), swid);
            if (ticketsAndPassesValidateEntitlementValidateEntitlement == null) {
                EntitlementInfoDataEvent entitlementInfoDataEventBuild4 = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withErrorInfo(new Throwable("Entitlement not Validated! Cause: null response")).build();
                Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild4, "build(...)");
                return entitlementInfoDataEventBuild4;
            }
            if (ticketsAndPassesValidateEntitlementValidateEntitlement.getStatus() != null && ticketsAndPassesValidateEntitlementValidateEntitlement.getStatus() == TicketsAndPassesValidateEntitlement.Status.VALIDATED) {
                TicketsAndPassesValidateEntitlement.EntitlementType entitlementType = ticketsAndPassesValidateEntitlementValidateEntitlement.getEntitlementType();
                if (entitlementType != null && (entitlementType == TicketsAndPassesValidateEntitlement.EntitlementType.WILLCALLSF || entitlementType == TicketsAndPassesValidateEntitlement.EntitlementType.WILLCALLATS || entitlementType == TicketsAndPassesValidateEntitlement.EntitlementType.WILLCALLNS)) {
                    return new EntitlementInfoDataEvent(true);
                }
                EntitlementData entitlementDataRetrieveSession = this.ticketsAndPassesApiClient.retrieveSession(tickeratorSessionId, this.ticketsAndPassesConfiguration.getThemePark().getDisneyThemeParkKey(), swid);
                if (entitlementDataRetrieveSession != null) {
                    entitlementInfoDataEventBuild = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withValidatedEntitlement(constructEntitlement(entitlementDataRetrieveSession)).build();
                    Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild, "build(...)");
                } else {
                    entitlementInfoDataEventBuild = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withErrorInfo(new Throwable("Entitlement Information is not completed")).build();
                    Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild, "build(...)");
                }
                this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_CREATE_SESSION);
                this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_VALIDATE_ENTITLEMENT);
                this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_RETRIEVE_SESSION);
                return entitlementInfoDataEventBuild;
            }
            if (!ticketsAndPassesValidateEntitlementValidateEntitlement.getReason().d()) {
                EntitlementInfoDataEvent entitlementInfoDataEventBuild5 = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withFailedReason(FailureReason.NONE).build();
                Intrinsics.checkNotNull(entitlementInfoDataEventBuild5);
                return entitlementInfoDataEventBuild5;
            }
            TicketsAndPassesValidateEntitlement.Status status = ticketsAndPassesValidateEntitlementValidateEntitlement.getStatus();
            TicketsAndPassesValidateEntitlement.Status status2 = TicketsAndPassesValidateEntitlement.Status.VALIDATED;
            Objects.toString(status);
            Objects.toString(status2);
            EntitlementInfoDataEvent entitlementInfoDataEventBuild6 = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withFailedReason((FailureReason) ticketsAndPassesValidateEntitlementValidateEntitlement.getReason().c()).build();
            Intrinsics.checkNotNull(entitlementInfoDataEventBuild6);
            return entitlementInfoDataEventBuild6;
        } catch (IOException e) {
            entitlementInfoDataEventBuild = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withErrorInfo(e).build();
            Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild, "build(...)");
        } catch (JsonParseException e2) {
            entitlementInfoDataEventBuild = new EntitlementInfoDataEvent.EntitlementInfoDataEventBuilder().withErrorInfo(e2).build();
            Intrinsics.checkNotNullExpressionValue(entitlementInfoDataEventBuild, "build(...)");
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager
    @NotNull
    public LinkEntitlementDataEvent linkEntitlement(@NotNull LinkingEntitlement entitlement, @NotNull GuestData guestData) {
        LinkEntitlementDataEvent linkEntitlementDataEvent;
        p<String> reason;
        String str;
        p<EntitlementData.Status> status;
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        try {
            TicketPassEntitlementCount entitlementCount = this.ticketsAndPassesApiClient.getEntitlementCount(XID, guestData.getGuestXid(), guestData.getSwid(), 0);
            if (entitlementCount == null) {
                linkEntitlementDataEvent = new LinkEntitlementDataEvent(FailureReason.SERVICE_ERROR);
            } else if (entitlementCount.getEntitlementCount() >= entitlementCount.getMaxEntitlement()) {
                linkEntitlementDataEvent = new LinkEntitlementDataEvent(FailureReason.TICKET_LIMIT_REACHED);
            } else {
                String entitlementId = entitlement.getEntitlementId();
                TicketsAndPassesAssignEntitlement ticketsAndPassesAssignEntitlementAssignEntitlement = this.ticketsAndPassesApiClient.assignEntitlement(getTickeratorSessionId(), XID, guestData.getGuestXid(), entitlementId, this.ticketsAndPassesConfiguration.getThemePark().getDisneyThemeParkKey(), guestData.getSwid());
                Intrinsics.checkNotNullExpressionValue(ticketsAndPassesAssignEntitlementAssignEntitlement, "assignEntitlement(...)");
                if (ticketsAndPassesAssignEntitlementAssignEntitlement.isSuccess()) {
                    linkEntitlementDataEvent = new LinkEntitlementDataEvent(true);
                    EntitlementData entitlementDataCommitSession = this.ticketsAndPassesApiClient.commitSession(getTickeratorSessionId(), this.ticketsAndPassesConfiguration.getThemePark().getDisneyThemeParkKey(), guestData.getSwid());
                    if (entitlementDataCommitSession == null || Intrinsics.areEqual(entitlementId, entitlementDataCommitSession.getEntitlementId())) {
                        if (EntitlementData.Status.FAILED == ((entitlementDataCommitSession == null || (status = entitlementDataCommitSession.getStatus()) == null) ? null : (EntitlementData.Status) status.c())) {
                            linkEntitlementDataEvent = (entitlementDataCommitSession == null || (reason = entitlementDataCommitSession.getReason()) == null || (str = (String) reason.h()) == null || !StringsKt.contains$default(str, EntitlementLinkingConstants.ALREADY_CLAIMED_REASON, false, 2, (Object) null)) ? new LinkEntitlementDataEvent(FailureReason.SERVICE_ERROR) : new LinkEntitlementDataEvent(FailureReason.ALREADY_LINKED);
                        }
                    } else {
                        linkEntitlementDataEvent = new LinkEntitlementDataEvent(FailureReason.SERVICE_ERROR);
                    }
                } else {
                    linkEntitlementDataEvent = new LinkEntitlementDataEvent(FailureReason.SERVICE_ERROR);
                }
            }
        } catch (JsonParseException unused) {
            linkEntitlementDataEvent = new LinkEntitlementDataEvent(FailureReason.JSON_PARSER_ERROR);
        } catch (IOException e) {
            e.getMessage();
            linkEntitlementDataEvent = new LinkEntitlementDataEvent(FailureReason.SERVICE_ERROR);
        } catch (NullPointerException e2) {
            e2.getMessage();
            linkEntitlementDataEvent = new LinkEntitlementDataEvent(FailureReason.INVALID_INPUT);
        }
        this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_ASSIGN_ENTITLEMENT);
        this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_COMMIT_SESSION);
        return linkEntitlementDataEvent;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager
    @Nullable
    public KLinkManager.TicketTransferEvent reassignEntitlement(@NotNull String loggedUserSwid, @NotNull String entitlementId, @NotNull String selectedGuestXid, @Nullable String assignedGuestXid) {
        Intrinsics.checkNotNullParameter(loggedUserSwid, "loggedUserSwid");
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        Intrinsics.checkNotNullParameter(selectedGuestXid, "selectedGuestXid");
        KLinkManager.TicketTransferEvent ticketTransferEvent = new KLinkManager.TicketTransferEvent();
        try {
            TicketTransfer.Builder toGuestId = new TicketTransfer.Builder().setEntitlementId(entitlementId).setGuestIdentifier(loggedUserSwid).setToGuestId(selectedGuestXid);
            if (assignedGuestXid != null) {
                toGuestId.setOwnedGuestId(assignedGuestXid);
            }
            f0<TicketTransferResponse> f0VarRequestTicketTransfer = this.ticketsAndPassesApiClient.requestTicketTransfer(toGuestId.build());
            if (f0VarRequestTicketTransfer == null || f0VarRequestTicketTransfer.c() == null) {
                ticketTransferEvent.setResult(false);
            } else {
                Object objC = f0VarRequestTicketTransfer.c();
                Intrinsics.checkNotNull(objC);
                TicketTransferResponse.TransferStatus status = ((TicketTransferResponse) objC).getStatus();
                int i = status == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
                if (i == 1) {
                    ticketTransferEvent.setResult((f0) f0VarRequestTicketTransfer);
                } else if (i != 2) {
                    ticketTransferEvent.setResult(false);
                } else {
                    Object objC2 = f0VarRequestTicketTransfer.c();
                    Intrinsics.checkNotNull(objC2);
                    ticketTransferEvent.setTransferFailureReason(((TicketTransferResponse) objC2).getTransferFailureReason());
                    ticketTransferEvent.setResult(f0VarRequestTicketTransfer, false);
                }
            }
        } catch (j0 e) {
            if (e.getServiceError() instanceof TicketTransferResponse) {
                Object serviceError = e.getServiceError();
                Intrinsics.checkNotNull(serviceError, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.service.model.TicketTransferResponse");
                ticketTransferEvent.setTransferFailureReason(((TicketTransferResponse) serviceError).getTransferFailureReason());
                Object serviceError2 = e.getServiceError();
                Intrinsics.checkNotNull(serviceError2, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.service.model.TicketTransferResponse");
                ((TicketTransferResponse) serviceError2).getTransferFailureReason();
            } else {
                ticketTransferEvent.setException(e);
            }
        } catch (IOException e2) {
            ticketTransferEvent.setException(e2);
            e2.getMessage();
        }
        this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_REQUEST_TICKET_TRANSFER);
        return ticketTransferEvent;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager
    @Nullable
    public KLinkManager.UnlinkingEvent unlinkEntitlement(@Nullable String entitlementId, @Nullable String swid) {
        throw new UnsupportedOperationException();
    }
}
