package com.disney.wdpro.ma.support.colorpicker.view.colorpalette;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorGroup;", OppStringUtils.EMPTY_STRING, "colorsGroup", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "<init>", "(Ljava/util/List;)V", "getColorsGroup", "()Ljava/util/List;", "component1", "copy", "equals", OppStringUtils.EMPTY_STRING, "other", "hashCode", OppStringUtils.EMPTY_STRING, "toString", OppStringUtils.EMPTY_STRING, "ma-color-picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAPaletteColorGroup {

    @NotNull
    private final List<MAPaletteColor> colorsGroup;

    public MAPaletteColorGroup(@NotNull List<MAPaletteColor> list) {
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

    @NotNull
    public final List<MAPaletteColor> component1() {
        return this.colorsGroup;
    }

    @NotNull
    public final MAPaletteColorGroup copy(@NotNull List<MAPaletteColor> colorsGroup) {
        Intrinsics.checkNotNullParameter(colorsGroup, "colorsGroup");
        return new MAPaletteColorGroup(colorsGroup);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MAPaletteColorGroup) && Intrinsics.areEqual(this.colorsGroup, ((MAPaletteColorGroup) other).colorsGroup);
    }

    @NotNull
    public final List<MAPaletteColor> getColorsGroup() {
        return this.colorsGroup;
    }

    public int hashCode() {
        return this.colorsGroup.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAPaletteColorGroup(colorsGroup=" + this.colorsGroup + ")";
    }
}
