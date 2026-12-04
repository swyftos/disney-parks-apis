package p002ab;

import Ca.e;
import Ca.i;
import Da.b;
import Ka.p;
import Za.a;
import Za.s;
import kotlin.d;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p079za.G;

/* JADX INFO: renamed from: ab.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BO\u0012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0012\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0094@¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R6\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lab/c;", "T", "Lbb/d;", "Lkotlin/Function2;", "LZa/s;", "LCa/e;", "Lza/G;", "", "block", "LCa/i;", "context", "", "capacity", "LZa/a;", "onBufferOverflow", "<init>", "(LKa/p;LCa/i;ILZa/a;)V", "scope", "f", "(LZa/s;LCa/e;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "d", "LKa/p;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
class C0640c<T> extends d<T> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final p<s<? super T>, e<? super G>, Object> block;

    /* JADX WARN: Multi-variable type inference failed */
    public C0640c(p<? super s<? super T>, ? super e<? super G>, ? extends Object> pVar, i iVar, int i, a aVar) {
        super(iVar, i, aVar);
        this.block = pVar;
    }

    static /* synthetic */ <T> Object k(C0640c<T> c0640c, s<? super T> sVar, e<? super G> eVar) {
        Object objInvoke = ((C0640c) c0640c).block.invoke(sVar, eVar);
        return objInvoke == b.f() ? objInvoke : G.a;
    }

    @Override // kotlin.d
    protected Object f(s<? super T> sVar, e<? super G> eVar) {
        return k(this, sVar, eVar);
    }

    @Override // kotlin.d
    public String toString() {
        return "block[" + this.block + "] -> " + super.toString();
    }
}
