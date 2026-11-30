package ft;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ft.e, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\nJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lft/e;", "Lcom/disney/wdpro/commons/adapter/g;", "Lzs/n;", "finderDetailViewModel", "Ldt/b;", "ctaProvider", "<init>", "(Lzs/n;Ldt/b;)V", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lzs/n;", "b", "()Lzs/n;", "Ldt/b;", "a", "()Ldt/b;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CTAItemRow implements com.disney.wdpro.commons.adapter.g {
    private final dt.b ctaProvider;
    private final zs.n finderDetailViewModel;

    public CTAItemRow(zs.n nVar, dt.b bVar) {
        Intrinsics.checkNotNullParameter(nVar, "finderDetailViewModel");
        this.finderDetailViewModel = nVar;
        this.ctaProvider = bVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final dt.b getCtaProvider() {
        return this.ctaProvider;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final zs.n getFinderDetailViewModel() {
        return this.finderDetailViewModel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CTAItemRow)) {
            return false;
        }
        CTAItemRow cTAItemRow = (CTAItemRow) other;
        return Intrinsics.areEqual(this.finderDetailViewModel, cTAItemRow.finderDetailViewModel) && Intrinsics.areEqual(this.ctaProvider, cTAItemRow.ctaProvider);
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 25004;
    }

    public int hashCode() {
        int iHashCode = this.finderDetailViewModel.hashCode() * 31;
        dt.b bVar = this.ctaProvider;
        return iHashCode + (bVar == null ? 0 : bVar.hashCode());
    }

    public String toString() {
        return "CTAItemRow(finderDetailViewModel=" + this.finderDetailViewModel + ", ctaProvider=" + this.ctaProvider + ")";
    }
}
