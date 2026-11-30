package com.disney.wdpro.ma.orion.ui.party.confirm.v2.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.mappers.OrionGuestToOrionPartySelectUIMapper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.analytics.OrionConfirmPartyGO2AnalyticsHelper;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JO\u0010\"\u001a\u00020!2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020!2\u0006\u0010$\u001a\u00020\u001f¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020!2\u0006\u0010$\u001a\u00020\u001f¢\u0006\u0004\b'\u0010&JG\u0010*\u001a\u00020!2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/analytics/OrionConfirmPartyGO2AnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "", "callingClass", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "analyticsSearchDataFactory", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/analytics/k;Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/commons/x;)V", "totalPrice", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "changePartyEventStringHelper", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "", "partySize", "Ljava/time/LocalDate;", "searchDate", "productId", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsProductString;", "changePartyProductStringHelper", "(ILjava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsProductString;", "parkGuestPerPrice", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState;", "selectionState", "totalPartySize", "eligibilityNum", "ineligibleNum", "ineligibleReason", "", "isOnboarded", "", "trackChangePartyScreenLoad", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Z)V", "isSelected", "trackChangePartySelectAllAction", "(Z)V", "trackChangePartySelectGuestAction", "searchPartySize", "ineligibilityNum", "trackChangePartyConfirmAction", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IILjava/lang/String;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/commons/x;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionConfirmPartyGO2AnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionConfirmPartyGO2AnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v2/analytics/OrionConfirmPartyGO2AnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n1#2:215\n*E\n"})
public final class OrionConfirmPartyGO2AnalyticsHelper extends OrionCommonAnalytics {

    @NotNull
    public static final String CHANGE_PARTY_ADD_GUEST_ACTION = "ConfirmParty_AddGuest";

    @NotNull
    public static final String CHANGE_PARTY_CONFIRM_ACTION = "ConfirmParty_Confirm";

    @NotNull
    public static final String CHANGE_PARTY_DE_SELECT_ALL_ACTION = "ConfirmParty_DeselectAll";

    @NotNull
    public static final String CHANGE_PARTY_REMOVE_GUEST_ACTION = "ConfirmParty_RemoveGuest";

    @NotNull
    public static final String CHANGE_PARTY_SELECT_ALL_ACTION = "ConfirmParty_SelectAll";

    @NotNull
    public static final String VALUE_CONFIRM_PARTY_LINK_CATEGORY = "GeniePlusPurchase";

    @NotNull
    public static final String VALUE_GENIE_PLUS_PURCHASE_V2_PAGE_DETAILNAME = "Genie Plus";

    @NotNull
    public static final String VALUE_GENIE_PLUS_PURCHASE_V2_SELECT_PARTY_PAGE_NAME = "commerce/experience/geniepluspurchase/confirmyourparty";

    @NotNull
    private final MAAnalyticsSearchDataFactory analyticsSearchDataFactory;

