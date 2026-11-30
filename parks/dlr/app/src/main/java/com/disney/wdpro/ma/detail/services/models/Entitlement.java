package com.disney.wdpro.ma.detail.services.models;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b:\b\u0086\b\u0018\u00002\u00020\u0001:\u0004RSTUBÇ\u0001\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010<\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010E\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010K\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0003HÆ\u0003Jò\u0001\u0010L\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010MJ\u0013\u0010N\u001a\u00020\u00112\b\u0010O\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010P\u001a\u00020\u0006HÖ\u0001J\t\u0010Q\u001a\u00020\bHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b6\u0010%R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b7\u0010%R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b8\u0010%R\u0019\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010 ¨\u0006V"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/models/Entitlement;", "", "guests", "", "Lcom/disney/wdpro/ma/detail/services/models/EntitlementGuest;", "usesAllowed", "", "startDateTime", "", "endDateTime", "operationalDate", "showtime", "showStartTime", "showEndTime", "returnStartDate", "returnEndDate", "displayTimes", "", "type", "Lcom/disney/wdpro/ma/detail/services/models/Entitlement$EntitlementType;", "subType", "Lcom/disney/wdpro/ma/detail/services/models/Entitlement$SubType;", "reason", "Lcom/disney/wdpro/ma/detail/services/models/Entitlement$Reason;", "experienceId", "parkId", "originalExperienceId", "includedParks", "Lcom/disney/wdpro/ma/detail/services/models/EntitlementPark;", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/detail/services/models/Entitlement$EntitlementType;Lcom/disney/wdpro/ma/detail/services/models/Entitlement$SubType;Lcom/disney/wdpro/ma/detail/services/models/Entitlement$Reason;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getGuests", "()Ljava/util/List;", "getUsesAllowed", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStartDateTime", "()Ljava/lang/String;", "getEndDateTime", "getOperationalDate", "getShowtime", "getShowStartTime", "getShowEndTime", "getReturnStartDate", "getReturnEndDate", "getDisplayTimes", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getType", "()Lcom/disney/wdpro/ma/detail/services/models/Entitlement$EntitlementType;", "getSubType", "()Lcom/disney/wdpro/ma/detail/services/models/Entitlement$SubType;", "getReason", "()Lcom/disney/wdpro/ma/detail/services/models/Entitlement$Reason;", "getExperienceId", "getParkId", "getOriginalExperienceId", "getIncludedParks", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/detail/services/models/Entitlement$EntitlementType;Lcom/disney/wdpro/ma/detail/services/models/Entitlement$SubType;Lcom/disney/wdpro/ma/detail/services/models/Entitlement$Reason;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/ma/detail/services/models/Entitlement;", "equals", MADetailCMSLabelInfo.OTHER, "hashCode", "toString", "EntitlementType", "SubType", "Reason", "GuestType", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class Entitlement {

    @Nullable
    private final Boolean displayTimes;

    @Nullable
    private final String endDateTime;

    @Nullable
    private final String experienceId;

    @Nullable
    private final List<EntitlementGuest> guests;

    @Nullable
    private final List<EntitlementPark> includedParks;

    @Nullable
    private final String operationalDate;

    @Nullable
    private final String originalExperienceId;

    @Nullable
    private final String parkId;

    @Nullable
    private final Reason reason;

    @Nullable
    private final String returnEndDate;

    @Nullable
    private final String returnStartDate;

    @Nullable
    private final String showEndTime;

    @Nullable
    private final String showStartTime;

    @Nullable
    private final String showtime;

    @Nullable
    private final String startDateTime;

    @Nullable
    private final SubType subType;

    @Nullable
    private final EntitlementType type;

    @Nullable
    private final Integer usesAllowed;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/models/Entitlement$EntitlementType;", "", "<init>", "(Ljava/lang/String;I)V", "NON_STANDARD_INVENTORY", "NON_STANDARD_NON_INVENTORY", "STANDARD", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public enum EntitlementType {
        NON_STANDARD_INVENTORY,
        NON_STANDARD_NON_INVENTORY,
        STANDARD;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<EntitlementType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/models/Entitlement$GuestType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TICKET", "ANNUAL_PASS", "SPECIAL", "RESORT_GUEST", "Companion", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public enum GuestType {
        TICKET("ticket"),
        ANNUAL_PASS("annual-pass"),
        SPECIAL("special"),
        RESORT_GUEST("resort-guest");


        @NotNull
        private final String value;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/models/Entitlement$GuestType$Companion;", "", "<init>", "()V", "from", "Lcom/disney/wdpro/ma/detail/services/models/Entitlement$GuestType;", "value", "", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        @SourceDebugExtension({"SMAP\nEntitlement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Entitlement.kt\ncom/disney/wdpro/ma/detail/services/models/Entitlement$GuestType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Nullable
            public final GuestType from(@Nullable String value) {
                for (GuestType guestType : GuestType.values()) {
                    if (StringsKt.equals(guestType.getValue(), value, true)) {
                        return guestType;
                    }
                }
                return null;
            }

            private Companion() {
            }
        }

        GuestType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<GuestType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/models/Entitlement$Reason;", "", "<init>", "(Ljava/lang/String;I)V", "AUTO_RECOVERY", "AUTO_DOWNTIME_RECOVERY", "ACCESSIBILITY", "ADVANCED_ACCESSIBILITY", "VACATION_CLUB", "RECOVERY_INVENTORY", "RECOVERY_NON_INVENTORY", "GOVERNMENT", "LOCATION_RETURN", "PURCHASED", "PRESS", "RIDER_SWAP", "VIP", "NOT_FOUND", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public enum Reason {
        AUTO_RECOVERY,
        AUTO_DOWNTIME_RECOVERY,
        ACCESSIBILITY,
        ADVANCED_ACCESSIBILITY,
        VACATION_CLUB,
        RECOVERY_INVENTORY,
        RECOVERY_NON_INVENTORY,
        GOVERNMENT,
        LOCATION_RETURN,
        PURCHASED,
        PRESS,
        RIDER_SWAP,
        VIP,
        NOT_FOUND;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/models/Entitlement$SubType;", "", "<init>", "(Ljava/lang/String;I)V", "NOI_COMP", "NON_COMP", "GENIE", "ULTIMATE", "NOT_FOUND", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public enum SubType {
        NOI_COMP,
        NON_COMP,
        GENIE,
        ULTIMATE,
        NOT_FOUND;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<SubType> getEntries() {
            return $ENTRIES;
        }
    }

    public Entitlement(@Nullable List<EntitlementGuest> list, @Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Boolean bool, @Nullable EntitlementType entitlementType, @Nullable SubType subType, @Nullable Reason reason, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable List<EntitlementPark> list2) {
        this.guests = list;
        this.usesAllowed = num;
        this.startDateTime = str;
        this.endDateTime = str2;
        this.operationalDate = str3;
        this.showtime = str4;
        this.showStartTime = str5;
        this.showEndTime = str6;
        this.returnStartDate = str7;
        this.returnEndDate = str8;
        this.displayTimes = bool;
        this.type = entitlementType;
        this.subType = subType;
        this.reason = reason;
        this.experienceId = str9;
        this.parkId = str10;
        this.originalExperienceId = str11;
        this.includedParks = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Entitlement copy$default(Entitlement entitlement, List list, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, EntitlementType entitlementType, SubType subType, Reason reason, String str9, String str10, String str11, List list2, int i, Object obj) {
        List list3;
        String str12;
        List list4 = (i & 1) != 0 ? entitlement.guests : list;
        Integer num2 = (i & 2) != 0 ? entitlement.usesAllowed : num;
        String str13 = (i & 4) != 0 ? entitlement.startDateTime : str;
        String str14 = (i & 8) != 0 ? entitlement.endDateTime : str2;
        String str15 = (i & 16) != 0 ? entitlement.operationalDate : str3;
        String str16 = (i & 32) != 0 ? entitlement.showtime : str4;
        String str17 = (i & 64) != 0 ? entitlement.showStartTime : str5;
        String str18 = (i & 128) != 0 ? entitlement.showEndTime : str6;
        String str19 = (i & 256) != 0 ? entitlement.returnStartDate : str7;
        String str20 = (i & 512) != 0 ? entitlement.returnEndDate : str8;
        Boolean bool2 = (i & 1024) != 0 ? entitlement.displayTimes : bool;
        EntitlementType entitlementType2 = (i & 2048) != 0 ? entitlement.type : entitlementType;
        SubType subType2 = (i & 4096) != 0 ? entitlement.subType : subType;
        Reason reason2 = (i & 8192) != 0 ? entitlement.reason : reason;
        List list5 = list4;
        String str21 = (i & 16384) != 0 ? entitlement.experienceId : str9;
        String str22 = (i & 32768) != 0 ? entitlement.parkId : str10;
        String str23 = (i & 65536) != 0 ? entitlement.originalExperienceId : str11;
        if ((i & 131072) != 0) {
            str12 = str23;
            list3 = entitlement.includedParks;
        } else {
            list3 = list2;
            str12 = str23;
        }
        return entitlement.copy(list5, num2, str13, str14, str15, str16, str17, str18, str19, str20, bool2, entitlementType2, subType2, reason2, str21, str22, str12, list3);
    }

    @Nullable
    public final List<EntitlementGuest> component1() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getReturnEndDate() {
        return this.returnEndDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getDisplayTimes() {
        return this.displayTimes;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final EntitlementType getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final SubType getSubType() {
        return this.subType;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Reason getReason() {
        return this.reason;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getOriginalExperienceId() {
        return this.originalExperienceId;
    }

    @Nullable
    public final List<EntitlementPark> component18() {
        return this.includedParks;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getUsesAllowed() {
        return this.usesAllowed;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOperationalDate() {
        return this.operationalDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getShowtime() {
        return this.showtime;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getShowStartTime() {
        return this.showStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getShowEndTime() {
        return this.showEndTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getReturnStartDate() {
        return this.returnStartDate;
    }

    @NotNull
    public final Entitlement copy(@Nullable List<EntitlementGuest> guests, @Nullable Integer usesAllowed, @Nullable String startDateTime, @Nullable String endDateTime, @Nullable String operationalDate, @Nullable String showtime, @Nullable String showStartTime, @Nullable String showEndTime, @Nullable String returnStartDate, @Nullable String returnEndDate, @Nullable Boolean displayTimes, @Nullable EntitlementType type, @Nullable SubType subType, @Nullable Reason reason, @Nullable String experienceId, @Nullable String parkId, @Nullable String originalExperienceId, @Nullable List<EntitlementPark> includedParks) {
        return new Entitlement(guests, usesAllowed, startDateTime, endDateTime, operationalDate, showtime, showStartTime, showEndTime, returnStartDate, returnEndDate, displayTimes, type, subType, reason, experienceId, parkId, originalExperienceId, includedParks);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Entitlement)) {
            return false;
        }
        Entitlement entitlement = (Entitlement) other;
        return Intrinsics.areEqual(this.guests, entitlement.guests) && Intrinsics.areEqual(this.usesAllowed, entitlement.usesAllowed) && Intrinsics.areEqual(this.startDateTime, entitlement.startDateTime) && Intrinsics.areEqual(this.endDateTime, entitlement.endDateTime) && Intrinsics.areEqual(this.operationalDate, entitlement.operationalDate) && Intrinsics.areEqual(this.showtime, entitlement.showtime) && Intrinsics.areEqual(this.showStartTime, entitlement.showStartTime) && Intrinsics.areEqual(this.showEndTime, entitlement.showEndTime) && Intrinsics.areEqual(this.returnStartDate, entitlement.returnStartDate) && Intrinsics.areEqual(this.returnEndDate, entitlement.returnEndDate) && Intrinsics.areEqual(this.displayTimes, entitlement.displayTimes) && this.type == entitlement.type && this.subType == entitlement.subType && this.reason == entitlement.reason && Intrinsics.areEqual(this.experienceId, entitlement.experienceId) && Intrinsics.areEqual(this.parkId, entitlement.parkId) && Intrinsics.areEqual(this.originalExperienceId, entitlement.originalExperienceId) && Intrinsics.areEqual(this.includedParks, entitlement.includedParks);
    }

    @Nullable
    public final Boolean getDisplayTimes() {
        return this.displayTimes;
    }

    @Nullable
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    public final List<EntitlementGuest> getGuests() {
        return this.guests;
    }

    @Nullable
    public final List<EntitlementPark> getIncludedParks() {
        return this.includedParks;
    }

    @Nullable
    public final String getOperationalDate() {
        return this.operationalDate;
    }

    @Nullable
    public final String getOriginalExperienceId() {
        return this.originalExperienceId;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final Reason getReason() {
        return this.reason;
    }

    @Nullable
    public final String getReturnEndDate() {
        return this.returnEndDate;
    }

    @Nullable
    public final String getReturnStartDate() {
        return this.returnStartDate;
    }

    @Nullable
    public final String getShowEndTime() {
        return this.showEndTime;
    }

    @Nullable
    public final String getShowStartTime() {
        return this.showStartTime;
    }

    @Nullable
    public final String getShowtime() {
        return this.showtime;
    }

    @Nullable
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    public final SubType getSubType() {
        return this.subType;
    }

    @Nullable
    public final EntitlementType getType() {
        return this.type;
    }

    @Nullable
    public final Integer getUsesAllowed() {
        return this.usesAllowed;
    }

    public int hashCode() {
        List<EntitlementGuest> list = this.guests;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.usesAllowed;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.startDateTime;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.endDateTime;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.operationalDate;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.showtime;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.showStartTime;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.showEndTime;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.returnStartDate;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.returnEndDate;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool = this.displayTimes;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        EntitlementType entitlementType = this.type;
        int iHashCode12 = (iHashCode11 + (entitlementType == null ? 0 : entitlementType.hashCode())) * 31;
        SubType subType = this.subType;
        int iHashCode13 = (iHashCode12 + (subType == null ? 0 : subType.hashCode())) * 31;
        Reason reason = this.reason;
        int iHashCode14 = (iHashCode13 + (reason == null ? 0 : reason.hashCode())) * 31;
        String str9 = this.experienceId;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.parkId;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.originalExperienceId;
        int iHashCode17 = (iHashCode16 + (str11 == null ? 0 : str11.hashCode())) * 31;
        List<EntitlementPark> list2 = this.includedParks;
        return iHashCode17 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Entitlement(guests=" + this.guests + ", usesAllowed=" + this.usesAllowed + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", operationalDate=" + this.operationalDate + ", showtime=" + this.showtime + ", showStartTime=" + this.showStartTime + ", showEndTime=" + this.showEndTime + ", returnStartDate=" + this.returnStartDate + ", returnEndDate=" + this.returnEndDate + ", displayTimes=" + this.displayTimes + ", type=" + this.type + ", subType=" + this.subType + ", reason=" + this.reason + ", experienceId=" + this.experienceId + ", parkId=" + this.parkId + ", originalExperienceId=" + this.originalExperienceId + ", includedParks=" + this.includedParks + ")";
    }
}
