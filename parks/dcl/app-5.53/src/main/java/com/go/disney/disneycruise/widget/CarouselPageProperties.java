package com.go.disney.disneycruise.widget;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;

/* JADX INFO: compiled from: CarouselPageProperties.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/widget/CarouselPageProperties;", "", "", "showTitle", "showShadow", "", "placeholderResId", "<init>", "(ZZI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getShowTitle", "()Z", "getShowShadow", "I", "getPlaceholderResId", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class CarouselPageProperties {
    private final int placeholderResId;
    private final boolean showShadow;
    private final boolean showTitle;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarouselPageProperties)) {
            return false;
        }
        CarouselPageProperties carouselPageProperties = (CarouselPageProperties) other;
        return this.showTitle == carouselPageProperties.showTitle && this.showShadow == carouselPageProperties.showShadow && this.placeholderResId == carouselPageProperties.placeholderResId;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.showTitle) * 31) + Boolean.hashCode(this.showShadow)) * 31) + Integer.hashCode(this.placeholderResId);
    }

    public String toString() {
        return "CarouselPageProperties(showTitle=" + this.showTitle + ", showShadow=" + this.showShadow + ", placeholderResId=" + this.placeholderResId + ')';
    }

    public CarouselPageProperties(boolean z, boolean z2, int i) {
        this.showTitle = z;
        this.showShadow = z2;
        this.placeholderResId = i;
    }

    public final boolean getShowTitle() {
        return this.showTitle;
    }

    public final boolean getShowShadow() {
        return this.showShadow;
    }

    public final int getPlaceholderResId() {
        return this.placeholderResId;
    }
}
