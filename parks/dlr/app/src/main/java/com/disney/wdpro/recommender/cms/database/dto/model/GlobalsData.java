package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b8\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001a\u0010.\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001a\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001a\u00104\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001a\u00107\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001a\u0010:\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001a\u0010=\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010?\"\u0004\b@\u0010AR\u001a\u0010B\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0007\"\u0004\bD\u0010\tR\u001a\u0010E\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0007\"\u0004\bG\u0010\tR\u001a\u0010H\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u0007\"\u0004\bJ\u0010\tR\u001a\u0010K\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010?\"\u0004\bM\u0010AR\u001a\u0010N\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010?\"\u0004\bP\u0010AR\u001a\u0010Q\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010?\"\u0004\bS\u0010AR\u001a\u0010T\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010\u0007\"\u0004\bV\u0010\tR\u001a\u0010W\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u0007\"\u0004\bY\u0010\tR\u001a\u0010Z\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\u0007\"\u0004\b\\\u0010\tR\u001a\u0010]\u001a\u00020^X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001a\u0010c\u001a\u00020^X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010`\"\u0004\be\u0010bR\u001a\u0010f\u001a\u00020^X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010`\"\u0004\bh\u0010bR\u001a\u0010i\u001a\u00020^X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010`\"\u0004\bk\u0010bR\u001a\u0010l\u001a\u00020^X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010`\"\u0004\bn\u0010bR\u001a\u0010o\u001a\u00020^X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010`\"\u0004\bq\u0010bR\u001a\u0010r\u001a\u00020^X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010`\"\u0004\bt\u0010bR\u001a\u0010u\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010\u0007\"\u0004\bw\u0010\tR\u001a\u0010x\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010\u0007\"\u0004\bz\u0010\tR\u001b\u0010{\u001a\u00020|X\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R \u0010\u0081\u0001\u001a\u00030\u0082\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R \u0010\u0087\u0001\u001a\u00030\u0088\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001d\u0010\u008d\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008e\u0001\u0010\u0007\"\u0005\b\u008f\u0001\u0010\tR\u001d\u0010\u0090\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u0010\u0007\"\u0005\b\u0092\u0001\u0010\tR\u001d\u0010\u0093\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0094\u0001\u0010\u0007\"\u0005\b\u0095\u0001\u0010\t¨\u0006\u0096\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/GlobalsData;", "", "<init>", "()V", "accessibilityAccessibility", "", "getAccessibilityAccessibility", "()Ljava/lang/String;", "setAccessibilityAccessibility", "(Ljava/lang/String;)V", "accessibilityAlert", "getAccessibilityAlert", "setAccessibilityAlert", "accessibilityButton", "getAccessibilityButton", "setAccessibilityButton", "accessibilityCheckbox", "getAccessibilityCheckbox", "setAccessibilityCheckbox", "accessibilityChecked", "getAccessibilityChecked", "setAccessibilityChecked", "accessibilityHeading", "getAccessibilityHeading", "setAccessibilityHeading", "accessibilityImage", "getAccessibilityImage", "setAccessibilityImage", "accessibilitySelected", "getAccessibilitySelected", "setAccessibilitySelected", "accessibilityTip", "getAccessibilityTip", "setAccessibilityTip", "accessibilityUnchecked", "getAccessibilityUnchecked", "setAccessibilityUnchecked", "ageAdultString", "getAgeAdultString", "setAgeAdultString", "ageInfantString", "getAgeInfantString", "setAgeInfantString", "baseAssetImageFolder", "getBaseAssetImageFolder", "setBaseAssetImageFolder", "baseAssetLottieFolder", "getBaseAssetLottieFolder", "setBaseAssetLottieFolder", "baseAssetUrl", "getBaseAssetUrl", "setBaseAssetUrl", "cancel", "getCancel", "setCancel", "close", "getClose", "setClose", "continue", "getContinue", "setContinue", "isDownForMaintenance", "", "()Z", "setDownForMaintenance", "(Z)V", "lottieLoader", "getLottieLoader", "setLottieLoader", "ok", "getOk", "setOk", "skip", "getSkip", "setSkip", "enableJoinVirtualQueue", "getEnableJoinVirtualQueue", "setEnableJoinVirtualQueue", "enableGetExpeditedAccess", "getEnableGetExpeditedAccess", "setEnableGetExpeditedAccess", "disableOnboarding", "getDisableOnboarding", "setDisableOnboarding", "backgroundImageUrl", "getBackgroundImageUrl", "setBackgroundImageUrl", "progressControlCombinedStarAnimationUrl", "getProgressControlCombinedStarAnimationUrl", "setProgressControlCombinedStarAnimationUrl", "progressControlAccessibility", "getProgressControlAccessibility", "setProgressControlAccessibility", "progressActiveStarIdleStart", "", "getProgressActiveStarIdleStart", "()I", "setProgressActiveStarIdleStart", "(I)V", "progressActiveStarIdleEnd", "getProgressActiveStarIdleEnd", "setProgressActiveStarIdleEnd", "progressStarIdleStart", "getProgressStarIdleStart", "setProgressStarIdleStart", "progressStarIdleEnd", "getProgressStarIdleEnd", "setProgressStarIdleEnd", "progressActivateStarStart", "getProgressActivateStarStart", "setProgressActivateStarStart", "progressExtinguishStar", "getProgressExtinguishStar", "setProgressExtinguishStar", "progressMoveForward", "getProgressMoveForward", "setProgressMoveForward", "genericErrorMessage", "getGenericErrorMessage", "setGenericErrorMessage", "genericErrorTitle", "getGenericErrorTitle", "setGenericErrorTitle", "chatWithCastData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ChatWithCastData;", "getChatWithCastData", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/ChatWithCastData;", "setChatWithCastData", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/ChatWithCastData;)V", "downForMaintenanceData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DownForMaintenanceData;", "getDownForMaintenanceData", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/DownForMaintenanceData;", "setDownForMaintenanceData", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/DownForMaintenanceData;)V", ParkSelectorData.KEY, "Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkSelectorData;", "getParkSelectorData", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkSelectorData;", "setParkSelectorData", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkSelectorData;)V", "hoursDescription", "getHoursDescription", "setHoursDescription", "dateAndHoursDescription", "getDateAndHoursDescription", "setDateAndHoursDescription", "dateAndStartTimeDescription", "getDateAndStartTimeDescription", "setDateAndStartTimeDescription", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class GlobalsData {
    private boolean disableOnboarding;
    private boolean isDownForMaintenance;

    @NotNull
    private String accessibilityAccessibility = "";

    @NotNull
    private String accessibilityAlert = "";

    @NotNull
    private String accessibilityButton = "";

    @NotNull
    private String accessibilityCheckbox = "";

    @NotNull
    private String accessibilityChecked = "";

    @NotNull
    private String accessibilityHeading = "";

    @NotNull
    private String accessibilityImage = "";

    @NotNull
    private String accessibilitySelected = "";

    @NotNull
    private String accessibilityTip = "";

    @NotNull
    private String accessibilityUnchecked = "";

    @NotNull
    private String ageAdultString = "";

    @NotNull
    private String ageInfantString = "";

    @NotNull
    private String baseAssetImageFolder = "";

    @NotNull
    private String baseAssetLottieFolder = "";

    @NotNull
    private String baseAssetUrl = "";

    @NotNull
    private String cancel = "";

    @NotNull
    private String close = "";

    @NotNull
    private String continue = "";

    @NotNull
    private String lottieLoader = "";

    @NotNull
    private String ok = "";

    @NotNull
    private String skip = "";
    private boolean enableJoinVirtualQueue = true;
    private boolean enableGetExpeditedAccess = true;

    @NotNull
    private String backgroundImageUrl = "";

    @NotNull
    private String progressControlCombinedStarAnimationUrl = "";

    @NotNull
    private String progressControlAccessibility = "";
    private int progressActiveStarIdleStart = -1;
    private int progressActiveStarIdleEnd = -1;
    private int progressStarIdleStart = -1;
    private int progressStarIdleEnd = -1;
    private int progressActivateStarStart = -1;
    private int progressExtinguishStar = -1;
    private int progressMoveForward = -1;

    @NotNull
    private String genericErrorMessage = "";

    @NotNull
    private String genericErrorTitle = "";

    @NotNull
    private ChatWithCastData chatWithCastData = new ChatWithCastData();

    @NotNull
    private DownForMaintenanceData downForMaintenanceData = new DownForMaintenanceData();

    @NotNull
    private ParkSelectorData parkSelectorData = new ParkSelectorData();

    @NotNull
    private String hoursDescription = "";

    @NotNull
    private String dateAndHoursDescription = "";

    @NotNull
    private String dateAndStartTimeDescription = "";

    @NotNull
    public final String getAccessibilityAccessibility() {
        return this.accessibilityAccessibility;
    }

    @NotNull
    public final String getAccessibilityAlert() {
        return this.accessibilityAlert;
    }

    @NotNull
    public final String getAccessibilityButton() {
        return this.accessibilityButton;
    }

    @NotNull
    public final String getAccessibilityCheckbox() {
        return this.accessibilityCheckbox;
    }

    @NotNull
    public final String getAccessibilityChecked() {
        return this.accessibilityChecked;
    }

    @NotNull
    public final String getAccessibilityHeading() {
        return this.accessibilityHeading;
    }

    @NotNull
    public final String getAccessibilityImage() {
        return this.accessibilityImage;
    }

    @NotNull
    public final String getAccessibilitySelected() {
        return this.accessibilitySelected;
    }

    @NotNull
    public final String getAccessibilityTip() {
        return this.accessibilityTip;
    }

    @NotNull
    public final String getAccessibilityUnchecked() {
        return this.accessibilityUnchecked;
    }

    @NotNull
    public final String getAgeAdultString() {
        return this.ageAdultString;
    }

    @NotNull
    public final String getAgeInfantString() {
        return this.ageInfantString;
    }

    @NotNull
    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    @NotNull
    public final String getBaseAssetImageFolder() {
        return this.baseAssetImageFolder;
    }

    @NotNull
    public final String getBaseAssetLottieFolder() {
        return this.baseAssetLottieFolder;
    }

    @NotNull
    public final String getBaseAssetUrl() {
        return this.baseAssetUrl;
    }

    @NotNull
    public final String getCancel() {
        return this.cancel;
    }

    @NotNull
    public final ChatWithCastData getChatWithCastData() {
        return this.chatWithCastData;
    }

    @NotNull
    public final String getClose() {
        return this.close;
    }

    @NotNull
    public final String getContinue() {
        return this.continue;
    }

    @NotNull
    public final String getDateAndHoursDescription() {
        return this.dateAndHoursDescription;
    }

    @NotNull
    public final String getDateAndStartTimeDescription() {
        return this.dateAndStartTimeDescription;
    }

    public final boolean getDisableOnboarding() {
        return this.disableOnboarding;
    }

    @NotNull
    public final DownForMaintenanceData getDownForMaintenanceData() {
        return this.downForMaintenanceData;
    }

    public final boolean getEnableGetExpeditedAccess() {
        return this.enableGetExpeditedAccess;
    }

    public final boolean getEnableJoinVirtualQueue() {
        return this.enableJoinVirtualQueue;
    }

    @NotNull
    public final String getGenericErrorMessage() {
        return this.genericErrorMessage;
    }

    @NotNull
    public final String getGenericErrorTitle() {
        return this.genericErrorTitle;
    }

    @NotNull
    public final String getHoursDescription() {
        return this.hoursDescription;
    }

    @NotNull
    public final String getLottieLoader() {
        return this.lottieLoader;
    }

    @NotNull
    public final String getOk() {
        return this.ok;
    }

    @NotNull
    public final ParkSelectorData getParkSelectorData() {
        return this.parkSelectorData;
    }

    public final int getProgressActivateStarStart() {
        return this.progressActivateStarStart;
    }

    public final int getProgressActiveStarIdleEnd() {
        return this.progressActiveStarIdleEnd;
    }

    public final int getProgressActiveStarIdleStart() {
        return this.progressActiveStarIdleStart;
    }

    @NotNull
    public final String getProgressControlAccessibility() {
        return this.progressControlAccessibility;
    }

    @NotNull
    public final String getProgressControlCombinedStarAnimationUrl() {
        return this.progressControlCombinedStarAnimationUrl;
    }

    public final int getProgressExtinguishStar() {
        return this.progressExtinguishStar;
    }

    public final int getProgressMoveForward() {
        return this.progressMoveForward;
    }

    public final int getProgressStarIdleEnd() {
        return this.progressStarIdleEnd;
    }

    public final int getProgressStarIdleStart() {
        return this.progressStarIdleStart;
    }

    @NotNull
    public final String getSkip() {
        return this.skip;
    }

    /* JADX INFO: renamed from: isDownForMaintenance, reason: from getter */
    public final boolean getIsDownForMaintenance() {
        return this.isDownForMaintenance;
    }

    public final void setAccessibilityAccessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityAccessibility = str;
    }

    public final void setAccessibilityAlert(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityAlert = str;
    }

    public final void setAccessibilityButton(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityButton = str;
    }

    public final void setAccessibilityCheckbox(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityCheckbox = str;
    }

    public final void setAccessibilityChecked(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityChecked = str;
    }

    public final void setAccessibilityHeading(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityHeading = str;
    }

    public final void setAccessibilityImage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityImage = str;
    }

    public final void setAccessibilitySelected(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilitySelected = str;
    }

    public final void setAccessibilityTip(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityTip = str;
    }

    public final void setAccessibilityUnchecked(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityUnchecked = str;
    }

    public final void setAgeAdultString(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ageAdultString = str;
    }

    public final void setAgeInfantString(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ageInfantString = str;
    }

    public final void setBackgroundImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.backgroundImageUrl = str;
    }

    public final void setBaseAssetImageFolder(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.baseAssetImageFolder = str;
    }

    public final void setBaseAssetLottieFolder(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.baseAssetLottieFolder = str;
    }

    public final void setBaseAssetUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.baseAssetUrl = str;
    }

    public final void setCancel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cancel = str;
    }

    public final void setChatWithCastData(@NotNull ChatWithCastData chatWithCastData) {
        Intrinsics.checkNotNullParameter(chatWithCastData, "<set-?>");
        this.chatWithCastData = chatWithCastData;
    }

    public final void setClose(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.close = str;
    }

    public final void setContinue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.continue = str;
    }

    public final void setDateAndHoursDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateAndHoursDescription = str;
    }

    public final void setDateAndStartTimeDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateAndStartTimeDescription = str;
    }

    public final void setDisableOnboarding(boolean z) {
        this.disableOnboarding = z;
    }

    public final void setDownForMaintenance(boolean z) {
        this.isDownForMaintenance = z;
    }

    public final void setDownForMaintenanceData(@NotNull DownForMaintenanceData downForMaintenanceData) {
        Intrinsics.checkNotNullParameter(downForMaintenanceData, "<set-?>");
        this.downForMaintenanceData = downForMaintenanceData;
    }

    public final void setEnableGetExpeditedAccess(boolean z) {
        this.enableGetExpeditedAccess = z;
    }

    public final void setEnableJoinVirtualQueue(boolean z) {
        this.enableJoinVirtualQueue = z;
    }

    public final void setGenericErrorMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.genericErrorMessage = str;
    }

    public final void setGenericErrorTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.genericErrorTitle = str;
    }

    public final void setHoursDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hoursDescription = str;
    }

    public final void setLottieLoader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lottieLoader = str;
    }

    public final void setOk(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ok = str;
    }

    public final void setParkSelectorData(@NotNull ParkSelectorData parkSelectorData) {
        Intrinsics.checkNotNullParameter(parkSelectorData, "<set-?>");
        this.parkSelectorData = parkSelectorData;
    }

    public final void setProgressActivateStarStart(int i) {
        this.progressActivateStarStart = i;
    }

    public final void setProgressActiveStarIdleEnd(int i) {
        this.progressActiveStarIdleEnd = i;
    }

    public final void setProgressActiveStarIdleStart(int i) {
        this.progressActiveStarIdleStart = i;
    }

    public final void setProgressControlAccessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.progressControlAccessibility = str;
    }

    public final void setProgressControlCombinedStarAnimationUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.progressControlCombinedStarAnimationUrl = str;
    }

    public final void setProgressExtinguishStar(int i) {
        this.progressExtinguishStar = i;
    }

    public final void setProgressMoveForward(int i) {
        this.progressMoveForward = i;
    }

    public final void setProgressStarIdleEnd(int i) {
        this.progressStarIdleEnd = i;
    }

    public final void setProgressStarIdleStart(int i) {
        this.progressStarIdleStart = i;
    }

    public final void setSkip(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.skip = str;
    }
}
