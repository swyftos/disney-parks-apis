package hk0;

import android.os.Handler;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ef {
    public static void a(o7 o7Var, nc config, ma recordingCallback, Handler callbackHandler) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(recordingCallback, "recordingCallback");
        Intrinsics.checkNotNullParameter(callbackHandler, "callbackHandler");
        yh.a.d("MediaRecorderImpl#prepare");
        kj kjVar = kj.b;
        o7Var.j(SetsKt.setOf(kjVar), jl.b, "prepare", false, new w4(o7Var, config, recordingCallback, callbackHandler));
        Unit unit = Unit.INSTANCE;
    }
}
