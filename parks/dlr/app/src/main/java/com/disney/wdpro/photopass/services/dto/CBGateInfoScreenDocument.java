package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBGateInfoScreenDocument;", "Ljava/io/Serializable;", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "items", "", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Ljava/util/List;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;)V", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getItems", "()Ljava/util/List;", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBGateInfoScreenDocument implements Serializable {

    @Nullable
    private final List<CBText> items;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @Nullable
    private final CBText title;

    @JsonCreator
    public CBGateInfoScreenDocument() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBGateInfoScreenDocument copy$default(CBGateInfoScreenDocument cBGateInfoScreenDocument, CBText cBText, List list, CBAnalytics cBAnalytics, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBGateInfoScreenDocument.title;
        }
        if ((i & 2) != 0) {
            list = cBGateInfoScreenDocument.items;
        }
        if ((i & 4) != 0) {
            cBAnalytics = cBGateInfoScreenDocument.screenAnalytics;
        }
        return cBGateInfoScreenDocument.copy(cBText, list, cBAnalytics);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    public final List<CBText> component2() {
        return this.items;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @NotNull
    public final CBGateInfoScreenDocument copy(@JsonProperty("title") @Nullable CBText title, @JsonProperty("items") @Nullable List<CBText> items, @JsonProperty("screenAnalytics") @Nullable CBAnalytics screenAnalytics) {
        return new CBGateInfoScreenDocument(title, items, screenAnalytics);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBGateInfoScreenDocument)) {
            return false;
        }
        CBGateInfoScreenDocument cBGateInfoScreenDocument = (CBGateInfoScreenDocument) other;
        return Intrinsics.areEqual(this.title, cBGateInfoScreenDocument.title) && Intrinsics.areEqual(this.items, cBGateInfoScreenDocument.items) && Intrinsics.areEqual(this.screenAnalytics, cBGateInfoScreenDocument.screenAnalytics);
    }

    @Nullable
    public final List<CBText> getItems() {
        return this.items;
    }

    @Nullable
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    public int hashCode() {
        CBText cBText = this.title;
        int iHashCode = (cBText == null ? 0 : cBText.hashCode()) * 31;
        List<CBText> list = this.items;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        return iHashCode2 + (cBAnalytics != null ? cBAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBGateInfoScreenDocument(title=" + this.title + ", items=" + this.items + ", screenAnalytics=" + this.screenAnalytics + ")";
    }

    @JsonCreator
    public CBGateInfoScreenDocument(@JsonProperty("title") @Nullable CBText cBText, @JsonProperty("items") @Nullable List<CBText> list, @JsonProperty("screenAnalytics") @Nullable CBAnalytics cBAnalytics) {
        this.title = cBText;
        this.items = list;
        this.screenAnalytics = cBAnalytics;
    }

    public /* synthetic */ CBGateInfoScreenDocument(CBText cBText, List list, CBAnalytics cBAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : cBAnalytics);
    }
}
