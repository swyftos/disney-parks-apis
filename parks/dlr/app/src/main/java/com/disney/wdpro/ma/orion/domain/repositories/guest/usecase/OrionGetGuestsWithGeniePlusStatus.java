package com.disney.wdpro.ma.orion.domain.repositories.guest.usecase;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepository;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionConflictConstantsKt;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\n0\u000ej\b\u0012\u0004\u0012\u00020\n`\u000f2\u0006\u0010\t\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGuestsWithGeniePlusStatus;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;", "guestsRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus$Request$FlexRequest;", "request", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus$GuestsWithGenieStatus;", "handleFlex", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus$Request$FlexRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus$Request;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getGuestsAndGeniePlusStatus", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus$Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;", "Lcom/disney/wdpro/analytics/o;", "GuestsWithGenieStatus", "Request", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGetGuestsWithGeniePlusStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGetGuestsWithGeniePlusStatus.kt\ncom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n774#2:130\n865#2,2:131\n1740#2,3:133\n774#2:136\n865#2,2:137\n1761#2,3:139\n1740#2,3:142\n1761#2,3:145\n*S KotlinDebug\n*F\n+ 1 OrionGetGuestsWithGeniePlusStatus.kt\ncom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus\n*L\n85#1:130\n85#1:131,2\n88#1:133,3\n91#1:136\n91#1:137,2\n95#1:139,3\n101#1:142,3\n108#1:145,3\n*E\n"})
public final class OrionGetGuestsWithGeniePlusStatus implements OrionGuestsWithGeniePlusStatus {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionGuestsRepository guestsRepository;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003Ju\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010%\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus$GuestsWithGenieStatus;", "", "primaryGuestId", "", "isOnboarded", "", "isAllGuestsOnboarded", "someOnboardedHaveGeniePlus", "allOnboardedHaveGeniePlus", "someFriendsAndFamilyHaveGeniePlus", "onboardedEligibleGuests", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "onboardedIneligibleGuests", "allIneligibleGuests", "<init>", "(Ljava/lang/String;ZZZZZLjava/util/Set;Ljava/util/Set;Ljava/util/Set;)V", "getPrimaryGuestId", "()Ljava/lang/String;", "()Z", "getSomeOnboardedHaveGeniePlus", "getAllOnboardedHaveGeniePlus", "getSomeFriendsAndFamilyHaveGeniePlus", "getOnboardedEligibleGuests", "()Ljava/util/Set;", "getOnboardedIneligibleGuests", "getAllIneligibleGuests", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GuestsWithGenieStatus {

        @NotNull
        private final Set<OrionGuestModel> allIneligibleGuests;
        private final boolean allOnboardedHaveGeniePlus;
        private final boolean isAllGuestsOnboarded;
        private final boolean isOnboarded;

        @NotNull
        private final Set<OrionGuestModel> onboardedEligibleGuests;

        @NotNull
        private final Set<OrionGuestModel> onboardedIneligibleGuests;

        @NotNull
        private final String primaryGuestId;
        private final boolean someFriendsAndFamilyHaveGeniePlus;
        private final boolean someOnboardedHaveGeniePlus;

        public GuestsWithGenieStatus(@NotNull String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, @NotNull Set<OrionGuestModel> set3) {
            Intrinsics.checkNotNullParameter(str, "primaryGuestId");
            Intrinsics.checkNotNullParameter(set, "onboardedEligibleGuests");
            Intrinsics.checkNotNullParameter(set2, "onboardedIneligibleGuests");
            Intrinsics.checkNotNullParameter(set3, "allIneligibleGuests");
            this.primaryGuestId = str;
            this.isOnboarded = z;
            this.isAllGuestsOnboarded = z2;
            this.someOnboardedHaveGeniePlus = z3;
            this.allOnboardedHaveGeniePlus = z4;
            this.someFriendsAndFamilyHaveGeniePlus = z5;
            this.onboardedEligibleGuests = set;
            this.onboardedIneligibleGuests = set2;
            this.allIneligibleGuests = set3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GuestsWithGenieStatus copy$default(GuestsWithGenieStatus guestsWithGenieStatus, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Set set, Set set2, Set set3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = guestsWithGenieStatus.primaryGuestId;
            }
            if ((i & 2) != 0) {
                z = guestsWithGenieStatus.isOnboarded;
            }
            if ((i & 4) != 0) {
                z2 = guestsWithGenieStatus.isAllGuestsOnboarded;
            }
            if ((i & 8) != 0) {
                z3 = guestsWithGenieStatus.someOnboardedHaveGeniePlus;
            }
            if ((i & 16) != 0) {
                z4 = guestsWithGenieStatus.allOnboardedHaveGeniePlus;
            }
            if ((i & 32) != 0) {
                z5 = guestsWithGenieStatus.someFriendsAndFamilyHaveGeniePlus;
            }
            if ((i & 64) != 0) {
                set = guestsWithGenieStatus.onboardedEligibleGuests;
            }
            if ((i & 128) != 0) {
                set2 = guestsWithGenieStatus.onboardedIneligibleGuests;
            }
            if ((i & 256) != 0) {
                set3 = guestsWithGenieStatus.allIneligibleGuests;
            }
            Set set4 = set2;
            Set set5 = set3;
            boolean z6 = z5;
            Set set6 = set;
            boolean z7 = z4;
            boolean z8 = z2;
            return guestsWithGenieStatus.copy(str, z, z8, z3, z7, z6, set6, set4, set5);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPrimaryGuestId() {
            return this.primaryGuestId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsOnboarded() {
            return this.isOnboarded;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsAllGuestsOnboarded() {
            return this.isAllGuestsOnboarded;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getSomeOnboardedHaveGeniePlus() {
            return this.someOnboardedHaveGeniePlus;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getAllOnboardedHaveGeniePlus() {
            return this.allOnboardedHaveGeniePlus;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getSomeFriendsAndFamilyHaveGeniePlus() {
            return this.someFriendsAndFamilyHaveGeniePlus;
        }

        @NotNull
        public final Set<OrionGuestModel> component7() {
            return this.onboardedEligibleGuests;
        }

        @NotNull
        public final Set<OrionGuestModel> component8() {
            return this.onboardedIneligibleGuests;
        }

        @NotNull
        public final Set<OrionGuestModel> component9() {
            return this.allIneligibleGuests;
        }

        @NotNull
        public final GuestsWithGenieStatus copy(@NotNull String primaryGuestId, boolean isOnboarded, boolean isAllGuestsOnboarded, boolean someOnboardedHaveGeniePlus, boolean allOnboardedHaveGeniePlus, boolean someFriendsAndFamilyHaveGeniePlus, @NotNull Set<OrionGuestModel> onboardedEligibleGuests, @NotNull Set<OrionGuestModel> onboardedIneligibleGuests, @NotNull Set<OrionGuestModel> allIneligibleGuests) {
            Intrinsics.checkNotNullParameter(primaryGuestId, "primaryGuestId");
            Intrinsics.checkNotNullParameter(onboardedEligibleGuests, "onboardedEligibleGuests");
            Intrinsics.checkNotNullParameter(onboardedIneligibleGuests, "onboardedIneligibleGuests");
            Intrinsics.checkNotNullParameter(allIneligibleGuests, "allIneligibleGuests");
            return new GuestsWithGenieStatus(primaryGuestId, isOnboarded, isAllGuestsOnboarded, someOnboardedHaveGeniePlus, allOnboardedHaveGeniePlus, someFriendsAndFamilyHaveGeniePlus, onboardedEligibleGuests, onboardedIneligibleGuests, allIneligibleGuests);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GuestsWithGenieStatus)) {
                return false;
            }
            GuestsWithGenieStatus guestsWithGenieStatus = (GuestsWithGenieStatus) other;
            return Intrinsics.areEqual(this.primaryGuestId, guestsWithGenieStatus.primaryGuestId) && this.isOnboarded == guestsWithGenieStatus.isOnboarded && this.isAllGuestsOnboarded == guestsWithGenieStatus.isAllGuestsOnboarded && this.someOnboardedHaveGeniePlus == guestsWithGenieStatus.someOnboardedHaveGeniePlus && this.allOnboardedHaveGeniePlus == guestsWithGenieStatus.allOnboardedHaveGeniePlus && this.someFriendsAndFamilyHaveGeniePlus == guestsWithGenieStatus.someFriendsAndFamilyHaveGeniePlus && Intrinsics.areEqual(this.onboardedEligibleGuests, guestsWithGenieStatus.onboardedEligibleGuests) && Intrinsics.areEqual(this.onboardedIneligibleGuests, guestsWithGenieStatus.onboardedIneligibleGuests) && Intrinsics.areEqual(this.allIneligibleGuests, guestsWithGenieStatus.allIneligibleGuests);
        }

        @NotNull
        public final Set<OrionGuestModel> getAllIneligibleGuests() {
            return this.allIneligibleGuests;
        }

        public final boolean getAllOnboardedHaveGeniePlus() {
            return this.allOnboardedHaveGeniePlus;
        }

        @NotNull
        public final Set<OrionGuestModel> getOnboardedEligibleGuests() {
            return this.onboardedEligibleGuests;
        }

        @NotNull
        public final Set<OrionGuestModel> getOnboardedIneligibleGuests() {
            return this.onboardedIneligibleGuests;
        }

        @NotNull
        public final String getPrimaryGuestId() {
            return this.primaryGuestId;
        }

        public final boolean getSomeFriendsAndFamilyHaveGeniePlus() {
            return this.someFriendsAndFamilyHaveGeniePlus;
        }

        public final boolean getSomeOnboardedHaveGeniePlus() {
            return this.someOnboardedHaveGeniePlus;
        }

        public int hashCode() {
            return (((((((((((((((this.primaryGuestId.hashCode() * 31) + Boolean.hashCode(this.isOnboarded)) * 31) + Boolean.hashCode(this.isAllGuestsOnboarded)) * 31) + Boolean.hashCode(this.someOnboardedHaveGeniePlus)) * 31) + Boolean.hashCode(this.allOnboardedHaveGeniePlus)) * 31) + Boolean.hashCode(this.someFriendsAndFamilyHaveGeniePlus)) * 31) + this.onboardedEligibleGuests.hashCode()) * 31) + this.onboardedIneligibleGuests.hashCode()) * 31) + this.allIneligibleGuests.hashCode();
        }

        public final boolean isAllGuestsOnboarded() {
            return this.isAllGuestsOnboarded;
        }

        public final boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "GuestsWithGenieStatus(primaryGuestId=" + this.primaryGuestId + ", isOnboarded=" + this.isOnboarded + ", isAllGuestsOnboarded=" + this.isAllGuestsOnboarded + ", someOnboardedHaveGeniePlus=" + this.someOnboardedHaveGeniePlus + ", allOnboardedHaveGeniePlus=" + this.allOnboardedHaveGeniePlus + ", someFriendsAndFamilyHaveGeniePlus=" + this.someFriendsAndFamilyHaveGeniePlus + ", onboardedEligibleGuests=" + this.onboardedEligibleGuests + ", onboardedIneligibleGuests=" + this.onboardedIneligibleGuests + ", allIneligibleGuests=" + this.allIneligibleGuests + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0001\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus$Request;", "", "<init>", "()V", "onboardedIds", "", "", "getOnboardedIds", "()Ljava/util/List;", "productType", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "FlexRequest", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus$Request$FlexRequest;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Request {

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus$Request$FlexRequest;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus$Request;", "onboardedIds", "", "", "productType", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "experienceId", "parkId", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/lang/String;)V", "getOnboardedIds", "()Ljava/util/List;", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getExperienceId", "()Ljava/lang/String;", "getParkId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class FlexRequest extends Request {

            @NotNull
            private final String experienceId;

            @NotNull
            private final List<String> onboardedIds;

            @NotNull
            private final String parkId;

            @NotNull
            private final OrionProductType productType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FlexRequest(@NotNull List<String> list, @NotNull OrionProductType orionProductType, @NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "onboardedIds");
                Intrinsics.checkNotNullParameter(orionProductType, "productType");
                Intrinsics.checkNotNullParameter(str, "experienceId");
                Intrinsics.checkNotNullParameter(str2, "parkId");
                this.onboardedIds = list;
                this.productType = orionProductType;
                this.experienceId = str;
                this.parkId = str2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ FlexRequest copy$default(FlexRequest flexRequest, List list, OrionProductType orionProductType, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = flexRequest.onboardedIds;
                }
                if ((i & 2) != 0) {
                    orionProductType = flexRequest.productType;
                }
                if ((i & 4) != 0) {
                    str = flexRequest.experienceId;
                }
                if ((i & 8) != 0) {
                    str2 = flexRequest.parkId;
                }
                return flexRequest.copy(list, orionProductType, str, str2);
            }

            @NotNull
            public final List<String> component1() {
                return this.onboardedIds;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionProductType getProductType() {
                return this.productType;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getExperienceId() {
                return this.experienceId;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getParkId() {
                return this.parkId;
            }

            @NotNull
            public final FlexRequest copy(@NotNull List<String> onboardedIds, @NotNull OrionProductType productType, @NotNull String experienceId, @NotNull String parkId) {
                Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
                Intrinsics.checkNotNullParameter(productType, "productType");
                Intrinsics.checkNotNullParameter(experienceId, "experienceId");
                Intrinsics.checkNotNullParameter(parkId, "parkId");
                return new FlexRequest(onboardedIds, productType, experienceId, parkId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FlexRequest)) {
                    return false;
                }
                FlexRequest flexRequest = (FlexRequest) other;
                return Intrinsics.areEqual(this.onboardedIds, flexRequest.onboardedIds) && this.productType == flexRequest.productType && Intrinsics.areEqual(this.experienceId, flexRequest.experienceId) && Intrinsics.areEqual(this.parkId, flexRequest.parkId);
            }

            @NotNull
            public final String getExperienceId() {
                return this.experienceId;
            }

            @Override // com.disney.wdpro.ma.orion.domain.repositories.guest.usecase.OrionGetGuestsWithGeniePlusStatus.Request
            @NotNull
            public List<String> getOnboardedIds() {
                return this.onboardedIds;
            }

            @NotNull
            public final String getParkId() {
                return this.parkId;
            }

            @Override // com.disney.wdpro.ma.orion.domain.repositories.guest.usecase.OrionGetGuestsWithGeniePlusStatus.Request
            @NotNull
            public OrionProductType getProductType() {
                return this.productType;
            }

            public int hashCode() {
                return (((((this.onboardedIds.hashCode() * 31) + this.productType.hashCode()) * 31) + this.experienceId.hashCode()) * 31) + this.parkId.hashCode();
            }

            @NotNull
            public String toString() {
                return "FlexRequest(onboardedIds=" + this.onboardedIds + ", productType=" + this.productType + ", experienceId=" + this.experienceId + ", parkId=" + this.parkId + ")";
            }
        }

        public /* synthetic */ Request(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public abstract List<String> getOnboardedIds();

        @NotNull
        public abstract OrionProductType getProductType();

        private Request() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.guest.usecase.OrionGetGuestsWithGeniePlusStatus$getGuestsAndGeniePlusStatus$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus$GuestsWithGenieStatus;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.guest.usecase.OrionGetGuestsWithGeniePlusStatus$getGuestsAndGeniePlusStatus$2", f = "OrionGetGuestsWithGeniePlusStatus.kt", i = {0, 0, 0}, l = {65}, m = "invokeSuspend", n = {"crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionGetGuestsWithGeniePlusStatus$getGuestsAndGeniePlusStatus$2$1"}, s = {"L$0", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionGetGuestsWithGeniePlusStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGetGuestsWithGeniePlusStatus.kt\ncom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus$getGuestsAndGeniePlusStatus$2\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,129:1\n27#2,5:130\n*S KotlinDebug\n*F\n+ 1 OrionGetGuestsWithGeniePlusStatus.kt\ncom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus$getGuestsAndGeniePlusStatus$2\n*L\n62#1:130,5\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends GuestsWithGenieStatus>>, Object> {
        final /* synthetic */ Request $request;
        int I$0;
        int I$1;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Request request, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = request;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGetGuestsWithGeniePlusStatus.this.new AnonymousClass2(this.$request, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Exception e;
            o oVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                o oVar2 = OrionGetGuestsWithGeniePlusStatus.this.crashHelper;
                Request request = this.$request;
                OrionGetGuestsWithGeniePlusStatus orionGetGuestsWithGeniePlusStatus = OrionGetGuestsWithGeniePlusStatus.this;
                try {
                    if (!(request instanceof Request.FlexRequest)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.L$0 = oVar2;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 1;
                    Object objHandleFlex = orionGetGuestsWithGeniePlusStatus.handleFlex((Request.FlexRequest) request, this);
                    if (objHandleFlex == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objHandleFlex;
                    oVar = oVar2;
                } catch (Exception e2) {
                    e = e2;
                    oVar = oVar2;
                    oVar.recordHandledException(e);
                    return new Result.Failure(e);
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                oVar = (o) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e3) {
                    e = e3;
                    oVar.recordHandledException(e);
                    return new Result.Failure(e);
                }
            }
            return new Result.Success((GuestsWithGenieStatus) obj);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<GuestsWithGenieStatus>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.guest.usecase.OrionGetGuestsWithGeniePlusStatus$handleFlex$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.guest.usecase.OrionGetGuestsWithGeniePlusStatus", f = "OrionGetGuestsWithGeniePlusStatus.kt", i = {0}, l = {73}, m = "handleFlex", n = {"request"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionGetGuestsWithGeniePlusStatus.this.handleFlex(null, this);
        }
    }

    @Inject
    public OrionGetGuestsWithGeniePlusStatus(@NotNull OrionGuestsRepository orionGuestsRepository, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(orionGuestsRepository, "guestsRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.guestsRepository = orionGuestsRepository;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object handleFlex(Request.FlexRequest flexRequest, Continuation<? super GuestsWithGenieStatus> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        Request.FlexRequest flexRequest2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object guests$default = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(guests$default);
            OrionGuestsRepository orionGuestsRepository = this.guestsRepository;
            String parkId = flexRequest.getParkId();
            OrionProductType productType = flexRequest.getProductType();
            String experienceId = flexRequest.getExperienceId();
            flexRequest2 = flexRequest;
            anonymousClass2.L$0 = flexRequest2;
            anonymousClass2.label = 1;
            guests$default = OrionGuestsRepository.getGuests$default(orionGuestsRepository, parkId, null, productType, experienceId, false, false, null, anonymousClass2, 112, null);
            if (guests$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flexRequest2 = (Request.FlexRequest) anonymousClass2.L$0;
            ResultKt.throwOnFailure(guests$default);
        }
        Result.Success success = (Result) guests$default;
        if (!(success instanceof Result.Success)) {
            if (success instanceof Result.Failure) {
                throw ((Result.Failure) success).getException();
            }
            throw new NoWhenBranchMatchedException();
        }
        Result.Success success2 = success;
        Set set = CollectionsKt.toSet(((OrionGuests) success2.getData()).getEligibleGuests());
        Set set2 = CollectionsKt.toSet(((OrionGuests) success2.getData()).getNeedsGenieGuests());
        Set set3 = CollectionsKt.toSet(((OrionGuests) success2.getData()).getIneligibleGuests());
        Set set4 = set2;
        Set setPlus = SetsKt.plus(SetsKt.plus(set, set3), set4);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setPlus) {
            if (flexRequest2.getOnboardedIds().contains(((OrionGuestModel) obj).getGuestId())) {
                arrayList.add(obj);
            }
        }
        if (!(setPlus instanceof Collection) || !setPlus.isEmpty()) {
            Iterator it = setPlus.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                if (!flexRequest2.getOnboardedIds().contains(((OrionGuestModel) it.next()).getGuestId())) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
            break;
        }
        Set setPlus2 = SetsKt.plus(SetsKt.plus(set, set3), set4);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setPlus2) {
            if (!flexRequest2.getOnboardedIds().contains(((OrionGuestModel) obj2).getGuestId())) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList.isEmpty()) {
            z2 = false;
        } else {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    OrionGuestModel orionGuestModel = (OrionGuestModel) it2.next();
                    if ((orionGuestModel.getEligibilityState() instanceof OrionGuestModel.GuestEligibilityState.Eligible) || ((orionGuestModel.getEligibilityState() instanceof OrionGuestModel.GuestEligibilityState.NotEligible) && !Intrinsics.areEqual(((OrionGuestModel.GuestEligibilityState.NotEligible) orionGuestModel.getEligibilityState()).getReason(), OrionConflictConstantsKt.GENIE_PLUS_NEEDED) && !Intrinsics.areEqual(((OrionGuestModel.GuestEligibilityState.NotEligible) orionGuestModel.getEligibilityState()).getReason(), OrionConflictConstantsKt.PURCHASE_SEGMENT_SUSPENDED))) {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
            }
        }
        if (arrayList.isEmpty()) {
            z3 = false;
        } else {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        OrionGuestModel orionGuestModel2 = (OrionGuestModel) it3.next();
                        if (!(orionGuestModel2.getEligibilityState() instanceof OrionGuestModel.GuestEligibilityState.Eligible) && (!(orionGuestModel2.getEligibilityState() instanceof OrionGuestModel.GuestEligibilityState.NotEligible) || Intrinsics.areEqual(((OrionGuestModel.GuestEligibilityState.NotEligible) orionGuestModel2.getEligibilityState()).getReason(), OrionConflictConstantsKt.GENIE_PLUS_NEEDED) || Intrinsics.areEqual(((OrionGuestModel.GuestEligibilityState.NotEligible) orionGuestModel2.getEligibilityState()).getReason(), OrionConflictConstantsKt.PURCHASE_SEGMENT_SUSPENDED))) {
                            z3 = false;
                        }
                    }
                }
            }
            z3 = true;
        }
        if (arrayList2.isEmpty()) {
            z4 = false;
        } else {
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                if (((OrionGuestModel) it4.next()).getEligibilityState() instanceof OrionGuestModel.GuestEligibilityState.Eligible) {
                    z4 = true;
                }
            }
            z4 = false;
        }
        return new GuestsWithGenieStatus(((OrionGuests) success2.getData()).getPrimaryGuestId(), !flexRequest2.getOnboardedIds().isEmpty(), z, z2, z3, z4, CollectionsKt.intersect(set, CollectionsKt.toSet(arrayList)), CollectionsKt.intersect(SetsKt.plus(set2, set3), CollectionsKt.toSet(arrayList)), SetsKt.plus(set2, set3));
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.guest.usecase.OrionGuestsWithGeniePlusStatus
    @Nullable
    public Object getGuestsAndGeniePlusStatus(@NotNull Request request, @NotNull Continuation<? super Result<GuestsWithGenieStatus>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(request, null), continuation);
    }
}
