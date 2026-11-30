package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003ABCB\u008f\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J«\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001aR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001a¨\u0006D"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryUpdatedOfferItem;", "", "id", "", "type", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryUpdatedOfferItem$Type;", "facilityId", "startTime", "endTime", "showTimeInfo", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningShowTimeInfo;", "guests", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest;", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "conflict", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryUpdatedOfferItem$Conflict;", "offerId", "offerType", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryUpdatedOfferItem$OfferType;", "offerSetId", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryUpdatedOfferItem$Type;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningShowTimeInfo;Ljava/util/List;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryUpdatedOfferItem$Conflict;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryUpdatedOfferItem$OfferType;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryUpdatedOfferItem$Type;", "getFacilityId", "getStartTime", "getEndTime", "getShowTimeInfo", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningShowTimeInfo;", "getGuests", "()Ljava/util/List;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "getConflict", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryUpdatedOfferItem$Conflict;", "getOfferId", "getOfferType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryUpdatedOfferItem$OfferType;", "getOfferSetId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "Conflict", "OfferType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningItineraryUpdatedOfferItem {

    @Nullable
    private final Conflict conflict;

    @Nullable
    private final LocalDateTime endDateTime;

    @Nullable
    private final String endTime;

    @Nullable
    private final String facilityId;

    @Nullable
    private final List<Guest> guests;

    @Nullable
    private final String id;

    @Nullable
    private final String offerId;

    @Nullable
    private final String offerSetId;

    @Nullable
    private final OfferType offerType;

    @Nullable
    private final PlanningShowTimeInfo showTimeInfo;

    @Nullable
    private final LocalDateTime startDateTime;

    @Nullable
    private final String startTime;

    @Nullable
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryUpdatedOfferItem$Conflict;", "", "<init>", "(Ljava/lang/String;I)V", "OVERLAPS_WITH_BUNDLE_EXPERIENCE", "UNABLE_TO_SECURE_NEW_TIME", "ALTERNATIVE_TIME_FOUND", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Conflict {
        OVERLAPS_WITH_BUNDLE_EXPERIENCE,
        UNABLE_TO_SECURE_NEW_TIME,
        ALTERNATIVE_TIME_FOUND;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Conflict> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryUpdatedOfferItem$OfferType;", "", "<init>", "(Ljava/lang/String;I)V", "INDIVIDUAL", "FLEX", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OfferType {
        INDIVIDUAL,
        FLEX;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<OfferType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryUpdatedOfferItem$Type;", "", "<init>", "(Ljava/lang/String;I)V", "EXISTING_ITEM", "OFFER_ITEM", "EVENT_ITEM", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        EXISTING_ITEM,
        OFFER_ITEM,
        EVENT_ITEM;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningItineraryUpdatedOfferItem(@Nullable String str, @Nullable Type type, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable PlanningShowTimeInfo planningShowTimeInfo, @Nullable List<Guest> list, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2, @Nullable Conflict conflict, @Nullable String str5, @Nullable OfferType offerType, @Nullable String str6) {
        this.id = str;
        this.type = type;
        this.facilityId = str2;
        this.startTime = str3;
        this.endTime = str4;
        this.showTimeInfo = planningShowTimeInfo;
        this.guests = list;
        this.startDateTime = localDateTime;
        this.endDateTime = localDateTime2;
        this.conflict = conflict;
        this.offerId = str5;
        this.offerType = offerType;
        this.offerSetId = str6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningItineraryUpdatedOfferItem copy$default(PlanningItineraryUpdatedOfferItem planningItineraryUpdatedOfferItem, String str, Type type, String str2, String str3, String str4, PlanningShowTimeInfo planningShowTimeInfo, List list, LocalDateTime localDateTime, LocalDateTime localDateTime2, Conflict conflict, String str5, OfferType offerType, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningItineraryUpdatedOfferItem.id;
        }
        return planningItineraryUpdatedOfferItem.copy(str, (i & 2) != 0 ? planningItineraryUpdatedOfferItem.type : type, (i & 4) != 0 ? planningItineraryUpdatedOfferItem.facilityId : str2, (i & 8) != 0 ? planningItineraryUpdatedOfferItem.startTime : str3, (i & 16) != 0 ? planningItineraryUpdatedOfferItem.endTime : str4, (i & 32) != 0 ? planningItineraryUpdatedOfferItem.showTimeInfo : planningShowTimeInfo, (i & 64) != 0 ? planningItineraryUpdatedOfferItem.guests : list, (i & 128) != 0 ? planningItineraryUpdatedOfferItem.startDateTime : localDateTime, (i & 256) != 0 ? planningItineraryUpdatedOfferItem.endDateTime : localDateTime2, (i & 512) != 0 ? planningItineraryUpdatedOfferItem.conflict : conflict, (i & 1024) != 0 ? planningItineraryUpdatedOfferItem.offerId : str5, (i & NewHope.SENDB_BYTES) != 0 ? planningItineraryUpdatedOfferItem.offerType : offerType, (i & 4096) != 0 ? planningItineraryUpdatedOfferItem.offerSetId : str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Conflict getConflict() {
        return this.conflict;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final OfferType getOfferType() {
        return this.offerType;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getOfferSetId() {
        return this.offerSetId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PlanningShowTimeInfo getShowTimeInfo() {
        return this.showTimeInfo;
    }

    @Nullable
    public final List<Guest> component7() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final PlanningItineraryUpdatedOfferItem copy(@Nullable String id, @Nullable Type type, @Nullable String facilityId, @Nullable String startTime, @Nullable String endTime, @Nullable PlanningShowTimeInfo showTimeInfo, @Nullable List<Guest> guests, @Nullable LocalDateTime startDateTime, @Nullable LocalDateTime endDateTime, @Nullable Conflict conflict, @Nullable String offerId, @Nullable OfferType offerType, @Nullable String offerSetId) {
        return new PlanningItineraryUpdatedOfferItem(id, type, facilityId, startTime, endTime, showTimeInfo, guests, startDateTime, endDateTime, conflict, offerId, offerType, offerSetId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningItineraryUpdatedOfferItem)) {
            return false;
        }
        PlanningItineraryUpdatedOfferItem planningItineraryUpdatedOfferItem = (PlanningItineraryUpdatedOfferItem) other;
        return Intrinsics.areEqual(this.id, planningItineraryUpdatedOfferItem.id) && this.type == planningItineraryUpdatedOfferItem.type && Intrinsics.areEqual(this.facilityId, planningItineraryUpdatedOfferItem.facilityId) && Intrinsics.areEqual(this.startTime, planningItineraryUpdatedOfferItem.startTime) && Intrinsics.areEqual(this.endTime, planningItineraryUpdatedOfferItem.endTime) && Intrinsics.areEqual(this.showTimeInfo, planningItineraryUpdatedOfferItem.showTimeInfo) && Intrinsics.areEqual(this.guests, planningItineraryUpdatedOfferItem.guests) && Intrinsics.areEqual(this.startDateTime, planningItineraryUpdatedOfferItem.startDateTime) && Intrinsics.areEqual(this.endDateTime, planningItineraryUpdatedOfferItem.endDateTime) && this.conflict == planningItineraryUpdatedOfferItem.conflict && Intrinsics.areEqual(this.offerId, planningItineraryUpdatedOfferItem.offerId) && this.offerType == planningItineraryUpdatedOfferItem.offerType && Intrinsics.areEqual(this.offerSetId, planningItineraryUpdatedOfferItem.offerSetId);
    }

    @Nullable
    public final Conflict getConflict() {
        return this.conflict;
    }

    @Nullable
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    public final String getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final List<Guest> getGuests() {
        return this.guests;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    public final String getOfferSetId() {
        return this.offerSetId;
    }

    @Nullable
    public final OfferType getOfferType() {
        return this.offerType;
    }

    @Nullable
    public final PlanningShowTimeInfo getShowTimeInfo() {
        return this.showTimeInfo;
    }

    @Nullable
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    public final String getStartTime() {
        return this.startTime;
    }

    @Nullable
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Type type = this.type;
        int iHashCode2 = (iHashCode + (type == null ? 0 : type.hashCode())) * 31;
        String str2 = this.facilityId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.startTime;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.endTime;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        PlanningShowTimeInfo planningShowTimeInfo = this.showTimeInfo;
        int iHashCode6 = (iHashCode5 + (planningShowTimeInfo == null ? 0 : planningShowTimeInfo.hashCode())) * 31;
        List<Guest> list = this.guests;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        LocalDateTime localDateTime = this.startDateTime;
        int iHashCode8 = (iHashCode7 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.endDateTime;
        int iHashCode9 = (iHashCode8 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        Conflict conflict = this.conflict;
        int iHashCode10 = (iHashCode9 + (conflict == null ? 0 : conflict.hashCode())) * 31;
        String str5 = this.offerId;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        OfferType offerType = this.offerType;
        int iHashCode12 = (iHashCode11 + (offerType == null ? 0 : offerType.hashCode())) * 31;
        String str6 = this.offerSetId;
        return iHashCode12 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningItineraryUpdatedOfferItem(id=" + this.id + ", type=" + this.type + ", facilityId=" + this.facilityId + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", showTimeInfo=" + this.showTimeInfo + ", guests=" + this.guests + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", conflict=" + this.conflict + ", offerId=" + this.offerId + ", offerType=" + this.offerType + ", offerSetId=" + this.offerSetId + ")";
    }
}
