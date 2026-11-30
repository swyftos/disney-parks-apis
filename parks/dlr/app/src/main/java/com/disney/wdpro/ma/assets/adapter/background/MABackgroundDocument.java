package com.disney.wdpro.ma.assets.adapter.background;

import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/assets/adapter/background/MABackgroundDocument;", "", "type", "", "gradientType", "colors", "", "locations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getGradientType", "getColors", "()Ljava/util/List;", "getLocations", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-assets-couchbase-adapter_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class MABackgroundDocument {

    @Nullable
    private final List<String> colors;

    @Nullable
    private final String gradientType;

    @Nullable
    private final List<String> locations;

    @Nullable
    private final String type;

    public MABackgroundDocument(@Nullable String str, @Nullable String str2, @Nullable List<String> list, @Nullable List<String> list2) {
        this.type = str;
        this.gradientType = str2;
        this.colors = list;
        this.locations = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MABackgroundDocument copy$default(MABackgroundDocument mABackgroundDocument, String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mABackgroundDocument.type;
        }
        if ((i & 2) != 0) {
            str2 = mABackgroundDocument.gradientType;
        }
        if ((i & 4) != 0) {
            list = mABackgroundDocument.colors;
        }
        if ((i & 8) != 0) {
            list2 = mABackgroundDocument.locations;
        }
        return mABackgroundDocument.copy(str, str2, list, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGradientType() {
        return this.gradientType;
    }

    @Nullable
    public final List<String> component3() {
        return this.colors;
    }

    @Nullable
    public final List<String> component4() {
        return this.locations;
    }

    @NotNull
    public final MABackgroundDocument copy(@Nullable String type, @Nullable String gradientType, @Nullable List<String> colors, @Nullable List<String> locations) {
        return new MABackgroundDocument(type, gradientType, colors, locations);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MABackgroundDocument)) {
            return false;
        }
        MABackgroundDocument mABackgroundDocument = (MABackgroundDocument) other;
        return Intrinsics.areEqual(this.type, mABackgroundDocument.type) && Intrinsics.areEqual(this.gradientType, mABackgroundDocument.gradientType) && Intrinsics.areEqual(this.colors, mABackgroundDocument.colors) && Intrinsics.areEqual(this.locations, mABackgroundDocument.locations);
    }

    @Nullable
    public final List<String> getColors() {
        return this.colors;
    }

    @Nullable
    public final String getGradientType() {
        return this.gradientType;
    }

    @Nullable
    public final List<String> getLocations() {
        return this.locations;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.gradientType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.colors;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.locations;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MABackgroundDocument(type=" + this.type + ", gradientType=" + this.gradientType + ", colors=" + this.colors + ", locations=" + this.locations + ")";
    }
}
