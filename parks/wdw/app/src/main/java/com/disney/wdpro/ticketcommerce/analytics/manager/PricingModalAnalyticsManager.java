package com.disney.wdpro.ticketcommerce.analytics.manager;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.analytics.TrackActions;
import com.disney.wdpro.ticketcommerce.analytics.TrackStates;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.ui.model.PricingModalOrigin;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Affiliation;
import java.util.AbstractMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 '2\u00020\u0001:\u0001'Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010\u001dR\u001e\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010 R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010!R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010#R\"\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010$R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010%R\u0016\u0010&\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%¨\u0006("}, d2 = {"Lcom/disney/wdpro/ticketcommerce/analytics/manager/PricingModalAnalyticsManager;", "Lcom/disney/wdpro/ticketcommerce/analytics/manager/ModsAnalyticsManager;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "", "Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroupCount;", "partyMixList", "Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductPricing;", "newPricing", "oldPricing", "Lcom/disney/wdpro/ticketcommerce/mvp/models/EligibleProduct;", "currentProduct", "Lcom/disney/wdpro/ticketcommerce/ui/model/PricingModalOrigin;", "pricingModalOrigin", "", "", "Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Affiliation;", "affiliationMap", "userSwid", "<init>", "(Lcom/disney/wdpro/analytics/k;Ljava/util/List;Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductPricing;Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductPricing;Lcom/disney/wdpro/ticketcommerce/mvp/models/EligibleProduct;Lcom/disney/wdpro/ticketcommerce/ui/model/PricingModalOrigin;Ljava/util/Map;Ljava/lang/String;)V", "productString", "getEventStrings", "(Ljava/lang/String;)Ljava/lang/String;", "getTrackActionAccept", "()Ljava/lang/String;", "getTrackActionDecline", "", "trackPriceChangeAccept", "()V", "trackPriceChangeDecline", "trackStatePriceChange", "Ljava/util/List;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductPricing;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/EligibleProduct;", "Lcom/disney/wdpro/ticketcommerce/ui/model/PricingModalOrigin;", "Ljava/util/Map;", "Ljava/lang/String;", "affiliationsString", "Companion", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PricingModalAnalyticsManager extends ModsAnalyticsManager {

    @NotNull
    private static final String JOINER_COMMA = ",";
    private static final String TAG;

    @Nullable
    private final Map<String, Affiliation> affiliationMap;

    @Nullable
    private final String affiliationsString;

    @Nullable
    private final EligibleProduct currentProduct;

    @Nullable
    private final ProductPricing newPricing;

    @Nullable
    private final ProductPricing oldPricing;

    @Nullable
    private final List<AgeGroupCount> partyMixList;

    @Nullable
    private final PricingModalOrigin pricingModalOrigin;

    @Nullable
    private final String userSwid;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PricingModalOrigin.values().length];
            try {
                iArr[PricingModalOrigin.HUB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PricingModalOrigin.CHANGE_DATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PricingModalOrigin.CHANGE_TICKET_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PricingModalOrigin.CHANGE_NUMBER_OF_DAYS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PricingModalOrigin.CHANGE_PARK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        TAG = companion.getClass().getSimpleName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PricingModalAnalyticsManager(@NotNull k kVar, @Nullable List<? extends AgeGroupCount> list, @Nullable ProductPricing productPricing, @Nullable ProductPricing productPricing2, @Nullable EligibleProduct eligibleProduct, @Nullable PricingModalOrigin pricingModalOrigin, @Nullable Map<String, ? extends Affiliation> map, @Nullable String str) {
        Set<String> setKeySet;
        super(kVar, TrackStates.HUB_STEM_PRICE_CHANGE, TAG);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.partyMixList = list;
        this.newPricing = productPricing;
        this.oldPricing = productPricing2;
        this.currentProduct = eligibleProduct;
        this.pricingModalOrigin = pricingModalOrigin;
        this.affiliationMap = map;
        this.userSwid = str;
        this.affiliationsString = (map == null || (setKeySet = map.keySet()) == null) ? null : CollectionsKt.joinToString$default(setKeySet, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final String getEventStrings(String productString) {
        if (productString == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (StringsKt.contains$default(productString, AnalyticsContextData.EVENT320, false, 2, (Object) null)) {
            sb.append(AnalyticsContextData.EVENT320);
            sb.append(",");
        }
        if (StringsKt.contains$default(productString, AnalyticsContextData.EVENT321, false, 2, (Object) null)) {
            sb.append(AnalyticsContextData.EVENT321);
            sb.append(",");
        }
        if (StringsKt.contains$default(productString, AnalyticsContextData.EVENT322, false, 2, (Object) null)) {
            sb.append(AnalyticsContextData.EVENT322);
            sb.append(",");
        }
        if (StringsKt.contains$default(productString, AnalyticsContextData.EVENT323, false, 2, (Object) null)) {
            sb.append(AnalyticsContextData.EVENT323);
        }
        if (StringsKt.contains$default(productString, AnalyticsContextData.EVENT324, false, 2, (Object) null)) {
            sb.append(AnalyticsContextData.EVENT324);
        }
        return sb.toString();
    }

    private final String getTrackActionAccept() {
        PricingModalOrigin pricingModalOrigin = this.pricingModalOrigin;
        int i = pricingModalOrigin == null ? -1 : WhenMappings.$EnumSwitchMapping$0[pricingModalOrigin.ordinal()];
        if (i == 1) {
            return TrackActions.MOD_TICKET_HUB_PRICE_CHANGE_ACCEPT;
        }
        if (i == 2) {
            return "modification_tickets_changedates_pricechange_notification_accept";
        }
        if (i == 3) {
            return TrackActions.MOD_TICKET_CHANGE_TICKET_TYPE_PRICE_CHANGE_ACCEPT;
        }
        if (i != 4) {
            return i != 5 ? "" : TrackActions.MOD_TICKET_CHANGE_PARK_PRICE_CHANGE_ACCEPT;
        }
        return "modification_tickets_changedates_pricechange_notification_accept";
    }

    private final String getTrackActionDecline() {
        PricingModalOrigin pricingModalOrigin = this.pricingModalOrigin;
        int i = pricingModalOrigin == null ? -1 : WhenMappings.$EnumSwitchMapping$0[pricingModalOrigin.ordinal()];
        if (i == 1) {
            return TrackActions.MOD_TICKET_HUB_PRICE_CHANGE_REMOVE;
        }
        if (i == 2) {
            return "modification_tickets_changedates_pricechange_notification_remove";
        }
        if (i == 3) {
            return TrackActions.MOD_TICKET_CHANGE_TICKET_TYPE_PRICE_CHANGE_REMOVE;
        }
        if (i != 4) {
            return i != 5 ? "" : TrackActions.MOD_TICKET_CHANGE_PARK_PRICE_CHANGE_REMOVE;
        }
        return "modification_tickets_changedates_pricechange_notification_remove";
    }

    public final void trackPriceChangeAccept() {
        i iVar = new i(false);
        AbstractMap.SimpleImmutableEntry<String, String> simpleImmutableEntryBuildPCMProductString = AnalyticsContextData.buildPCMProductString(this.currentProduct, this.newPricing, this.oldPricing, this.partyMixList);
        iVar.d(simpleImmutableEntryBuildPCMProductString);
        iVar.c(AnalyticsContextData.KEY_EVENTS, getEventStrings(simpleImmutableEntryBuildPCMProductString != null ? simpleImmutableEntryBuildPCMProductString.getValue() : null));
        iVar.c("link.category", "pricechange");
        iVar.d(AnalyticsContextData.MOD_FLOW_NAME);
        iVar.d(AnalyticsContextData.PRICE_MODULE_ACCEPT);
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        iVar.c("affiliations", this.affiliationsString);
        iVar.b(AnalyticsContextData.PARTY_SIZE, AnalyticsContextData.countPartySize(this.partyMixList));
        iVar.c(AnalyticsContextData.PARTY_MAKEUP, AnalyticsContextData.buildPartyMakeup(this.partyMixList, false));
        this.analyticsHelper.b(getTrackActionAccept(), iVar.f());
    }

    public final void trackPriceChangeDecline() {
        i iVar = new i(false);
        AbstractMap.SimpleImmutableEntry<String, String> simpleImmutableEntryBuildPCMProductString = AnalyticsContextData.buildPCMProductString(this.currentProduct, this.newPricing, this.oldPricing, this.partyMixList);
        iVar.d(simpleImmutableEntryBuildPCMProductString);
        iVar.c(AnalyticsContextData.KEY_EVENTS, getEventStrings(simpleImmutableEntryBuildPCMProductString != null ? simpleImmutableEntryBuildPCMProductString.getValue() : null));
        iVar.c("link.category", "pricechange");
        iVar.d(AnalyticsContextData.MOD_FLOW_NAME);
        iVar.d(AnalyticsContextData.PRICE_MODULE_REMOVE);
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        iVar.c("affiliations", this.affiliationsString);
        iVar.b(AnalyticsContextData.PARTY_SIZE, AnalyticsContextData.countPartySize(this.partyMixList));
        iVar.c(AnalyticsContextData.PARTY_MAKEUP, AnalyticsContextData.buildPartyMakeup(this.partyMixList, false));
        this.analyticsHelper.b(getTrackActionDecline(), iVar.f());
    }

    public final void trackStatePriceChange() {
        String str;
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.MOD_FLOW_NAME);
        iVar.c(AnalyticsContextData.PRICE_MODULE_GUEST_SWID, this.userSwid);
        iVar.d(AnalyticsContextData.getPageDetailName("pricechange"));
        iVar.c("affiliations", this.affiliationsString);
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        AbstractMap.SimpleImmutableEntry<String, String> simpleImmutableEntryBuildPCMProductString = AnalyticsContextData.buildPCMProductString(this.currentProduct, this.newPricing, this.oldPricing, this.partyMixList);
        iVar.d(simpleImmutableEntryBuildPCMProductString);
        iVar.c(AnalyticsContextData.KEY_EVENTS, getEventStrings(simpleImmutableEntryBuildPCMProductString != null ? simpleImmutableEntryBuildPCMProductString.getValue() : null));
        iVar.b(AnalyticsContextData.PARTY_SIZE, AnalyticsContextData.countPartySize(this.partyMixList));
        iVar.c(AnalyticsContextData.PARTY_MAKEUP, AnalyticsContextData.buildPartyMakeup(this.partyMixList, false));
        k kVar = this.analyticsHelper;
        PricingModalOrigin pricingModalOrigin = this.pricingModalOrigin;
        int i = pricingModalOrigin == null ? -1 : WhenMappings.$EnumSwitchMapping$0[pricingModalOrigin.ordinal()];
        if (i == 1) {
            str = TrackStates.HUB_STEM_PRICE_CHANGE;
        } else if (i == 2) {
            str = TrackStates.CHANGE_DATES_STEM_PRICE_CHANGE;
        } else if (i == 3) {
            str = TrackStates.CHANGE_TICKET_TYPE_STEM_PRICE_CHANGE;
        } else if (i != 4) {
            str = i != 5 ? "" : TrackStates.CHANGE_PARK_STEM_PRICE_CHANGE;
        } else {
            str = TrackStates.CHANGE_NUMBER_OF_DAYS_STEM_PRICE_CHANGE;
        }
        kVar.d(str, this.callingPageName, iVar.f());
    }
}
