package com.disney.wdpro.ma.support.itinerary.cache;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.q;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0004\u000f\u0010\u0011\u0012JH\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H¦@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary;", "", "", "forceRefresh", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAItinerarySupportedTypes;", "planTypes", "Lcom/google/common/base/q;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "customPredicate", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAItineraryResponse;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getPlansByFacilityIds", "(ZLjava/util/Set;Lcom/google/common/base/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "MAItinerarySupportedTypes", "MAEntitlementPlan", "MAPlans", "MAItineraryResponse", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAItinerary {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0019\u001a\u001bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\u0082\u0001\u0002\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "ownerId", "getOwnerId", "type", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$PlanType;", "getType", "()Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$PlanType;", "startDateTime", "Ljava/time/LocalDateTime;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "endDateTime", "getEndDateTime", "guests", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "getGuests", "()Ljava/util/List;", "PlanType", "MALineEntitlementPlan", "MAVirtualQueueEntitlementPlan", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MALineEntitlementPlan;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan;", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MAEntitlementPlan {

        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003Jc\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001J\u0013\u0010(\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001d¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MALineEntitlementPlan;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan;", "id", "", "ownerId", "type", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$PlanType;", "guests", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "modifiable", "", "canRedeem", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$PlanType;Ljava/util/List;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;ZZ)V", "getId", "()Ljava/lang/String;", "getOwnerId", "getType", "()Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$PlanType;", "getGuests", "()Ljava/util/List;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "getModifiable", "()Z", "getCanRedeem", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "", "toString", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MALineEntitlementPlan extends MAEntitlementPlan {
            private final boolean canRedeem;
            private final LocalDateTime endDateTime;
            private final List<MAEntitlementGuestDetails> guests;
            private final String id;
            private final boolean modifiable;
            private final String ownerId;
            private final LocalDateTime startDateTime;
            private final PlanType type;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MALineEntitlementPlan(String str, String str2, PlanType planType, List<MAEntitlementGuestDetails> list, LocalDateTime localDateTime, LocalDateTime localDateTime2, boolean z, boolean z2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "id");
                Intrinsics.checkNotNullParameter(planType, "type");
                Intrinsics.checkNotNullParameter(list, "guests");
                Intrinsics.checkNotNullParameter(localDateTime, "startDateTime");
                this.id = str;
                this.ownerId = str2;
                this.type = planType;
                this.guests = list;
                this.startDateTime = localDateTime;
                this.endDateTime = localDateTime2;
                this.modifiable = z;
                this.canRedeem = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ MALineEntitlementPlan copy$default(MALineEntitlementPlan mALineEntitlementPlan, String str, String str2, PlanType planType, List list, LocalDateTime localDateTime, LocalDateTime localDateTime2, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = mALineEntitlementPlan.id;
                }
                if ((i & 2) != 0) {
                    str2 = mALineEntitlementPlan.ownerId;
                }
                if ((i & 4) != 0) {
                    planType = mALineEntitlementPlan.type;
                }
                if ((i & 8) != 0) {
                    list = mALineEntitlementPlan.guests;
                }
                if ((i & 16) != 0) {
                    localDateTime = mALineEntitlementPlan.startDateTime;
                }
                if ((i & 32) != 0) {
                    localDateTime2 = mALineEntitlementPlan.endDateTime;
                }
                if ((i & 64) != 0) {
                    z = mALineEntitlementPlan.modifiable;
                }
                if ((i & 128) != 0) {
                    z2 = mALineEntitlementPlan.canRedeem;
                }
                boolean z3 = z;
                boolean z4 = z2;
                LocalDateTime localDateTime3 = localDateTime;
                LocalDateTime localDateTime4 = localDateTime2;
                return mALineEntitlementPlan.copy(str, str2, planType, list, localDateTime3, localDateTime4, z3, z4);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getOwnerId() {
                return this.ownerId;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final PlanType getType() {
                return this.type;
            }

            public final List<MAEntitlementGuestDetails> component4() {
                return this.guests;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final LocalDateTime getStartDateTime() {
                return this.startDateTime;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final LocalDateTime getEndDateTime() {
                return this.endDateTime;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final boolean getModifiable() {
                return this.modifiable;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final boolean getCanRedeem() {
                return this.canRedeem;
            }

            public final MALineEntitlementPlan copy(String id, String ownerId, PlanType type, List<MAEntitlementGuestDetails> guests, LocalDateTime startDateTime, LocalDateTime endDateTime, boolean modifiable, boolean canRedeem) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(guests, "guests");
                Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
                return new MALineEntitlementPlan(id, ownerId, type, guests, startDateTime, endDateTime, modifiable, canRedeem);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MALineEntitlementPlan)) {
                    return false;
                }
                MALineEntitlementPlan mALineEntitlementPlan = (MALineEntitlementPlan) other;
                return Intrinsics.areEqual(this.id, mALineEntitlementPlan.id) && Intrinsics.areEqual(this.ownerId, mALineEntitlementPlan.ownerId) && this.type == mALineEntitlementPlan.type && Intrinsics.areEqual(this.guests, mALineEntitlementPlan.guests) && Intrinsics.areEqual(this.startDateTime, mALineEntitlementPlan.startDateTime) && Intrinsics.areEqual(this.endDateTime, mALineEntitlementPlan.endDateTime) && this.modifiable == mALineEntitlementPlan.modifiable && this.canRedeem == mALineEntitlementPlan.canRedeem;
            }

            public final boolean getCanRedeem() {
                return this.canRedeem;
            }

            @Override // com.disney.wdpro.ma.support.itinerary.cache.MAItinerary.MAEntitlementPlan
            public LocalDateTime getEndDateTime() {
                return this.endDateTime;
            }

            @Override // com.disney.wdpro.ma.support.itinerary.cache.MAItinerary.MAEntitlementPlan
            public List<MAEntitlementGuestDetails> getGuests() {
                return this.guests;
            }

            @Override // com.disney.wdpro.ma.support.itinerary.cache.MAItinerary.MAEntitlementPlan
            public String getId() {
                return this.id;
            }

            public final boolean getModifiable() {
                return this.modifiable;
            }

            @Override // com.disney.wdpro.ma.support.itinerary.cache.MAItinerary.MAEntitlementPlan
            public String getOwnerId() {
                return this.ownerId;
            }

            @Override // com.disney.wdpro.ma.support.itinerary.cache.MAItinerary.MAEntitlementPlan
            public LocalDateTime getStartDateTime() {
                return this.startDateTime;
            }

            @Override // com.disney.wdpro.ma.support.itinerary.cache.MAItinerary.MAEntitlementPlan
            public PlanType getType() {
                return this.type;
            }

            public int hashCode() {
                int iHashCode = this.id.hashCode() * 31;
                String str = this.ownerId;
                int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.type.hashCode()) * 31) + this.guests.hashCode()) * 31) + this.startDateTime.hashCode()) * 31;
                LocalDateTime localDateTime = this.endDateTime;
                return ((((iHashCode2 + (localDateTime != null ? localDateTime.hashCode() : 0)) * 31) + Boolean.hashCode(this.modifiable)) * 31) + Boolean.hashCode(this.canRedeem);
            }

            public String toString() {
                return "MALineEntitlementPlan(id=" + this.id + ", ownerId=" + this.ownerId + ", type=" + this.type + ", guests=" + this.guests + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", modifiable=" + this.modifiable + ", canRedeem=" + this.canRedeem + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$PlanType;", "", "<init>", "(Ljava/lang/String;I)V", "INDIVIDUAL", "FLEX", "PREMIER", "VIRTUAL_QUEUE", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum PlanType {
            INDIVIDUAL,
            FLEX,
            PREMIER,
            VIRTUAL_QUEUE;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<PlanType> getEntries() {
                return $ENTRIES;
            }
        }

        public /* synthetic */ MAEntitlementPlan(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract LocalDateTime getEndDateTime();

        public abstract List<MAEntitlementGuestDetails> getGuests();

        public abstract String getId();

        public abstract String getOwnerId();

        public abstract LocalDateTime getStartDateTime();

        public abstract PlanType getType();

        private MAEntitlementPlan() {
        }

        @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u000245B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003Jm\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015¨\u00066"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan;", "id", "", "ownerId", "type", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$PlanType;", "guests", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "boardingGroup", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$BoardingGroup;", "virtualQueueState", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$VirtualQueueStatus;", "queueId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$PlanType;Ljava/util/List;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$BoardingGroup;Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$VirtualQueueStatus;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getOwnerId", "getType", "()Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$PlanType;", "getGuests", "()Ljava/util/List;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "getBoardingGroup", "()Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$BoardingGroup;", "getVirtualQueueState", "()Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$VirtualQueueStatus;", "getQueueId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "BoardingGroup", "VirtualQueueStatus", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MAVirtualQueueEntitlementPlan extends MAEntitlementPlan {
            private final BoardingGroup boardingGroup;
            private final LocalDateTime endDateTime;
            private final List<MAEntitlementGuestDetails> guests;
            private final String id;
            private final String ownerId;
            private final String queueId;
            private final LocalDateTime startDateTime;
            private final PlanType type;
            private final VirtualQueueStatus virtualQueueState;

            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$BoardingGroup;", "", "groupNumber", "", "boardingGroupType", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$BoardingGroup$BoardingGroupType;", "groupName", "", "contentId", "<init>", "(ILcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$BoardingGroup$BoardingGroupType;Ljava/lang/String;Ljava/lang/String;)V", "getGroupNumber", "()I", "getBoardingGroupType", "()Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$BoardingGroup$BoardingGroupType;", "getGroupName", "()Ljava/lang/String;", "getContentId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "BoardingGroupType", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class BoardingGroup {
                private final BoardingGroupType boardingGroupType;
                private final String contentId;
                private final String groupName;
                private final int groupNumber;

                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$BoardingGroup$BoardingGroupType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PRIMARY", "BACKUP", "UNKNOWN", "Companion", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public enum BoardingGroupType {
                    PRIMARY("PRIMARY"),
                    BACKUP("BACKUP"),
                    UNKNOWN("UNKNOWN");

                    private final String value;
                    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

                    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                    public static final Companion INSTANCE = new Companion(null);

                    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$BoardingGroup$BoardingGroupType$Companion;", "", "<init>", "()V", "find", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$BoardingGroup$BoardingGroupType;", "type", "", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nMAItinerary.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAItinerary.kt\ncom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$BoardingGroup$BoardingGroupType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n1#2:141\n*E\n"})
                    public static final class Companion {
                        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                            this();
                        }

                        public final BoardingGroupType find(String type) {
                            BoardingGroupType boardingGroupType;
                            if (type != null) {
                                BoardingGroupType[] boardingGroupTypeArrValues = BoardingGroupType.values();
                                int length = boardingGroupTypeArrValues.length;
                                int i = 0;
                                while (true) {
                                    if (i >= length) {
                                        boardingGroupType = null;
                                        break;
                                    }
                                    boardingGroupType = boardingGroupTypeArrValues[i];
                                    if (StringsKt.equals(boardingGroupType.getValue(), type, true)) {
                                        break;
                                    }
                                    i++;
                                }
                                if (boardingGroupType != null) {
                                    return boardingGroupType;
                                }
                            }
                            return BoardingGroupType.UNKNOWN;
                        }

                        private Companion() {
                        }
                    }

                    BoardingGroupType(String str) {
                        this.value = str;
                    }

                    public static EnumEntries<BoardingGroupType> getEntries() {
                        return $ENTRIES;
                    }

                    public final String getValue() {
                        return this.value;
                    }
                }

                public BoardingGroup(int i, BoardingGroupType boardingGroupType, String str, String str2) {
                    Intrinsics.checkNotNullParameter(boardingGroupType, "boardingGroupType");
                    this.groupNumber = i;
                    this.boardingGroupType = boardingGroupType;
                    this.groupName = str;
                    this.contentId = str2;
                }

                public static /* synthetic */ BoardingGroup copy$default(BoardingGroup boardingGroup, int i, BoardingGroupType boardingGroupType, String str, String str2, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        i = boardingGroup.groupNumber;
                    }
                    if ((i2 & 2) != 0) {
                        boardingGroupType = boardingGroup.boardingGroupType;
                    }
                    if ((i2 & 4) != 0) {
                        str = boardingGroup.groupName;
                    }
                    if ((i2 & 8) != 0) {
                        str2 = boardingGroup.contentId;
                    }
                    return boardingGroup.copy(i, boardingGroupType, str, str2);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final int getGroupNumber() {
                    return this.groupNumber;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final BoardingGroupType getBoardingGroupType() {
                    return this.boardingGroupType;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getGroupName() {
                    return this.groupName;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getContentId() {
                    return this.contentId;
                }

                public final BoardingGroup copy(int groupNumber, BoardingGroupType boardingGroupType, String groupName, String contentId) {
                    Intrinsics.checkNotNullParameter(boardingGroupType, "boardingGroupType");
                    return new BoardingGroup(groupNumber, boardingGroupType, groupName, contentId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof BoardingGroup)) {
                        return false;
                    }
                    BoardingGroup boardingGroup = (BoardingGroup) other;
                    return this.groupNumber == boardingGroup.groupNumber && this.boardingGroupType == boardingGroup.boardingGroupType && Intrinsics.areEqual(this.groupName, boardingGroup.groupName) && Intrinsics.areEqual(this.contentId, boardingGroup.contentId);
                }

                public final BoardingGroupType getBoardingGroupType() {
                    return this.boardingGroupType;
                }

                public final String getContentId() {
                    return this.contentId;
                }

                public final String getGroupName() {
                    return this.groupName;
                }

                public final int getGroupNumber() {
                    return this.groupNumber;
                }

                public int hashCode() {
                    int iHashCode = ((Integer.hashCode(this.groupNumber) * 31) + this.boardingGroupType.hashCode()) * 31;
                    String str = this.groupName;
                    int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.contentId;
                    return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
                }

                public String toString() {
                    return "BoardingGroup(groupNumber=" + this.groupNumber + ", boardingGroupType=" + this.boardingGroupType + ", groupName=" + this.groupName + ", contentId=" + this.contentId + ")";
                }
            }

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$VirtualQueueStatus;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SUMMONED", "IN_PROGRESS", "RELEASED", "EXPIRED", "OTHER", "UNKNOWN", "Companion", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public enum VirtualQueueStatus {
                SUMMONED("SUMMONED"),
                IN_PROGRESS("IN_PROGRESS"),
                RELEASED("RELEASED"),
                EXPIRED("EXPIRED"),
                OTHER("OTHER"),
                UNKNOWN("UNKNOWN");

                private final String value;
                private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);

                @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$VirtualQueueStatus$Companion;", "", "<init>", "()V", "find", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$VirtualQueueStatus;", "queueStatusParam", "", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    public final VirtualQueueStatus find(String queueStatusParam) {
                        VirtualQueueStatus virtualQueueStatus;
                        if (queueStatusParam != null) {
                            VirtualQueueStatus[] virtualQueueStatusArrValues = VirtualQueueStatus.values();
                            int length = virtualQueueStatusArrValues.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    virtualQueueStatus = null;
                                    break;
                                }
                                virtualQueueStatus = virtualQueueStatusArrValues[i];
                                if (StringsKt.equals(virtualQueueStatus.getValue(), queueStatusParam, true)) {
                                    break;
                                }
                                i++;
                            }
                            if (virtualQueueStatus != null) {
                                return virtualQueueStatus;
                            }
                        }
                        return VirtualQueueStatus.UNKNOWN;
                    }

                    private Companion() {
                    }
                }

                VirtualQueueStatus(String str) {
                    this.value = str;
                }

                public static EnumEntries<VirtualQueueStatus> getEntries() {
                    return $ENTRIES;
                }

                public final String getValue() {
                    return this.value;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MAVirtualQueueEntitlementPlan(String str, String str2, PlanType planType, List<MAEntitlementGuestDetails> list, LocalDateTime localDateTime, LocalDateTime localDateTime2, BoardingGroup boardingGroup, VirtualQueueStatus virtualQueueStatus, String str3) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "id");
                Intrinsics.checkNotNullParameter(planType, "type");
                Intrinsics.checkNotNullParameter(list, "guests");
                Intrinsics.checkNotNullParameter(localDateTime, "startDateTime");
                Intrinsics.checkNotNullParameter(boardingGroup, "boardingGroup");
                Intrinsics.checkNotNullParameter(virtualQueueStatus, "virtualQueueState");
                Intrinsics.checkNotNullParameter(str3, "queueId");
                this.id = str;
                this.ownerId = str2;
                this.type = planType;
                this.guests = list;
                this.startDateTime = localDateTime;
                this.endDateTime = localDateTime2;
                this.boardingGroup = boardingGroup;
                this.virtualQueueState = virtualQueueStatus;
                this.queueId = str3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ MAVirtualQueueEntitlementPlan copy$default(MAVirtualQueueEntitlementPlan mAVirtualQueueEntitlementPlan, String str, String str2, PlanType planType, List list, LocalDateTime localDateTime, LocalDateTime localDateTime2, BoardingGroup boardingGroup, VirtualQueueStatus virtualQueueStatus, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = mAVirtualQueueEntitlementPlan.id;
                }
                if ((i & 2) != 0) {
                    str2 = mAVirtualQueueEntitlementPlan.ownerId;
                }
                if ((i & 4) != 0) {
                    planType = mAVirtualQueueEntitlementPlan.type;
                }
                if ((i & 8) != 0) {
                    list = mAVirtualQueueEntitlementPlan.guests;
                }
                if ((i & 16) != 0) {
                    localDateTime = mAVirtualQueueEntitlementPlan.startDateTime;
                }
                if ((i & 32) != 0) {
                    localDateTime2 = mAVirtualQueueEntitlementPlan.endDateTime;
                }
                if ((i & 64) != 0) {
                    boardingGroup = mAVirtualQueueEntitlementPlan.boardingGroup;
                }
                if ((i & 128) != 0) {
                    virtualQueueStatus = mAVirtualQueueEntitlementPlan.virtualQueueState;
                }
                if ((i & 256) != 0) {
                    str3 = mAVirtualQueueEntitlementPlan.queueId;
                }
                VirtualQueueStatus virtualQueueStatus2 = virtualQueueStatus;
                String str4 = str3;
                LocalDateTime localDateTime3 = localDateTime2;
                BoardingGroup boardingGroup2 = boardingGroup;
                LocalDateTime localDateTime4 = localDateTime;
                PlanType planType2 = planType;
                return mAVirtualQueueEntitlementPlan.copy(str, str2, planType2, list, localDateTime4, localDateTime3, boardingGroup2, virtualQueueStatus2, str4);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getOwnerId() {
                return this.ownerId;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final PlanType getType() {
                return this.type;
            }

            public final List<MAEntitlementGuestDetails> component4() {
                return this.guests;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final LocalDateTime getStartDateTime() {
                return this.startDateTime;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final LocalDateTime getEndDateTime() {
                return this.endDateTime;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final BoardingGroup getBoardingGroup() {
                return this.boardingGroup;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final VirtualQueueStatus getVirtualQueueState() {
                return this.virtualQueueState;
            }

            /* JADX INFO: renamed from: component9, reason: from getter */
            public final String getQueueId() {
                return this.queueId;
            }

            public final MAVirtualQueueEntitlementPlan copy(String id, String ownerId, PlanType type, List<MAEntitlementGuestDetails> guests, LocalDateTime startDateTime, LocalDateTime endDateTime, BoardingGroup boardingGroup, VirtualQueueStatus virtualQueueState, String queueId) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(guests, "guests");
                Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
                Intrinsics.checkNotNullParameter(boardingGroup, "boardingGroup");
                Intrinsics.checkNotNullParameter(virtualQueueState, "virtualQueueState");
                Intrinsics.checkNotNullParameter(queueId, "queueId");
                return new MAVirtualQueueEntitlementPlan(id, ownerId, type, guests, startDateTime, endDateTime, boardingGroup, virtualQueueState, queueId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MAVirtualQueueEntitlementPlan)) {
                    return false;
                }
                MAVirtualQueueEntitlementPlan mAVirtualQueueEntitlementPlan = (MAVirtualQueueEntitlementPlan) other;
                return Intrinsics.areEqual(this.id, mAVirtualQueueEntitlementPlan.id) && Intrinsics.areEqual(this.ownerId, mAVirtualQueueEntitlementPlan.ownerId) && this.type == mAVirtualQueueEntitlementPlan.type && Intrinsics.areEqual(this.guests, mAVirtualQueueEntitlementPlan.guests) && Intrinsics.areEqual(this.startDateTime, mAVirtualQueueEntitlementPlan.startDateTime) && Intrinsics.areEqual(this.endDateTime, mAVirtualQueueEntitlementPlan.endDateTime) && Intrinsics.areEqual(this.boardingGroup, mAVirtualQueueEntitlementPlan.boardingGroup) && this.virtualQueueState == mAVirtualQueueEntitlementPlan.virtualQueueState && Intrinsics.areEqual(this.queueId, mAVirtualQueueEntitlementPlan.queueId);
            }

            public final BoardingGroup getBoardingGroup() {
                return this.boardingGroup;
            }

            @Override // com.disney.wdpro.ma.support.itinerary.cache.MAItinerary.MAEntitlementPlan
            public LocalDateTime getEndDateTime() {
                return this.endDateTime;
            }

            @Override // com.disney.wdpro.ma.support.itinerary.cache.MAItinerary.MAEntitlementPlan
            public List<MAEntitlementGuestDetails> getGuests() {
                return this.guests;
            }

            @Override // com.disney.wdpro.ma.support.itinerary.cache.MAItinerary.MAEntitlementPlan
            public String getId() {
                return this.id;
            }

            @Override // com.disney.wdpro.ma.support.itinerary.cache.MAItinerary.MAEntitlementPlan
            public String getOwnerId() {
                return this.ownerId;
            }

            public final String getQueueId() {
                return this.queueId;
            }

            @Override // com.disney.wdpro.ma.support.itinerary.cache.MAItinerary.MAEntitlementPlan
            public LocalDateTime getStartDateTime() {
                return this.startDateTime;
            }

            @Override // com.disney.wdpro.ma.support.itinerary.cache.MAItinerary.MAEntitlementPlan
            public PlanType getType() {
                return this.type;
            }

            public final VirtualQueueStatus getVirtualQueueState() {
                return this.virtualQueueState;
            }

            public int hashCode() {
                int iHashCode = this.id.hashCode() * 31;
                String str = this.ownerId;
                int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.type.hashCode()) * 31) + this.guests.hashCode()) * 31) + this.startDateTime.hashCode()) * 31;
                LocalDateTime localDateTime = this.endDateTime;
                return ((((((iHashCode2 + (localDateTime != null ? localDateTime.hashCode() : 0)) * 31) + this.boardingGroup.hashCode()) * 31) + this.virtualQueueState.hashCode()) * 31) + this.queueId.hashCode();
            }

            public String toString() {
                return "MAVirtualQueueEntitlementPlan(id=" + this.id + ", ownerId=" + this.ownerId + ", type=" + this.type + ", guests=" + this.guests + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", boardingGroup=" + this.boardingGroup + ", virtualQueueState=" + this.virtualQueueState + ", queueId=" + this.queueId + ")";
            }

            public /* synthetic */ MAVirtualQueueEntitlementPlan(String str, String str2, PlanType planType, List list, LocalDateTime localDateTime, LocalDateTime localDateTime2, BoardingGroup boardingGroup, VirtualQueueStatus virtualQueueStatus, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, planType, list, localDateTime, localDateTime2, boardingGroup, (i & 128) != 0 ? VirtualQueueStatus.UNKNOWN : virtualQueueStatus, str3);
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAItineraryResponse;", "", "facilityIdToPlans", "", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAPlans;", "<init>", "(Ljava/util/Map;)V", "getFacilityIdToPlans", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAItineraryResponse {
        private final Map<String, MAPlans> facilityIdToPlans;

        public MAItineraryResponse(Map<String, MAPlans> map) {
            Intrinsics.checkNotNullParameter(map, "facilityIdToPlans");
            this.facilityIdToPlans = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MAItineraryResponse copy$default(MAItineraryResponse mAItineraryResponse, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = mAItineraryResponse.facilityIdToPlans;
            }
            return mAItineraryResponse.copy(map);
        }

        public final Map<String, MAPlans> component1() {
            return this.facilityIdToPlans;
        }

        public final MAItineraryResponse copy(Map<String, MAPlans> facilityIdToPlans) {
            Intrinsics.checkNotNullParameter(facilityIdToPlans, "facilityIdToPlans");
            return new MAItineraryResponse(facilityIdToPlans);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MAItineraryResponse) && Intrinsics.areEqual(this.facilityIdToPlans, ((MAItineraryResponse) other).facilityIdToPlans);
        }

        public final Map<String, MAPlans> getFacilityIdToPlans() {
            return this.facilityIdToPlans;
        }

        public int hashCode() {
            return this.facilityIdToPlans.hashCode();
        }

        public String toString() {
            return "MAItineraryResponse(facilityIdToPlans=" + this.facilityIdToPlans + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAItinerarySupportedTypes;", "", "<init>", "(Ljava/lang/String;I)V", "FLEX", "INDIVIDUAL", "VIRTUAL_QUEUE", "PREMIUM_ENTITLEMENT", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum MAItinerarySupportedTypes {
        FLEX,
        INDIVIDUAL,
        VIRTUAL_QUEUE,
        PREMIUM_ENTITLEMENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MAItinerarySupportedTypes> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003JS\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAPlans;", "", "facilityId", "", "flexPlans", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MALineEntitlementPlan;", "individualPlans", "premierPlans", "virtualQueuePlans", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getFacilityId", "()Ljava/lang/String;", "getFlexPlans", "()Ljava/util/List;", "getIndividualPlans", "getPremierPlans", "getVirtualQueuePlans", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAPlans {
        private final String facilityId;
        private final List<MAEntitlementPlan.MALineEntitlementPlan> flexPlans;
        private final List<MAEntitlementPlan.MALineEntitlementPlan> individualPlans;
        private final List<MAEntitlementPlan.MALineEntitlementPlan> premierPlans;
        private final List<MAEntitlementPlan.MAVirtualQueueEntitlementPlan> virtualQueuePlans;

        public MAPlans(String str, List<MAEntitlementPlan.MALineEntitlementPlan> list, List<MAEntitlementPlan.MALineEntitlementPlan> list2, List<MAEntitlementPlan.MALineEntitlementPlan> list3, List<MAEntitlementPlan.MAVirtualQueueEntitlementPlan> list4) {
            Intrinsics.checkNotNullParameter(str, "facilityId");
            Intrinsics.checkNotNullParameter(list, "flexPlans");
            Intrinsics.checkNotNullParameter(list2, "individualPlans");
            Intrinsics.checkNotNullParameter(list3, "premierPlans");
            Intrinsics.checkNotNullParameter(list4, "virtualQueuePlans");
            this.facilityId = str;
            this.flexPlans = list;
            this.individualPlans = list2;
            this.premierPlans = list3;
            this.virtualQueuePlans = list4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MAPlans copy$default(MAPlans mAPlans, String str, List list, List list2, List list3, List list4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mAPlans.facilityId;
            }
            if ((i & 2) != 0) {
                list = mAPlans.flexPlans;
            }
            if ((i & 4) != 0) {
                list2 = mAPlans.individualPlans;
            }
            if ((i & 8) != 0) {
                list3 = mAPlans.premierPlans;
            }
            if ((i & 16) != 0) {
                list4 = mAPlans.virtualQueuePlans;
            }
            List list5 = list4;
            List list6 = list2;
            return mAPlans.copy(str, list, list6, list3, list5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        public final List<MAEntitlementPlan.MALineEntitlementPlan> component2() {
            return this.flexPlans;
        }

        public final List<MAEntitlementPlan.MALineEntitlementPlan> component3() {
            return this.individualPlans;
        }

        public final List<MAEntitlementPlan.MALineEntitlementPlan> component4() {
            return this.premierPlans;
        }

        public final List<MAEntitlementPlan.MAVirtualQueueEntitlementPlan> component5() {
            return this.virtualQueuePlans;
        }

        public final MAPlans copy(String facilityId, List<MAEntitlementPlan.MALineEntitlementPlan> flexPlans, List<MAEntitlementPlan.MALineEntitlementPlan> individualPlans, List<MAEntitlementPlan.MALineEntitlementPlan> premierPlans, List<MAEntitlementPlan.MAVirtualQueueEntitlementPlan> virtualQueuePlans) {
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            Intrinsics.checkNotNullParameter(flexPlans, "flexPlans");
            Intrinsics.checkNotNullParameter(individualPlans, "individualPlans");
            Intrinsics.checkNotNullParameter(premierPlans, "premierPlans");
            Intrinsics.checkNotNullParameter(virtualQueuePlans, "virtualQueuePlans");
            return new MAPlans(facilityId, flexPlans, individualPlans, premierPlans, virtualQueuePlans);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAPlans)) {
                return false;
            }
            MAPlans mAPlans = (MAPlans) other;
            return Intrinsics.areEqual(this.facilityId, mAPlans.facilityId) && Intrinsics.areEqual(this.flexPlans, mAPlans.flexPlans) && Intrinsics.areEqual(this.individualPlans, mAPlans.individualPlans) && Intrinsics.areEqual(this.premierPlans, mAPlans.premierPlans) && Intrinsics.areEqual(this.virtualQueuePlans, mAPlans.virtualQueuePlans);
        }

        public final String getFacilityId() {
            return this.facilityId;
        }

        public final List<MAEntitlementPlan.MALineEntitlementPlan> getFlexPlans() {
            return this.flexPlans;
        }

        public final List<MAEntitlementPlan.MALineEntitlementPlan> getIndividualPlans() {
            return this.individualPlans;
        }

        public final List<MAEntitlementPlan.MALineEntitlementPlan> getPremierPlans() {
            return this.premierPlans;
        }

        public final List<MAEntitlementPlan.MAVirtualQueueEntitlementPlan> getVirtualQueuePlans() {
            return this.virtualQueuePlans;
        }

        public int hashCode() {
            return (((((((this.facilityId.hashCode() * 31) + this.flexPlans.hashCode()) * 31) + this.individualPlans.hashCode()) * 31) + this.premierPlans.hashCode()) * 31) + this.virtualQueuePlans.hashCode();
        }

        public String toString() {
            return "MAPlans(facilityId=" + this.facilityId + ", flexPlans=" + this.flexPlans + ", individualPlans=" + this.individualPlans + ", premierPlans=" + this.premierPlans + ", virtualQueuePlans=" + this.virtualQueuePlans + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getPlansByFacilityIds$default(MAItinerary mAItinerary, boolean z, Set set, q qVar, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPlansByFacilityIds");
        }
        if ((i & 2) != 0) {
            set = SetsKt.setOf(new MAItinerarySupportedTypes[]{MAItinerarySupportedTypes.FLEX, MAItinerarySupportedTypes.INDIVIDUAL, MAItinerarySupportedTypes.VIRTUAL_QUEUE, MAItinerarySupportedTypes.PREMIUM_ENTITLEMENT});
        }
        if ((i & 4) != 0) {
            qVar = new q() { // from class: com.disney.wdpro.ma.support.itinerary.cache.a
                public final boolean apply(Object obj2) {
                    return MAItinerary.getPlansByFacilityIds$lambda$0((ItineraryItem) obj2);
                }
            };
        }
        return mAItinerary.getPlansByFacilityIds(z, set, qVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean getPlansByFacilityIds$lambda$0(ItineraryItem itineraryItem) {
        return true;
    }

    Object getPlansByFacilityIds(boolean z, Set<? extends MAItinerarySupportedTypes> set, q<ItineraryItem> qVar, Continuation<? super Result<MAItineraryResponse>> continuation);
}
