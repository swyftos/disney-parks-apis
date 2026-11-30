package com.disney.wdpro.opp.dine.common.data.gallery;

import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/gallery/MobileOrderMediaGallery;", "", MooPath.PATH_LOCATIONS, "", "", "Lcom/disney/wdpro/opp/dine/common/data/gallery/LocationMediaGallery;", "<init>", "(Ljava/util/Map;)V", "getLocations", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderMediaGallery {
    public static final int $stable = 8;

    @Nullable
    private final Map<String, LocationMediaGallery> locations;

    /* JADX WARN: Illegal instructions before constructor call */
    public MobileOrderMediaGallery() {
        Map map = null;
        this(map, 1, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MobileOrderMediaGallery copy$default(MobileOrderMediaGallery mobileOrderMediaGallery, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = mobileOrderMediaGallery.locations;
        }
        return mobileOrderMediaGallery.copy(map);
    }

    @Nullable
    public final Map<String, LocationMediaGallery> component1() {
        return this.locations;
    }

    @NotNull
    public final MobileOrderMediaGallery copy(@Nullable Map<String, LocationMediaGallery> locations) {
        return new MobileOrderMediaGallery(locations);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MobileOrderMediaGallery) && Intrinsics.areEqual(this.locations, ((MobileOrderMediaGallery) other).locations);
    }

    @Nullable
    public final Map<String, LocationMediaGallery> getLocations() {
        return this.locations;
    }

    public int hashCode() {
        Map<String, LocationMediaGallery> map = this.locations;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderMediaGallery(locations=" + this.locations + ")";
    }

    public MobileOrderMediaGallery(@Nullable Map<String, LocationMediaGallery> map) {
        this.locations = map;
    }

    public /* synthetic */ MobileOrderMediaGallery(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : map);
    }
}
