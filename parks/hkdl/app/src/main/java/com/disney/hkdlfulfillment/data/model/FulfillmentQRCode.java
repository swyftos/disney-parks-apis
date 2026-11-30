package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.squareup.moshi.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/FulfillmentQRCode;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/FulfillmentImage;", "images", "<init>", "(Lcom/disney/hkdlfulfillment/data/model/FulfillmentImage;)V", "copy", "(Lcom/disney/hkdlfulfillment/data/model/FulfillmentImage;)Lcom/disney/hkdlfulfillment/data/model/FulfillmentQRCode;", C4Constants.LogDomain.DEFAULT, "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/disney/hkdlfulfillment/data/model/FulfillmentImage;", "()Lcom/disney/hkdlfulfillment/data/model/FulfillmentImage;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class FulfillmentQRCode {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final FulfillmentImage images;

    public FulfillmentQRCode(@d(name = "images") FulfillmentImage fulfillmentImage) {
        Intrinsics.checkNotNullParameter(fulfillmentImage, "images");
        this.images = fulfillmentImage;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final FulfillmentImage getImages() {
        return this.images;
    }

    public final FulfillmentQRCode copy(@d(name = "images") FulfillmentImage images) {
        Intrinsics.checkNotNullParameter(images, "images");
        return new FulfillmentQRCode(images);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FulfillmentQRCode) && Intrinsics.areEqual(this.images, ((FulfillmentQRCode) other).images);
    }

    public int hashCode() {
        return this.images.hashCode();
    }

    public String toString() {
        return "FulfillmentQRCode(images=" + this.images + ")";
    }
}
