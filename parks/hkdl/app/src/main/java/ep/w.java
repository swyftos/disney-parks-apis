package ep;

import com.disney.wdpro.park.model.About;
import dp.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: b30.g, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lep/w;", "Lep/i;", "couchBaseChannel", "Ldp/g;", "Lcom/disney/wdpro/park/model/About;", "a", "(Lep/w;Lep/i;)Ldp/g;", "park-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class w {
    public static final g<About> a(ep.w wVar, i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "<this>");
        Intrinsics.checkNotNullParameter(iVar, "couchBaseChannel");
        g<About> document = wVar.getDocument(wVar.getDocumentMetaId("help", iVar), About.class, (b0) null);
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return document;
    }
}
