package com.disney.wdpro.photopasslib.gallery.ui.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/model/MetadataUI;", "", "parks", "", "", "<init>", "(Ljava/util/List;)V", "getParks", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MetadataUI {
    public static final int $stable = 8;

    @NotNull
    private final List<String> parks;

    /* JADX WARN: Illegal instructions before constructor call */
    public MetadataUI() {
        List list = null;
        this(list, 1, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MetadataUI copy$default(MetadataUI metadataUI, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = metadataUI.parks;
        }
        return metadataUI.copy(list);
    }

    @NotNull
    public final List<String> component1() {
        return this.parks;
    }

    @NotNull
    public final MetadataUI copy(@NotNull List<String> parks) {
        Intrinsics.checkNotNullParameter(parks, "parks");
        return new MetadataUI(parks);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MetadataUI) && Intrinsics.areEqual(this.parks, ((MetadataUI) other).parks);
    }

    @NotNull
    public final List<String> getParks() {
        return this.parks;
    }

    public int hashCode() {
        return this.parks.hashCode();
    }

    @NotNull
    public String toString() {
        return "MetadataUI(parks=" + this.parks + ")";
    }

    public MetadataUI(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "parks");
        this.parks = list;
    }

    public /* synthetic */ MetadataUI(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }
}
