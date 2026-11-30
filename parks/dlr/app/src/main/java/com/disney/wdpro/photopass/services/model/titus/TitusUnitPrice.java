package com.disney.wdpro.photopass.services.model.titus;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/titus/TitusUnitPrice;", "", "amount", "", "currency", "", "<init>", "(FLjava/lang/String;)V", "getAmount", "()F", "getCurrency", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class TitusUnitPrice {
    private final float amount;

    @NotNull
    private final String currency;

    public TitusUnitPrice(float f, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "currency");
        this.amount = f;
        this.currency = str;
    }

    public static /* synthetic */ TitusUnitPrice copy$default(TitusUnitPrice titusUnitPrice, float f, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            f = titusUnitPrice.amount;
        }
        if ((i & 2) != 0) {
            str = titusUnitPrice.currency;
        }
        return titusUnitPrice.copy(f, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getAmount() {
        return this.amount;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final TitusUnitPrice copy(float amount, @NotNull String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new TitusUnitPrice(amount, currency);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitusUnitPrice)) {
            return false;
        }
        TitusUnitPrice titusUnitPrice = (TitusUnitPrice) other;
        return Float.compare(this.amount, titusUnitPrice.amount) == 0 && Intrinsics.areEqual(this.currency, titusUnitPrice.currency);
    }

    public final float getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    public int hashCode() {
        return (Float.hashCode(this.amount) * 31) + this.currency.hashCode();
    }

    @NotNull
    public String toString() {
        return "TitusUnitPrice(amount=" + this.amount + ", currency=" + this.currency + ")";
    }
}
