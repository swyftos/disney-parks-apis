package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.common.model.CarouselCard;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.jingle_filetransfer.element.Range;

/* JADX INFO: compiled from: CarouselCardItemRM.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\nJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0019\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CarouselCardItemRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/CarouselCard;", "carouselCard", "", "index", Range.ATTR_LENGTH, "<init>", "(Lcom/go/disney/disneycruise/common/model/CarouselCard;II)V", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/CarouselCard;", "getCarouselCard", "()Lcom/go/disney/disneycruise/common/model/CarouselCard;", "I", "getIndex", "getLength", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CarouselCardItemRM implements RecyclerViewType {
    private final CarouselCard carouselCard;
    private final int index;
    private final int length;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarouselCardItemRM)) {
            return false;
        }
        CarouselCardItemRM carouselCardItemRM = (CarouselCardItemRM) other;
        return Intrinsics.areEqual(this.carouselCard, carouselCardItemRM.carouselCard) && this.index == carouselCardItemRM.index && this.length == carouselCardItemRM.length;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    /* JADX INFO: renamed from: getViewType */
    public int getRecyclerViewType() {
        return 167;
    }

    public int hashCode() {
        return (((this.carouselCard.hashCode() * 31) + Integer.hashCode(this.index)) * 31) + Integer.hashCode(this.length);
    }

    public String toString() {
        return "CarouselCardItemRM(carouselCard=" + this.carouselCard + ", index=" + this.index + ", length=" + this.length + ')';
    }

    public CarouselCardItemRM(CarouselCard carouselCard, int i, int i2) {
        Intrinsics.checkNotNullParameter(carouselCard, "carouselCard");
        this.carouselCard = carouselCard;
        this.index = i;
        this.length = i2;
    }

    public final CarouselCard getCarouselCard() {
        return this.carouselCard;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getLength() {
        return this.length;
    }
}
