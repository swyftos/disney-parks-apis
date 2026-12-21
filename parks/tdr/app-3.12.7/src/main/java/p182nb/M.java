package p182nb;

import p130jb.b;
import p130jb.d;
import p130jb.e;
import p130jb.f;
import p130jb.m;
import p130jb.n;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p170mb.AbstractC4557b;
import p195ob.c;

/* JADX INFO: compiled from: WriteMode.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lmb/b;", "Ljb/f;", "desc", "Lnb/L;", "b", "(Lmb/b;Ljb/f;)Lnb/L;", "Lob/c;", "module", "a", "(Ljb/f;Lob/c;)Ljb/f;", "kotlinx-serialization-json"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class M {
    public static final f a(f fVar, c module) {
        f fVarA;
        C4448t.f(fVar, "<this>");
        C4448t.f(module, "module");
        if (!C4448t.a(fVar.getKind(), m.a.f37701a)) {
            return fVar.getIsInline() ? a(fVar.g(0), module) : fVar;
        }
        f fVarB = b.b(module, fVar);
        return (fVarB == null || (fVarA = a(fVarB, module)) == null) ? fVar : fVarA;
    }

    public static final L b(AbstractC4557b abstractC4557b, f desc) {
        C4448t.f(abstractC4557b, "<this>");
        C4448t.f(desc, "desc");
        m kind = desc.getKind();
        if (kind instanceof d) {
            return L.POLY_OBJ;
        }
        if (C4448t.a(kind, n.b.f37704a)) {
            return L.LIST;
        }
        if (!C4448t.a(kind, n.c.f37705a)) {
            return L.OBJ;
        }
        f fVarA = a(desc.g(0), abstractC4557b.getSerializersModule());
        m kind2 = fVarA.getKind();
        if ((kind2 instanceof e) || C4448t.a(kind2, m.b.f37702a)) {
            return L.MAP;
        }
        if (abstractC4557b.getConfiguration().getAllowStructuredMapKeys()) {
            return L.LIST;
        }
        throw r.c(fVarA);
    }
}
