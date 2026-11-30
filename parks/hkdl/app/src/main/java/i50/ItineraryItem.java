package i50;

import com.disney.wdpro.service.utils.Constants;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i50.p, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\"\u0017RJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0017\u0010\u0010\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0004R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0004R$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0004\"\u0004\b\u001a\u0010\u001bR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010%\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010)\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010\u001d\u001a\u0004\b*\u0010\u001eR\u0019\u0010+\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b+\u0010\u001d\u001a\u0004\b,\u0010\u001eR\u0019\u0010.\u001a\u0004\u0018\u00010-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u00102\u001a\u0004\u0018\u00010-8\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00101R$\u00104\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010/\u001a\u0004\b5\u00101\"\u0004\b6\u00107R\u001f\u00109\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R$\u0010>\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0019\u0010D\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0019\u0010H\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bH\u0010\u000e\u001a\u0004\bI\u0010\u0004R\u0019\u0010K\u001a\u0004\u0018\u00010J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0019\u0010O\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bO\u0010\u001d\u001a\u0004\bP\u0010\u001eR\u0019\u0010Q\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bQ\u0010\u001d\u001a\u0004\bR\u0010\u001eR\u0019\u0010S\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bS\u0010\u001d\u001a\u0004\bS\u0010\u001eR\u0019\u0010T\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bT\u0010\u001d\u001a\u0004\bU\u0010\u001eR\u0019\u0010W\u001a\u0004\u0018\u00010V8\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0019\u0010[\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b[\u0010\u000e\u001a\u0004\b\\\u0010\u0004R%\u0010^\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010]8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u0019\u0010b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bb\u0010\u001d\u001a\u0004\bb\u0010\u001eR\u0019\u0010c\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bc\u0010\u001d\u001a\u0004\bd\u0010\u001eR\u0019\u0010e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\be\u0010\u000e\u001a\u0004\bf\u0010\u0004R\u0019\u0010h\u001a\u0004\u0018\u00010g8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u0019\u0010l\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bl\u0010\u001d\u001a\u0004\bl\u0010\u001eR\u0019\u0010m\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bm\u0010\u001d\u001a\u0004\bn\u0010\u001eR\u0019\u0010o\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bo\u0010\u001d\u001a\u0004\bp\u0010\u001eR$\u0010q\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010\u000e\u001a\u0004\br\u0010\u0004\"\u0004\bs\u0010\u001bR$\u0010u\u001a\u0004\u0018\u00010t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR.\u0010|\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010{8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001f\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0006¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001f\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0006¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001¨\u0006\u008c\u0001"}, d2 = {"Li50/p;", "Ljava/io/Serializable;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "id", "Ljava/lang/String;", "getId", "isExistingPlanItem", "Z", "f", "()Z", "sourceId", "getSourceId", "experienceId", "a", "experienceName", "getExperienceName", "setExperienceName", "(Ljava/lang/String;)V", "isFamilyAndFriendsPlan", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Li50/p$b;", "itemType", "Li50/p$b;", "b", "()Li50/p$b;", "Li50/p$a;", "itemSubType", "Li50/p$a;", "getItemSubType", "()Li50/p$a;", "multipleParks", "getMultipleParks", "multipleExperiences", "getMultipleExperiences", "Li50/e;", "arrivalTimeRange", "Li50/e;", "getArrivalTimeRange", "()Li50/e;", "experienceTimeRange", "getExperienceTimeRange", "validDateRange", "getValidDateRange", "setValidDateRange", "(Li50/e;)V", "", "guestIds", "[Ljava/lang/String;", "getGuestIds", "()[Ljava/lang/String;", "Li50/a0;", "resort", "Li50/a0;", "getResort", "()Li50/a0;", "setResort", "(Li50/a0;)V", "waitTime", "Ljava/lang/Integer;", "getWaitTime", "()Ljava/lang/Integer;", "forecastedWaitTime", "getForecastedWaitTime", "Li50/t;", "nextAvailEA", "Li50/t;", "getNextAvailEA", "()Li50/t;", "multipleQueuesOpen", "getMultipleQueuesOpen", "multipleQueuesUpcoming", "c", "isCheckInEnabled", "hasCheckedIn", "getHasCheckedIn", "Li50/i0;", "whyThis", "Li50/i0;", "getWhyThis", "()Li50/i0;", "startingAtPrice", "getStartingAtPrice", "", "partyMix", "Ljava/util/Map;", "getPartyMix", "()Ljava/util/Map;", "isBookable", "hasAvailability", "getHasAvailability", "urlFriendlyId", "getUrlFriendlyId", "", "score", "Ljava/lang/Double;", "getScore", "()Ljava/lang/Double;", "isSwappable", "canRedeem", "getCanRedeem", "canModify", "getCanModify", "link", "getLink", "setLink", "Li50/p$c;", "slot", "Li50/p$c;", "getSlot", "()Li50/p$c;", "setSlot", "(Li50/p$c;)V", "", "parks", "Ljava/util/List;", "getParks", "()Ljava/util/List;", "setParks", "(Ljava/util/List;)V", "Li50/q;", "vqPosition", "Li50/q;", "e", "()Li50/q;", "Li50/z;", VirtualQueueConstants.QUEUE_PARAM, "Li50/z;", "d", "()Li50/z;", "recommender-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ItineraryItem implements Serializable {
    private final e arrivalTimeRange;
    private final Boolean canModify;
    private final Boolean canRedeem;
    private final String experienceId;
    private String experienceName;
    private final e experienceTimeRange;
    private final String forecastedWaitTime;
    private final String[] guestIds;
    private final Boolean hasAvailability;
    private final Boolean hasCheckedIn;
    private final String id;
    private final Boolean isBookable;
    private final Boolean isCheckInEnabled;
    private final boolean isExistingPlanItem;
    private final Boolean isFamilyAndFriendsPlan;
    private final Boolean isSwappable;
    private final a itemSubType;
    private final b itemType;
    private String link;
    private final Boolean multipleExperiences;
    private final Boolean multipleParks;
    private final Boolean multipleQueuesOpen;
    private final Boolean multipleQueuesUpcoming;
    private final NextAvailEAExperience nextAvailEA;
    private List<String> parks;
    private final Map<String, Integer> partyMix;
    private a0 resort;
    private final Double score;
    private c slot;
    private final String sourceId;
    private final String startingAtPrice;
    private final String urlFriendlyId;
    private e validDateRange;
    private final Integer waitTime;
    private final i0 whyThis;

    /* JADX INFO: renamed from: i50.p$a */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Li50/p$a;", "Ljava/io/Serializable;", "", "", Constants.VALUE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "DAS", "AGSR", "AGR", "ADR", "NOI", "RDS", "LRT", "GNI", "FDS", "RHB", "recommender-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a implements Serializable {
        DAS("DAS"),
        AGSR("AGSR"),
        AGR("AGR"),
        ADR("ADR"),
        NOI("NOI"),
        RDS("RDS"),
        LRT("LRT"),
        GNI("GNI"),
        FDS("FDS"),
        RHB("RHB");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        a(String str) {
            this.value = str;
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: i50.p$b */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b$\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u0006'"}, d2 = {"Li50/p$b;", "Ljava/io/Serializable;", "", "", Constants.VALUE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "NON_STANDARD", "TSR", "TSR_R", "EEC", "EEC_R", "NBI", "QSR", "NDRE", "MO", "MOR", "WUDP", "VQ", "VQR", "EA", "EA_R", "FLEX_EA", "STANDBY", "PP", "RESORT", "AUDIO_TOUR", "PERSONAL_SCHEDULE", "DINE_PACKAGE", "RA", "RECOMMENDED_ACTIVITIES", "GENIE_REMINDER", "BUNDLE_BANNER", "BUNDLE_BANNER_PRE_ARRIVAL", "PREMIER_PASS_BANNER", "RHB", "recommender-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b implements Serializable {
        NON_STANDARD("NON_STANDARD"),
        TSR("TSR"),
        TSR_R("TSR_R"),
        EEC("EEC"),
        EEC_R("EEC_R"),
        NBI("NBI"),
        QSR("QSR"),
        NDRE("NDRE"),
        MO("MO"),
        MOR("MOR"),
        WUDP("WUDP"),
        VQ("VQ"),
        VQR("VQR"),
        EA("EA"),
        EA_R("EA_R"),
        FLEX_EA("FLEX_EA"),
        STANDBY("STANDBY"),
        PP("PP"),
        RESORT("RESORT"),
        AUDIO_TOUR("AUDIO_TOUR"),
        PERSONAL_SCHEDULE("PERSONAL_SCHEDULE"),
        DINE_PACKAGE("DINE_PACKAGE"),
        RA("RA"),
        RECOMMENDED_ACTIVITIES("RECOMMENDED_ACTIVITIES"),
        GENIE_REMINDER("GENIE_REMINDER"),
        BUNDLE_BANNER("BUNDLE_BANNER"),
        BUNDLE_BANNER_PRE_ARRIVAL("BUNDLE_BANNER_PRE_ARRIVAL"),
        PREMIER_PASS_BANNER("PREMIER_PASS_BANNER"),
        RHB("RHB");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        b(String str) {
            this.value = str;
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: i50.p$c */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Li50/p$c;", "Ljava/io/Serializable;", "", "<init>", "(Ljava/lang/String;I)V", "DAILY", "FROM_OPEN", "TO_CLOSE", "OTHER", "recommender-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum c implements Serializable {
        DAILY,
        FROM_OPEN,
        TO_CLOSE,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getItemType() {
        return this.itemType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getMultipleQueuesUpcoming() {
        return this.multipleQueuesUpcoming;
    }

    public final z d() {
        return null;
    }

    public final q e() {
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItineraryItem)) {
            return false;
        }
        ItineraryItem itineraryItem = (ItineraryItem) other;
        return Intrinsics.areEqual(this.id, itineraryItem.id) && this.isExistingPlanItem == itineraryItem.isExistingPlanItem && Intrinsics.areEqual(this.sourceId, itineraryItem.sourceId) && Intrinsics.areEqual(this.experienceId, itineraryItem.experienceId) && Intrinsics.areEqual(this.experienceName, itineraryItem.experienceName) && Intrinsics.areEqual(this.isFamilyAndFriendsPlan, itineraryItem.isFamilyAndFriendsPlan) && this.itemType == itineraryItem.itemType && this.itemSubType == itineraryItem.itemSubType && Intrinsics.areEqual(this.multipleParks, itineraryItem.multipleParks) && Intrinsics.areEqual(this.multipleExperiences, itineraryItem.multipleExperiences) && Intrinsics.areEqual(this.arrivalTimeRange, itineraryItem.arrivalTimeRange) && Intrinsics.areEqual(this.experienceTimeRange, itineraryItem.experienceTimeRange) && Intrinsics.areEqual(this.validDateRange, itineraryItem.validDateRange) && Intrinsics.areEqual(this.guestIds, itineraryItem.guestIds) && Intrinsics.areEqual(this.resort, itineraryItem.resort) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.waitTime, itineraryItem.waitTime) && Intrinsics.areEqual(this.forecastedWaitTime, itineraryItem.forecastedWaitTime) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.nextAvailEA, itineraryItem.nextAvailEA) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.multipleQueuesOpen, itineraryItem.multipleQueuesOpen) && Intrinsics.areEqual(this.multipleQueuesUpcoming, itineraryItem.multipleQueuesUpcoming) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.isCheckInEnabled, itineraryItem.isCheckInEnabled) && Intrinsics.areEqual(this.hasCheckedIn, itineraryItem.hasCheckedIn) && this.whyThis == itineraryItem.whyThis && Intrinsics.areEqual(this.startingAtPrice, itineraryItem.startingAtPrice) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.partyMix, itineraryItem.partyMix) && Intrinsics.areEqual(this.isBookable, itineraryItem.isBookable) && Intrinsics.areEqual(this.hasAvailability, itineraryItem.hasAvailability) && Intrinsics.areEqual(this.urlFriendlyId, itineraryItem.urlFriendlyId) && Intrinsics.areEqual(this.score, itineraryItem.score) && Intrinsics.areEqual(this.isSwappable, itineraryItem.isSwappable) && Intrinsics.areEqual(this.canRedeem, itineraryItem.canRedeem) && Intrinsics.areEqual(this.canModify, itineraryItem.canModify) && Intrinsics.areEqual(this.link, itineraryItem.link) && this.slot == itineraryItem.slot && Intrinsics.areEqual(this.parks, itineraryItem.parks);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsExistingPlanItem() {
        return this.isExistingPlanItem;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + Boolean.hashCode(this.isExistingPlanItem)) * 31;
        String str = this.sourceId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.experienceId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.experienceName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isFamilyAndFriendsPlan;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        b bVar = this.itemType;
        int iHashCode6 = (iHashCode5 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        a aVar = this.itemSubType;
        int iHashCode7 = (iHashCode6 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        Boolean bool2 = this.multipleParks;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.multipleExperiences;
        int iHashCode9 = (((((((iHashCode8 + (bool3 == null ? 0 : bool3.hashCode())) * 31) + 0) * 31) + 0) * 31) + 0) * 31;
        String[] strArr = this.guestIds;
        int iHashCode10 = (((iHashCode9 + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31) + 0) * 29791;
        Integer num = this.waitTime;
        int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.forecastedWaitTime;
        int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 961;
        NextAvailEAExperience nextAvailEAExperience = this.nextAvailEA;
        int iHashCode13 = (iHashCode12 + (nextAvailEAExperience == null ? 0 : nextAvailEAExperience.hashCode())) * 961;
        Boolean bool4 = this.multipleQueuesOpen;
        int iHashCode14 = (iHashCode13 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.multipleQueuesUpcoming;
        int iHashCode15 = (iHashCode14 + (bool5 == null ? 0 : bool5.hashCode())) * 923521;
        Boolean bool6 = this.isCheckInEnabled;
        int iHashCode16 = (iHashCode15 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.hasCheckedIn;
        int iHashCode17 = (iHashCode16 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        i0 i0Var = this.whyThis;
        int iHashCode18 = (iHashCode17 + (i0Var == null ? 0 : i0Var.hashCode())) * 31;
        String str5 = this.startingAtPrice;
        int iHashCode19 = (iHashCode18 + (str5 == null ? 0 : str5.hashCode())) * 961;
        Map<String, Integer> map = this.partyMix;
        int iHashCode20 = (iHashCode19 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool8 = this.isBookable;
        int iHashCode21 = (iHashCode20 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Boolean bool9 = this.hasAvailability;
        int iHashCode22 = (iHashCode21 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        String str6 = this.urlFriendlyId;
        int iHashCode23 = (iHashCode22 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d = this.score;
        int iHashCode24 = (iHashCode23 + (d == null ? 0 : d.hashCode())) * 31;
        Boolean bool10 = this.isSwappable;
        int iHashCode25 = (iHashCode24 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        Boolean bool11 = this.canRedeem;
        int iHashCode26 = (iHashCode25 + (bool11 == null ? 0 : bool11.hashCode())) * 31;
        Boolean bool12 = this.canModify;
        int iHashCode27 = (iHashCode26 + (bool12 == null ? 0 : bool12.hashCode())) * 31;
        String str7 = this.link;
        int iHashCode28 = (iHashCode27 + (str7 == null ? 0 : str7.hashCode())) * 31;
        c cVar = this.slot;
        int iHashCode29 = (iHashCode28 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        List<String> list = this.parks;
        return iHashCode29 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ItineraryItem(id=" + this.id + ", isExistingPlanItem=" + this.isExistingPlanItem + ", sourceId=" + this.sourceId + ", experienceId=" + this.experienceId + ", experienceName=" + this.experienceName + ", isFamilyAndFriendsPlan=" + this.isFamilyAndFriendsPlan + ", itemType=" + this.itemType + ", itemSubType=" + this.itemSubType + ", multipleParks=" + this.multipleParks + ", multipleExperiences=" + this.multipleExperiences + ", arrivalTimeRange=" + this.arrivalTimeRange + ", experienceTimeRange=" + this.experienceTimeRange + ", validDateRange=" + this.validDateRange + ", guestIds=" + Arrays.toString(this.guestIds) + ", resort=" + this.resort + ", conflict=" + ((Object) null) + ", vqPosition=" + ((Object) null) + ", waitTime=" + this.waitTime + ", forecastedWaitTime=" + this.forecastedWaitTime + ", upsell=" + ((Object) null) + ", nextAvailEA=" + this.nextAvailEA + ", queue=" + ((Object) null) + ", multipleQueuesOpen=" + this.multipleQueuesOpen + ", multipleQueuesUpcoming=" + this.multipleQueuesUpcoming + ", noteDetails=" + ((Object) null) + ", dineWalkUp=" + ((Object) null) + ", mobileOrder=" + ((Object) null) + ", isCheckInEnabled=" + this.isCheckInEnabled + ", hasCheckedIn=" + this.hasCheckedIn + ", whyThis=" + this.whyThis + ", startingAtPrice=" + this.startingAtPrice + ", parkPassTicketCount=" + ((Object) null) + ", partyMix=" + this.partyMix + ", isBookable=" + this.isBookable + ", hasAvailability=" + this.hasAvailability + ", urlFriendlyId=" + this.urlFriendlyId + ", score=" + this.score + ", isSwappable=" + this.isSwappable + ", canRedeem=" + this.canRedeem + ", canModify=" + this.canModify + ", link=" + this.link + ", slot=" + this.slot + ", parks=" + this.parks + ")";
    }
}
