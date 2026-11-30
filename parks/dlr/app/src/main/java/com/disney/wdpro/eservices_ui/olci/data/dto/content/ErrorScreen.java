package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;", "", "troubleLoadingTitle", "", "troubleLoadingDescription", "tryAgainButtonText", "guestNotFoundTitle", "guestNotFoundDescription", "goToDisneyButtonText", "goToDisneyButtonLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTroubleLoadingTitle", "()Ljava/lang/String;", "getTroubleLoadingDescription", "getTryAgainButtonText", "getGuestNotFoundTitle", "getGuestNotFoundDescription", "getGoToDisneyButtonText", "getGoToDisneyButtonLink", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ErrorScreen {
    public static final int $stable = 0;

    @Nullable
    private final String goToDisneyButtonLink;

    @Nullable
    private final String goToDisneyButtonText;

    @Nullable
    private final String guestNotFoundDescription;

    @Nullable
    private final String guestNotFoundTitle;

    @Nullable
    private final String troubleLoadingDescription;

    @Nullable
    private final String troubleLoadingTitle;

    @Nullable
    private final String tryAgainButtonText;

    public ErrorScreen(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.troubleLoadingTitle = str;
        this.troubleLoadingDescription = str2;
        this.tryAgainButtonText = str3;
        this.guestNotFoundTitle = str4;
        this.guestNotFoundDescription = str5;
        this.goToDisneyButtonText = str6;
        this.goToDisneyButtonLink = str7;
    }

    public static /* synthetic */ ErrorScreen copy$default(ErrorScreen errorScreen, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = errorScreen.troubleLoadingTitle;
        }
        if ((i & 2) != 0) {
            str2 = errorScreen.troubleLoadingDescription;
        }
        if ((i & 4) != 0) {
            str3 = errorScreen.tryAgainButtonText;
        }
        if ((i & 8) != 0) {
            str4 = errorScreen.guestNotFoundTitle;
        }
        if ((i & 16) != 0) {
            str5 = errorScreen.guestNotFoundDescription;
        }
        if ((i & 32) != 0) {
            str6 = errorScreen.goToDisneyButtonText;
        }
        if ((i & 64) != 0) {
            str7 = errorScreen.goToDisneyButtonLink;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return errorScreen.copy(str, str2, str11, str4, str10, str8, str9);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTroubleLoadingTitle() {
        return this.troubleLoadingTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTroubleLoadingDescription() {
        return this.troubleLoadingDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTryAgainButtonText() {
        return this.tryAgainButtonText;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGuestNotFoundTitle() {
        return this.guestNotFoundTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGuestNotFoundDescription() {
        return this.guestNotFoundDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getGoToDisneyButtonText() {
        return this.goToDisneyButtonText;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGoToDisneyButtonLink() {
        return this.goToDisneyButtonLink;
    }

    @NotNull
    public final ErrorScreen copy(@Nullable String troubleLoadingTitle, @Nullable String troubleLoadingDescription, @Nullable String tryAgainButtonText, @Nullable String guestNotFoundTitle, @Nullable String guestNotFoundDescription, @Nullable String goToDisneyButtonText, @Nullable String goToDisneyButtonLink) {
        return new ErrorScreen(troubleLoadingTitle, troubleLoadingDescription, tryAgainButtonText, guestNotFoundTitle, guestNotFoundDescription, goToDisneyButtonText, goToDisneyButtonLink);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorScreen)) {
            return false;
        }
        ErrorScreen errorScreen = (ErrorScreen) other;
        return Intrinsics.areEqual(this.troubleLoadingTitle, errorScreen.troubleLoadingTitle) && Intrinsics.areEqual(this.troubleLoadingDescription, errorScreen.troubleLoadingDescription) && Intrinsics.areEqual(this.tryAgainButtonText, errorScreen.tryAgainButtonText) && Intrinsics.areEqual(this.guestNotFoundTitle, errorScreen.guestNotFoundTitle) && Intrinsics.areEqual(this.guestNotFoundDescription, errorScreen.guestNotFoundDescription) && Intrinsics.areEqual(this.goToDisneyButtonText, errorScreen.goToDisneyButtonText) && Intrinsics.areEqual(this.goToDisneyButtonLink, errorScreen.goToDisneyButtonLink);
    }

    @Nullable
    public final String getGoToDisneyButtonLink() {
        return this.goToDisneyButtonLink;
    }

    @Nullable
    public final String getGoToDisneyButtonText() {
        return this.goToDisneyButtonText;
    }

    @Nullable
    public final String getGuestNotFoundDescription() {
        return this.guestNotFoundDescription;
    }

    @Nullable
    public final String getGuestNotFoundTitle() {
        return this.guestNotFoundTitle;
    }

    @Nullable
    public final String getTroubleLoadingDescription() {
        return this.troubleLoadingDescription;
    }

    @Nullable
    public final String getTroubleLoadingTitle() {
        return this.troubleLoadingTitle;
    }

    @Nullable
    public final String getTryAgainButtonText() {
        return this.tryAgainButtonText;
    }

    public int hashCode() {
        String str = this.troubleLoadingTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.troubleLoadingDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tryAgainButtonText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.guestNotFoundTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.guestNotFoundDescription;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.goToDisneyButtonText;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.goToDisneyButtonLink;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ErrorScreen(troubleLoadingTitle=" + this.troubleLoadingTitle + ", troubleLoadingDescription=" + this.troubleLoadingDescription + ", tryAgainButtonText=" + this.tryAgainButtonText + ", guestNotFoundTitle=" + this.guestNotFoundTitle + ", guestNotFoundDescription=" + this.guestNotFoundDescription + ", goToDisneyButtonText=" + this.goToDisneyButtonText + ", goToDisneyButtonLink=" + this.goToDisneyButtonLink + ")";
    }
}
