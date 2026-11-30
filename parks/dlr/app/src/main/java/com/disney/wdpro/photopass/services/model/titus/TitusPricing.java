package com.disney.wdpro.photopass.services.model.titus;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/titus/TitusPricing;", "", "subTotal", "", "tax", "total", "currency", "", "<init>", "(FFFLjava/lang/String;)V", "getSubTotal", "()F", "getTax", "getTotal", "getCurrency", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class TitusPricing {

    @NotNull
    private final String currency;
    private final float subTotal;
    private final float tax;
    private final float total;

    public TitusPricing(float f, float f2, float f3, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "currency");
        this.subTotal = f;
        this.tax = f2;
        this.total = f3;
        this.currency = str;
    }

    public static /* synthetic */ TitusPricing copy$default(TitusPricing titusPricing, float f, float f2, float f3, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            f = titusPricing.subTotal;
        }
        if ((i & 2) != 0) {
            f2 = titusPricing.tax;
        }
        if ((i & 4) != 0) {
            f3 = titusPricing.total;
        }
        if ((i & 8) != 0) {
            str = titusPricing.currency;
        }
        return titusPricing.copy(f, f2, f3, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getSubTotal() {
        return this.subTotal;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTax() {
        return this.tax;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getTotal() {
        return this.total;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final TitusPricing copy(float subTotal, float tax, float total, @NotNull String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new TitusPricing(subTotal, tax, total, currency);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitusPricing)) {
            return false;
        }
        TitusPricing titusPricing = (TitusPricing) other;
        return Float.compare(this.subTotal, titusPricing.subTotal) == 0 && Float.compare(this.tax, titusPricing.tax) == 0 && Float.compare(this.total, titusPricing.total) == 0 && Intrinsics.areEqual(this.currency, titusPricing.currency);
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    public final float getSubTotal() {
        return this.subTotal;
    }

    public final float getTax() {
        return this.tax;
    }

    public final float getTotal() {
        return this.total;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.subTotal) * 31) + Float.hashCode(this.tax)) * 31) + Float.hashCode(this.total)) * 31) + this.currency.hashCode();
    }

    @NotNull
    public String toString() {
        return "TitusPricing(subTotal=" + this.subTotal + ", tax=" + this.tax + ", total=" + this.total + ", currency=" + this.currency + ")";
    }
}
