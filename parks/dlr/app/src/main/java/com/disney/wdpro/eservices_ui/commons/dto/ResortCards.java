package com.disney.wdpro.eservices_ui.commons.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCards;", "Ljava/io/Serializable;", "resortCards", "", "Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCard;", "<init>", "(Ljava/util/List;)V", "getResortCards", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ResortCards implements Serializable {

    @SerializedName("resortCardCopies")
    @NotNull
    private final List<ResortCard> resortCards;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public ResortCards() {
        List list = null;
        this(list, 1, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResortCards copy$default(ResortCards resortCards, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            list = resortCards.getResortCards();
        }
        return resortCards.copy(list);
    }

    @NotNull
    public final List<ResortCard> component1() {
        return getResortCards();
    }

    @NotNull
    public final ResortCards copy(@NotNull List<? extends ResortCard> resortCards) {
        Intrinsics.checkNotNullParameter(resortCards, "resortCards");
        return new ResortCards(resortCards);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ResortCards) && Intrinsics.areEqual(getResortCards(), ((ResortCards) other).getResortCards());
    }

    @NotNull
    public List<ResortCard> getResortCards() {
        return this.resortCards;
    }

    public int hashCode() {
        return getResortCards().hashCode();
    }

    @NotNull
    public String toString() {
        return "ResortCards(resortCards=" + getResortCards() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ResortCards(@NotNull List<? extends ResortCard> list) {
        Intrinsics.checkNotNullParameter(list, "resortCards");
        this.resortCards = list;
    }

    public /* synthetic */ ResortCards(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }
}
