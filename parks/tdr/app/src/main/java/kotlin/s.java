package kotlin;

import Ca.e;
import Ca.i;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@p032kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lbb/s;", "T", "LCa/e;", "Lkotlin/coroutines/jvm/internal/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "uCont", "LCa/i;", "context", "<init>", "(LCa/e;LCa/i;)V", "Lza/r;", "result", "Lza/G;", "resumeWith", "(Ljava/lang/Object;)V", "a", "LCa/e;", "b", "LCa/i;", "getContext", "()LCa/i;", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/e;", "callerFrame", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class s<T> implements e<T>, p032kotlin.coroutines.jvm.internal.e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e<T> uCont;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final i context;

    /* JADX WARN: Multi-variable type inference failed */
    public s(e<? super T> eVar, i iVar) {
        this.uCont = eVar;
        this.context = iVar;
    }

    @Override // p032kotlin.coroutines.jvm.internal.e
    public p032kotlin.coroutines.jvm.internal.e getCallerFrame() {
        e<T> eVar = this.uCont;
        if (eVar instanceof p032kotlin.coroutines.jvm.internal.e) {
            return (p032kotlin.coroutines.jvm.internal.e) eVar;
        }
        return null;
    }

    @Override // Ca.e
    public i getContext() {
        return this.context;
    }

    @Override // Ca.e
    public void resumeWith(Object result) {
        this.uCont.resumeWith(result);
    }
}
