package com.disney.wdpro.dlr.model.facetcategories;

import com.disney.wdpro.dlr.t;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import ro.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dlr/model/facetcategories/GenieCategory;", "Lro/j;", "", "Lro/j$a;", "categoryType", "", "valueResourceId", "<init>", "(Ljava/lang/String;ILro/j$a;I)V", "getFacetCategoryType", "()Lro/j$a;", "getValueResourceId", "()I", "Lro/j$a;", "I", "VQ", "EA", "EA_PLUS", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum GenieCategory implements j {
    VQ(j.a.VQ, t.virtual_queue),
    EA(j.a.EA, t.expedited_access),
    EA_PLUS(j.a.EA_PLUS, t.expedited_access_plus);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final j.a categoryType;
    private final int valueResourceId;

    GenieCategory(j.a aVar, int i) {
        this.categoryType = aVar;
        this.valueResourceId = i;
    }

    @NotNull
    public static EnumEntries<GenieCategory> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    /* JADX INFO: renamed from: getFacetCategoryType, reason: from getter */
    public j.a getCategoryType() {
        return this.categoryType;
    }

    public int getValueResourceId() {
        return this.valueResourceId;
    }
}
