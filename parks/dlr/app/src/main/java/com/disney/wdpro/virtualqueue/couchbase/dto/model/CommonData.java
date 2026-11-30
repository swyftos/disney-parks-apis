package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b&\b\u0007\u0018\u0000 D2\u00020\u0001:\u0002DEB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001c\u00107\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u0013\u0010:\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0007R\u001c\u0010<\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0007\"\u0004\b=\u0010\tR\u0013\u0010>\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0007R\u0013\u0010@\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0007R\u0013\u0010B\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0007¨\u0006F"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CommonData;", "", "<init>", "()V", "allGuestsAddedAccessibility", "", "getAllGuestsAddedAccessibility", "()Ljava/lang/String;", "setAllGuestsAddedAccessibility", "(Ljava/lang/String;)V", "allGuestsRemovedAccessibility", "getAllGuestsRemovedAccessibility", "setAllGuestsRemovedAccessibility", "apiBaseUrl", "getApiBaseUrl", "setApiBaseUrl", "baseAssetPath", "getBaseAssetPath", "setBaseAssetPath", "checkedAccessibility", "getCheckedAccessibility", "setCheckedAccessibility", "dimmedViewAccessibility", "getDimmedViewAccessibility", "setDimmedViewAccessibility", "guestMovedAccessibility", "getGuestMovedAccessibility", "setGuestMovedAccessibility", "headingAccessibility", "getHeadingAccessibility", "setHeadingAccessibility", "icons", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CommonData$CommonIcons;", "getIcons", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CommonData$CommonIcons;", "setIcons", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CommonData$CommonIcons;)V", CommonData.LOADING_ANIM_URL_KEY, "getLoadingAnimUrl", "setLoadingAnimUrl", "peekViewInstructionalText", "getPeekViewInstructionalText", "setPeekViewInstructionalText", "ptrTitleAccessibility", "getPtrTitleAccessibility", "setPtrTitleAccessibility", "qrCodeAccessibility", "getQrCodeAccessibility", "setQrCodeAccessibility", "selectAll", "getSelectAll", "setSelectAll", "uncheckedAccessibilityAndroid", "getUncheckedAccessibilityAndroid", "setUncheckedAccessibilityAndroid", "virtualQueueAccessibility", "getVirtualQueueAccessibility", "setVirtualQueueAccessibility", "dimmedCheckboxAccessibility", "getDimmedCheckboxAccessibility", "isMe", "setMe", "selectAllCheckbox", "getSelectAllCheckbox", "guestPassAccessibility", "getGuestPassAccessibility", "idEndingInAccessibility", "getIdEndingInAccessibility", "Companion", "CommonIcons", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class CommonData {

    @NotNull
    public static final String KEY = "common";

    @NotNull
    public static final String LOADING_ANIM_URL_KEY = "loadingAnimUrl";

    @Nullable
    private String allGuestsAddedAccessibility;

    @Nullable
    private String allGuestsRemovedAccessibility;

    @Nullable
    private String apiBaseUrl;

    @Nullable
    private String baseAssetPath;

    @Nullable
    private String checkedAccessibility;

    @Nullable
    private final String dimmedCheckboxAccessibility;

    @Nullable
    private String dimmedViewAccessibility;

    @Nullable
    private String guestMovedAccessibility;

    @Nullable
    private final String guestPassAccessibility;

    @Nullable
    private String headingAccessibility;

    @NotNull
    private CommonIcons icons = new CommonIcons();

    @Nullable
    private final String idEndingInAccessibility;

    @Nullable
    private String isMe;

    @Nullable
    private String loadingAnimUrl;

    @Nullable
    private String peekViewInstructionalText;

    @Nullable
    private String ptrTitleAccessibility;

    @Nullable
    private String qrCodeAccessibility;

    @Nullable
    private String selectAll;

    @Nullable
    private final String selectAllCheckbox;

    @Nullable
    private String uncheckedAccessibilityAndroid;

    @Nullable
    private String virtualQueueAccessibility;
    public static final int $stable = 8;

    @JsonIgnoreProperties(ignoreUnknown = true)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CommonData$CommonIcons;", "", "<init>", "()V", "minusIcon", "", "getMinusIcon", "()Ljava/lang/String;", "setMinusIcon", "(Ljava/lang/String;)V", "plusIcon", "getPlusIcon", "setPlusIcon", "warningIcon", "getWarningIcon", "setWarningIcon", "vqIcon", "getVqIcon", "setVqIcon", "refreshIcon", "getRefreshIcon", "setRefreshIcon", "chevronIcon", "getChevronIcon", "setChevronIcon", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
    public static final class CommonIcons {
        public static final int $stable = 8;

        @Nullable
        private String chevronIcon;

        @Nullable
        private String minusIcon;

        @Nullable
        private String plusIcon;

        @Nullable
        private String refreshIcon;

        @Nullable
        private String vqIcon;

        @Nullable
        private String warningIcon;

        @Nullable
        public final String getChevronIcon() {
            return this.chevronIcon;
        }

        @Nullable
        public final String getMinusIcon() {
            return this.minusIcon;
        }

        @Nullable
        public final String getPlusIcon() {
            return this.plusIcon;
        }

        @Nullable
        public final String getRefreshIcon() {
            return this.refreshIcon;
        }

        @Nullable
        public final String getVqIcon() {
            return this.vqIcon;
        }

        @Nullable
        public final String getWarningIcon() {
            return this.warningIcon;
        }

        public final void setChevronIcon(@Nullable String str) {
            this.chevronIcon = str;
        }

        public final void setMinusIcon(@Nullable String str) {
            this.minusIcon = str;
        }

        public final void setPlusIcon(@Nullable String str) {
            this.plusIcon = str;
        }

        public final void setRefreshIcon(@Nullable String str) {
            this.refreshIcon = str;
        }

        public final void setVqIcon(@Nullable String str) {
            this.vqIcon = str;
        }

        public final void setWarningIcon(@Nullable String str) {
            this.warningIcon = str;
        }
    }

    @Nullable
    public final String getAllGuestsAddedAccessibility() {
        return this.allGuestsAddedAccessibility;
    }

    @Nullable
    public final String getAllGuestsRemovedAccessibility() {
        return this.allGuestsRemovedAccessibility;
    }

    @Nullable
    public final String getApiBaseUrl() {
        return this.apiBaseUrl;
    }

    @Nullable
    public final String getBaseAssetPath() {
        return this.baseAssetPath;
    }

    @Nullable
    public final String getCheckedAccessibility() {
        return this.checkedAccessibility;
    }

    @Nullable
    public final String getDimmedCheckboxAccessibility() {
        return this.dimmedCheckboxAccessibility;
    }

    @Nullable
    public final String getDimmedViewAccessibility() {
        return this.dimmedViewAccessibility;
    }

    @Nullable
    public final String getGuestMovedAccessibility() {
        return this.guestMovedAccessibility;
    }

    @Nullable
    public final String getGuestPassAccessibility() {
        return this.guestPassAccessibility;
    }

    @Nullable
    public final String getHeadingAccessibility() {
        return this.headingAccessibility;
    }

    @NotNull
    public final CommonIcons getIcons() {
        return this.icons;
    }

    @Nullable
    public final String getIdEndingInAccessibility() {
        return this.idEndingInAccessibility;
    }

    @Nullable
    public final String getLoadingAnimUrl() {
        return this.loadingAnimUrl;
    }

    @Nullable
    public final String getPeekViewInstructionalText() {
        return this.peekViewInstructionalText;
    }

    @Nullable
    public final String getPtrTitleAccessibility() {
        return this.ptrTitleAccessibility;
    }

    @Nullable
    public final String getQrCodeAccessibility() {
        return this.qrCodeAccessibility;
    }

    @Nullable
    public final String getSelectAll() {
        return this.selectAll;
    }

    @Nullable
    public final String getSelectAllCheckbox() {
        return this.selectAllCheckbox;
    }

    @Nullable
    public final String getUncheckedAccessibilityAndroid() {
        return this.uncheckedAccessibilityAndroid;
    }

    @Nullable
    public final String getVirtualQueueAccessibility() {
        return this.virtualQueueAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: isMe, reason: from getter */
    public final String getIsMe() {
        return this.isMe;
    }

    public final void setAllGuestsAddedAccessibility(@Nullable String str) {
        this.allGuestsAddedAccessibility = str;
    }

    public final void setAllGuestsRemovedAccessibility(@Nullable String str) {
        this.allGuestsRemovedAccessibility = str;
    }

    public final void setApiBaseUrl(@Nullable String str) {
        this.apiBaseUrl = str;
    }

    public final void setBaseAssetPath(@Nullable String str) {
        this.baseAssetPath = str;
    }

    public final void setCheckedAccessibility(@Nullable String str) {
        this.checkedAccessibility = str;
    }

    public final void setDimmedViewAccessibility(@Nullable String str) {
        this.dimmedViewAccessibility = str;
    }

    public final void setGuestMovedAccessibility(@Nullable String str) {
        this.guestMovedAccessibility = str;
    }

    public final void setHeadingAccessibility(@Nullable String str) {
        this.headingAccessibility = str;
    }

    public final void setIcons(@NotNull CommonIcons commonIcons) {
        Intrinsics.checkNotNullParameter(commonIcons, "<set-?>");
        this.icons = commonIcons;
    }

    public final void setLoadingAnimUrl(@Nullable String str) {
        this.loadingAnimUrl = str;
    }

    public final void setMe(@Nullable String str) {
        this.isMe = str;
    }

    public final void setPeekViewInstructionalText(@Nullable String str) {
        this.peekViewInstructionalText = str;
    }

    public final void setPtrTitleAccessibility(@Nullable String str) {
        this.ptrTitleAccessibility = str;
    }

    public final void setQrCodeAccessibility(@Nullable String str) {
        this.qrCodeAccessibility = str;
    }

    public final void setSelectAll(@Nullable String str) {
        this.selectAll = str;
    }

    public final void setUncheckedAccessibilityAndroid(@Nullable String str) {
        this.uncheckedAccessibilityAndroid = str;
    }

    public final void setVirtualQueueAccessibility(@Nullable String str) {
        this.virtualQueueAccessibility = str;
    }
}
