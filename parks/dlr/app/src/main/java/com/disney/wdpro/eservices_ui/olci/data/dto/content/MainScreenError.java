package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/MainScreenError;", "", "genericErrorMessage", "", "troubleSavingRequestTitle", "troubleSavingRequestMessage", "invalidCreditCardMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGenericErrorMessage", "()Ljava/lang/String;", "getTroubleSavingRequestTitle", "getTroubleSavingRequestMessage", "getInvalidCreditCardMessage", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MainScreenError {
    public static final int $stable = 0;

    @Nullable
    private final String genericErrorMessage;

    @Nullable
    private final String invalidCreditCardMessage;

    @Nullable
    private final String troubleSavingRequestMessage;

    @Nullable
    private final String troubleSavingRequestTitle;

    public MainScreenError(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.genericErrorMessage = str;
        this.troubleSavingRequestTitle = str2;
        this.troubleSavingRequestMessage = str3;
        this.invalidCreditCardMessage = str4;
    }

    public static /* synthetic */ MainScreenError copy$default(MainScreenError mainScreenError, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mainScreenError.genericErrorMessage;
        }
        if ((i & 2) != 0) {
            str2 = mainScreenError.troubleSavingRequestTitle;
        }
        if ((i & 4) != 0) {
            str3 = mainScreenError.troubleSavingRequestMessage;
        }
        if ((i & 8) != 0) {
            str4 = mainScreenError.invalidCreditCardMessage;
        }
        return mainScreenError.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGenericErrorMessage() {
        return this.genericErrorMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTroubleSavingRequestTitle() {
        return this.troubleSavingRequestTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTroubleSavingRequestMessage() {
        return this.troubleSavingRequestMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInvalidCreditCardMessage() {
        return this.invalidCreditCardMessage;
    }

    @NotNull
    public final MainScreenError copy(@Nullable String genericErrorMessage, @Nullable String troubleSavingRequestTitle, @Nullable String troubleSavingRequestMessage, @Nullable String invalidCreditCardMessage) {
        return new MainScreenError(genericErrorMessage, troubleSavingRequestTitle, troubleSavingRequestMessage, invalidCreditCardMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MainScreenError)) {
            return false;
        }
        MainScreenError mainScreenError = (MainScreenError) other;
        return Intrinsics.areEqual(this.genericErrorMessage, mainScreenError.genericErrorMessage) && Intrinsics.areEqual(this.troubleSavingRequestTitle, mainScreenError.troubleSavingRequestTitle) && Intrinsics.areEqual(this.troubleSavingRequestMessage, mainScreenError.troubleSavingRequestMessage) && Intrinsics.areEqual(this.invalidCreditCardMessage, mainScreenError.invalidCreditCardMessage);
    }

    @Nullable
    public final String getGenericErrorMessage() {
        return this.genericErrorMessage;
    }

    @Nullable
    public final String getInvalidCreditCardMessage() {
        return this.invalidCreditCardMessage;
    }

    @Nullable
    public final String getTroubleSavingRequestMessage() {
        return this.troubleSavingRequestMessage;
    }

    @Nullable
    public final String getTroubleSavingRequestTitle() {
        return this.troubleSavingRequestTitle;
    }

    public int hashCode() {
        String str = this.genericErrorMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.troubleSavingRequestTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.troubleSavingRequestMessage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.invalidCreditCardMessage;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MainScreenError(genericErrorMessage=" + this.genericErrorMessage + ", troubleSavingRequestTitle=" + this.troubleSavingRequestTitle + ", troubleSavingRequestMessage=" + this.troubleSavingRequestMessage + ", invalidCreditCardMessage=" + this.invalidCreditCardMessage + ")";
    }
}
