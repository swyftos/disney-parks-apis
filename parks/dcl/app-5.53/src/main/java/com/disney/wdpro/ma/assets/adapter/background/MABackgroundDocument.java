package com.disney.wdpro.ma.assets.adapter.background;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MABackgroundDocument.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003JE\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/assets/adapter/background/MABackgroundDocument;", "", "type", "", "gradientType", "colors", "", "locations", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getColors", "()Ljava/util/List;", "getGradientType", "()Ljava/lang/String;", "getLocations", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-assets-couchbase-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MABackgroundDocument {
    private final List<String> colors;
    private final String gradientType;
    private final List<String> locations;
    private final String type;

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

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGradientType() {
        return this.gradientType;
    }

    public final List<String> component3() {
        return this.colors;
    }

    public final List<String> component4() {
        return this.locations;
    }

    public final MABackgroundDocument copy(String type, String gradientType, List<String> colors, List<String> locations) {
        return new MABackgroundDocument(type, gradientType, colors, locations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MABackgroundDocument)) {
            return false;
        }
        MABackgroundDocument mABackgroundDocument = (MABackgroundDocument) other;
        return Intrinsics.areEqual(this.type, mABackgroundDocument.type) && Intrinsics.areEqual(this.gradientType, mABackgroundDocument.gradientType) && Intrinsics.areEqual(this.colors, mABackgroundDocument.colors) && Intrinsics.areEqual(this.locations, mABackgroundDocument.locations);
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

    public String toString() {
        return "MABackgroundDocument(type=" + this.type + ", gradientType=" + this.gradientType + ", colors=" + this.colors + ", locations=" + this.locations + ")";
    }

    public MABackgroundDocument(String str, String str2, List<String> list, List<String> list2) {
        this.type = str;
        this.gradientType = str2;
        this.colors = list;
        this.locations = list2;
    }

    public final String getType() {
        return this.type;
    }

    public final String getGradientType() {
        return this.gradientType;
    }

    public final List<String> getColors() {
        return this.colors;
    }

    public final List<String> getLocations() {
        return this.locations;
    }
}
