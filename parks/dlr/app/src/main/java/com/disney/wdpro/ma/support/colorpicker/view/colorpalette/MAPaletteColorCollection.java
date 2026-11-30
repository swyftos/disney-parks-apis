package com.disney.wdpro.ma.support.colorpicker.view.colorpalette;

import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MAPaletteColorCollection;
import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MAPaletteColorGroup;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\b\u0010\b\u001a\u00020\tH\u0002J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÂ\u0003J\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorCollection;", OppStringUtils.EMPTY_STRING, "colorGroups", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorGroup;", "<init>", "(Ljava/util/List;)V", "getPaletteColors", "isValid", OppStringUtils.EMPTY_STRING, "component1", "copy", "equals", "other", "hashCode", OppStringUtils.EMPTY_STRING, "toString", OppStringUtils.EMPTY_STRING, "ma-color-picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPaletteColorCollection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPaletteColorCollection.kt\ncom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorCollection\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1563#2:39\n1634#2,3:40\n1563#2:43\n1634#2,3:44\n1563#2:47\n1634#2,3:48\n*S KotlinDebug\n*F\n+ 1 MAPaletteColorCollection.kt\ncom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorCollection\n*L\n16#1:39\n16#1:40,3\n20#1:43\n20#1:44,3\n34#1:47\n34#1:48,3\n*E\n"})
public final /* data */ class MAPaletteColorCollection {

    @NotNull
    private final List<MAPaletteColorGroup> colorGroups;

    public MAPaletteColorCollection(@NotNull List<MAPaletteColorGroup> list) {
        Intrinsics.checkNotNullParameter(list, "colorGroups");
        this.colorGroups = list;
    }

    private final List<MAPaletteColorGroup> component1() {
        return this.colorGroups;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAPaletteColorCollection copy$default(MAPaletteColorCollection mAPaletteColorCollection, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mAPaletteColorCollection.colorGroups;
        }
        return mAPaletteColorCollection.copy(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getPaletteColors$lambda$0(MAPaletteColorGroup mAPaletteColorGroup) {
        Intrinsics.checkNotNullParameter(mAPaletteColorGroup, "it");
        return mAPaletteColorGroup.getColorsGroup().isEmpty();
    }

    private final boolean isValid() {
        List<MAPaletteColorGroup> list = this.colorGroups;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((MAPaletteColorGroup) it.next()).getColorsGroup().size()));
        }
        return CollectionsKt.toSet(arrayList).size() == 1;
    }

    @NotNull
    public final MAPaletteColorCollection copy(@NotNull List<MAPaletteColorGroup> colorGroups) {
        Intrinsics.checkNotNullParameter(colorGroups, "colorGroups");
        return new MAPaletteColorCollection(colorGroups);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MAPaletteColorCollection) && Intrinsics.areEqual(this.colorGroups, ((MAPaletteColorCollection) other).colorGroups);
    }

    @NotNull
    public final List<MAPaletteColorGroup> getPaletteColors() {
        if (isValid()) {
            return this.colorGroups;
        }
        List mutableList = CollectionsKt.toMutableList(this.colorGroups);
        CollectionsKt.removeAll(mutableList, new Function1() { // from class: g20.b
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MAPaletteColorCollection.getPaletteColors$lambda$0((MAPaletteColorGroup) obj));
            }
        });
        List<MAPaletteColorGroup> list = mutableList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((MAPaletteColorGroup) it.next()).getColorsGroup().size()));
        }
        if (arrayList.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Object objMinOrNull = CollectionsKt.minOrNull(arrayList);
        if (objMinOrNull == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        int iIntValue = ((Number) objMinOrNull).intValue();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (MAPaletteColorGroup mAPaletteColorGroup : list) {
            if (mAPaletteColorGroup.getColorsGroup().size() > iIntValue) {
                mAPaletteColorGroup = new MAPaletteColorGroup(mAPaletteColorGroup.getColorsGroup().subList(0, iIntValue));
            }
            arrayList2.add(mAPaletteColorGroup);
        }
        return arrayList2;
    }

    public int hashCode() {
        return this.colorGroups.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAPaletteColorCollection(colorGroups=" + this.colorGroups + ")";
    }
}
