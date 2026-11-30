package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import com.disney.wdpro.eservices_ui.olci.domain.CheckInMainScreenCardsCopies;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInMainScreenCopies;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.looksery.sdk.touch.Gestures;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u00100\u001a\u00020\u0011HÆ\u0003J\t\u00101\u001a\u00020\u0011HÆ\u0003J\t\u00102\u001a\u00020\u0011HÆ\u0003J\t\u00103\u001a\u00020\u0011HÆ\u0003J\t\u00104\u001a\u00020\u0011HÆ\u0003J\u0097\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u0011HÆ\u0001J\u0013\u00106\u001a\u00020\u00032\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0018R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u0013\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u0011\u0010\u0015\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#¨\u0006;"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainState;", "", "isLoading", "", "checkInContent", "", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo;", "isAlreadyCheckedIn", "isCheckInSuccess", "shouldGoBack", "checkInError", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainError;", "checkInHomeScreenCopies", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCopies;", "checkInHomeScreenCardsCopies", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCardsCopies;", "messagingCardSelections", "", "loggedInUserName", OlciNewRelicUtils.CHECK_IN_SOURCE, "loaderText", "pageTitle", "<init>", "(ZLjava/util/List;ZZZLcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainError;Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCopies;Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCardsCopies;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Z", "getCheckInContent", "()Ljava/util/List;", "getShouldGoBack", "getCheckInError", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainError;", "getCheckInHomeScreenCopies", "()Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCopies;", "getCheckInHomeScreenCardsCopies", "()Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCardsCopies;", "getMessagingCardSelections", "()Ljava/lang/String;", "getLoggedInUserName", "getCheckInSource", "getLoaderText", "getPageTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckInMainState {
    public static final int $stable = 8;

    @NotNull
    private final List<CheckInInfo> checkInContent;

    @Nullable
    private final CheckInMainError checkInError;

    @Nullable
    private final CheckInMainScreenCardsCopies checkInHomeScreenCardsCopies;

    @Nullable
    private final CheckInMainScreenCopies checkInHomeScreenCopies;

    @NotNull
    private final String checkInSource;
    private final boolean isAlreadyCheckedIn;
    private final boolean isCheckInSuccess;
    private final boolean isLoading;

    @NotNull
    private final String loaderText;

    @NotNull
    private final String loggedInUserName;

    @NotNull
    private final String messagingCardSelections;

    @NotNull
    private final String pageTitle;
    private final boolean shouldGoBack;

    public CheckInMainState() {
        this(false, null, false, false, false, null, null, null, null, null, null, null, null, 8191, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckInMainState copy$default(CheckInMainState checkInMainState, boolean z, List list, boolean z2, boolean z3, boolean z4, CheckInMainError checkInMainError, CheckInMainScreenCopies checkInMainScreenCopies, CheckInMainScreenCardsCopies checkInMainScreenCardsCopies, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            z = checkInMainState.isLoading;
        }
        return checkInMainState.copy(z, (i & 2) != 0 ? checkInMainState.checkInContent : list, (i & 4) != 0 ? checkInMainState.isAlreadyCheckedIn : z2, (i & 8) != 0 ? checkInMainState.isCheckInSuccess : z3, (i & 16) != 0 ? checkInMainState.shouldGoBack : z4, (i & 32) != 0 ? checkInMainState.checkInError : checkInMainError, (i & 64) != 0 ? checkInMainState.checkInHomeScreenCopies : checkInMainScreenCopies, (i & Gestures.TYPE_LONG_PRESS) != 0 ? checkInMainState.checkInHomeScreenCardsCopies : checkInMainScreenCardsCopies, (i & 256) != 0 ? checkInMainState.messagingCardSelections : str, (i & 512) != 0 ? checkInMainState.loggedInUserName : str2, (i & 1024) != 0 ? checkInMainState.checkInSource : str3, (i & 2048) != 0 ? checkInMainState.loaderText : str4, (i & 4096) != 0 ? checkInMainState.pageTitle : str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLoggedInUserName() {
        return this.loggedInUserName;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCheckInSource() {
        return this.checkInSource;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLoaderText() {
        return this.loaderText;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    public final List<CheckInInfo> component2() {
        return this.checkInContent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsAlreadyCheckedIn() {
        return this.isAlreadyCheckedIn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsCheckInSuccess() {
        return this.isCheckInSuccess;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShouldGoBack() {
        return this.shouldGoBack;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CheckInMainError getCheckInError() {
        return this.checkInError;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CheckInMainScreenCopies getCheckInHomeScreenCopies() {
        return this.checkInHomeScreenCopies;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CheckInMainScreenCardsCopies getCheckInHomeScreenCardsCopies() {
        return this.checkInHomeScreenCardsCopies;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMessagingCardSelections() {
        return this.messagingCardSelections;
    }

    @NotNull
    public final CheckInMainState copy(boolean isLoading, @NotNull List<? extends CheckInInfo> checkInContent, boolean isAlreadyCheckedIn, boolean isCheckInSuccess, boolean shouldGoBack, @Nullable CheckInMainError checkInError, @Nullable CheckInMainScreenCopies checkInHomeScreenCopies, @Nullable CheckInMainScreenCardsCopies checkInHomeScreenCardsCopies, @NotNull String messagingCardSelections, @NotNull String loggedInUserName, @NotNull String checkInSource, @NotNull String loaderText, @NotNull String pageTitle) {
        Intrinsics.checkNotNullParameter(checkInContent, "checkInContent");
        Intrinsics.checkNotNullParameter(messagingCardSelections, "messagingCardSelections");
        Intrinsics.checkNotNullParameter(loggedInUserName, "loggedInUserName");
        Intrinsics.checkNotNullParameter(checkInSource, OlciNewRelicUtils.CHECK_IN_SOURCE);
        Intrinsics.checkNotNullParameter(loaderText, "loaderText");
        Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
        return new CheckInMainState(isLoading, checkInContent, isAlreadyCheckedIn, isCheckInSuccess, shouldGoBack, checkInError, checkInHomeScreenCopies, checkInHomeScreenCardsCopies, messagingCardSelections, loggedInUserName, checkInSource, loaderText, pageTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInMainState)) {
            return false;
        }
        CheckInMainState checkInMainState = (CheckInMainState) other;
        return this.isLoading == checkInMainState.isLoading && Intrinsics.areEqual(this.checkInContent, checkInMainState.checkInContent) && this.isAlreadyCheckedIn == checkInMainState.isAlreadyCheckedIn && this.isCheckInSuccess == checkInMainState.isCheckInSuccess && this.shouldGoBack == checkInMainState.shouldGoBack && Intrinsics.areEqual(this.checkInError, checkInMainState.checkInError) && Intrinsics.areEqual(this.checkInHomeScreenCopies, checkInMainState.checkInHomeScreenCopies) && Intrinsics.areEqual(this.checkInHomeScreenCardsCopies, checkInMainState.checkInHomeScreenCardsCopies) && Intrinsics.areEqual(this.messagingCardSelections, checkInMainState.messagingCardSelections) && Intrinsics.areEqual(this.loggedInUserName, checkInMainState.loggedInUserName) && Intrinsics.areEqual(this.checkInSource, checkInMainState.checkInSource) && Intrinsics.areEqual(this.loaderText, checkInMainState.loaderText) && Intrinsics.areEqual(this.pageTitle, checkInMainState.pageTitle);
    }

    @NotNull
    public final List<CheckInInfo> getCheckInContent() {
        return this.checkInContent;
    }

    @Nullable
    public final CheckInMainError getCheckInError() {
        return this.checkInError;
    }

    @Nullable
    public final CheckInMainScreenCardsCopies getCheckInHomeScreenCardsCopies() {
        return this.checkInHomeScreenCardsCopies;
    }

    @Nullable
    public final CheckInMainScreenCopies getCheckInHomeScreenCopies() {
        return this.checkInHomeScreenCopies;
    }

    @NotNull
    public final String getCheckInSource() {
        return this.checkInSource;
    }

    @NotNull
    public final String getLoaderText() {
        return this.loaderText;
    }

    @NotNull
    public final String getLoggedInUserName() {
        return this.loggedInUserName;
    }

    @NotNull
    public final String getMessagingCardSelections() {
        return this.messagingCardSelections;
    }

    @NotNull
    public final String getPageTitle() {
        return this.pageTitle;
    }

    public final boolean getShouldGoBack() {
        return this.shouldGoBack;
    }

    public int hashCode() {
        int iHashCode = ((((((((Boolean.hashCode(this.isLoading) * 31) + this.checkInContent.hashCode()) * 31) + Boolean.hashCode(this.isAlreadyCheckedIn)) * 31) + Boolean.hashCode(this.isCheckInSuccess)) * 31) + Boolean.hashCode(this.shouldGoBack)) * 31;
        CheckInMainError checkInMainError = this.checkInError;
        int iHashCode2 = (iHashCode + (checkInMainError == null ? 0 : checkInMainError.hashCode())) * 31;
        CheckInMainScreenCopies checkInMainScreenCopies = this.checkInHomeScreenCopies;
        int iHashCode3 = (iHashCode2 + (checkInMainScreenCopies == null ? 0 : checkInMainScreenCopies.hashCode())) * 31;
        CheckInMainScreenCardsCopies checkInMainScreenCardsCopies = this.checkInHomeScreenCardsCopies;
        return ((((((((((iHashCode3 + (checkInMainScreenCardsCopies != null ? checkInMainScreenCardsCopies.hashCode() : 0)) * 31) + this.messagingCardSelections.hashCode()) * 31) + this.loggedInUserName.hashCode()) * 31) + this.checkInSource.hashCode()) * 31) + this.loaderText.hashCode()) * 31) + this.pageTitle.hashCode();
    }

    public final boolean isAlreadyCheckedIn() {
        return this.isAlreadyCheckedIn;
    }

    public final boolean isCheckInSuccess() {
        return this.isCheckInSuccess;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    @NotNull
    public String toString() {
        return "CheckInMainState(isLoading=" + this.isLoading + ", checkInContent=" + this.checkInContent + ", isAlreadyCheckedIn=" + this.isAlreadyCheckedIn + ", isCheckInSuccess=" + this.isCheckInSuccess + ", shouldGoBack=" + this.shouldGoBack + ", checkInError=" + this.checkInError + ", checkInHomeScreenCopies=" + this.checkInHomeScreenCopies + ", checkInHomeScreenCardsCopies=" + this.checkInHomeScreenCardsCopies + ", messagingCardSelections=" + this.messagingCardSelections + ", loggedInUserName=" + this.loggedInUserName + ", checkInSource=" + this.checkInSource + ", loaderText=" + this.loaderText + ", pageTitle=" + this.pageTitle + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CheckInMainState(boolean z, @NotNull List<? extends CheckInInfo> list, boolean z2, boolean z3, boolean z4, @Nullable CheckInMainError checkInMainError, @Nullable CheckInMainScreenCopies checkInMainScreenCopies, @Nullable CheckInMainScreenCardsCopies checkInMainScreenCardsCopies, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(list, "checkInContent");
        Intrinsics.checkNotNullParameter(str, "messagingCardSelections");
        Intrinsics.checkNotNullParameter(str2, "loggedInUserName");
        Intrinsics.checkNotNullParameter(str3, OlciNewRelicUtils.CHECK_IN_SOURCE);
        Intrinsics.checkNotNullParameter(str4, "loaderText");
        Intrinsics.checkNotNullParameter(str5, "pageTitle");
        this.isLoading = z;
        this.checkInContent = list;
        this.isAlreadyCheckedIn = z2;
        this.isCheckInSuccess = z3;
        this.shouldGoBack = z4;
        this.checkInError = checkInMainError;
        this.checkInHomeScreenCopies = checkInMainScreenCopies;
        this.checkInHomeScreenCardsCopies = checkInMainScreenCardsCopies;
        this.messagingCardSelections = str;
        this.loggedInUserName = str2;
        this.checkInSource = str3;
        this.loaderText = str4;
        this.pageTitle = str5;
    }

    public /* synthetic */ CheckInMainState(boolean z, List list, boolean z2, boolean z3, boolean z4, CheckInMainError checkInMainError, CheckInMainScreenCopies checkInMainScreenCopies, CheckInMainScreenCardsCopies checkInMainScreenCardsCopies, String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) == 0 ? z4 : false, (i & 32) != 0 ? null : checkInMainError, (i & 64) != 0 ? null : checkInMainScreenCopies, (i & Gestures.TYPE_LONG_PRESS) == 0 ? checkInMainScreenCardsCopies : null, (i & 256) != 0 ? "" : str, (i & 512) != 0 ? "" : str2, (i & 1024) != 0 ? "Undefined" : str3, (i & 2048) != 0 ? "" : str4, (i & 4096) != 0 ? "" : str5);
    }
}
