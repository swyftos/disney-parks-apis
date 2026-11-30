package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;", "", "type", "", "items", "", "Lcom/disney/wdpro/photopass/services/dto/CBModalContent;", "analytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;)V", "getType", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBEducationModal {

    @Nullable
    private final CBAnalytics analytics;

    @Nullable
    private final List<CBModalContent> items;

    @Nullable
    private final String type;

    @JsonCreator
    public CBEducationModal() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBEducationModal copy$default(CBEducationModal cBEducationModal, String str, List list, CBAnalytics cBAnalytics, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cBEducationModal.type;
        }
        if ((i & 2) != 0) {
            list = cBEducationModal.items;
        }
        if ((i & 4) != 0) {
            cBAnalytics = cBEducationModal.analytics;
        }
        return cBEducationModal.copy(str, list, cBAnalytics);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final List<CBModalContent> component2() {
        return this.items;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final CBEducationModal copy(@JsonProperty("type") @Nullable String type, @JsonProperty("items") @Nullable List<CBModalContent> items, @JsonProperty("analytics") @Nullable CBAnalytics analytics) {
        return new CBEducationModal(type, items, analytics);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBEducationModal)) {
            return false;
        }
        CBEducationModal cBEducationModal = (CBEducationModal) other;
        return Intrinsics.areEqual(this.type, cBEducationModal.type) && Intrinsics.areEqual(this.items, cBEducationModal.items) && Intrinsics.areEqual(this.analytics, cBEducationModal.analytics);
    }

    @Nullable
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final List<CBModalContent> getItems() {
        return this.items;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<CBModalContent> list = this.items;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.analytics;
        return iHashCode2 + (cBAnalytics != null ? cBAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBEducationModal(type=" + this.type + ", items=" + this.items + ", analytics=" + this.analytics + ")";
    }

    @JsonCreator
    public CBEducationModal(@JsonProperty("type") @Nullable String str, @JsonProperty("items") @Nullable List<CBModalContent> list, @JsonProperty("analytics") @Nullable CBAnalytics cBAnalytics) {
        this.type = str;
        this.items = list;
        this.analytics = cBAnalytics;
    }

    public /* synthetic */ CBEducationModal(String str, List list, CBAnalytics cBAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : cBAnalytics);
    }
}
