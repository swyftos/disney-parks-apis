package p002ab;

import Ca.e;
import Da.b;
import Ka.p;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p079za.G;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B1\u0012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@¢\u0006\u0004\b\f\u0010\rR6\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lab/s;", "T", "Lab/a;", "Lkotlin/Function2;", "Lab/e;", "LCa/e;", "Lza/G;", "", "block", "<init>", "(LKa/p;)V", "collector", "d", "(Lab/e;LCa/e;)Ljava/lang/Object;", "a", "LKa/p;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class s<T> extends AbstractC0638a<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final p<e<? super T>, e<? super G>, Object> block;

    /* JADX WARN: Multi-variable type inference failed */
    public s(p<? super e<? super T>, ? super e<? super G>, ? extends Object> pVar) {
        this.block = pVar;
    }

    @Override // p002ab.AbstractC0638a
    public Object d(e<? super T> eVar, e<? super G> eVar2) {
        Object objInvoke = this.block.invoke(eVar, eVar2);
        return objInvoke == b.f() ? objInvoke : G.a;
    }
}
