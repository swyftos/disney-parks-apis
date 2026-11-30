package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b>\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u0084\u00012\u00020\u0001:\u0004\u0083\u0001\u0084\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001c\u00107\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001c\u0010:\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001c\u0010=\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001c\u0010@\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\tR\"\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001a\u0010I\u001a\u00020JX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010F\"\u0004\bQ\u0010HR\u0013\u0010R\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0007R\u0013\u0010T\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\u0007R\u0013\u0010V\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bW\u0010\u0007R\u001c\u0010X\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0007\"\u0004\bZ\u0010\tR\u001c\u0010[\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0007\"\u0004\b]\u0010\tR\u001c\u0010^\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0007\"\u0004\b`\u0010\tR\u001c\u0010a\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0007\"\u0004\bc\u0010\tR\u001c\u0010d\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0007\"\u0004\bf\u0010\tR\"\u0010g\u001a\n\u0012\u0004\u0012\u00020h\u0018\u00010DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010F\"\u0004\bj\u0010HR\u001c\u0010k\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010\u0007\"\u0004\bm\u0010\tR\u001c\u0010n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010\u0007\"\u0004\bp\u0010\tR\u001c\u0010q\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010\u0007\"\u0004\bs\u0010\tR\u001c\u0010t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010\u0007\"\u0004\bv\u0010\tR\u001c\u0010w\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010\u0007\"\u0004\by\u0010\tR\u001c\u0010z\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010\u0007\"\u0004\b|\u0010\tR\u001f\u0010}\u001a\u0004\u0018\u00010~X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0085\u0001"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/PositionData;", "", "<init>", "()V", "admittingGroup", "", "getAdmittingGroup", "()Ljava/lang/String;", "setAdmittingGroup", "(Ljava/lang/String;)V", "admittingGroupBlank", "getAdmittingGroupBlank", "setAdmittingGroupBlank", "admittingGroupRange", "getAdmittingGroupRange", "setAdmittingGroupRange", "admittingGroups", "getAdmittingGroups", "setAdmittingGroups", "admittingGroupSingle", "getAdmittingGroupSingle", "setAdmittingGroupSingle", "anonymousNumberOfGuests", "getAnonymousNumberOfGuests", "setAnonymousNumberOfGuests", "backupGroup", "getBackupGroup", "setBackupGroup", "backupGroupStatus", "getBackupGroupStatus", "setBackupGroupStatus", "descriptionAccessibility", "getDescriptionAccessibility", "setDescriptionAccessibility", "downtimeAlert", "getDowntimeAlert", "setDowntimeAlert", "downtimeBoarding", "getDowntimeBoarding", "setDowntimeBoarding", "estimatedWaitRange", "getEstimatedWaitRange", "setEstimatedWaitRange", "estimatedWaitSingle", "getEstimatedWaitSingle", "setEstimatedWaitSingle", "experienceAccessibility", "getExperienceAccessibility", "setExperienceAccessibility", "experienceWithParkAccessibility", "getExperienceWithParkAccessibility", "setExperienceWithParkAccessibility", "expired", "getExpired", "setExpired", "fullName", "getFullName", "setFullName", "getDirectionsCta", "getGetDirectionsCta", "setGetDirectionsCta", "group", "getGroup", "setGroup", "guestAccessibility", "getGuestAccessibility", "setGuestAccessibility", PositionData.HUMOR_ANIM_URLS_KEY, "", "getHumorAnimUrls", "()Ljava/util/List;", "setHumorAnimUrls", "(Ljava/util/List;)V", "icons", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/PositionData$PositionIcons;", "getIcons", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/PositionData$PositionIcons;", "setIcons", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/PositionData$PositionIcons;)V", PositionData.IDLE_ANIM_URLS_KEY, "getIdleAnimUrls", "setIdleAnimUrls", "infoLinkText", "getInfoLinkText", "infoLinkUrl", "getInfoLinkUrl", "pnoMessage", "getPnoMessage", "loading", "getLoading", "setLoading", "loadingFailed", "getLoadingFailed", "setLoadingFailed", "partyHeader", "getPartyHeader", "setPartyHeader", "partyHeaderCloseAccessibility", "getPartyHeaderCloseAccessibility", "setPartyHeaderCloseAccessibility", "partyHeaderOpenAccessibility", "getPartyHeaderOpenAccessibility", "setPartyHeaderOpenAccessibility", ProgressData.KEY, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ProgressData;", "getProgress", "setProgress", "redeemCta", "getRedeemCta", "setRedeemCta", "releasedGroupStatus", "getReleasedGroupStatus", "setReleasedGroupStatus", "removeGuest", "getRemoveGuest", "setRemoveGuest", "returnAnytime", "getReturnAnytime", "setReturnAnytime", "returnBy", "getReturnBy", "setReturnBy", "viewEntryCodeCta", "getViewEntryCodeCta", "setViewEntryCodeCta", "staticImageUrlData", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;", "getStaticImageUrlData", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;", "setStaticImageUrlData", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;)V", "PositionIcons", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class PositionData {
    public static final String HUMOR_ANIM_URLS_KEY = "humorAnimUrls";
    public static final String IDLE_ANIM_URLS_KEY = "idleAnimUrls";
    public static final String KEY = "position";
    public static final String STATIC_IMAGE_URL_KEY = "staticImageUrl";
    private String admittingGroup;
    private String admittingGroupBlank;
    private String admittingGroupRange;
    private String admittingGroupSingle;
    private String admittingGroups;
    private String anonymousNumberOfGuests;
    private String backupGroup;
    private String backupGroupStatus;
    private String descriptionAccessibility;
    private String downtimeAlert;
    private String downtimeBoarding;
    private String estimatedWaitRange;
    private String estimatedWaitSingle;
    private String experienceAccessibility;
    private String experienceWithParkAccessibility;
    private String expired;
    private String fullName;
    private String getDirectionsCta;
    private String group;
    private String guestAccessibility;
    private List<String> humorAnimUrls;
    private PositionIcons icons = new PositionIcons();
    private List<String> idleAnimUrls;
    private final String infoLinkText;
    private final String infoLinkUrl;
    private String loading;
    private String loadingFailed;
    private String partyHeader;
    private String partyHeaderCloseAccessibility;
    private String partyHeaderOpenAccessibility;
    private final String pnoMessage;
    private List<ProgressData> progress;
    private String redeemCta;
    private String releasedGroupStatus;
    private String removeGuest;
    private String returnAnytime;
    private String returnBy;
    private ImageUrlData staticImageUrlData;
    private String viewEntryCodeCta;
    public static final int $stable = 8;

    @JsonIgnoreProperties(ignoreUnknown = true)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/PositionData$PositionIcons;", "", "<init>", "()V", "backupGroupIcon", "", "getBackupGroupIcon", "()Ljava/lang/String;", "setBackupGroupIcon", "(Ljava/lang/String;)V", "imagePlaceholderIcon", "getImagePlaceholderIcon", "setImagePlaceholderIcon", "releasedGroupIcon", "getReleasedGroupIcon", "setReleasedGroupIcon", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
    public static final class PositionIcons {
        public static final int $stable = 8;
        private String backupGroupIcon;
        private String imagePlaceholderIcon;
        private String releasedGroupIcon;

        public final String getBackupGroupIcon() {
            return this.backupGroupIcon;
        }

        public final String getImagePlaceholderIcon() {
            return this.imagePlaceholderIcon;
        }

        public final String getReleasedGroupIcon() {
            return this.releasedGroupIcon;
        }

        public final void setBackupGroupIcon(String str) {
            this.backupGroupIcon = str;
        }

        public final void setImagePlaceholderIcon(String str) {
            this.imagePlaceholderIcon = str;
        }

        public final void setReleasedGroupIcon(String str) {
            this.releasedGroupIcon = str;
        }
    }

    public final String getAdmittingGroup() {
        return this.admittingGroup;
    }

    public final String getAdmittingGroupBlank() {
        return this.admittingGroupBlank;
    }

    public final String getAdmittingGroupRange() {
        return this.admittingGroupRange;
    }

    public final String getAdmittingGroupSingle() {
        return this.admittingGroupSingle;
    }

    public final String getAdmittingGroups() {
        return this.admittingGroups;
    }

    public final String getAnonymousNumberOfGuests() {
        return this.anonymousNumberOfGuests;
    }

    public final String getBackupGroup() {
        return this.backupGroup;
    }

    public final String getBackupGroupStatus() {
        return this.backupGroupStatus;
    }

    public final String getDescriptionAccessibility() {
        return this.descriptionAccessibility;
    }

    public final String getDowntimeAlert() {
        return this.downtimeAlert;
    }

    public final String getDowntimeBoarding() {
        return this.downtimeBoarding;
    }

    public final String getEstimatedWaitRange() {
        return this.estimatedWaitRange;
    }

    public final String getEstimatedWaitSingle() {
        return this.estimatedWaitSingle;
    }

    public final String getExperienceAccessibility() {
        return this.experienceAccessibility;
    }

    public final String getExperienceWithParkAccessibility() {
        return this.experienceWithParkAccessibility;
    }

    public final String getExpired() {
        return this.expired;
    }

    public final String getFullName() {
        return this.fullName;
    }

    public final String getGetDirectionsCta() {
        return this.getDirectionsCta;
    }

    public final String getGroup() {
        return this.group;
    }

    public final String getGuestAccessibility() {
        return this.guestAccessibility;
    }

    public final List<String> getHumorAnimUrls() {
        return this.humorAnimUrls;
    }

    public final PositionIcons getIcons() {
        return this.icons;
    }

    public final List<String> getIdleAnimUrls() {
        return this.idleAnimUrls;
    }

    public final String getInfoLinkText() {
        return this.infoLinkText;
    }

    public final String getInfoLinkUrl() {
        return this.infoLinkUrl;
    }

    public final String getLoading() {
        return this.loading;
    }

    public final String getLoadingFailed() {
        return this.loadingFailed;
    }

    public final String getPartyHeader() {
        return this.partyHeader;
    }

    public final String getPartyHeaderCloseAccessibility() {
        return this.partyHeaderCloseAccessibility;
    }

    public final String getPartyHeaderOpenAccessibility() {
        return this.partyHeaderOpenAccessibility;
    }

    public final String getPnoMessage() {
        return this.pnoMessage;
    }

    public final List<ProgressData> getProgress() {
        return this.progress;
    }

    public final String getRedeemCta() {
        return this.redeemCta;
    }

    public final String getReleasedGroupStatus() {
        return this.releasedGroupStatus;
    }

    public final String getRemoveGuest() {
        return this.removeGuest;
    }

    public final String getReturnAnytime() {
        return this.returnAnytime;
    }

    public final String getReturnBy() {
        return this.returnBy;
    }

    public final ImageUrlData getStaticImageUrlData() {
        return this.staticImageUrlData;
    }

    public final String getViewEntryCodeCta() {
        return this.viewEntryCodeCta;
    }

    public final void setAdmittingGroup(String str) {
        this.admittingGroup = str;
    }

    public final void setAdmittingGroupBlank(String str) {
        this.admittingGroupBlank = str;
    }

    public final void setAdmittingGroupRange(String str) {
        this.admittingGroupRange = str;
    }

    public final void setAdmittingGroupSingle(String str) {
        this.admittingGroupSingle = str;
    }

    public final void setAdmittingGroups(String str) {
        this.admittingGroups = str;
    }

    public final void setAnonymousNumberOfGuests(String str) {
        this.anonymousNumberOfGuests = str;
    }

    public final void setBackupGroup(String str) {
        this.backupGroup = str;
    }

    public final void setBackupGroupStatus(String str) {
        this.backupGroupStatus = str;
    }

    public final void setDescriptionAccessibility(String str) {
        this.descriptionAccessibility = str;
    }

    public final void setDowntimeAlert(String str) {
        this.downtimeAlert = str;
    }

    public final void setDowntimeBoarding(String str) {
        this.downtimeBoarding = str;
    }

    public final void setEstimatedWaitRange(String str) {
        this.estimatedWaitRange = str;
    }

    public final void setEstimatedWaitSingle(String str) {
        this.estimatedWaitSingle = str;
    }

    public final void setExperienceAccessibility(String str) {
        this.experienceAccessibility = str;
    }

    public final void setExperienceWithParkAccessibility(String str) {
        this.experienceWithParkAccessibility = str;
    }

    public final void setExpired(String str) {
        this.expired = str;
    }

    public final void setFullName(String str) {
        this.fullName = str;
    }

    public final void setGetDirectionsCta(String str) {
        this.getDirectionsCta = str;
    }

    public final void setGroup(String str) {
        this.group = str;
    }

    public final void setGuestAccessibility(String str) {
        this.guestAccessibility = str;
    }

    public final void setHumorAnimUrls(List<String> list) {
        this.humorAnimUrls = list;
    }

    public final void setIcons(PositionIcons positionIcons) {
        Intrinsics.checkNotNullParameter(positionIcons, "<set-?>");
        this.icons = positionIcons;
    }

    public final void setIdleAnimUrls(List<String> list) {
        this.idleAnimUrls = list;
    }

    public final void setLoading(String str) {
        this.loading = str;
    }

    public final void setLoadingFailed(String str) {
        this.loadingFailed = str;
    }

    public final void setPartyHeader(String str) {
        this.partyHeader = str;
    }

    public final void setPartyHeaderCloseAccessibility(String str) {
        this.partyHeaderCloseAccessibility = str;
    }

    public final void setPartyHeaderOpenAccessibility(String str) {
        this.partyHeaderOpenAccessibility = str;
    }

    public final void setProgress(List<ProgressData> list) {
        this.progress = list;
    }

    public final void setRedeemCta(String str) {
        this.redeemCta = str;
    }

    public final void setReleasedGroupStatus(String str) {
        this.releasedGroupStatus = str;
    }

    public final void setRemoveGuest(String str) {
        this.removeGuest = str;
    }

    public final void setReturnAnytime(String str) {
        this.returnAnytime = str;
    }

    public final void setReturnBy(String str) {
        this.returnBy = str;
    }

    public final void setStaticImageUrlData(ImageUrlData imageUrlData) {
        this.staticImageUrlData = imageUrlData;
    }

    public final void setViewEntryCodeCta(String str) {
        this.viewEntryCodeCta = str;
    }
}
