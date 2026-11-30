package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.ChangeTicketDelegate;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b>\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u0084\u00012\u00020\u0001:\u0004\u0083\u0001\u0084\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001c\u00107\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001c\u0010:\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001c\u0010=\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001c\u0010@\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\tR\"\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001a\u0010I\u001a\u00020JX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010F\"\u0004\bQ\u0010HR\u0013\u0010R\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0007R\u0013\u0010T\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\u0007R\u0013\u0010V\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bW\u0010\u0007R\u001c\u0010X\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0007\"\u0004\bZ\u0010\tR\u001c\u0010[\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0007\"\u0004\b]\u0010\tR\u001c\u0010^\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0007\"\u0004\b`\u0010\tR\u001c\u0010a\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0007\"\u0004\bc\u0010\tR\u001c\u0010d\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0007\"\u0004\bf\u0010\tR\"\u0010g\u001a\n\u0012\u0004\u0012\u00020h\u0018\u00010DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010F\"\u0004\bj\u0010HR\u001c\u0010k\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010\u0007\"\u0004\bm\u0010\tR\u001c\u0010n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010\u0007\"\u0004\bp\u0010\tR\u001c\u0010q\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010\u0007\"\u0004\bs\u0010\tR\u001c\u0010t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010\u0007\"\u0004\bv\u0010\tR\u001c\u0010w\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010\u0007\"\u0004\by\u0010\tR\u001c\u0010z\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010\u0007\"\u0004\b|\u0010\tR\u001f\u0010}\u001a\u0004\u0018\u00010~X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0085\u0001"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/PositionData;", "", "<init>", "()V", "admittingGroup", "", "getAdmittingGroup", "()Ljava/lang/String;", "setAdmittingGroup", "(Ljava/lang/String;)V", "admittingGroupBlank", "getAdmittingGroupBlank", "setAdmittingGroupBlank", "admittingGroupRange", "getAdmittingGroupRange", "setAdmittingGroupRange", "admittingGroups", "getAdmittingGroups", "setAdmittingGroups", "admittingGroupSingle", "getAdmittingGroupSingle", "setAdmittingGroupSingle", "anonymousNumberOfGuests", "getAnonymousNumberOfGuests", "setAnonymousNumberOfGuests", "backupGroup", "getBackupGroup", "setBackupGroup", "backupGroupStatus", "getBackupGroupStatus", "setBackupGroupStatus", "descriptionAccessibility", "getDescriptionAccessibility", "setDescriptionAccessibility", "downtimeAlert", "getDowntimeAlert", "setDowntimeAlert", "downtimeBoarding", "getDowntimeBoarding", "setDowntimeBoarding", "estimatedWaitRange", "getEstimatedWaitRange", "setEstimatedWaitRange", "estimatedWaitSingle", "getEstimatedWaitSingle", "setEstimatedWaitSingle", "experienceAccessibility", "getExperienceAccessibility", "setExperienceAccessibility", "experienceWithParkAccessibility", "getExperienceWithParkAccessibility", "setExperienceWithParkAccessibility", ChangeTicketDelegate.EXPIRED_TICKET_TYPE, "getExpired", "setExpired", "fullName", "getFullName", "setFullName", "getDirectionsCta", "getGetDirectionsCta", "setGetDirectionsCta", "group", "getGroup", "setGroup", "guestAccessibility", "getGuestAccessibility", "setGuestAccessibility", PositionData.HUMOR_ANIM_URLS_KEY, "", "getHumorAnimUrls", "()Ljava/util/List;", "setHumorAnimUrls", "(Ljava/util/List;)V", "icons", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/PositionData$PositionIcons;", "getIcons", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/PositionData$PositionIcons;", "setIcons", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/PositionData$PositionIcons;)V", PositionData.IDLE_ANIM_URLS_KEY, "getIdleAnimUrls", "setIdleAnimUrls", "infoLinkText", "getInfoLinkText", "infoLinkUrl", "getInfoLinkUrl", "pnoMessage", "getPnoMessage", "loading", "getLoading", "setLoading", "loadingFailed", "getLoadingFailed", "setLoadingFailed", "partyHeader", "getPartyHeader", "setPartyHeader", "partyHeaderCloseAccessibility", "getPartyHeaderCloseAccessibility", "setPartyHeaderCloseAccessibility", "partyHeaderOpenAccessibility", "getPartyHeaderOpenAccessibility", "setPartyHeaderOpenAccessibility", ProgressData.KEY, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ProgressData;", "getProgress", "setProgress", "redeemCta", "getRedeemCta", "setRedeemCta", "releasedGroupStatus", "getReleasedGroupStatus", "setReleasedGroupStatus", "removeGuest", "getRemoveGuest", "setRemoveGuest", "returnAnytime", "getReturnAnytime", "setReturnAnytime", "returnBy", "getReturnBy", "setReturnBy", "viewEntryCodeCta", "getViewEntryCodeCta", "setViewEntryCodeCta", "staticImageUrlData", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;", "getStaticImageUrlData", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;", "setStaticImageUrlData", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;)V", "PositionIcons", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class PositionData {

    @NotNull
    public static final String HUMOR_ANIM_URLS_KEY = "humorAnimUrls";

    @NotNull
    public static final String IDLE_ANIM_URLS_KEY = "idleAnimUrls";

    @NotNull
    public static final String KEY = "position";

    @NotNull
    public static final String STATIC_IMAGE_URL_KEY = "staticImageUrl";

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
    private String anonymousNumberOfGuests;

    @Nullable
    private String backupGroup;

    @Nullable
    private String backupGroupStatus;

    @Nullable
    private String descriptionAccessibility;

    @Nullable
    private String downtimeAlert;

    @Nullable
    private String downtimeBoarding;

    @Nullable
    private String estimatedWaitRange;

    @Nullable
    private String estimatedWaitSingle;

    @Nullable
    private String experienceAccessibility;

    @Nullable
    private String experienceWithParkAccessibility;

    @Nullable
    private String expired;

    @Nullable
    private String fullName;

    @Nullable
    private String getDirectionsCta;

    @Nullable
    private String group;

    @Nullable
    private String guestAccessibility;

    @Nullable
    private List<String> humorAnimUrls;

    @NotNull
    private PositionIcons icons = new PositionIcons();

    @Nullable
    private List<String> idleAnimUrls;

    @Nullable
    private final String infoLinkText;

    @Nullable
    private final String infoLinkUrl;

    @Nullable
    private String loading;

    @Nullable
    private String loadingFailed;

    @Nullable
    private String partyHeader;

    @Nullable
    private String partyHeaderCloseAccessibility;

    @Nullable
    private String partyHeaderOpenAccessibility;

    @Nullable
    private final String pnoMessage;

    @Nullable
    private List<ProgressData> progress;

    @Nullable
    private String redeemCta;

    @Nullable
    private String releasedGroupStatus;

    @Nullable
    private String removeGuest;

    @Nullable
    private String returnAnytime;

    @Nullable
    private String returnBy;

    @Nullable
    private ImageUrlData staticImageUrlData;

    @Nullable
    private String viewEntryCodeCta;
    public static final int $stable = 8;

    @JsonIgnoreProperties(ignoreUnknown = true)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/PositionData$PositionIcons;", "", "<init>", "()V", "backupGroupIcon", "", "getBackupGroupIcon", "()Ljava/lang/String;", "setBackupGroupIcon", "(Ljava/lang/String;)V", "imagePlaceholderIcon", "getImagePlaceholderIcon", "setImagePlaceholderIcon", "releasedGroupIcon", "getReleasedGroupIcon", "setReleasedGroupIcon", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
    public static final class PositionIcons {
        public static final int $stable = 8;

        @Nullable
        private String backupGroupIcon;

        @Nullable
        private String imagePlaceholderIcon;

        @Nullable
        private String releasedGroupIcon;

        @Nullable
        public final String getBackupGroupIcon() {
            return this.backupGroupIcon;
        }

        @Nullable
        public final String getImagePlaceholderIcon() {
            return this.imagePlaceholderIcon;
        }

        @Nullable
        public final String getReleasedGroupIcon() {
            return this.releasedGroupIcon;
        }

        public final void setBackupGroupIcon(@Nullable String str) {
            this.backupGroupIcon = str;
        }

        public final void setImagePlaceholderIcon(@Nullable String str) {
            this.imagePlaceholderIcon = str;
        }

        public final void setReleasedGroupIcon(@Nullable String str) {
            this.releasedGroupIcon = str;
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
    public final String getAnonymousNumberOfGuests() {
        return this.anonymousNumberOfGuests;
    }

    @Nullable
    public final String getBackupGroup() {
        return this.backupGroup;
    }

    @Nullable
    public final String getBackupGroupStatus() {
        return this.backupGroupStatus;
    }

    @Nullable
    public final String getDescriptionAccessibility() {
        return this.descriptionAccessibility;
    }

    @Nullable
    public final String getDowntimeAlert() {
        return this.downtimeAlert;
    }

    @Nullable
    public final String getDowntimeBoarding() {
        return this.downtimeBoarding;
    }

    @Nullable
    public final String getEstimatedWaitRange() {
        return this.estimatedWaitRange;
    }

    @Nullable
    public final String getEstimatedWaitSingle() {
        return this.estimatedWaitSingle;
    }

    @Nullable
    public final String getExperienceAccessibility() {
        return this.experienceAccessibility;
    }

    @Nullable
    public final String getExperienceWithParkAccessibility() {
        return this.experienceWithParkAccessibility;
    }

    @Nullable
    public final String getExpired() {
        return this.expired;
    }

    @Nullable
    public final String getFullName() {
        return this.fullName;
    }

    @Nullable
    public final String getGetDirectionsCta() {
        return this.getDirectionsCta;
    }

    @Nullable
    public final String getGroup() {
        return this.group;
    }

    @Nullable
    public final String getGuestAccessibility() {
        return this.guestAccessibility;
    }

    @Nullable
    public final List<String> getHumorAnimUrls() {
        return this.humorAnimUrls;
    }

    @NotNull
    public final PositionIcons getIcons() {
        return this.icons;
    }

    @Nullable
    public final List<String> getIdleAnimUrls() {
        return this.idleAnimUrls;
    }

    @Nullable
    public final String getInfoLinkText() {
        return this.infoLinkText;
    }

    @Nullable
    public final String getInfoLinkUrl() {
        return this.infoLinkUrl;
    }

    @Nullable
    public final String getLoading() {
        return this.loading;
    }

    @Nullable
    public final String getLoadingFailed() {
        return this.loadingFailed;
    }

    @Nullable
    public final String getPartyHeader() {
        return this.partyHeader;
    }

    @Nullable
    public final String getPartyHeaderCloseAccessibility() {
        return this.partyHeaderCloseAccessibility;
    }

    @Nullable
    public final String getPartyHeaderOpenAccessibility() {
        return this.partyHeaderOpenAccessibility;
    }

    @Nullable
    public final String getPnoMessage() {
        return this.pnoMessage;
    }

    @Nullable
    public final List<ProgressData> getProgress() {
        return this.progress;
    }

    @Nullable
    public final String getRedeemCta() {
        return this.redeemCta;
    }

    @Nullable
    public final String getReleasedGroupStatus() {
        return this.releasedGroupStatus;
    }

    @Nullable
    public final String getRemoveGuest() {
        return this.removeGuest;
    }

    @Nullable
    public final String getReturnAnytime() {
        return this.returnAnytime;
    }

    @Nullable
    public final String getReturnBy() {
        return this.returnBy;
    }

    @Nullable
    public final ImageUrlData getStaticImageUrlData() {
        return this.staticImageUrlData;
    }

    @Nullable
    public final String getViewEntryCodeCta() {
        return this.viewEntryCodeCta;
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

    public final void setAnonymousNumberOfGuests(@Nullable String str) {
        this.anonymousNumberOfGuests = str;
    }

    public final void setBackupGroup(@Nullable String str) {
        this.backupGroup = str;
    }

    public final void setBackupGroupStatus(@Nullable String str) {
        this.backupGroupStatus = str;
    }

    public final void setDescriptionAccessibility(@Nullable String str) {
        this.descriptionAccessibility = str;
    }

    public final void setDowntimeAlert(@Nullable String str) {
        this.downtimeAlert = str;
    }

    public final void setDowntimeBoarding(@Nullable String str) {
        this.downtimeBoarding = str;
    }

    public final void setEstimatedWaitRange(@Nullable String str) {
        this.estimatedWaitRange = str;
    }

    public final void setEstimatedWaitSingle(@Nullable String str) {
        this.estimatedWaitSingle = str;
    }

    public final void setExperienceAccessibility(@Nullable String str) {
        this.experienceAccessibility = str;
    }

    public final void setExperienceWithParkAccessibility(@Nullable String str) {
        this.experienceWithParkAccessibility = str;
    }

    public final void setExpired(@Nullable String str) {
        this.expired = str;
    }

    public final void setFullName(@Nullable String str) {
        this.fullName = str;
    }

    public final void setGetDirectionsCta(@Nullable String str) {
        this.getDirectionsCta = str;
    }

    public final void setGroup(@Nullable String str) {
        this.group = str;
    }

    public final void setGuestAccessibility(@Nullable String str) {
        this.guestAccessibility = str;
    }

    public final void setHumorAnimUrls(@Nullable List<String> list) {
        this.humorAnimUrls = list;
    }

    public final void setIcons(@NotNull PositionIcons positionIcons) {
        Intrinsics.checkNotNullParameter(positionIcons, "<set-?>");
        this.icons = positionIcons;
    }

    public final void setIdleAnimUrls(@Nullable List<String> list) {
        this.idleAnimUrls = list;
    }

    public final void setLoading(@Nullable String str) {
        this.loading = str;
    }

    public final void setLoadingFailed(@Nullable String str) {
        this.loadingFailed = str;
    }

    public final void setPartyHeader(@Nullable String str) {
        this.partyHeader = str;
    }

    public final void setPartyHeaderCloseAccessibility(@Nullable String str) {
        this.partyHeaderCloseAccessibility = str;
    }

    public final void setPartyHeaderOpenAccessibility(@Nullable String str) {
        this.partyHeaderOpenAccessibility = str;
    }

    public final void setProgress(@Nullable List<ProgressData> list) {
        this.progress = list;
    }

    public final void setRedeemCta(@Nullable String str) {
        this.redeemCta = str;
    }

    public final void setReleasedGroupStatus(@Nullable String str) {
        this.releasedGroupStatus = str;
    }

    public final void setRemoveGuest(@Nullable String str) {
        this.removeGuest = str;
    }

    public final void setReturnAnytime(@Nullable String str) {
        this.returnAnytime = str;
    }

    public final void setReturnBy(@Nullable String str) {
        this.returnBy = str;
    }

    public final void setStaticImageUrlData(@Nullable ImageUrlData imageUrlData) {
        this.staticImageUrlData = imageUrlData;
    }

    public final void setViewEntryCodeCta(@Nullable String str) {
        this.viewEntryCodeCta = str;
    }
}
