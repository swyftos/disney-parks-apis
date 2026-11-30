package yj;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class si extends Lambda implements Function0<Unit> {
    public final /* synthetic */ SafeContinuation a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si(SafeContinuation safeContinuation) {
        super(0);
        this.a = safeContinuation;
    }

    public final Object invoke() {
        SafeContinuation safeContinuation = this.a;
        Result.Companion companion = Result.Companion;
        Unit unit = Unit.INSTANCE;
        safeContinuation.resumeWith(Result.constructor-impl(unit));
        return unit;
    }
}
