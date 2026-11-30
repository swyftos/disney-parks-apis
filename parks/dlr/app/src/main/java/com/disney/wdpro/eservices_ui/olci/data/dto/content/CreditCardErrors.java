package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CreditCardErrors;", "", "genericTitleError", "", "genericMessageError", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGenericTitleError", "()Ljava/lang/String;", "getGenericMessageError", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreditCardErrors {
    public static final int $stable = 0;

    @Nullable
    private final String genericMessageError;

    @Nullable
    private final String genericTitleError;

    public CreditCardErrors(@Nullable String str, @Nullable String str2) {
        this.genericTitleError = str;
        this.genericMessageError = str2;
    }

    public static /* synthetic */ CreditCardErrors copy$default(CreditCardErrors creditCardErrors, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = creditCardErrors.genericTitleError;
        }
        if ((i & 2) != 0) {
            str2 = creditCardErrors.genericMessageError;
        }
        return creditCardErrors.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGenericTitleError() {
        return this.genericTitleError;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGenericMessageError() {
        return this.genericMessageError;
    }

    @NotNull
    public final CreditCardErrors copy(@Nullable String genericTitleError, @Nullable String genericMessageError) {
        return new CreditCardErrors(genericTitleError, genericMessageError);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardErrors)) {
            return false;
        }
        CreditCardErrors creditCardErrors = (CreditCardErrors) other;
        return Intrinsics.areEqual(this.genericTitleError, creditCardErrors.genericTitleError) && Intrinsics.areEqual(this.genericMessageError, creditCardErrors.genericMessageError);
    }

    @Nullable
    public final String getGenericMessageError() {
        return this.genericMessageError;
    }

    @Nullable
    public final String getGenericTitleError() {
        return this.genericTitleError;
    }

    public int hashCode() {
        String str = this.genericTitleError;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.genericMessageError;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreditCardErrors(genericTitleError=" + this.genericTitleError + ", genericMessageError=" + this.genericMessageError + ")";
    }
}
