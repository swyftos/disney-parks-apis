package com.go.disney.disneycruise.halfstack;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HalfStackDto.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/halfstack/HalfStackDto;", "Ljava/io/Serializable;", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "headerItems", "contentItems", "footerItems", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getHeaderItems", "()Ljava/util/List;", "getContentItems", "getFooterItems", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HalfStackDto implements Serializable {
    private final List<RecyclerViewType> contentItems;
    private final List<RecyclerViewType> footerItems;
    private final List<RecyclerViewType> headerItems;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HalfStackDto)) {
            return false;
        }
        HalfStackDto halfStackDto = (HalfStackDto) other;
        return Intrinsics.areEqual(this.headerItems, halfStackDto.headerItems) && Intrinsics.areEqual(this.contentItems, halfStackDto.contentItems) && Intrinsics.areEqual(this.footerItems, halfStackDto.footerItems);
    }

    public int hashCode() {
        return (((this.headerItems.hashCode() * 31) + this.contentItems.hashCode()) * 31) + this.footerItems.hashCode();
    }

    public String toString() {
        return "HalfStackDto(headerItems=" + this.headerItems + ", contentItems=" + this.contentItems + ", footerItems=" + this.footerItems + ')';
    }

    public HalfStackDto(List<? extends RecyclerViewType> list, List<? extends RecyclerViewType> list2, List<? extends RecyclerViewType> list3) {
        Intrinsics.checkNotNullParameter(list, "headerItems");
        Intrinsics.checkNotNullParameter(list2, "contentItems");
        Intrinsics.checkNotNullParameter(list3, "footerItems");
        this.headerItems = list;
        this.contentItems = list2;
        this.footerItems = list3;
    }

    public final List<RecyclerViewType> getHeaderItems() {
        return this.headerItems;
    }

    public final List<RecyclerViewType> getContentItems() {
        return this.contentItems;
    }

    public final List<RecyclerViewType> getFooterItems() {
        return this.footerItems;
    }
}
