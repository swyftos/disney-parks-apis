package com.disney.wdpro.service.model;

import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.model.cag.AffiliatedGuestsResponse;
import com.disney.wdpro.service.utils.Constants;
import com.google.common.collect.d2;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0002\r\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\fR\u0018\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/service/model/Affiliations;", "Ljava/io/Serializable;", "<init>", "()V", "mAffiliationsList", "", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation;", "affiliationsList", "getAffiliationsList", "()Ljava/util/List;", "getAffiliationsByType", "affiliationType", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "Affiliation", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAffiliations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Affiliations.kt\ncom/disney/wdpro/service/model/Affiliations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,255:1\n774#2:256\n865#2,2:257\n*S KotlinDebug\n*F\n+ 1 Affiliations.kt\ncom/disney/wdpro/service/model/Affiliations\n*L\n31#1:256\n31#1:257,2\n*E\n"})
public final class Affiliations implements Serializable {
    private static final int RESULT_IS_EQUALS = 0;
    private static final int RESULT_IS_LOWER = -1;

    @SerializedName(APIConstants.JsonKeys.ENTRIES)
    @Nullable
    private final List<Affiliation> mAffiliationsList;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Comparator<Affiliation> byAnnualPassNameComparator = new Comparator() { // from class: com.disney.wdpro.service.model.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Affiliations.byAnnualPassNameComparator$lambda$0((Affiliations.Affiliation) obj, (Affiliations.Affiliation) obj2);
        }
    };

    @NotNull
    private static final Comparator<Affiliation> byTypeComparator = new Comparator() { // from class: com.disney.wdpro.service.model.b
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Affiliations.byTypeComparator$lambda$0((Affiliations.Affiliation) obj, (Affiliations.Affiliation) obj2);
        }
    };

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0017\u0018\u00002\u00020\u0001:\u00039:;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u000e\u0010\u001c\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\u001d\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0019R\u000e\u0010\u001e\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\u001f\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0019R\u000e\u0010 \u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010!\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b!\u0010\u0019R\u000e\u0010\"\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b#\u0010\u0019R\u0019\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010(\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0013\u0010*\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0013\u0010,\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0013\u0010.\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007R\u0013\u00100\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0007R\u0011\u00102\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b2\u0010\u0019R\u0011\u00103\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b3\u0010\u0019R\u0011\u00104\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b4\u0010\u0019R\u0011\u00105\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b5\u0010\u0019R\u0011\u00106\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b6\u0010\u0019R\u0011\u00107\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b7\u0010\u0019R\u0011\u00108\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b8\u0010\u0019¨\u0006<"}, d2 = {"Lcom/disney/wdpro/service/model/Affiliations$Affiliation;", "Ljava/io/Serializable;", "<init>", "()V", "affiliationType", "", "getAffiliationType", "()Ljava/lang/String;", "validityStartDate", "getValidityStartDate", "validityEndDate", "getValidityEndDate", "entitlementId", "getEntitlementId", "passName", "getPassName", "barCode", "getBarCode", "magneticCode", "getMagneticCode", "passType", "getPassType", "expired", "", "isExpired", "()Z", "charter", "isCharter", "personal", "isPersonal", "claimed", "isClaimed", "validated", "isValidated", "renewable", "isRenewable", "sites", "", "getSites", "()Ljava/util/List;", "clubId", "getClubId", "level", "getLevel", "memberClubId", "getMemberClubId", "origin", "getOrigin", "householdCount", "getHouseholdCount", "isPremium", "isDvc", "isFloridaResidentAnnual", "isCaliforniaResidentAnnual", "isSouthernCaliforniaResidentAnnual", "isDisneyVisaCardMember", "isGeographicAffiliation", "AffiliationType", "AffiliationSubtype", "AffiliationWithSubtypes", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Affiliation implements Serializable {

        @Nullable
        private final String affiliationType;

        @Nullable
        private final String barCode;
        private final boolean charter;
        private final boolean claimed;

        @Nullable
        private final String clubId;

        @Nullable
        private final String entitlementId;
        private final boolean expired;

        @Nullable
        private final String householdCount;

        @Nullable
        private final String level;

        @Nullable
        private final String magneticCode;

        @Nullable
        private final String memberClubId;

        @Nullable
        private final String origin;

        @Nullable
        private final String passName;

        @Nullable
        private final String passType;
        private final boolean personal;
        private final boolean renewable;

        @Nullable
        private final List<String> sites;
        private final boolean validated;

        @Nullable
        private final String validityEndDate;

        @Nullable
        private final String validityStartDate;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b=\b\u0086\u0081\u0002\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001?B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>¨\u0006@"}, d2 = {"Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationSubtype;", "", Constants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Direct", "External", "Internal", "Limited", "FLORIDA", "Unknown", "DELUXE", "CLUB33", "CLUB33_MAXPASS", "DELUXE_MAXPASS", "FLEX", SpecialEventCommerceConstants.STD_GST, "PREMIER", "PREMIER_MAXPASS", "SIGNTURE", "SIGNTUREPL_MAXPASS", "SIGNTURE_PHOTOPASS", "SIGNTURE_MAXPASS", "SIGNTUREPL", "SIGNTUREPL_PHOTOPASS", "SOCAL", "SOCAL_MAXPASS", "SOCALSEL", "SOCALSEL_MAXPASS", "SOCAL_SELECT_MAXPASS", "SOCAL_SELECT", "FLEX_MAXPASS", "STD_GST_MAXPASS", "BAJA_RESIDENT", "SOCAL_RESIDENT", SpecialEventCommerceConstants.DVC, "TIMESHARE_TOUR", "BAJA_RESIDENT_MAXPASS", "SOCAL_RESIDENT_MAXPASS", "DVC_MAXPASS", "TIMESHARE_TOUR_MAXPASS", "TOUR_CAST", "GOLDEN_OAK", "WDW_PLATINUM", "WDW_PLATINUM_PLUTOUR_CASTS", "WDW_GOLD", "WDW_SILVER", "WDW_WEEKDAY_SELECT", "WDW_THEME_PARK_SELECT", "WDW_EPCOT_AFTER_4", AffiliatedGuestsResponse.Guest.SUBTYPE_GUEST, AffiliatedGuestsResponse.Guest.SUBTYPE_PARTNER, AffiliatedGuestsResponse.Guest.SUBTYPE_PRIMARY, "AFFILIATE", "ASSOCIATE", "AUTHORIZED_REPRESENTATIVE", "DESIGNATE", "Disney_Plus_Day_Reward", "Enrolled", "DESIGNEE_DEPENDENT", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum AffiliationSubtype {
            Direct("Direct"),
            External("External"),
            Internal("Internal"),
            Limited("Limited"),
            FLORIDA("Florida"),
            Unknown("Unknown"),
            DELUXE("DELUXE"),
            CLUB33("CLUB33"),
            CLUB33_MAXPASS("CLUB33_MAXPASS"),
            DELUXE_MAXPASS("DELUXE_MAXPASS"),
            FLEX("FLEX"),
            STD_GST(SpecialEventCommerceConstants.STD_GST),
            PREMIER("PREMIER"),
            PREMIER_MAXPASS("PREMIER_MAXPASS"),
            SIGNTURE("SIGNTURE"),
            SIGNTUREPL_MAXPASS("SIGNTUREPL_MAXPASS"),
            SIGNTURE_PHOTOPASS("SIGNTURE_PHOTOPASS"),
            SIGNTURE_MAXPASS("SIGNTURE_MAXPASS"),
            SIGNTUREPL("SIGNTUREPL"),
            SIGNTUREPL_PHOTOPASS("SIGNTUREPL_PHOTOPASS"),
            SOCAL("SOCAL"),
            SOCAL_MAXPASS("SOCAL_MAXPASS"),
            SOCALSEL("SOCALSEL"),
            SOCALSEL_MAXPASS("SOCALSEL_MAXPASS"),
            SOCAL_SELECT_MAXPASS("SOCAL_SELECT_MAXPASS"),
            SOCAL_SELECT("SOCAL_SELECT"),
            FLEX_MAXPASS("FLEX_MAXPASS"),
            STD_GST_MAXPASS("STD_GST_MAXPASS"),
            BAJA_RESIDENT("BAJA_RESIDENT"),
            SOCAL_RESIDENT("SOCAL_RESIDENT"),
            DVC(SpecialEventCommerceConstants.DVC),
            TIMESHARE_TOUR("TIMESHARE_TOUR"),
            BAJA_RESIDENT_MAXPASS("BAJA_RESIDENT_MAXPASS"),
            SOCAL_RESIDENT_MAXPASS("SOCAL_RESIDENT_MAXPASS"),
            DVC_MAXPASS("DVC_MAXPASS"),
            TIMESHARE_TOUR_MAXPASS("TIMESHARE_TOUR_MAXPASS"),
            TOUR_CAST("TOUR_CAST"),
            GOLDEN_OAK("GOLDEN_OAK"),
            WDW_PLATINUM("WDW_PLATINUM"),
            WDW_PLATINUM_PLUTOUR_CASTS("WDW_PLATINUM_PLUTOUR_CASTS"),
            WDW_GOLD("WDW_GOLD"),
            WDW_SILVER("WDW_SILVER"),
            WDW_WEEKDAY_SELECT("WDW_WEEKDAY_SELECT"),
            WDW_THEME_PARK_SELECT("WDW_THEME_PARK_SELECT"),
            WDW_EPCOT_AFTER_4("WDW_EPCOT_AFTER_4"),
            GUEST(AffiliatedGuestsResponse.Guest.SUBTYPE_GUEST),
            PARTNER(AffiliatedGuestsResponse.Guest.SUBTYPE_PARTNER),
            PRIMARY(AffiliatedGuestsResponse.Guest.SUBTYPE_PRIMARY),
            AFFILIATE("AFFILIATE"),
            ASSOCIATE("ASSOCIATE"),
            AUTHORIZED_REPRESENTATIVE("AUTHORIZED_REPRESENTATIVE"),
            DESIGNATE("DESIGNATE"),
            Disney_Plus_Day_Reward("Disney_Plus_Day_Reward"),
            Enrolled("Enrolled"),
            DESIGNEE_DEPENDENT("DESIGNEE_DEPENDENT");


            @NotNull
            private final String value;
            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationSubtype$Companion;", "", "<init>", "()V", "enumValue", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationSubtype;", Constants.VALUE, "", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final AffiliationSubtype enumValue(@Nullable String value) {
                    try {
                        Intrinsics.checkNotNull(value);
                        return AffiliationSubtype.valueOf(value);
                    } catch (Exception unused) {
                        return AffiliationSubtype.Unknown;
                    }
                }

                private Companion() {
                }
            }

            AffiliationSubtype(String str) {
                this.value = str;
            }

            @NotNull
            public static EnumEntries<AffiliationSubtype> getEntries() {
                return $ENTRIES;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }
        }

        /* JADX WARN: Enum visitor error
        jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'CANADA_RESIDENT' uses external variables
        	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
        	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
        	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
        	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
        	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
         */
        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0086\u0081\u0002\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001#B!\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"¨\u0006$"}, d2 = {"Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "", Constants.VALUE, "", AffiliationSummaryCompactResponseDeserializer.SUBTYPES_FIELD, "", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationSubtype;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/List;)V", "getValue", "()Ljava/lang/String;", "getSubtypes", "()Ljava/util/List;", "setSubtypes", "(Ljava/util/List;)V", "CLUB33", "BAJA_RESIDENT", "CAL_RESIDENT", "FL_RESIDENT", "SOCAL_RESIDENT", "NOCAL_RESIDENT", "TX_RESIDENT", "CANADA_RESIDENT", "CASTAWAYCLUB", "PASSHOLDER", SpecialEventCommerceConstants.DVC, "MAIN_ENTRANCE_PASS", "RESIDENCY", "DISNEY_CARD_MEMBER", "ANNUALPASS", "CAST", "DISNEY_STREAMING", "DISNEY_STREAMING_PERKS", "D23", "UNKNOWN", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class AffiliationType {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ AffiliationType[] $VALUES;
            public static final AffiliationType CANADA_RESIDENT;
            public static final AffiliationType CAST;

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE;
            public static final AffiliationType DISNEY_CARD_MEMBER;

            @NotNull
            private List<? extends AffiliationSubtype> subtypes;

            @NotNull
            private final String value;
            public static final AffiliationType CLUB33 = new AffiliationType("CLUB33", 0, "CLUB33", null, 2, null);
            public static final AffiliationType BAJA_RESIDENT = new AffiliationType("BAJA_RESIDENT", 1, "BAJA_RESIDENT", null, 2, null);
            public static final AffiliationType CAL_RESIDENT = new AffiliationType("CAL_RESIDENT", 2, "CAL_RESIDENT", null, 2, null);
            public static final AffiliationType FL_RESIDENT = new AffiliationType("FL_RESIDENT", 3, "FL_RESIDENT", null, 2, null);
            public static final AffiliationType SOCAL_RESIDENT = new AffiliationType("SOCAL_RESIDENT", 4, "SOCAL_RESIDENT", null, 2, null);
            public static final AffiliationType NOCAL_RESIDENT = new AffiliationType("NOCAL_RESIDENT", 5, "NOCAL_RESIDENT", null, 2, null);
            public static final AffiliationType TX_RESIDENT = new AffiliationType("TX_RESIDENT", 6, "TX_RESIDENT", null, 2, null);
            public static final AffiliationType CASTAWAYCLUB = new AffiliationType("CASTAWAYCLUB", 8, "CASTAWAYCLUB", null, 2, null);
            public static final AffiliationType PASSHOLDER = new AffiliationType("PASSHOLDER", 9, "PASSHOLDER", null, 2, null);
            public static final AffiliationType DVC = new AffiliationType(SpecialEventCommerceConstants.DVC, 10, SpecialEventCommerceConstants.DVC, null, 2, null);
            public static final AffiliationType MAIN_ENTRANCE_PASS = new AffiliationType("MAIN_ENTRANCE_PASS", 11, "MAIN_ENTRANCE_PASS", null, 2, null);
            public static final AffiliationType RESIDENCY = new AffiliationType("RESIDENCY", 12, "RESIDENCY", null, 2, null);
            public static final AffiliationType ANNUALPASS = new AffiliationType("ANNUALPASS", 14, "ANNUALPASS", null, 2, null);
            public static final AffiliationType DISNEY_STREAMING = new AffiliationType("DISNEY_STREAMING", 16, "DISNEY_STREAMING", null, 2, null);
            public static final AffiliationType DISNEY_STREAMING_PERKS = new AffiliationType("DISNEY_STREAMING_PERKS", 17, "DISNEY_STREAMING_PERKS", null, 2, null);
            public static final AffiliationType D23 = new AffiliationType("D23", 18, "D23", null, 2, null);
            public static final AffiliationType UNKNOWN = new AffiliationType("UNKNOWN", 19, "UNKNOWN", null, 2, null);

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType$Companion;", "", "<init>", "()V", "enumValue", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", Constants.VALUE, "", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final AffiliationType enumValue(@Nullable String value) {
                    try {
                        Intrinsics.checkNotNull(value);
                        return AffiliationType.valueOf(value);
                    } catch (Exception unused) {
                        return AffiliationType.UNKNOWN;
                    }
                }

                private Companion() {
                }
            }

            private static final /* synthetic */ AffiliationType[] $values() {
                return new AffiliationType[]{CLUB33, BAJA_RESIDENT, CAL_RESIDENT, FL_RESIDENT, SOCAL_RESIDENT, NOCAL_RESIDENT, TX_RESIDENT, CANADA_RESIDENT, CASTAWAYCLUB, PASSHOLDER, DVC, MAIN_ENTRANCE_PASS, RESIDENCY, DISNEY_CARD_MEMBER, ANNUALPASS, CAST, DISNEY_STREAMING, DISNEY_STREAMING_PERKS, D23, UNKNOWN};
            }

            static {
                DefaultConstructorMarker defaultConstructorMarker = null;
                List list = null;
                CANADA_RESIDENT = new AffiliationType("CANADA_RESIDENT", 7, "CANADA_RESIDENT", list, 2, defaultConstructorMarker);
                DISNEY_CARD_MEMBER = new AffiliationType("DISNEY_CARD_MEMBER", 13, "DISNEY_CARD_MEMBER", null, 2, list);
                CAST = new AffiliationType("CAST", 15, "CAST", null, 2, defaultConstructorMarker);
                AffiliationType[] affiliationTypeArr$values = $values();
                $VALUES = affiliationTypeArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(affiliationTypeArr$values);
                INSTANCE = new Companion(null);
            }

            @JvmOverloads
            private AffiliationType(String str, int i, String str2) {
                this(str, i, str2, null, 2, null);
            }

            @NotNull
            public static EnumEntries<AffiliationType> getEntries() {
                return $ENTRIES;
            }

            public static AffiliationType valueOf(String str) {
                return (AffiliationType) Enum.valueOf(AffiliationType.class, str);
            }

            public static AffiliationType[] values() {
                return (AffiliationType[]) $VALUES.clone();
            }

            @NotNull
            public final List<AffiliationSubtype> getSubtypes() {
                return this.subtypes;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }

            public final void setSubtypes(@NotNull List<? extends AffiliationSubtype> list) {
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                this.subtypes = list;
            }

            @JvmOverloads
            private AffiliationType(String str, int i, String str2, List list) {
                super(str, i);
                this.value = str2;
                this.subtypes = list;
            }

            /* synthetic */ AffiliationType(String str, int i, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, i, str2, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationWithSubtypes;", "Ljava/io/Serializable;", "<init>", "()V", "type", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "getType", "()Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "setType", "(Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;)V", AffiliationSummaryCompactResponseDeserializer.SUBTYPES_FIELD, "", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationSubtype;", "getSubtypes", "()Ljava/util/List;", "setSubtypes", "(Ljava/util/List;)V", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class AffiliationWithSubtypes implements Serializable {

            @Nullable
            private List<AffiliationSubtype> subtypes;

            @Nullable
            private AffiliationType type;

            @Nullable
            public final List<AffiliationSubtype> getSubtypes() {
                return this.subtypes;
            }

            @Nullable
            public final AffiliationType getType() {
                return this.type;
            }

            public final void setSubtypes(@Nullable List<AffiliationSubtype> list) {
                this.subtypes = list;
            }

            public final void setType(@Nullable AffiliationType affiliationType) {
                this.type = affiliationType;
            }
        }

        @Nullable
        public final String getAffiliationType() {
            return this.affiliationType;
        }

        @Nullable
        public final String getBarCode() {
            return this.barCode;
        }

        @Nullable
        public final String getClubId() {
            return this.clubId;
        }

        @Nullable
        public final String getEntitlementId() {
            return this.entitlementId;
        }

        @Nullable
        public final String getHouseholdCount() {
            return this.householdCount;
        }

        @Nullable
        public final String getLevel() {
            return this.level;
        }

        @Nullable
        public final String getMagneticCode() {
            return this.magneticCode;
        }

        @Nullable
        public final String getMemberClubId() {
            return this.memberClubId;
        }

        @Nullable
        public final String getOrigin() {
            return this.origin;
        }

        @Nullable
        public final String getPassName() {
            return this.passName;
        }

        @Nullable
        public final String getPassType() {
            return this.passType;
        }

        @Nullable
        public final List<String> getSites() {
            return this.sites;
        }

        @Nullable
        public final String getValidityEndDate() {
            return this.validityEndDate;
        }

        @Nullable
        public final String getValidityStartDate() {
            return this.validityStartDate;
        }

        public final boolean isCaliforniaResidentAnnual() {
            return StringsKt.equals("California Select Annual Passport", this.passName, true);
        }

        /* JADX INFO: renamed from: isCharter, reason: from getter */
        public final boolean getCharter() {
            return this.charter;
        }

        /* JADX INFO: renamed from: isClaimed, reason: from getter */
        public final boolean getClaimed() {
            return this.claimed;
        }

        public final boolean isDisneyVisaCardMember() {
            return StringsKt.equals("DISNEY_CARD_MEMBER", this.passName, true);
        }

        public final boolean isDvc() {
            return StringsKt.equals("Disney Annual Pass - DVC", this.passName, true);
        }

        /* JADX INFO: renamed from: isExpired, reason: from getter */
        public final boolean getExpired() {
            return this.expired;
        }

        public final boolean isFloridaResidentAnnual() {
            return StringsKt.equals("Disney Annual Pass - Florida Resident", this.passName, true);
        }

        public final boolean isGeographicAffiliation() {
            return Intrinsics.areEqual(this.affiliationType, AffiliationType.FL_RESIDENT.getValue()) || Intrinsics.areEqual(this.affiliationType, AffiliationType.CAL_RESIDENT.getValue()) || Intrinsics.areEqual(this.affiliationType, AffiliationType.SOCAL_RESIDENT.getValue()) || Intrinsics.areEqual(this.affiliationType, AffiliationType.NOCAL_RESIDENT.getValue()) || Intrinsics.areEqual(this.affiliationType, AffiliationType.TX_RESIDENT.getValue()) || Intrinsics.areEqual(this.affiliationType, AffiliationType.BAJA_RESIDENT.getValue()) || Intrinsics.areEqual(this.affiliationType, AffiliationType.CANADA_RESIDENT.getValue());
        }

        /* JADX INFO: renamed from: isPersonal, reason: from getter */
        public final boolean getPersonal() {
            return this.personal;
        }

        public final boolean isPremium() {
            String str = this.passName;
            return str != null && StringsKt.indexOf$default(str, "Premium", 0, false, 6, (Object) null) >= 0;
        }

        /* JADX INFO: renamed from: isRenewable, reason: from getter */
        public final boolean getRenewable() {
            return this.renewable;
        }

        public final boolean isSouthernCaliforniaResidentAnnual() {
            return StringsKt.equals("Southern California Select Annual Passport", this.passName, true);
        }

        /* JADX INFO: renamed from: isValidated, reason: from getter */
        public final boolean getValidated() {
            return this.validated;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000eJ&\u0010\u000f\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000e2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/service/model/Affiliations$Companion;", "", "<init>", "()V", "RESULT_IS_EQUALS", "", "RESULT_IS_LOWER", "byAnnualPassNameComparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation;", "byTypeComparator", "sortAffiliationsByType", "", "affiliationsList", "", "sortAffiliations", "comparator", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAffiliations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Affiliations.kt\ncom/disney/wdpro/service/model/Affiliations$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,255:1\n1#2:256\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void sortAffiliations(@Nullable List<Affiliation> affiliationsList, @Nullable Comparator<Affiliation> comparator) {
            if (affiliationsList != null) {
                Collections.sort(affiliationsList, comparator);
            }
        }

        public final void sortAffiliationsByType(@Nullable List<Affiliation> affiliationsList) {
            sortAffiliations(affiliationsList, d2.from(Affiliations.byTypeComparator).compound(Affiliations.byAnnualPassNameComparator));
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int byAnnualPassNameComparator$lambda$0(Affiliation affiliation, Affiliation affiliation2) {
        try {
            String affiliationType = affiliation.getAffiliationType();
            Intrinsics.checkNotNull(affiliationType);
            Affiliation.AffiliationType affiliationTypeValueOf = Affiliation.AffiliationType.valueOf(affiliationType);
            String affiliationType2 = affiliation2.getAffiliationType();
            Intrinsics.checkNotNull(affiliationType2);
            Affiliation.AffiliationType affiliationTypeValueOf2 = Affiliation.AffiliationType.valueOf(affiliationType2);
            Affiliation.AffiliationType affiliationType3 = Affiliation.AffiliationType.PASSHOLDER;
            if (affiliationTypeValueOf == affiliationType3 && affiliationTypeValueOf2 == affiliationType3) {
                String passName = affiliation.getPassName();
                Intrinsics.checkNotNull(passName);
                String passName2 = affiliation2.getPassName();
                Intrinsics.checkNotNull(passName2);
                return StringsKt.compareTo(passName, passName2, true);
            }
            return 0;
        } catch (IllegalArgumentException unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int byTypeComparator$lambda$0(Affiliation affiliation, Affiliation affiliation2) {
        try {
            String affiliationType = affiliation.getAffiliationType();
            Intrinsics.checkNotNull(affiliationType);
            Affiliation.AffiliationType affiliationTypeValueOf = Affiliation.AffiliationType.valueOf(affiliationType);
            String affiliationType2 = affiliation2.getAffiliationType();
            Intrinsics.checkNotNull(affiliationType2);
            return com.google.common.primitives.g.f(affiliationTypeValueOf.ordinal(), Affiliation.AffiliationType.valueOf(affiliationType2).ordinal());
        } catch (IllegalArgumentException unused) {
            return -1;
        }
    }

    @NotNull
    public final List<Affiliation> getAffiliationsByType(@NotNull Affiliation.AffiliationType affiliationType) {
        Intrinsics.checkNotNullParameter(affiliationType, "affiliationType");
        List<Affiliation> list = this.mAffiliationsList;
        Intrinsics.checkNotNull(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(affiliationType.getValue(), ((Affiliation) obj).getAffiliationType())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<Affiliation> getAffiliationsList() {
        List<Affiliation> list = this.mAffiliationsList;
        return list == null ? CollectionsKt.emptyList() : list;
    }
}
