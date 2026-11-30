package com.disney.wdpro.eservices_ui.commons.dto;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCardWithContentDetailAndCtaLabels;", "", "resortCard", "Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCardEntity;", "contentDetails", "", "Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailWithCtaLabels;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCardEntity;Ljava/util/List;)V", "getResortCard", "()Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCardEntity;", "getContentDetails", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ResortCardWithContentDetailAndCtaLabels {

    @NotNull
    private final List<ContentDetailWithCtaLabels> contentDetails;

    @NotNull
    private final ResortCardEntity resortCard;

    public ResortCardWithContentDetailAndCtaLabels(@NotNull ResortCardEntity resortCardEntity, @NotNull List<ContentDetailWithCtaLabels> list) {
        Intrinsics.checkNotNullParameter(resortCardEntity, "resortCard");
        Intrinsics.checkNotNullParameter(list, "contentDetails");
        this.resortCard = resortCardEntity;
        this.contentDetails = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResortCardWithContentDetailAndCtaLabels copy$default(ResortCardWithContentDetailAndCtaLabels resortCardWithContentDetailAndCtaLabels, ResortCardEntity resortCardEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            resortCardEntity = resortCardWithContentDetailAndCtaLabels.resortCard;
        }
        if ((i & 2) != 0) {
            list = resortCardWithContentDetailAndCtaLabels.contentDetails;
        }
        return resortCardWithContentDetailAndCtaLabels.copy(resortCardEntity, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResortCardEntity getResortCard() {
        return this.resortCard;
    }

    @NotNull
    public final List<ContentDetailWithCtaLabels> component2() {
        return this.contentDetails;
    }

    @NotNull
    public final ResortCardWithContentDetailAndCtaLabels copy(@NotNull ResortCardEntity resortCard, @NotNull List<ContentDetailWithCtaLabels> contentDetails) {
        Intrinsics.checkNotNullParameter(resortCard, "resortCard");
        Intrinsics.checkNotNullParameter(contentDetails, "contentDetails");
        return new ResortCardWithContentDetailAndCtaLabels(resortCard, contentDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResortCardWithContentDetailAndCtaLabels)) {
            return false;
        }
        ResortCardWithContentDetailAndCtaLabels resortCardWithContentDetailAndCtaLabels = (ResortCardWithContentDetailAndCtaLabels) other;
        return Intrinsics.areEqual(this.resortCard, resortCardWithContentDetailAndCtaLabels.resortCard) && Intrinsics.areEqual(this.contentDetails, resortCardWithContentDetailAndCtaLabels.contentDetails);
    }

    @NotNull
    public final List<ContentDetailWithCtaLabels> getContentDetails() {
        return this.contentDetails;
    }

    @NotNull
    public final ResortCardEntity getResortCard() {
        return this.resortCard;
    }

    public int hashCode() {
        return (this.resortCard.hashCode() * 31) + this.contentDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "ResortCardWithContentDetailAndCtaLabels(resortCard=" + this.resortCard + ", contentDetails=" + this.contentDetails + ")";
    }
}
