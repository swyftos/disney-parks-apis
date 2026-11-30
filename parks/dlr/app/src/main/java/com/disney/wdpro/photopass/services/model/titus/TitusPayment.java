package com.disney.wdpro.photopass.services.model.titus;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/titus/TitusPayment;", "", "authorizationCode", "", "paymentMethod", "rrn", "rrnKey", "amount", "", "currency", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;)V", "getAuthorizationCode", "()Ljava/lang/String;", "getPaymentMethod", "getRrn", "getRrnKey", "getAmount", "()F", "getCurrency", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class TitusPayment {
    private final float amount;

    @NotNull
    private final String authorizationCode;

    @NotNull
    private final String currency;

    @NotNull
    private final String paymentMethod;

    @NotNull
    private final String rrn;

    @NotNull
    private final String rrnKey;

    public TitusPayment(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, float f, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "authorizationCode");
        Intrinsics.checkNotNullParameter(str2, "paymentMethod");
        Intrinsics.checkNotNullParameter(str3, "rrn");
        Intrinsics.checkNotNullParameter(str4, "rrnKey");
        Intrinsics.checkNotNullParameter(str5, "currency");
        this.authorizationCode = str;
        this.paymentMethod = str2;
        this.rrn = str3;
        this.rrnKey = str4;
        this.amount = f;
        this.currency = str5;
    }

    public static /* synthetic */ TitusPayment copy$default(TitusPayment titusPayment, String str, String str2, String str3, String str4, float f, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = titusPayment.authorizationCode;
        }
        if ((i & 2) != 0) {
            str2 = titusPayment.paymentMethod;
        }
        if ((i & 4) != 0) {
            str3 = titusPayment.rrn;
        }
        if ((i & 8) != 0) {
            str4 = titusPayment.rrnKey;
        }
        if ((i & 16) != 0) {
            f = titusPayment.amount;
        }
        if ((i & 32) != 0) {
            str5 = titusPayment.currency;
        }
        float f2 = f;
        String str6 = str5;
        return titusPayment.copy(str, str2, str3, str4, f2, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAuthorizationCode() {
        return this.authorizationCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRrn() {
        return this.rrn;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRrnKey() {
        return this.rrnKey;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getAmount() {
        return this.amount;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final TitusPayment copy(@NotNull String authorizationCode, @NotNull String paymentMethod, @NotNull String rrn, @NotNull String rrnKey, float amount, @NotNull String currency) {
        Intrinsics.checkNotNullParameter(authorizationCode, "authorizationCode");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(rrn, "rrn");
        Intrinsics.checkNotNullParameter(rrnKey, "rrnKey");
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new TitusPayment(authorizationCode, paymentMethod, rrn, rrnKey, amount, currency);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitusPayment)) {
            return false;
        }
        TitusPayment titusPayment = (TitusPayment) other;
        return Intrinsics.areEqual(this.authorizationCode, titusPayment.authorizationCode) && Intrinsics.areEqual(this.paymentMethod, titusPayment.paymentMethod) && Intrinsics.areEqual(this.rrn, titusPayment.rrn) && Intrinsics.areEqual(this.rrnKey, titusPayment.rrnKey) && Float.compare(this.amount, titusPayment.amount) == 0 && Intrinsics.areEqual(this.currency, titusPayment.currency);
    }

    public final float getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getAuthorizationCode() {
        return this.authorizationCode;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    @NotNull
    public final String getRrn() {
        return this.rrn;
    }

    @NotNull
    public final String getRrnKey() {
        return this.rrnKey;
    }

    public int hashCode() {
        return (((((((((this.authorizationCode.hashCode() * 31) + this.paymentMethod.hashCode()) * 31) + this.rrn.hashCode()) * 31) + this.rrnKey.hashCode()) * 31) + Float.hashCode(this.amount)) * 31) + this.currency.hashCode();
    }

    @NotNull
    public String toString() {
        return "TitusPayment(authorizationCode=" + this.authorizationCode + ", paymentMethod=" + this.paymentMethod + ", rrn=" + this.rrn + ", rrnKey=" + this.rrnKey + ", amount=" + this.amount + ", currency=" + this.currency + ")";
    }
}
