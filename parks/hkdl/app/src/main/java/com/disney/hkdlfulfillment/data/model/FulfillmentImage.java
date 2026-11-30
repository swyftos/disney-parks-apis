package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.squareup.moshi.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u0007\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/FulfillmentImage;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "svg", "png", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/hkdlfulfillment/data/model/FulfillmentImage;", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getSvg", "b", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class FulfillmentImage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String svg;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String png;

    public FulfillmentImage(@d(name = "svg") String str, @d(name = "png") String str2) {
        Intrinsics.checkNotNullParameter(str, "svg");
        Intrinsics.checkNotNullParameter(str2, "png");
        this.svg = str;
        this.png = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getPng() {
        return this.png;
    }

    public final FulfillmentImage copy(@d(name = "svg") String svg, @d(name = "png") String png) {
        Intrinsics.checkNotNullParameter(svg, "svg");
        Intrinsics.checkNotNullParameter(png, "png");
        return new FulfillmentImage(svg, png);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FulfillmentImage)) {
            return false;
        }
        FulfillmentImage fulfillmentImage = (FulfillmentImage) other;
        return Intrinsics.areEqual(this.svg, fulfillmentImage.svg) && Intrinsics.areEqual(this.png, fulfillmentImage.png);
    }

    public int hashCode() {
        return (this.svg.hashCode() * 31) + this.png.hashCode();
    }

    public String toString() {
        return "FulfillmentImage(svg=" + this.svg + ", png=" + this.png + ")";
    }
}
