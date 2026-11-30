package com.disney.wdpro.commercecheckout.analytics.managers;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.commercecheckout.analytics.TrackStates;
import com.disney.wdpro.commercecheckout.mvp.models.AgeGroupCount;
import com.disney.wdpro.commercecheckout.ui.mvp.model.KPricingModalInfo;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ModalAgeGroup;
import com.disney.wdpro.commercecheckout.ui.mvp.model.PreCheckoutFlow;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R$\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u001c\u0010\u001c\u001a\n \u001b*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010!R\u0016\u0010#\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010$\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010!¨\u0006%"}, d2 = {"Lcom/disney/wdpro/commercecheckout/analytics/managers/PricingModalAnalyticsManager;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/KPricingModalInfo;", "Lkotlin/collections/ArrayList;", "pricingModalInfoList", "<init>", "(Lcom/disney/wdpro/analytics/k;Ljava/util/ArrayList;)V", "pricingModalInfo", "", "createTotalPartyMixList", "(Lcom/disney/wdpro/commercecheckout/ui/mvp/model/KPricingModalInfo;)V", "", "getEventStrings", "()Ljava/lang/String;", "trackPriceChangeAccept", "()V", "trackPriceChangeDecline", "trackStatePriceChange", "Lcom/disney/wdpro/analytics/k;", "Ljava/util/ArrayList;", "stem", "Ljava/lang/String;", "actionDecline", "actionAccept", "kotlin.jvm.PlatformType", "pageName", "productString", "partyMakeup", "", "partySize", "I", "adultCount", "childCount", "allAgesCount", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPricingModalAnalyticsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PricingModalAnalyticsManager.kt\ncom/disney/wdpro/commercecheckout/analytics/managers/PricingModalAnalyticsManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,157:1\n1869#2,2:158\n1869#2,2:160\n*S KotlinDebug\n*F\n+ 1 PricingModalAnalyticsManager.kt\ncom/disney/wdpro/commercecheckout/analytics/managers/PricingModalAnalyticsManager\n*L\n70#1:158,2\n83#1:160,2\n*E\n"})
public final class PricingModalAnalyticsManager {
    private String actionAccept;
    private String actionDecline;
    private int adultCount;
    private int allAgesCount;

    @NotNull
    private final k analyticsHelper;
    private int childCount;
    private final String pageName;

    @Nullable
    private String partyMakeup;
    private int partySize;

    @NotNull
    private final ArrayList<KPricingModalInfo> pricingModalInfoList;

