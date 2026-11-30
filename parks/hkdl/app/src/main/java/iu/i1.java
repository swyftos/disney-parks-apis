package iu;

import com.disney.wdpro.facility.model.CategoryListItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f0\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0007J\u001b\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00120\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0007J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0007J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0007J\u0017\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0007J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0007R,\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f0\u001e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R&\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00120#8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R \u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050#8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180#8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'R \u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160\u001e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b-\u0010\"¨\u0006."}, d2 = {"Liu/i1;", "Liu/l0;", "<init>", "()V", "Landroidx/lifecycle/m0;", "", "X", "()Landroidx/lifecycle/m0;", "Lau/x;", "item", "", "index", "", "N", "(Lau/x;I)V", "Lkotlin/Pair;", "Lau/q;", "G", "", "H", "Ljava/lang/Void;", "P", "Liu/e2;", "Q", "", "R", "M", "()Ljava/lang/Boolean;", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "F", "Lto/b;", "facilitySelected", "Lto/b;", "getFacilitySelected", "()Lto/b;", "Landroidx/lifecycle/r0;", "facilitiesFound", "Landroidx/lifecycle/r0;", "U", "()Landroidx/lifecycle/r0;", "listTitle", "V", "showLoader", "W", "displayOffline", "T", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class i1 extends l0 {
    private final to.b<Pair<au.x, au.q>> facilitySelected = new to.b<>();
    private final androidx.lifecycle.r0<List<au.x>> facilitiesFound = new androidx.lifecycle.r0<>();
    private final androidx.lifecycle.r0<String> listTitle = new androidx.lifecycle.r0<>();
    private final androidx.lifecycle.r0<Boolean> showLoader = new androidx.lifecycle.r0<>();
    private final to.b<ListError> displayOffline = new to.b<>();

    @Override // iu.l0
    public androidx.lifecycle.m0<CategoryListItem> F() {
        return new androidx.lifecycle.r0();
    }

    @Override // iu.l0
    public androidx.lifecycle.m0<Pair<au.x, au.q>> G() {
        return this.facilitySelected;
    }

    @Override // iu.l0
    public androidx.lifecycle.m0<List<au.x>> H() {
        return this.facilitiesFound;
    }

    @Override // iu.l0
    public Boolean M() {
        return null;
    }

    @Override // iu.l0
    public void N(au.x item, int index) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.facilitySelected.setValue(new Pair<>(item, new au.q.a().h()));
    }

    @Override // iu.l0
    public androidx.lifecycle.m0<Void> P() {
        return new androidx.lifecycle.r0();
    }

    @Override // iu.l0
    public androidx.lifecycle.m0<ListError> Q() {
        return this.displayOffline;
    }

    @Override // iu.l0
    public androidx.lifecycle.m0<Boolean> R() {
        return this.showLoader;
    }

    protected final to.b<ListError> T() {
        return this.displayOffline;
    }

    protected final androidx.lifecycle.r0<List<au.x>> U() {
        return this.facilitiesFound;
    }

    protected final androidx.lifecycle.r0<String> V() {
        return this.listTitle;
    }

    protected final androidx.lifecycle.r0<Boolean> W() {
        return this.showLoader;
    }

    public final androidx.lifecycle.m0<String> X() {
        return this.listTitle;
    }
}
