package com.disney.wdpro.facilityui.viewmodels;

import com.disney.wdpro.facility.model.CategoryListItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f0\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0007J\u001b\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00120\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0007J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0007J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0007J\u0017\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0007J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0007R,\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f0\u001e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R&\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00120#8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R \u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050#8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180#8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'R \u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160\u001e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b-\u0010\"¨\u0006."}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/i1;", "Lcom/disney/wdpro/facilityui/viewmodels/l0;", "<init>", "()V", "Landroidx/lifecycle/m0;", "", "K", "()Landroidx/lifecycle/m0;", "Lro/x;", "item", "", "index", "", "A", "(Lro/x;I)V", "Lkotlin/Pair;", "Lro/q;", "t", "", "u", "Ljava/lang/Void;", "C", "Lcom/disney/wdpro/facilityui/viewmodels/e2;", "D", "", "E", "z", "()Ljava/lang/Boolean;", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "s", "Lcom/disney/wdpro/commons/livedata/b;", "facilitySelected", "Lcom/disney/wdpro/commons/livedata/b;", "getFacilitySelected", "()Lcom/disney/wdpro/commons/livedata/b;", "Landroidx/lifecycle/r0;", "facilitiesFound", "Landroidx/lifecycle/r0;", "H", "()Landroidx/lifecycle/r0;", "listTitle", "I", "showLoader", "J", "displayOffline", "G", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class i1 extends l0 {

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Pair<ro.x, ro.q>> facilitySelected = new com.disney.wdpro.commons.livedata.b<>();

    @NotNull
    private final androidx.lifecycle.r0<List<ro.x>> facilitiesFound = new androidx.lifecycle.r0<>();

    @NotNull
    private final androidx.lifecycle.r0<String> listTitle = new androidx.lifecycle.r0<>();

    @NotNull
    private final androidx.lifecycle.r0<Boolean> showLoader = new androidx.lifecycle.r0<>();

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<ListError> displayOffline = new com.disney.wdpro.commons.livedata.b<>();

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    public void A(@NotNull ro.x item, int index) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.facilitySelected.setValue(new Pair(item, new ro.q.a().h()));
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    public androidx.lifecycle.m0<Void> C() {
        return new androidx.lifecycle.r0();
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    public androidx.lifecycle.m0<ListError> D() {
        return this.displayOffline;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @Nullable
    public androidx.lifecycle.m0<Boolean> E() {
        return this.showLoader;
    }

    @NotNull
    protected final com.disney.wdpro.commons.livedata.b<ListError> G() {
        return this.displayOffline;
    }

    @NotNull
    protected final androidx.lifecycle.r0<List<ro.x>> H() {
        return this.facilitiesFound;
    }

    @NotNull
    protected final androidx.lifecycle.r0<String> I() {
        return this.listTitle;
    }

    @NotNull
    protected final androidx.lifecycle.r0<Boolean> J() {
        return this.showLoader;
    }

    @NotNull
    public final androidx.lifecycle.m0<String> K() {
        return this.listTitle;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    public androidx.lifecycle.m0<CategoryListItem> s() {
        return new androidx.lifecycle.r0();
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    public androidx.lifecycle.m0<Pair<ro.x, ro.q>> t() {
        return this.facilitySelected;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    public androidx.lifecycle.m0<List<ro.x>> u() {
        return this.facilitiesFound;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @Nullable
    public Boolean z() {
        return null;
    }
}