    @Nullable
    private String productString;
    private String stem;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PreCheckoutFlow.values().length];
            try {
                iArr[PreCheckoutFlow.AP_RENEWAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PreCheckoutFlow.AP_SALES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PreCheckoutFlow.TICKET_TO_AP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PricingModalAnalyticsManager(@NotNull k kVar, @NotNull ArrayList<KPricingModalInfo> arrayList) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(arrayList, "pricingModalInfoList");
        this.analyticsHelper = kVar;
        this.pricingModalInfoList = arrayList;
        this.pageName = PricingModalAnalyticsManager.class.getSimpleName();
        PreCheckoutFlow preCheckoutFlow = ((KPricingModalInfo) CollectionsKt.first(arrayList)).getPreCheckoutFlow();
        int i = preCheckoutFlow == null ? -1 : WhenMappings.$EnumSwitchMapping$0[preCheckoutFlow.ordinal()];
        if (i == 1) {
            this.stem = TrackStates.AP_RENEWAL_PRICE_CHANGE_STEM;
            this.actionAccept = TrackActions.AP_RENEWAL_PRICE_CHANGE_ACCEPT;
            this.actionDecline = TrackActions.AP_RENEWAL_PRICE_CHANGE_REMOVE;
        } else if (i == 2) {
            this.stem = TrackStates.AP_SALES_PRICE_CHANGE_STEM;
            this.actionAccept = TrackActions.AP_SALES_PRICE_CHANGE_ACCEPT;
            this.actionDecline = TrackActions.AP_SALES_PRICE_CHANGE_REMOVE;
        } else if (i == 3) {
            this.stem = TrackStates.TICKET_TO_AP_PRICE_CHANGE_STEM;
            this.actionAccept = TrackActions.TICKET_TO_AP_PRICE_CHANGE_ACCEPT;
            this.actionDecline = TrackActions.TICKET_TO_AP_PRICE_CHANGE_REMOVE;
        }
        StringBuilder sb = new StringBuilder();
        for (KPricingModalInfo kPricingModalInfo : arrayList) {
            sb.append(kPricingModalInfo.getProductString());
            this.partySize += AnalyticsContextData.countPartySize(kPricingModalInfo.getPartyMixList());
            createTotalPartyMixList(kPricingModalInfo);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.productString = StringsKt.removeSuffix(string, (CharSequence) ",");
        this.partyMakeup = AnalyticsContextData.createPartyMakeupString(this.adultCount, this.childCount, this.allAgesCount, false);
    }

    private final void createTotalPartyMixList(KPricingModalInfo pricingModalInfo) {
        List<AgeGroupCount> partyMixList;
        ModalAgeGroup ageGroup;
        if (pricingModalInfo == null || (partyMixList = pricingModalInfo.getPartyMixList()) == null) {
            return;
        }
        for (AgeGroupCount ageGroupCount : partyMixList) {
            String strName = (ageGroupCount == null || (ageGroup = ageGroupCount.getAgeGroup()) == null) ? null : ageGroup.name();
            if (strName != null) {
                int iHashCode = strName.hashCode();
                if (iHashCode != -1685085358) {
                    if (iHashCode != 62138778) {
                        if (iHashCode == 64093436 && strName.equals("CHILD")) {
                            this.childCount += ageGroupCount.getCount();
                        }
                    } else if (strName.equals("ADULT")) {
                        this.adultCount += ageGroupCount.getCount();
                    }
                } else if (strName.equals("ALL_AGES")) {
                    this.allAgesCount += ageGroupCount.getCount();
                }
            }
        }
    }

    private final String getEventStrings() {
        String str = this.productString;
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) AnalyticsContextData.EVENT320, false, 2, (Object) null)) {
            sb.append(AnalyticsContextData.EVENT320);
            sb.append(",");
        }
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) AnalyticsContextData.EVENT321, false, 2, (Object) null)) {
            sb.append(AnalyticsContextData.EVENT321);
            sb.append(",");
        }
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) AnalyticsContextData.EVENT322, false, 2, (Object) null)) {
            sb.append(AnalyticsContextData.EVENT322);
            sb.append(",");
        }
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) AnalyticsContextData.EVENT323, false, 2, (Object) null)) {
            sb.append(AnalyticsContextData.EVENT323);
        }
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) AnalyticsContextData.EVENT324, false, 2, (Object) null)) {
            sb.append(AnalyticsContextData.EVENT324);
        }
        return sb.toString();
    }

    public final void trackPriceChangeAccept() {
        i iVarC = new i(false).c(AnalyticsContextData.PRODUCT_STRING, this.productString).c(AnalyticsContextData.LINK_CATEGORY, AnalyticsContextData.PRICE_MODULE_CHANGE).c(AnalyticsContextData.FLOW_NAME, AnalyticsContextData.TICKET_MOD).c(AnalyticsContextData.PRICE_MODULE_ACCEPT, AnalyticsContextData.NUMBER_ONE).b(AnalyticsContextData.PARTY_SIZE, this.partySize).c(AnalyticsContextData.PARTY_MAKEUP, this.partyMakeup).c("affiliations", ((KPricingModalInfo) CollectionsKt.first(this.pricingModalInfoList)).getUserAffiliations()).c("&&events", getEventStrings());
        k kVar = this.analyticsHelper;
        String str = this.actionAccept;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionAccept");
            str = null;
        }
        kVar.b(str, iVarC.f());
    }

    public final void trackPriceChangeDecline() {
        i iVarC = new i(false).c(AnalyticsContextData.PRODUCT_STRING, this.productString).c(AnalyticsContextData.LINK_CATEGORY, AnalyticsContextData.PRICE_MODULE_CHANGE).c(AnalyticsContextData.FLOW_NAME, AnalyticsContextData.TICKET_MOD).c(AnalyticsContextData.PRICE_MODULE_REMOVE, AnalyticsContextData.NUMBER_ONE).b(AnalyticsContextData.PARTY_SIZE, this.partySize).c(AnalyticsContextData.PARTY_MAKEUP, this.partyMakeup).c("affiliations", ((KPricingModalInfo) CollectionsKt.first(this.pricingModalInfoList)).getUserAffiliations()).c("&&events", getEventStrings());
        k kVar = this.analyticsHelper;
        String str = this.actionDecline;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionDecline");
            str = null;
        }
        kVar.b(str, iVarC.f());
    }

    public final void trackStatePriceChange() {
        i iVarC = new i(false).c(AnalyticsContextData.PRODUCT_STRING, this.productString).c(AnalyticsContextData.FLOW_NAME, AnalyticsContextData.TICKET_MOD).c(AnalyticsContextData.GUEST_SWID, ((KPricingModalInfo) CollectionsKt.first(this.pricingModalInfoList)).getUserSwid()).c(AnalyticsContextData.PAGE_DETAIL_NAME, AnalyticsContextData.PRICE_MODULE_CHANGE).c("affiliations", ((KPricingModalInfo) CollectionsKt.first(this.pricingModalInfoList)).getUserAffiliations()).d(AnalyticsContextData.LINK_STORE_CONSUMER).b(AnalyticsContextData.PARTY_SIZE, this.partySize).c(AnalyticsContextData.PARTY_MAKEUP, this.partyMakeup).c("&&events", getEventStrings());
        k kVar = this.analyticsHelper;
        String str = this.stem;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stem");
            str = null;
        }
        kVar.d(str, this.pageName, iVarC.f());
    }
}
