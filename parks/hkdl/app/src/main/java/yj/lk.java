package yj;

import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class lk implements Runnable {
    public final /* synthetic */ kotlinx.coroutines.p a;

    public lk(kotlinx.coroutines.p pVar) {
        this.a = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlinx.coroutines.p pVar = this.a;
        Result.Companion companion = Result.Companion;
        pVar.resumeWith(Result.constructor-impl(Unit.INSTANCE));
    }
}
