package com.disney.wdpro.ma.orion.domain.repositories.guest.usecase;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionSegment;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\t\nJ&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider;", "", "getRouteDecision", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider$OrionGeniePlusRouteDecision;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "request", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider$OrionGeniePlusRouteRequest;", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider$OrionGeniePlusRouteRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "OrionGeniePlusRouteRequest", "OrionGeniePlusRouteDecision", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionGeniePlusPurchaseRouteDecider {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider$OrionGeniePlusRouteDecision;", "", "<init>", "()V", "OnboardedGuestsDecision", "NoOnboardedGuestsDecision", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider$OrionGeniePlusRouteDecision$NoOnboardedGuestsDecision;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider$OrionGeniePlusRouteDecision$OnboardedGuestsDecision;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OrionGeniePlusRouteDecision {

        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider$OrionGeniePlusRouteDecision$NoOnboardedGuestsDecision;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider$OrionGeniePlusRouteDecision;", "primaryGuestId", "", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "ineligibleGuests", "segments", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionSegment;", "<init>", "(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/List;)V", "getPrimaryGuestId", "()Ljava/lang/String;", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "getSegments", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NoOnboardedGuestsDecision extends OrionGeniePlusRouteDecision {

            @NotNull
            private final Set<OrionGuestModel> eligibleGuests;

            @NotNull
            private final Set<OrionGuestModel> ineligibleGuests;

            @NotNull
            private final String primaryGuestId;

            @Nullable
            private final List<OrionSegment> segments;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NoOnboardedGuestsDecision(@NotNull String str, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, @Nullable List<OrionSegment> list) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "primaryGuestId");
                Intrinsics.checkNotNullParameter(set, "eligibleGuests");
                Intrinsics.checkNotNullParameter(set2, "ineligibleGuests");
                this.primaryGuestId = str;
                this.eligibleGuests = set;
                this.ineligibleGuests = set2;
                this.segments = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ NoOnboardedGuestsDecision copy$default(NoOnboardedGuestsDecision noOnboardedGuestsDecision, String str, Set set, Set set2, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = noOnboardedGuestsDecision.primaryGuestId;
                }
                if ((i & 2) != 0) {
                    set = noOnboardedGuestsDecision.eligibleGuests;
                }
                if ((i & 4) != 0) {
                    set2 = noOnboardedGuestsDecision.ineligibleGuests;
                }
                if ((i & 8) != 0) {
                    list = noOnboardedGuestsDecision.segments;
                }
                return noOnboardedGuestsDecision.copy(str, set, set2, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPrimaryGuestId() {
                return this.primaryGuestId;
            }

            @NotNull
            public final Set<OrionGuestModel> component2() {
                return this.eligibleGuests;
            }

            @NotNull
            public final Set<OrionGuestModel> component3() {
                return this.ineligibleGuests;
            }

            @Nullable
            public final List<OrionSegment> component4() {
                return this.segments;
            }

            @NotNull
            public final NoOnboardedGuestsDecision copy(@NotNull String primaryGuestId, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests, @Nullable List<OrionSegment> segments) {
                Intrinsics.checkNotNullParameter(primaryGuestId, "primaryGuestId");
                Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
                Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
                return new NoOnboardedGuestsDecision(primaryGuestId, eligibleGuests, ineligibleGuests, segments);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NoOnboardedGuestsDecision)) {
                    return false;
                }
                NoOnboardedGuestsDecision noOnboardedGuestsDecision = (NoOnboardedGuestsDecision) other;
                return Intrinsics.areEqual(this.primaryGuestId, noOnboardedGuestsDecision.primaryGuestId) && Intrinsics.areEqual(this.eligibleGuests, noOnboardedGuestsDecision.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, noOnboardedGuestsDecision.ineligibleGuests) && Intrinsics.areEqual(this.segments, noOnboardedGuestsDecision.segments);
            }

            @NotNull
            public final Set<OrionGuestModel> getEligibleGuests() {
                return this.eligibleGuests;
            }

            @NotNull
            public final Set<OrionGuestModel> getIneligibleGuests() {
                return this.ineligibleGuests;
            }

            @NotNull
            public final String getPrimaryGuestId() {
                return this.primaryGuestId;
            }

            @Nullable
            public final List<OrionSegment> getSegments() {
                return this.segments;
            }

            public int hashCode() {
                int iHashCode = ((((this.primaryGuestId.hashCode() * 31) + this.eligibleGuests.hashCode()) * 31) + this.ineligibleGuests.hashCode()) * 31;
                List<OrionSegment> list = this.segments;
                return iHashCode + (list == null ? 0 : list.hashCode());
            }

            @NotNull
            public String toString() {
                return "NoOnboardedGuestsDecision(primaryGuestId=" + this.primaryGuestId + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", segments=" + this.segments + ")";
            }
        }

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0003JU\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider$OrionGeniePlusRouteDecision$OnboardedGuestsDecision;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider$OrionGeniePlusRouteDecision;", "primaryGuestId", "", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "ineligibleGuests", "needsGeniePlusIds", "", "segments", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionSegment;", "<init>", "(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/List;Ljava/util/List;)V", "getPrimaryGuestId", "()Ljava/lang/String;", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "getNeedsGeniePlusIds", "()Ljava/util/List;", "getSegments", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OnboardedGuestsDecision extends OrionGeniePlusRouteDecision {

            @NotNull
            private final Set<OrionGuestModel> eligibleGuests;

            @NotNull
            private final Set<OrionGuestModel> ineligibleGuests;

            @NotNull
            private final List<String> needsGeniePlusIds;

            @NotNull
            private final String primaryGuestId;

            @Nullable
            private final List<OrionSegment> segments;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardedGuestsDecision(@NotNull String str, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, @NotNull List<String> list, @Nullable List<OrionSegment> list2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "primaryGuestId");
                Intrinsics.checkNotNullParameter(set, "eligibleGuests");
                Intrinsics.checkNotNullParameter(set2, "ineligibleGuests");
                Intrinsics.checkNotNullParameter(list, "needsGeniePlusIds");
                this.primaryGuestId = str;
                this.eligibleGuests = set;
                this.ineligibleGuests = set2;
                this.needsGeniePlusIds = list;
                this.segments = list2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardedGuestsDecision copy$default(OnboardedGuestsDecision onboardedGuestsDecision, String str, Set set, Set set2, List list, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = onboardedGuestsDecision.primaryGuestId;
                }
                if ((i & 2) != 0) {
                    set = onboardedGuestsDecision.eligibleGuests;
                }
                if ((i & 4) != 0) {
                    set2 = onboardedGuestsDecision.ineligibleGuests;
                }
                if ((i & 8) != 0) {
                    list = onboardedGuestsDecision.needsGeniePlusIds;
                }
                if ((i & 16) != 0) {
                    list2 = onboardedGuestsDecision.segments;
                }
                List list3 = list2;
                Set set3 = set2;
                return onboardedGuestsDecision.copy(str, set, set3, list, list3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPrimaryGuestId() {
                return this.primaryGuestId;
            }

            @NotNull
            public final Set<OrionGuestModel> component2() {
                return this.eligibleGuests;
            }

            @NotNull
            public final Set<OrionGuestModel> component3() {
                return this.ineligibleGuests;
            }

            @NotNull
            public final List<String> component4() {
                return this.needsGeniePlusIds;
            }

            @Nullable
            public final List<OrionSegment> component5() {
                return this.segments;
            }

            @NotNull
            public final OnboardedGuestsDecision copy(@NotNull String primaryGuestId, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests, @NotNull List<String> needsGeniePlusIds, @Nullable List<OrionSegment> segments) {
                Intrinsics.checkNotNullParameter(primaryGuestId, "primaryGuestId");
                Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
                Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
                Intrinsics.checkNotNullParameter(needsGeniePlusIds, "needsGeniePlusIds");
                return new OnboardedGuestsDecision(primaryGuestId, eligibleGuests, ineligibleGuests, needsGeniePlusIds, segments);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OnboardedGuestsDecision)) {
                    return false;
                }
                OnboardedGuestsDecision onboardedGuestsDecision = (OnboardedGuestsDecision) other;
                return Intrinsics.areEqual(this.primaryGuestId, onboardedGuestsDecision.primaryGuestId) && Intrinsics.areEqual(this.eligibleGuests, onboardedGuestsDecision.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, onboardedGuestsDecision.ineligibleGuests) && Intrinsics.areEqual(this.needsGeniePlusIds, onboardedGuestsDecision.needsGeniePlusIds) && Intrinsics.areEqual(this.segments, onboardedGuestsDecision.segments);
            }

            @NotNull
            public final Set<OrionGuestModel> getEligibleGuests() {
                return this.eligibleGuests;
            }

            @NotNull
            public final Set<OrionGuestModel> getIneligibleGuests() {
                return this.ineligibleGuests;
            }

            @NotNull
            public final List<String> getNeedsGeniePlusIds() {
                return this.needsGeniePlusIds;
            }

            @NotNull
            public final String getPrimaryGuestId() {
                return this.primaryGuestId;
            }

            @Nullable
            public final List<OrionSegment> getSegments() {
                return this.segments;
            }

            public int hashCode() {
                int iHashCode = ((((((this.primaryGuestId.hashCode() * 31) + this.eligibleGuests.hashCode()) * 31) + this.ineligibleGuests.hashCode()) * 31) + this.needsGeniePlusIds.hashCode()) * 31;
                List<OrionSegment> list = this.segments;
                return iHashCode + (list == null ? 0 : list.hashCode());
            }

            @NotNull
            public String toString() {
                return "OnboardedGuestsDecision(primaryGuestId=" + this.primaryGuestId + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", needsGeniePlusIds=" + this.needsGeniePlusIds + ", segments=" + this.segments + ")";
            }
        }

        public /* synthetic */ OrionGeniePlusRouteDecision(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private OrionGeniePlusRouteDecision() {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider$OrionGeniePlusRouteRequest;", "", "onboardedIds", "", "", "needsGeniePlusIds", "productType", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;)V", "getOnboardedIds", "()Ljava/util/List;", "getNeedsGeniePlusIds", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGeniePlusRouteRequest {

        @NotNull
        private final List<String> needsGeniePlusIds;

        @NotNull
        private final List<String> onboardedIds;

        @NotNull
        private final OrionProductType productType;

        public OrionGeniePlusRouteRequest(@NotNull List<String> list, @NotNull List<String> list2, @NotNull OrionProductType orionProductType) {
            Intrinsics.checkNotNullParameter(list, "onboardedIds");
            Intrinsics.checkNotNullParameter(list2, "needsGeniePlusIds");
            Intrinsics.checkNotNullParameter(orionProductType, "productType");
            this.onboardedIds = list;
            this.needsGeniePlusIds = list2;
            this.productType = orionProductType;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionGeniePlusRouteRequest copy$default(OrionGeniePlusRouteRequest orionGeniePlusRouteRequest, List list, List list2, OrionProductType orionProductType, int i, Object obj) {
            if ((i & 1) != 0) {
                list = orionGeniePlusRouteRequest.onboardedIds;
            }
            if ((i & 2) != 0) {
                list2 = orionGeniePlusRouteRequest.needsGeniePlusIds;
            }
            if ((i & 4) != 0) {
                orionProductType = orionGeniePlusRouteRequest.productType;
            }
            return orionGeniePlusRouteRequest.copy(list, list2, orionProductType);
        }

        @NotNull
        public final List<String> component1() {
            return this.onboardedIds;
        }

        @NotNull
        public final List<String> component2() {
            return this.needsGeniePlusIds;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        public final OrionGeniePlusRouteRequest copy(@NotNull List<String> onboardedIds, @NotNull List<String> needsGeniePlusIds, @NotNull OrionProductType productType) {
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            Intrinsics.checkNotNullParameter(needsGeniePlusIds, "needsGeniePlusIds");
            Intrinsics.checkNotNullParameter(productType, "productType");
            return new OrionGeniePlusRouteRequest(onboardedIds, needsGeniePlusIds, productType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGeniePlusRouteRequest)) {
                return false;
            }
            OrionGeniePlusRouteRequest orionGeniePlusRouteRequest = (OrionGeniePlusRouteRequest) other;
            return Intrinsics.areEqual(this.onboardedIds, orionGeniePlusRouteRequest.onboardedIds) && Intrinsics.areEqual(this.needsGeniePlusIds, orionGeniePlusRouteRequest.needsGeniePlusIds) && this.productType == orionGeniePlusRouteRequest.productType;
        }

        @NotNull
        public final List<String> getNeedsGeniePlusIds() {
            return this.needsGeniePlusIds;
        }

        @NotNull
        public final List<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        @NotNull
        public final OrionProductType getProductType() {
            return this.productType;
        }

        public int hashCode() {
            return (((this.onboardedIds.hashCode() * 31) + this.needsGeniePlusIds.hashCode()) * 31) + this.productType.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionGeniePlusRouteRequest(onboardedIds=" + this.onboardedIds + ", needsGeniePlusIds=" + this.needsGeniePlusIds + ", productType=" + this.productType + ")";
        }
    }

    @Nullable
    Object getRouteDecision(@NotNull OrionGeniePlusRouteRequest orionGeniePlusRouteRequest, @NotNull Continuation<? super Result<? extends OrionGeniePlusRouteDecision>> continuation);
}