    @NotNull
    private final String callingClass;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionConfirmPartyGO2AnalyticsHelper(@NotNull k kVar, @MACallingClass @NotNull String str, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull x xVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "analyticsSearchDataFactory");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.callingClass = str;
        this.analyticsSearchDataFactory = mAAnalyticsSearchDataFactory;
        this.time = xVar;
    }

    private final MAAnalyticsEventString changePartyEventStringHelper(final String totalPrice) {
        return MAAnalyticsEventString.Companion.create(new Function1() { // from class: w10.a
            public final Object invoke(Object obj) {
                return OrionConfirmPartyGO2AnalyticsHelper.changePartyEventStringHelper$lambda$0(totalPrice, (MAAnalyticsEventString.Builder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit changePartyEventStringHelper$lambda$0(String str, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (StringsKt.isBlank(str)) {
            str = null;
        }
        if (str != null) {
            builder.addEvent("event276", StringsKt.removePrefix(str, "$"));
        }
        return Unit.INSTANCE;
    }

    private final MAAnalyticsProductString changePartyProductStringHelper(int partySize, String totalPrice, final LocalDate searchDate, String productId) {
        final MAAnalyticsEventString mAAnalyticsEventStringChangePartyEventStringHelper = changePartyEventStringHelper(totalPrice);
        final String strValueOf = String.valueOf(Period.between(searchDate, TimeExtensionsKt.toLocalDate(this.time)).getDays());
        MAAnalyticsProductString.Companion companion = MAAnalyticsProductString.Companion;
        String strRemovePrefix = StringsKt.removePrefix(totalPrice, "$");
        if (StringsKt.isBlank(strRemovePrefix)) {
            strRemovePrefix = "0.00";
        }
        return companion.createProductString("gplus", productId, partySize, strRemovePrefix, new Function1() { // from class: w10.c
            public final Object invoke(Object obj) {
                return OrionConfirmPartyGO2AnalyticsHelper.changePartyProductStringHelper$lambda$1(mAAnalyticsEventStringChangePartyEventStringHelper, strValueOf, searchDate, (MAAnalyticsProductString.Builder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit changePartyProductStringHelper$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, String str, LocalDate localDate, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar("eVar17=" + str);
        builder.addConversionVar("eVar18=" + localDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackChangePartyConfirmAction$lambda$0$0(String str, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent("event276", OrionCommonAnalyticsKt.toAnalyticsPriceFormat(str));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackChangePartyScreenLoad$lambda$0$0(String str, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent("event276", OrionCommonAnalyticsKt.toAnalyticsPriceFormat(str));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x007c  */
    public final void trackChangePartyConfirmAction(@Nullable final String parkGuestPerPrice, @NotNull String productId, int searchPartySize, @NotNull String totalPartySize, int eligibilityNum, int ineligibilityNum, @NotNull String ineligibleReason) {
        String string;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(totalPartySize, "totalPartySize");
        Intrinsics.checkNotNullParameter(ineligibleReason, "ineligibleReason");
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate = this.analyticsSearchDataFactory.create((LocalTime) null, (LocalTime) null, TimeExtensionsKt.toLocalDate(this.time));
        String valuePartyEligibility$default = OrionCommonAnalyticsConstants.getValuePartyEligibility$default(OrionCommonAnalyticsConstants.INSTANCE, eligibilityNum, ineligibilityNum, null, 4, null);
        if (ineligibleReason.length() > 0) {
            valuePartyEligibility$default = valuePartyEligibility$default + "," + ineligibleReason;
        }
        ArrayList arrayList = new ArrayList();
        if (parkGuestPerPrice != null) {
            arrayList.add(MAAnalyticsEventString.Companion.create(new Function1() { // from class: w10.d
                public final Object invoke(Object obj) {
                    return OrionConfirmPartyGO2AnalyticsHelper.trackChangePartyConfirmAction$lambda$0$0(parkGuestPerPrice, (MAAnalyticsEventString.Builder) obj);
                }
            }).toString());
            string = changePartyProductStringHelper(searchPartySize, OrionCommonAnalyticsKt.toAnalyticsPriceFormat(parkGuestPerPrice), TimeExtensionsKt.toLocalDate(this.time), productId).toString();
            if (string == null) {
                string = changePartyProductStringHelper(searchPartySize, "0.00", TimeExtensionsKt.toLocalDate(this.time), productId).toString();
            }
        } else {
            string = changePartyProductStringHelper(searchPartySize, "0.00", TimeExtensionsKt.toLocalDate(this.time), productId).toString();
        }
        k analyticsHelper = getAnalyticsHelper();
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_ELIGIBILITY, valuePartyEligibility$default), TuplesKt.to("search.partysize", String.valueOf(searchPartySize)), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_TOTAL_PARTY_SIZE, totalPartySize), TuplesKt.to("search.windowdays", mAAnalyticsSearchDataCreate.getSearchWindowDays()), TuplesKt.to("search.date", TimeExtensionsKt.toLocalDate(this.time).format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern())), TuplesKt.to("&&products", string), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
        if (!arrayList.isEmpty()) {
            mapMutableMapOf.put("&&events", CollectionsKt.joinToString$default(arrayList, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        Unit unit = Unit.INSTANCE;
        analyticsHelper.b("ConfirmParty_Confirm", mapMutableMapOf);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0098  */
    public final void trackChangePartyScreenLoad(@Nullable final String parkGuestPerPrice, @NotNull OrionGuestToOrionPartySelectUIMapper.OrionSelectionState selectionState, @NotNull String totalPartySize, @NotNull String productId, int eligibilityNum, int ineligibleNum, @NotNull String ineligibleReason, boolean isOnboarded) {
        int size;
        String string;
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        Intrinsics.checkNotNullParameter(totalPartySize, "totalPartySize");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(ineligibleReason, "ineligibleReason");
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate = this.analyticsSearchDataFactory.create((LocalTime) null, (LocalTime) null, TimeExtensionsKt.toLocalDate(this.time));
        if (selectionState instanceof OrionGuestToOrionPartySelectUIMapper.OrionSelectionState.OnlyAccountHolderSelected) {
            size = 1;
        } else {
            size = selectionState instanceof OrionGuestToOrionPartySelectUIMapper.OrionSelectionState.PreSelectedGuestsSelected ? ((OrionGuestToOrionPartySelectUIMapper.OrionSelectionState.PreSelectedGuestsSelected) selectionState).getGuestIds().size() : 0;
        }
        String valuePartyEligibility$default = OrionCommonAnalyticsConstants.getValuePartyEligibility$default(OrionCommonAnalyticsConstants.INSTANCE, eligibilityNum, ineligibleNum, null, 4, null);
        if (ineligibleReason.length() > 0) {
            valuePartyEligibility$default = valuePartyEligibility$default + "," + ineligibleReason;
        }
        ArrayList arrayList = new ArrayList();
        if (parkGuestPerPrice != null) {
            arrayList.add(MAAnalyticsEventString.Companion.create(new Function1() { // from class: w10.b
                public final Object invoke(Object obj) {
                    return OrionConfirmPartyGO2AnalyticsHelper.trackChangePartyScreenLoad$lambda$0$0(parkGuestPerPrice, (MAAnalyticsEventString.Builder) obj);
                }
            }).toString());
            string = changePartyProductStringHelper(size, OrionCommonAnalyticsKt.toAnalyticsPriceFormat(parkGuestPerPrice), TimeExtensionsKt.toLocalDate(this.time), productId).toString();
            if (string == null) {
                string = changePartyProductStringHelper(size, "0.00", TimeExtensionsKt.toLocalDate(this.time), productId).toString();
            }
        } else {
            string = changePartyProductStringHelper(size, "0.00", TimeExtensionsKt.toLocalDate(this.time), productId).toString();
        }
        k analyticsHelper = getAnalyticsHelper();
        String str = this.callingClass;
        Pair pair = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, getAnalyticsOnboardingStatus(isOnboarded));
        Pair pair2 = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, "Genie Plus");
        Pair pair3 = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_ELIGIBILITY, valuePartyEligibility$default);
        Pair pair4 = TuplesKt.to("store", "Experience");
        Pair pair5 = TuplesKt.to("search.partysize", String.valueOf(size));
        Pair pair6 = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_TOTAL_PARTY_SIZE, totalPartySize);
        Pair pair7 = TuplesKt.to("search.windowdays", mAAnalyticsSearchDataCreate.getSearchWindowDays());
        String str2 = String.format(mAAnalyticsSearchDataCreate.getSearchDate(), Arrays.copyOf(new Object[]{DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern()}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to("search.date", str2), TuplesKt.to("flow.name", "Genie_Plus_Purchase"), TuplesKt.to("&&products", string)});
        if (!arrayList.isEmpty()) {
            mapMutableMapOf.put("&&events", CollectionsKt.joinToString$default(arrayList, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        Unit unit = Unit.INSTANCE;
        analyticsHelper.d("commerce/experience/geniepluspurchase/confirmyourparty", str, mapMutableMapOf);
    }

    public final void trackChangePartySelectAllAction(boolean isSelected) {
        getAnalyticsHelper().b(isSelected ? "ConfirmParty_SelectAll" : "ConfirmParty_DeselectAll", MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to("flow.name", "Genie_Plus_Purchase")}));
    }

    public final void trackChangePartySelectGuestAction(boolean isSelected) {
        getAnalyticsHelper().b(isSelected ? CHANGE_PARTY_ADD_GUEST_ACTION : CHANGE_PARTY_REMOVE_GUEST_ACTION, MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to("flow.name", "Genie_Plus_Purchase")}));
    }
}
