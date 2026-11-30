package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b&\b\u0007\u0018\u0000 D2\u00020\u0001:\u0002DEB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001c\u00107\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u0013\u0010:\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0007R\u001c\u0010<\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0007\"\u0004\b=\u0010\tR\u0013\u0010>\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0007R\u0013\u0010@\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0007R\u0013\u0010B\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0007¨\u0006F"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CommonData;", "", "<init>", "()V", "allGuestsAddedAccessibility", "", "getAllGuestsAddedAccessibility", "()Ljava/lang/String;", "setAllGuestsAddedAccessibility", "(Ljava/lang/String;)V", "allGuestsRemovedAccessibility", "getAllGuestsRemovedAccessibility", "setAllGuestsRemovedAccessibility", "apiBaseUrl", "getApiBaseUrl", "setApiBaseUrl", "baseAssetPath", "getBaseAssetPath", "setBaseAssetPath", "checkedAccessibility", "getCheckedAccessibility", "setCheckedAccessibility", "dimmedViewAccessibility", "getDimmedViewAccessibility", "setDimmedViewAccessibility", "guestMovedAccessibility", "getGuestMovedAccessibility", "setGuestMovedAccessibility", "headingAccessibility", "getHeadingAccessibility", "setHeadingAccessibility", "icons", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CommonData$CommonIcons;", "getIcons", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CommonData$CommonIcons;", "setIcons", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CommonData$CommonIcons;)V", CommonData.LOADING_ANIM_URL_KEY, "getLoadingAnimUrl", "setLoadingAnimUrl", "peekViewInstructionalText", "getPeekViewInstructionalText", "setPeekViewInstructionalText", "ptrTitleAccessibility", "getPtrTitleAccessibility", "setPtrTitleAccessibility", "qrCodeAccessibility", "getQrCodeAccessibility", "setQrCodeAccessibility", "selectAll", "getSelectAll", "setSelectAll", "uncheckedAccessibilityAndroid", "getUncheckedAccessibilityAndroid", "setUncheckedAccessibilityAndroid", "virtualQueueAccessibility", "getVirtualQueueAccessibility", "setVirtualQueueAccessibility", "dimmedCheckboxAccessibility", "getDimmedCheckboxAccessibility", "isMe", "setMe", "selectAllCheckbox", "getSelectAllCheckbox", "guestPassAccessibility", "getGuestPassAccessibility", "idEndingInAccessibility", "getIdEndingInAccessibility", "Companion", "CommonIcons", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class CommonData {
    public static final String KEY = "common";
    public static final String LOADING_ANIM_URL_KEY = "loadingAnimUrl";
    private String allGuestsAddedAccessibility;
    private String allGuestsRemovedAccessibility;
    private String apiBaseUrl;
    private String baseAssetPath;
    private String checkedAccessibility;
    private final String dimmedCheckboxAccessibility;
    private String dimmedViewAccessibility;
    private String guestMovedAccessibility;
    private final String guestPassAccessibility;
    private String headingAccessibility;
    private CommonIcons icons = new CommonIcons();
    private final String idEndingInAccessibility;
    private String isMe;
    private String loadingAnimUrl;
    private String peekViewInstructionalText;
    private String ptrTitleAccessibility;
    private String qrCodeAccessibility;
    private String selectAll;
    private final String selectAllCheckbox;
    private String uncheckedAccessibilityAndroid;
    private String virtualQueueAccessibility;
    public static final int $stable = 8;

    @JsonIgnoreProperties(ignoreUnknown = true)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CommonData$CommonIcons;", "", "<init>", "()V", "minusIcon", "", "getMinusIcon", "()Ljava/lang/String;", "setMinusIcon", "(Ljava/lang/String;)V", "plusIcon", "getPlusIcon", "setPlusIcon", "warningIcon", "getWarningIcon", "setWarningIcon", "vqIcon", "getVqIcon", "setVqIcon", "refreshIcon", "getRefreshIcon", "setRefreshIcon", "chevronIcon", "getChevronIcon", "setChevronIcon", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
    public static final class CommonIcons {
        public static final int $stable = 8;
        private String chevronIcon;
        private String minusIcon;
        private String plusIcon;
        private String refreshIcon;
        private String vqIcon;
        private String warningIcon;

        public final String getChevronIcon() {
            return this.chevronIcon;
        }

        public final String getMinusIcon() {
            return this.minusIcon;
        }

        public final String getPlusIcon() {
            return this.plusIcon;
        }

        public final String getRefreshIcon() {
            return this.refreshIcon;
        }

        public final String getVqIcon() {
            return this.vqIcon;
        }

        public final String getWarningIcon() {
            return this.warningIcon;
        }

        public final void setChevronIcon(String str) {
            this.chevronIcon = str;
        }

        public final void setMinusIcon(String str) {
            this.minusIcon = str;
        }

        public final void setPlusIcon(String str) {
            this.plusIcon = str;
        }

        public final void setRefreshIcon(String str) {
            this.refreshIcon = str;
        }

        public final void setVqIcon(String str) {
            this.vqIcon = str;
        }

        public final void setWarningIcon(String str) {
            this.warningIcon = str;
        }
    }

    public final String getAllGuestsAddedAccessibility() {
        return this.allGuestsAddedAccessibility;
    }

    public final String getAllGuestsRemovedAccessibility() {
        return this.allGuestsRemovedAccessibility;
    }

    public final String getApiBaseUrl() {
        return this.apiBaseUrl;
    }

    public final String getBaseAssetPath() {
        return this.baseAssetPath;
    }

    public final String getCheckedAccessibility() {
        return this.checkedAccessibility;
    }

    public final String getDimmedCheckboxAccessibility() {
        return this.dimmedCheckboxAccessibility;
    }

    public final String getDimmedViewAccessibility() {
        return this.dimmedViewAccessibility;
    }

    public final String getGuestMovedAccessibility() {
        return this.guestMovedAccessibility;
    }

    public final String getGuestPassAccessibility() {
        return this.guestPassAccessibility;
    }

    public final String getHeadingAccessibility() {
        return this.headingAccessibility;
    }

    public final CommonIcons getIcons() {
        return this.icons;
    }

    public final String getIdEndingInAccessibility() {
        return this.idEndingInAccessibility;
    }

    public final String getLoadingAnimUrl() {
        return this.loadingAnimUrl;
    }

    public final String getPeekViewInstructionalText() {
        return this.peekViewInstructionalText;
    }

    public final String getPtrTitleAccessibility() {
        return this.ptrTitleAccessibility;
    }

    public final String getQrCodeAccessibility() {
        return this.qrCodeAccessibility;
    }

    public final String getSelectAll() {
        return this.selectAll;
    }

    public final String getSelectAllCheckbox() {
        return this.selectAllCheckbox;
    }

    public final String getUncheckedAccessibilityAndroid() {
        return this.uncheckedAccessibilityAndroid;
    }

    public final String getVirtualQueueAccessibility() {
        return this.virtualQueueAccessibility;
    }

    /* JADX INFO: renamed from: isMe, reason: from getter */
    public final String getIsMe() {
        return this.isMe;
    }

    public final void setAllGuestsAddedAccessibility(String str) {
        this.allGuestsAddedAccessibility = str;
    }

    public final void setAllGuestsRemovedAccessibility(String str) {
        this.allGuestsRemovedAccessibility = str;
    }

    public final void setApiBaseUrl(String str) {
        this.apiBaseUrl = str;
    }

    public final void setBaseAssetPath(String str) {
        this.baseAssetPath = str;
    }

    public final void setCheckedAccessibility(String str) {
        this.checkedAccessibility = str;
    }

    public final void setDimmedViewAccessibility(String str) {
        this.dimmedViewAccessibility = str;
    }

    public final void setGuestMovedAccessibility(String str) {
        this.guestMovedAccessibility = str;
    }

    public final void setHeadingAccessibility(String str) {
        this.headingAccessibility = str;
    }

    public final void setIcons(CommonIcons commonIcons) {
        Intrinsics.checkNotNullParameter(commonIcons, "<set-?>");
        this.icons = commonIcons;
    }

    public final void setLoadingAnimUrl(String str) {
        this.loadingAnimUrl = str;
    }

    public final void setMe(String str) {
        this.isMe = str;
    }

    public final void setPeekViewInstructionalText(String str) {
        this.peekViewInstructionalText = str;
    }

    public final void setPtrTitleAccessibility(String str) {
        this.ptrTitleAccessibility = str;
    }

    public final void setQrCodeAccessibility(String str) {
        this.qrCodeAccessibility = str;
    }

    public final void setSelectAll(String str) {
        this.selectAll = str;
    }

    public final void setUncheckedAccessibilityAndroid(String str) {
        this.uncheckedAccessibilityAndroid = str;
    }

    public final void setVirtualQueueAccessibility(String str) {
        this.virtualQueueAccessibility = str;
    }
}
