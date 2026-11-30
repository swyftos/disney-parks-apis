package com.disney.wdpro.recommender.core.analytics.onboarding;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.service.business.DestinationCode;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001bJ%\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u000e¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u000e¢\u0006\u0004\b#\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/onboarding/CreatePartyAnalytics;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;)V", "", "fragmentName", "", "trackLoadingGuests", "(Ljava/lang/String;)V", "", "familySize", "partyEligibility", RecommenderThemerConstants.PARTY_SIZE, "partyMakeUp", "", "date", "trackCreatePartyLoaded", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;J)V", "trackCreatePartySelectAll", "(Ljava/lang/String;Ljava/lang/String;)V", "trackCreatePartyUnselectAll", "trackCreatePartyAddGuest", "trackCreatePartyRemoveGuest", "trackCreatePartyContinue", "(ILjava/lang/String;J)V", "trackCreatePartyLinkTicketOrPass", "()V", "trackCreatePartyChat", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CreatePartyAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final AnalyticsUtils analyticsUtils;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final x time;

    @Inject
    public CreatePartyAnalytics(@NotNull k kVar, @NotNull n nVar, @NotNull x xVar, @NotNull AnalyticsUtils analyticsUtils) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        this.analyticsHelper = kVar;
        this.parkAppConfiguration = nVar;
        this.time = xVar;
        this.analyticsUtils = analyticsUtils;
    }

    public final void trackCreatePartyAddGuest(@NotNull String partyMakeUp, @NotNull String partySize) {
        Intrinsics.checkNotNullParameter(partyMakeUp, "partyMakeUp");
        Intrinsics.checkNotNullParameter(partySize, RecommenderThemerConstants.PARTY_SIZE);
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Onboarding"), TuplesKt.to("search.partysize", partySize)});
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), DestinationCode.WDW.getDestinationCode())) {
            mapHashMapOf.put("party.makeup", partyMakeUp);
        }
        this.analyticsHelper.b("SelectParty_AddGuest", mapHashMapOf);
    }

    public final void trackCreatePartyChat() {
        this.analyticsHelper.b("SelectParty_Chat", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackCreatePartyContinue(int partySize, @NotNull String partyMakeUp, long date) {
        Intrinsics.checkNotNullParameter(partyMakeUp, "partyMakeUp");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("search.partysize", String.valueOf(partySize)), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(date))), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(date)))), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), DestinationCode.WDW.getDestinationCode())) {
            mapHashMapOf.put("party.makeup", partyMakeUp);
        }
        this.analyticsHelper.b("SelectParty_Continue", mapHashMapOf);
    }

    public final void trackCreatePartyLinkTicketOrPass() {
        this.analyticsHelper.b("SelectParty_LinkTicketorPass", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackCreatePartyLoaded(@NotNull String fragmentName, int familySize, @NotNull String partyEligibility, int partySize, @NotNull String partyMakeUp, long date) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(partyEligibility, "partyEligibility");
        Intrinsics.checkNotNullParameter(partyMakeUp, "partyMakeUp");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("friendsfamily.size", String.valueOf(familySize)), TuplesKt.to("party.eligibility", partyEligibility), TuplesKt.to("search.partysize", String.valueOf(partySize)), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(date))), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(date)))), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), DestinationCode.WDW.getDestinationCode())) {
            mapHashMapOf.put("party.makeup", partyMakeUp);
        }
        this.analyticsHelper.d("tools/experience/buildmyday/selectparty", fragmentName, mapHashMapOf);
    }

    public final void trackCreatePartyRemoveGuest(@NotNull String partyMakeUp, @NotNull String partySize) {
        Intrinsics.checkNotNullParameter(partyMakeUp, "partyMakeUp");
        Intrinsics.checkNotNullParameter(partySize, RecommenderThemerConstants.PARTY_SIZE);
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Onboarding"), TuplesKt.to("search.partysize", partySize)});
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), DestinationCode.WDW.getDestinationCode())) {
            mapHashMapOf.put("party.makeup", partyMakeUp);
        }
        this.analyticsHelper.b("SelectParty_RemoveGuest", mapHashMapOf);
    }

    public final void trackCreatePartySelectAll(@NotNull String partyMakeUp, @NotNull String partySize) {
        Intrinsics.checkNotNullParameter(partyMakeUp, "partyMakeUp");
        Intrinsics.checkNotNullParameter(partySize, RecommenderThemerConstants.PARTY_SIZE);
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Onboarding"), TuplesKt.to("search.partysize", partySize)});
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), DestinationCode.WDW.getDestinationCode())) {
            mapHashMapOf.put("party.makeup", partyMakeUp);
        }
        this.analyticsHelper.b("SelectParty_SelectAll", mapHashMapOf);
    }

    public final void trackCreatePartyUnselectAll(@NotNull String partyMakeUp, @NotNull String partySize) {
        Intrinsics.checkNotNullParameter(partyMakeUp, "partyMakeUp");
        Intrinsics.checkNotNullParameter(partySize, RecommenderThemerConstants.PARTY_SIZE);
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Onboarding"), TuplesKt.to("search.partysize", partySize)});
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), DestinationCode.WDW.getDestinationCode())) {
            mapHashMapOf.put("party.makeup", partyMakeUp);
        }
        this.analyticsHelper.b("SelectParty_DeselectAll", mapHashMapOf);
    }

    public final void trackLoadingGuests(@NotNull String fragmentName) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/experience/buildmyday/loadingguests", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }
}
