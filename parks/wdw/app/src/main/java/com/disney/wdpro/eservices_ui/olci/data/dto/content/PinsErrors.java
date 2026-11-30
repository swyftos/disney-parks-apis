package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsErrors;", "", "pinGeneralTitleError", "", "pinGeneralMessageError", "confirmPinRequired", "pinMismatchError", "pinInvalid", "pinInvalidConfirmation", "pinSecuentialError", "pinRepeatedError", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPinGeneralTitleError", "()Ljava/lang/String;", "getPinGeneralMessageError", "getConfirmPinRequired", "getPinMismatchError", "getPinInvalid", "getPinInvalidConfirmation", "getPinSecuentialError", "getPinRepeatedError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PinsErrors {
    public static final int $stable = 0;

    @Nullable
    private final String confirmPinRequired;

    @Nullable
    private final String pinGeneralMessageError;

    @Nullable
    private final String pinGeneralTitleError;

    @Nullable
    private final String pinInvalid;

    @Nullable
    private final String pinInvalidConfirmation;

    @Nullable
    private final String pinMismatchError;

    @Nullable
    private final String pinRepeatedError;

    @Nullable
    private final String pinSecuentialError;

    public PinsErrors(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.pinGeneralTitleError = str;
        this.pinGeneralMessageError = str2;
        this.confirmPinRequired = str3;
        this.pinMismatchError = str4;
        this.pinInvalid = str5;
        this.pinInvalidConfirmation = str6;
        this.pinSecuentialError = str7;
        this.pinRepeatedError = str8;
    }

    public static /* synthetic */ PinsErrors copy$default(PinsErrors pinsErrors, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pinsErrors.pinGeneralTitleError;
        }
        if ((i & 2) != 0) {
            str2 = pinsErrors.pinGeneralMessageError;
        }
        if ((i & 4) != 0) {
            str3 = pinsErrors.confirmPinRequired;
        }
        if ((i & 8) != 0) {
            str4 = pinsErrors.pinMismatchError;
        }
        if ((i & 16) != 0) {
            str5 = pinsErrors.pinInvalid;
        }
        if ((i & 32) != 0) {
            str6 = pinsErrors.pinInvalidConfirmation;
        }
        if ((i & 64) != 0) {
            str7 = pinsErrors.pinSecuentialError;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str8 = pinsErrors.pinRepeatedError;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return pinsErrors.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPinGeneralTitleError() {
        return this.pinGeneralTitleError;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPinGeneralMessageError() {
        return this.pinGeneralMessageError;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConfirmPinRequired() {
        return this.confirmPinRequired;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPinMismatchError() {
        return this.pinMismatchError;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPinInvalid() {
        return this.pinInvalid;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPinInvalidConfirmation() {
        return this.pinInvalidConfirmation;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPinSecuentialError() {
        return this.pinSecuentialError;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPinRepeatedError() {
        return this.pinRepeatedError;
    }

    @NotNull
    public final PinsErrors copy(@Nullable String pinGeneralTitleError, @Nullable String pinGeneralMessageError, @Nullable String confirmPinRequired, @Nullable String pinMismatchError, @Nullable String pinInvalid, @Nullable String pinInvalidConfirmation, @Nullable String pinSecuentialError, @Nullable String pinRepeatedError) {
        return new PinsErrors(pinGeneralTitleError, pinGeneralMessageError, confirmPinRequired, pinMismatchError, pinInvalid, pinInvalidConfirmation, pinSecuentialError, pinRepeatedError);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinsErrors)) {
            return false;
        }
        PinsErrors pinsErrors = (PinsErrors) other;
        return Intrinsics.areEqual(this.pinGeneralTitleError, pinsErrors.pinGeneralTitleError) && Intrinsics.areEqual(this.pinGeneralMessageError, pinsErrors.pinGeneralMessageError) && Intrinsics.areEqual(this.confirmPinRequired, pinsErrors.confirmPinRequired) && Intrinsics.areEqual(this.pinMismatchError, pinsErrors.pinMismatchError) && Intrinsics.areEqual(this.pinInvalid, pinsErrors.pinInvalid) && Intrinsics.areEqual(this.pinInvalidConfirmation, pinsErrors.pinInvalidConfirmation) && Intrinsics.areEqual(this.pinSecuentialError, pinsErrors.pinSecuentialError) && Intrinsics.areEqual(this.pinRepeatedError, pinsErrors.pinRepeatedError);
    }

    @Nullable
    public final String getConfirmPinRequired() {
        return this.confirmPinRequired;
    }

    @Nullable
    public final String getPinGeneralMessageError() {
        return this.pinGeneralMessageError;
    }

    @Nullable
    public final String getPinGeneralTitleError() {
        return this.pinGeneralTitleError;
    }

    @Nullable
    public final String getPinInvalid() {
        return this.pinInvalid;
    }

    @Nullable
    public final String getPinInvalidConfirmation() {
        return this.pinInvalidConfirmation;
    }

    @Nullable
    public final String getPinMismatchError() {
        return this.pinMismatchError;
    }

    @Nullable
    public final String getPinRepeatedError() {
        return this.pinRepeatedError;
    }

    @Nullable
    public final String getPinSecuentialError() {
        return this.pinSecuentialError;
    }

    public int hashCode() {
        String str = this.pinGeneralTitleError;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pinGeneralMessageError;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.confirmPinRequired;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pinMismatchError;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.pinInvalid;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.pinInvalidConfirmation;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.pinSecuentialError;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.pinRepeatedError;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PinsErrors(pinGeneralTitleError=" + this.pinGeneralTitleError + ", pinGeneralMessageError=" + this.pinGeneralMessageError + ", confirmPinRequired=" + this.confirmPinRequired + ", pinMismatchError=" + this.pinMismatchError + ", pinInvalid=" + this.pinInvalid + ", pinInvalidConfirmation=" + this.pinInvalidConfirmation + ", pinSecuentialError=" + this.pinSecuentialError + ", pinRepeatedError=" + this.pinRepeatedError + ")";
    }
}
