package com.disney.wdpro.ma.support.colorpicker.view.colorpalette;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorGroup;", MMEConstants.EMPTY, "colorsGroup", MMEConstants.EMPTY, "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "<init>", "(Ljava/util/List;)V", "getColorsGroup", "()Ljava/util/List;", "component1", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", MMEConstants.EMPTY, "ma-color-picker_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final /* data */ class MAPaletteColorGroup {
    private final List<MAPaletteColor> colorsGroup;

    public MAPaletteColorGroup(List<MAPaletteColor> list) {
        Intrinsics.checkNotNullParameter(list, "colorsGroup");
        this.colorsGroup = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAPaletteColorGroup copy$default(MAPaletteColorGroup mAPaletteColorGroup, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mAPaletteColorGroup.colorsGroup;
        }
        return mAPaletteColorGroup.copy(list);
    }

    public final List<MAPaletteColor> component1() {
        return this.colorsGroup;
    }

    public final MAPaletteColorGroup copy(List<MAPaletteColor> colorsGroup) {
        Intrinsics.checkNotNullParameter(colorsGroup, "colorsGroup");
        return new MAPaletteColorGroup(colorsGroup);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MAPaletteColorGroup) && Intrinsics.areEqual(this.colorsGroup, ((MAPaletteColorGroup) other).colorsGroup);
    }

    public final List<MAPaletteColor> getColorsGroup() {
        return this.colorsGroup;
    }

    public int hashCode() {
        return this.colorsGroup.hashCode();
    }

    public String toString() {
        return "MAPaletteColorGroup(colorsGroup=" + this.colorsGroup + ")";
    }
}
