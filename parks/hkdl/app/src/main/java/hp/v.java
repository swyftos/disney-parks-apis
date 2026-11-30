package hp;

import com.disney.wdpro.facility.model.extended_categories.ExtendedCategory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, d2 = {"Lhp/v;", "Ljs/k;", "Lep/w;", "database", "Lep/i;", "channel", "<init>", "(Lep/w;Lep/i;)V", "", "docId", "Ldp/g;", "Lcom/disney/wdpro/facility/model/extended_categories/ExtendedCategory;", "a", "(Ljava/lang/String;)Ldp/g;", "Lep/w;", "Lep/i;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class v implements js.k {
    private final ln0.i channel;
    private final ln0.w database;

    public v(ln0.w wVar, ln0.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @Override // js.k
    public dp.g<ExtendedCategory> a(String docId) {
        if (docId == null) {
            return null;
        }
        ln0.w wVar = this.database;
        return wVar.getDocument(wVar.getDocumentMetaId(docId, this.channel), ExtendedCategory.class, null);
    }
}
