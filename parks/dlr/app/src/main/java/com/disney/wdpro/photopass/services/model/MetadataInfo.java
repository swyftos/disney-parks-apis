package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import com.google.common.base.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JZ\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\"R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b#\u0010\u000e\"\u0004\b$\u0010\"R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b%\u0010\u000e\"\u0004\b&\u0010\"R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0012\"\u0004\b)\u0010*R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u0014\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/MetadataInfo;", "", "", "", "resorts", "parks", "encounters", "Lcom/google/common/base/p;", "lastCapture", "", "hasOwnedMedia", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/google/common/base/p;Z)V", "component1", "()Ljava/util/List;", "component2", "component3", "component4", "()Lcom/google/common/base/p;", "component5", "()Z", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/google/common/base/p;Z)Lcom/disney/wdpro/photopass/services/model/MetadataInfo;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getResorts", "setResorts", "(Ljava/util/List;)V", "getParks", "setParks", "getEncounters", "setEncounters", "Lcom/google/common/base/p;", "getLastCapture", "setLastCapture", "(Lcom/google/common/base/p;)V", "Z", "getHasOwnedMedia", "setHasOwnedMedia", "(Z)V", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class MetadataInfo {

    @NotNull
    private List<String> encounters;
    private boolean hasOwnedMedia;

    @NotNull
    private p<String> lastCapture;

    @NotNull
    private List<String> parks;

    @NotNull
    private List<String> resorts;

    public MetadataInfo() {
        this(null, null, null, null, false, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MetadataInfo copy$default(MetadataInfo metadataInfo, List list, List list2, List list3, p pVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = metadataInfo.resorts;
        }
        if ((i & 2) != 0) {
            list2 = metadataInfo.parks;
        }
        if ((i & 4) != 0) {
            list3 = metadataInfo.encounters;
        }
        if ((i & 8) != 0) {
            pVar = metadataInfo.lastCapture;
        }
        if ((i & 16) != 0) {
            z = metadataInfo.hasOwnedMedia;
        }
        boolean z2 = z;
        List list4 = list3;
        return metadataInfo.copy(list, list2, list4, pVar, z2);
    }

    @NotNull
    public final List<String> component1() {
        return this.resorts;
    }

    @NotNull
    public final List<String> component2() {
        return this.parks;
    }

    @NotNull
    public final List<String> component3() {
        return this.encounters;
    }

    @NotNull
    public final p<String> component4() {
        return this.lastCapture;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHasOwnedMedia() {
        return this.hasOwnedMedia;
    }

    @NotNull
    public final MetadataInfo copy(@NotNull List<String> resorts, @NotNull List<String> parks, @NotNull List<String> encounters, @NotNull p<String> lastCapture, boolean hasOwnedMedia) {
        Intrinsics.checkNotNullParameter(resorts, "resorts");
        Intrinsics.checkNotNullParameter(parks, "parks");
        Intrinsics.checkNotNullParameter(encounters, "encounters");
        Intrinsics.checkNotNullParameter(lastCapture, "lastCapture");
        return new MetadataInfo(resorts, parks, encounters, lastCapture, hasOwnedMedia);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetadataInfo)) {
            return false;
        }
        MetadataInfo metadataInfo = (MetadataInfo) other;
        return Intrinsics.areEqual(this.resorts, metadataInfo.resorts) && Intrinsics.areEqual(this.parks, metadataInfo.parks) && Intrinsics.areEqual(this.encounters, metadataInfo.encounters) && Intrinsics.areEqual(this.lastCapture, metadataInfo.lastCapture) && this.hasOwnedMedia == metadataInfo.hasOwnedMedia;
    }

    @NotNull
    public final List<String> getEncounters() {
        return this.encounters;
    }

    public final boolean getHasOwnedMedia() {
        return this.hasOwnedMedia;
    }

    @NotNull
    public final p<String> getLastCapture() {
        return this.lastCapture;
    }

    @NotNull
    public final List<String> getParks() {
        return this.parks;
    }

    @NotNull
    public final List<String> getResorts() {
        return this.resorts;
    }

    public int hashCode() {
        return (((((((this.resorts.hashCode() * 31) + this.parks.hashCode()) * 31) + this.encounters.hashCode()) * 31) + this.lastCapture.hashCode()) * 31) + Boolean.hashCode(this.hasOwnedMedia);
    }

    public final void setEncounters(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.encounters = list;
    }

    public final void setHasOwnedMedia(boolean z) {
        this.hasOwnedMedia = z;
    }

    public final void setLastCapture(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.lastCapture = pVar;
    }

    public final void setParks(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.parks = list;
    }

    public final void setResorts(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.resorts = list;
    }

    @NotNull
    public String toString() {
        return "MetadataInfo(resorts=" + this.resorts + ", parks=" + this.parks + ", encounters=" + this.encounters + ", lastCapture=" + this.lastCapture + ", hasOwnedMedia=" + this.hasOwnedMedia + ")";
    }

    public MetadataInfo(@NotNull List<String> list, @NotNull List<String> list2, @NotNull List<String> list3, @NotNull p<String> pVar, boolean z) {
        Intrinsics.checkNotNullParameter(list, "resorts");
        Intrinsics.checkNotNullParameter(list2, "parks");
        Intrinsics.checkNotNullParameter(list3, "encounters");
        Intrinsics.checkNotNullParameter(pVar, "lastCapture");
        this.resorts = list;
        this.parks = list2;
        this.encounters = list3;
        this.lastCapture = pVar;
        this.hasOwnedMedia = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MetadataInfo(List list, List list2, List list3, p pVar, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        list = (i & 1) != 0 ? CollectionsKt.emptyList() : list;
        list2 = (i & 2) != 0 ? CollectionsKt.emptyList() : list2;
        list3 = (i & 4) != 0 ? CollectionsKt.emptyList() : list3;
        if ((i & 8) != 0) {
            pVar = p.a();
            Intrinsics.checkNotNullExpressionValue(pVar, "absent(...)");
        }
        this(list, list2, list3, pVar, (i & 16) != 0 ? false : z);
    }
}
