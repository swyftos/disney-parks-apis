package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\bA\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 }2\u00020\u0001:\u0002|}B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001c\u00107\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001c\u0010:\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001c\u0010=\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001c\u0010@\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\tR\u001c\u0010C\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0007\"\u0004\bE\u0010\tR\u001c\u0010F\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0007\"\u0004\bH\u0010\tR\u001c\u0010I\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0007\"\u0004\bK\u0010\tR\u001c\u0010L\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0007\"\u0004\bN\u0010\tR\u001c\u0010O\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0007\"\u0004\bQ\u0010\tR\u001c\u0010R\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0007\"\u0004\bT\u0010\tR\u001c\u0010U\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0007\"\u0004\bW\u0010\tR\u001c\u0010X\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0007\"\u0004\bZ\u0010\tR\u001c\u0010[\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0007\"\u0004\b]\u0010\tR\u001c\u0010^\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0007\"\u0004\b`\u0010\tR\u001c\u0010a\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0007\"\u0004\bc\u0010\tR\u001c\u0010d\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0007\"\u0004\bf\u0010\tR\u001c\u0010g\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0007\"\u0004\bi\u0010\tR\u001c\u0010j\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u0007\"\u0004\bl\u0010\tR\u001c\u0010m\u001a\u0004\u0018\u00010nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u001c\u0010s\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\u0007\"\u0004\bu\u0010\tR\u001c\u0010v\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010\u0007\"\u0004\bx\u0010\tR\u001c\u0010y\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010\u0007\"\u0004\b{\u0010\t¨\u0006~"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/SelectQueueData;", "", "<init>", "()V", "admittingGroup", "", "getAdmittingGroup", "()Ljava/lang/String;", "setAdmittingGroup", "(Ljava/lang/String;)V", "admittingGroupBlank", "getAdmittingGroupBlank", "setAdmittingGroupBlank", "admittingGroupRange", "getAdmittingGroupRange", "setAdmittingGroupRange", "admittingGroups", "getAdmittingGroups", "setAdmittingGroups", "admittingGroupSingle", "getAdmittingGroupSingle", "setAdmittingGroupSingle", "downtimeBoarding", "getDowntimeBoarding", "setDowntimeBoarding", "enableLocationCta", "getEnableLocationCta", "setEnableLocationCta", "enableLocationDetail", "getEnableLocationDetail", "setEnableLocationDetail", "guestMustBeAccessibility", "getGuestMustBeAccessibility", "setGuestMustBeAccessibility", "heightRestrictions", "getHeightRestrictions", "setHeightRestrictions", "howToEnterDetail", "getHowToEnterDetail", "setHowToEnterDetail", "howToEnterTitle", "getHowToEnterTitle", "setHowToEnterTitle", "icons", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/SelectQueueData$QueueIcons;", "getIcons", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/SelectQueueData$QueueIcons;", "setIcons", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/SelectQueueData$QueueIcons;)V", "importantAccessibility", "getImportantAccessibility", "setImportantAccessibility", "inchesAccessibility", "getInchesAccessibility", "setInchesAccessibility", "inchesToReplaceAccessibility", "getInchesToReplaceAccessibility", "setInchesToReplaceAccessibility", "joinCta", "getJoinCta", "setJoinCta", "loading", "getLoading", "setLoading", "myStatusCta", "getMyStatusCta", "setMyStatusCta", "nextQueueAlert", "getNextQueueAlert", "setNextQueueAlert", "nextQueueAlertOpensAt", "getNextQueueAlertOpensAt", "setNextQueueAlertOpensAt", "nextQueueOpens", "getNextQueueOpens", "setNextQueueOpens", "noLocationDetail", "getNoLocationDetail", "setNoLocationDetail", "noQueuesDetail", "getNoQueuesDetail", "setNoQueuesDetail", "noQueuesTitle", "getNoQueuesTitle", "setNoQueuesTitle", "notInRegionDetail", "getNotInRegionDetail", "setNotInRegionDetail", "parkTabAccessibilityAndroid", "getParkTabAccessibilityAndroid", "setParkTabAccessibilityAndroid", "parkTabSelectedAccessibilityAndroid", "getParkTabSelectedAccessibilityAndroid", "setParkTabSelectedAccessibilityAndroid", "partyCreationCta", "getPartyCreationCta", "setPartyCreationCta", "projectedWait", "getProjectedWait", "setProjectedWait", "projectedWaitRange", "getProjectedWaitRange", "setProjectedWaitRange", "projectedWaitSingle", "getProjectedWaitSingle", "setProjectedWaitSingle", "queueUnavailableMessage", "getQueueUnavailableMessage", "setQueueUnavailableMessage", "thumbUrlData", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;", "getThumbUrlData", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;", "setThumbUrlData", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;)V", "selectQueueClosedForTheDay", "getSelectQueueClosedForTheDay", "setSelectQueueClosedForTheDay", "title", "getTitle", "setTitle", "nonOperationalMessage", "getNonOperationalMessage", "setNonOperationalMessage", "QueueIcons", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class SelectQueueData {

    @NotNull
    public static final String KEY = "selectQueue";

    @NotNull
    public static final String THUMB_URL_KEY = "thumbUrl";

    @Nullable
    private String admittingGroup;

    @Nullable
    private String admittingGroupBlank;

    @Nullable
    private String admittingGroupRange;

    @Nullable
    private String admittingGroupSingle;

    @Nullable
    private String admittingGroups;

    @Nullable
    private String downtimeBoarding;

    @Nullable
    private String enableLocationCta;

    @Nullable
    private String enableLocationDetail;

    @Nullable
    private String guestMustBeAccessibility;

    @Nullable
    private String heightRestrictions;

    @Nullable
    private String howToEnterDetail;

    @Nullable
    private String howToEnterTitle;

    @NotNull
    private QueueIcons icons = new QueueIcons();

    @Nullable
    private String importantAccessibility;

    @Nullable
    private String inchesAccessibility;

    @Nullable
    private String inchesToReplaceAccessibility;

    @Nullable
    private String joinCta;

    @Nullable
    private String loading;

    @Nullable
    private String myStatusCta;

    @Nullable
    private String nextQueueAlert;

    @Nullable
    private String nextQueueAlertOpensAt;

    @Nullable
    private String nextQueueOpens;

    @Nullable
    private String noLocationDetail;

    @Nullable
    private String noQueuesDetail;

    @Nullable
    private String noQueuesTitle;

    @Nullable
    private String nonOperationalMessage;

    @Nullable
    private String notInRegionDetail;

    @Nullable
    private String parkTabAccessibilityAndroid;

    @Nullable
    private String parkTabSelectedAccessibilityAndroid;

    @Nullable
    private String partyCreationCta;

    @Nullable
    private String projectedWait;

    @Nullable
    private String projectedWaitRange;

    @Nullable
    private String projectedWaitSingle;

    @Nullable
    private String queueUnavailableMessage;

    @Nullable
    private String selectQueueClosedForTheDay;

    @Nullable
    private ImageUrlData thumbUrlData;

    @Nullable
    private String title;
    public static final int $stable = 8;

    @JsonIgnoreProperties(ignoreUnknown = true)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/SelectQueueData$QueueIcons;", "", "<init>", "()V", "enableLocationIcon", "", "getEnableLocationIcon", "()Ljava/lang/String;", "setEnableLocationIcon", "(Ljava/lang/String;)V", "notInRegionIcon", "getNotInRegionIcon", "setNotInRegionIcon", "queueUnavailableIcon", "getQueueUnavailableIcon", "setQueueUnavailableIcon", "thumbIcon", "getThumbIcon", "setThumbIcon", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
    public static final class QueueIcons {
        public static final int $stable = 8;

        @Nullable
        private String enableLocationIcon;

        @Nullable
        private String notInRegionIcon;

        @Nullable
        private String queueUnavailableIcon;

        @Nullable
        private String thumbIcon;

        @Nullable
        public final String getEnableLocationIcon() {
            return this.enableLocationIcon;
        }

        @Nullable
        public final String getNotInRegionIcon() {
            return this.notInRegionIcon;
        }

        @Nullable
        public final String getQueueUnavailableIcon() {
            return this.queueUnavailableIcon;
        }

        @Nullable
        public final String getThumbIcon() {
            return this.thumbIcon;
        }

        public final void setEnableLocationIcon(@Nullable String str) {
            this.enableLocationIcon = str;
        }

        public final void setNotInRegionIcon(@Nullable String str) {
            this.notInRegionIcon = str;
        }

        public final void setQueueUnavailableIcon(@Nullable String str) {
            this.queueUnavailableIcon = str;
        }

        public final void setThumbIcon(@Nullable String str) {
            this.thumbIcon = str;
        }
    }

    @Nullable
    public final String getAdmittingGroup() {
        return this.admittingGroup;
    }

    @Nullable
    public final String getAdmittingGroupBlank() {
        return this.admittingGroupBlank;
    }

    @Nullable
    public final String getAdmittingGroupRange() {
        return this.admittingGroupRange;
    }

    @Nullable
    public final String getAdmittingGroupSingle() {
        return this.admittingGroupSingle;
    }

    @Nullable
    public final String getAdmittingGroups() {
        return this.admittingGroups;
    }

    @Nullable
    public final String getDowntimeBoarding() {
        return this.downtimeBoarding;
    }

    @Nullable
    public final String getEnableLocationCta() {
        return this.enableLocationCta;
    }

    @Nullable
    public final String getEnableLocationDetail() {
        return this.enableLocationDetail;
    }

    @Nullable
    public final String getGuestMustBeAccessibility() {
        return this.guestMustBeAccessibility;
    }

    @Nullable
    public final String getHeightRestrictions() {
        return this.heightRestrictions;
    }

    @Nullable
    public final String getHowToEnterDetail() {
        return this.howToEnterDetail;
    }

    @Nullable
    public final String getHowToEnterTitle() {
        return this.howToEnterTitle;
    }

    @NotNull
    public final QueueIcons getIcons() {
        return this.icons;
    }

    @Nullable
    public final String getImportantAccessibility() {
        return this.importantAccessibility;
    }

    @Nullable
    public final String getInchesAccessibility() {
        return this.inchesAccessibility;
    }

    @Nullable
    public final String getInchesToReplaceAccessibility() {
        return this.inchesToReplaceAccessibility;
    }

    @Nullable
    public final String getJoinCta() {
        return this.joinCta;
    }

    @Nullable
    public final String getLoading() {
        return this.loading;
    }

    @Nullable
    public final String getMyStatusCta() {
        return this.myStatusCta;
    }

    @Nullable
    public final String getNextQueueAlert() {
        return this.nextQueueAlert;
    }

    @Nullable
    public final String getNextQueueAlertOpensAt() {
        return this.nextQueueAlertOpensAt;
    }

    @Nullable
    public final String getNextQueueOpens() {
        return this.nextQueueOpens;
    }

    @Nullable
    public final String getNoLocationDetail() {
        return this.noLocationDetail;
    }

    @Nullable
    public final String getNoQueuesDetail() {
        return this.noQueuesDetail;
    }

    @Nullable
    public final String getNoQueuesTitle() {
        return this.noQueuesTitle;
    }

    @Nullable
    public final String getNonOperationalMessage() {
        return this.nonOperationalMessage;
    }

    @Nullable
    public final String getNotInRegionDetail() {
        return this.notInRegionDetail;
    }

    @Nullable
    public final String getParkTabAccessibilityAndroid() {
        return this.parkTabAccessibilityAndroid;
    }

    @Nullable
    public final String getParkTabSelectedAccessibilityAndroid() {
        return this.parkTabSelectedAccessibilityAndroid;
    }

    @Nullable
    public final String getPartyCreationCta() {
        return this.partyCreationCta;
    }

    @Nullable
    public final String getProjectedWait() {
        return this.projectedWait;
    }

    @Nullable
    public final String getProjectedWaitRange() {
        return this.projectedWaitRange;
    }

    @Nullable
    public final String getProjectedWaitSingle() {
        return this.projectedWaitSingle;
    }

    @Nullable
    public final String getQueueUnavailableMessage() {
        return this.queueUnavailableMessage;
    }

    @Nullable
    public final String getSelectQueueClosedForTheDay() {
        return this.selectQueueClosedForTheDay;
    }

    @Nullable
    public final ImageUrlData getThumbUrlData() {
        return this.thumbUrlData;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final void setAdmittingGroup(@Nullable String str) {
        this.admittingGroup = str;
    }

    public final void setAdmittingGroupBlank(@Nullable String str) {
        this.admittingGroupBlank = str;
    }

    public final void setAdmittingGroupRange(@Nullable String str) {
        this.admittingGroupRange = str;
    }

    public final void setAdmittingGroupSingle(@Nullable String str) {
        this.admittingGroupSingle = str;
    }

    public final void setAdmittingGroups(@Nullable String str) {
        this.admittingGroups = str;
    }

    public final void setDowntimeBoarding(@Nullable String str) {
        this.downtimeBoarding = str;
    }

    public final void setEnableLocationCta(@Nullable String str) {
        this.enableLocationCta = str;
    }

    public final void setEnableLocationDetail(@Nullable String str) {
        this.enableLocationDetail = str;
    }

    public final void setGuestMustBeAccessibility(@Nullable String str) {
        this.guestMustBeAccessibility = str;
    }

    public final void setHeightRestrictions(@Nullable String str) {
        this.heightRestrictions = str;
    }

    public final void setHowToEnterDetail(@Nullable String str) {
        this.howToEnterDetail = str;
    }

    public final void setHowToEnterTitle(@Nullable String str) {
        this.howToEnterTitle = str;
    }

    public final void setIcons(@NotNull QueueIcons queueIcons) {
        Intrinsics.checkNotNullParameter(queueIcons, "<set-?>");
        this.icons = queueIcons;
    }

    public final void setImportantAccessibility(@Nullable String str) {
        this.importantAccessibility = str;
    }

    public final void setInchesAccessibility(@Nullable String str) {
        this.inchesAccessibility = str;
    }

    public final void setInchesToReplaceAccessibility(@Nullable String str) {
        this.inchesToReplaceAccessibility = str;
    }

    public final void setJoinCta(@Nullable String str) {
        this.joinCta = str;
    }

    public final void setLoading(@Nullable String str) {
        this.loading = str;
    }

    public final void setMyStatusCta(@Nullable String str) {
        this.myStatusCta = str;
    }

    public final void setNextQueueAlert(@Nullable String str) {
        this.nextQueueAlert = str;
    }

    public final void setNextQueueAlertOpensAt(@Nullable String str) {
        this.nextQueueAlertOpensAt = str;
    }

    public final void setNextQueueOpens(@Nullable String str) {
        this.nextQueueOpens = str;
    }

    public final void setNoLocationDetail(@Nullable String str) {
        this.noLocationDetail = str;
    }

    public final void setNoQueuesDetail(@Nullable String str) {
        this.noQueuesDetail = str;
    }

    public final void setNoQueuesTitle(@Nullable String str) {
        this.noQueuesTitle = str;
    }

    public final void setNonOperationalMessage(@Nullable String str) {
        this.nonOperationalMessage = str;
    }

    public final void setNotInRegionDetail(@Nullable String str) {
        this.notInRegionDetail = str;
    }

    public final void setParkTabAccessibilityAndroid(@Nullable String str) {
        this.parkTabAccessibilityAndroid = str;
    }

    public final void setParkTabSelectedAccessibilityAndroid(@Nullable String str) {
        this.parkTabSelectedAccessibilityAndroid = str;
    }

    public final void setPartyCreationCta(@Nullable String str) {
        this.partyCreationCta = str;
    }

    public final void setProjectedWait(@Nullable String str) {
        this.projectedWait = str;
    }

    public final void setProjectedWaitRange(@Nullable String str) {
        this.projectedWaitRange = str;
    }

    public final void setProjectedWaitSingle(@Nullable String str) {
        this.projectedWaitSingle = str;
    }

    public final void setQueueUnavailableMessage(@Nullable String str) {
        this.queueUnavailableMessage = str;
    }

    public final void setSelectQueueClosedForTheDay(@Nullable String str) {
        this.selectQueueClosedForTheDay = str;
    }

    public final void setThumbUrlData(@Nullable ImageUrlData imageUrlData) {
        this.thumbUrlData = imageUrlData;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }
}
