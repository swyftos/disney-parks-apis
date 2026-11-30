package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ResortMessagingData;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b&\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J{\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005HÆ\u0001J\u0013\u0010,\u001a\u00020\u00032\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\nHÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015¨\u00060"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/ResortMessagingScreenState;", "", "isLoading", "", ResortConfigurationModel.ERROR_KEY, "", "staticData", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ResortMessagingData;", "isClickEnabled", "selectedOption", "", "emailInput", "numberInput", "emailError", "mobileNumberError", "emailErrorText", "mobileNumberErrorText", "<init>", "(ZLjava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ResortMessagingData;ZILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V", "()Z", "getError", "()Ljava/lang/String;", "getStaticData", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ResortMessagingData;", "getSelectedOption", "()I", "getEmailInput", "getNumberInput", "getEmailError", "getMobileNumberError", "getEmailErrorText", "getMobileNumberErrorText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ResortMessagingScreenState {
    public static final int $stable = 0;
    private final boolean emailError;

    @NotNull
    private final String emailErrorText;

    @NotNull
    private final String emailInput;

    @Nullable
    private final String error;
    private final boolean isClickEnabled;
    private final boolean isLoading;
    private final boolean mobileNumberError;

    @NotNull
    private final String mobileNumberErrorText;

    @NotNull
    private final String numberInput;
    private final int selectedOption;

    @Nullable
    private final ResortMessagingData staticData;

    public ResortMessagingScreenState() {
        this(false, null, null, false, 0, null, null, false, false, null, null, 2047, null);
    }

    public static /* synthetic */ ResortMessagingScreenState copy$default(ResortMessagingScreenState resortMessagingScreenState, boolean z, String str, ResortMessagingData resortMessagingData, boolean z2, int i, String str2, String str3, boolean z3, boolean z4, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = resortMessagingScreenState.isLoading;
        }
        if ((i2 & 2) != 0) {
            str = resortMessagingScreenState.error;
        }
        if ((i2 & 4) != 0) {
            resortMessagingData = resortMessagingScreenState.staticData;
        }
        if ((i2 & 8) != 0) {
            z2 = resortMessagingScreenState.isClickEnabled;
        }
        if ((i2 & 16) != 0) {
            i = resortMessagingScreenState.selectedOption;
        }
        if ((i2 & 32) != 0) {
            str2 = resortMessagingScreenState.emailInput;
        }
        if ((i2 & 64) != 0) {
            str3 = resortMessagingScreenState.numberInput;
        }
        if ((i2 & Gestures.TYPE_LONG_PRESS) != 0) {
            z3 = resortMessagingScreenState.emailError;
        }
        if ((i2 & 256) != 0) {
            z4 = resortMessagingScreenState.mobileNumberError;
        }
        if ((i2 & 512) != 0) {
            str4 = resortMessagingScreenState.emailErrorText;
        }
        if ((i2 & 1024) != 0) {
            str5 = resortMessagingScreenState.mobileNumberErrorText;
        }
        String str6 = str4;
        String str7 = str5;
        boolean z5 = z3;
        boolean z6 = z4;
        String str8 = str2;
        String str9 = str3;
        int i3 = i;
        ResortMessagingData resortMessagingData2 = resortMessagingData;
        return resortMessagingScreenState.copy(z, str, resortMessagingData2, z2, i3, str8, str9, z5, z6, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getEmailErrorText() {
        return this.emailErrorText;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMobileNumberErrorText() {
        return this.mobileNumberErrorText;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getError() {
        return this.error;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ResortMessagingData getStaticData() {
        return this.staticData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsClickEnabled() {
        return this.isClickEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getSelectedOption() {
        return this.selectedOption;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEmailInput() {
        return this.emailInput;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNumberInput() {
        return this.numberInput;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getEmailError() {
        return this.emailError;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getMobileNumberError() {
        return this.mobileNumberError;
    }

    @NotNull
    public final ResortMessagingScreenState copy(boolean isLoading, @Nullable String error, @Nullable ResortMessagingData staticData, boolean isClickEnabled, int selectedOption, @NotNull String emailInput, @NotNull String numberInput, boolean emailError, boolean mobileNumberError, @NotNull String emailErrorText, @NotNull String mobileNumberErrorText) {
        Intrinsics.checkNotNullParameter(emailInput, "emailInput");
        Intrinsics.checkNotNullParameter(numberInput, "numberInput");
        Intrinsics.checkNotNullParameter(emailErrorText, "emailErrorText");
        Intrinsics.checkNotNullParameter(mobileNumberErrorText, "mobileNumberErrorText");
        return new ResortMessagingScreenState(isLoading, error, staticData, isClickEnabled, selectedOption, emailInput, numberInput, emailError, mobileNumberError, emailErrorText, mobileNumberErrorText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResortMessagingScreenState)) {
            return false;
        }
        ResortMessagingScreenState resortMessagingScreenState = (ResortMessagingScreenState) other;
        return this.isLoading == resortMessagingScreenState.isLoading && Intrinsics.areEqual(this.error, resortMessagingScreenState.error) && Intrinsics.areEqual(this.staticData, resortMessagingScreenState.staticData) && this.isClickEnabled == resortMessagingScreenState.isClickEnabled && this.selectedOption == resortMessagingScreenState.selectedOption && Intrinsics.areEqual(this.emailInput, resortMessagingScreenState.emailInput) && Intrinsics.areEqual(this.numberInput, resortMessagingScreenState.numberInput) && this.emailError == resortMessagingScreenState.emailError && this.mobileNumberError == resortMessagingScreenState.mobileNumberError && Intrinsics.areEqual(this.emailErrorText, resortMessagingScreenState.emailErrorText) && Intrinsics.areEqual(this.mobileNumberErrorText, resortMessagingScreenState.mobileNumberErrorText);
    }

    public final boolean getEmailError() {
        return this.emailError;
    }

    @NotNull
    public final String getEmailErrorText() {
        return this.emailErrorText;
    }

    @NotNull
    public final String getEmailInput() {
        return this.emailInput;
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    public final boolean getMobileNumberError() {
        return this.mobileNumberError;
    }

    @NotNull
    public final String getMobileNumberErrorText() {
        return this.mobileNumberErrorText;
    }

    @NotNull
    public final String getNumberInput() {
        return this.numberInput;
    }

    public final int getSelectedOption() {
        return this.selectedOption;
    }

    @Nullable
    public final ResortMessagingData getStaticData() {
        return this.staticData;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        String str = this.error;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ResortMessagingData resortMessagingData = this.staticData;
        return ((((((((((((((((iHashCode2 + (resortMessagingData != null ? resortMessagingData.hashCode() : 0)) * 31) + Boolean.hashCode(this.isClickEnabled)) * 31) + Integer.hashCode(this.selectedOption)) * 31) + this.emailInput.hashCode()) * 31) + this.numberInput.hashCode()) * 31) + Boolean.hashCode(this.emailError)) * 31) + Boolean.hashCode(this.mobileNumberError)) * 31) + this.emailErrorText.hashCode()) * 31) + this.mobileNumberErrorText.hashCode();
    }

    public final boolean isClickEnabled() {
        return this.isClickEnabled;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    @NotNull
    public String toString() {
        return "ResortMessagingScreenState(isLoading=" + this.isLoading + ", error=" + this.error + ", staticData=" + this.staticData + ", isClickEnabled=" + this.isClickEnabled + ", selectedOption=" + this.selectedOption + ", emailInput=" + this.emailInput + ", numberInput=" + this.numberInput + ", emailError=" + this.emailError + ", mobileNumberError=" + this.mobileNumberError + ", emailErrorText=" + this.emailErrorText + ", mobileNumberErrorText=" + this.mobileNumberErrorText + ")";
    }

    public ResortMessagingScreenState(boolean z, @Nullable String str, @Nullable ResortMessagingData resortMessagingData, boolean z2, int i, @NotNull String str2, @NotNull String str3, boolean z3, boolean z4, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str2, "emailInput");
        Intrinsics.checkNotNullParameter(str3, "numberInput");
        Intrinsics.checkNotNullParameter(str4, "emailErrorText");
        Intrinsics.checkNotNullParameter(str5, "mobileNumberErrorText");
        this.isLoading = z;
        this.error = str;
        this.staticData = resortMessagingData;
        this.isClickEnabled = z2;
        this.selectedOption = i;
        this.emailInput = str2;
        this.numberInput = str3;
        this.emailError = z3;
        this.mobileNumberError = z4;
        this.emailErrorText = str4;
        this.mobileNumberErrorText = str5;
    }

    public /* synthetic */ ResortMessagingScreenState(boolean z, String str, ResortMessagingData resortMessagingData, boolean z2, int i, String str2, String str3, boolean z3, boolean z4, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : resortMessagingData, (i2 & 8) != 0 ? true : z2, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? "" : str2, (i2 & 64) != 0 ? "" : str3, (i2 & Gestures.TYPE_LONG_PRESS) != 0 ? false : z3, (i2 & 256) != 0 ? false : z4, (i2 & 512) != 0 ? "" : str4, (i2 & 1024) != 0 ? "" : str5);
    }
}
