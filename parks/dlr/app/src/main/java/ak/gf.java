package ak;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class gf extends Lambda implements Function0<qk0.g> {
    public final /* synthetic */ tf l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf(tf tfVar) {
        super(0);
        this.l = tfVar;
    }

    public static final qk0.b a(tf tfVar, MotionEvent motionEvent, Function1 function1) {
        Intrinsics.checkNotNullParameter(tfVar, "this$0");
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        Intrinsics.checkNotNullParameter(function1, "dispatch");
        tfVar.c.invoke(motionEvent);
        return (qk0.b) function1.invoke(motionEvent);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final qk0.g invoke() {
        final tf tfVar = this.l;
        return new qk0.g() { // from class: ak.ff
            public final qk0.b intercept(MotionEvent motionEvent, Function1 function1) {
                return gf.a(tfVar, motionEvent, function1);
            }
        };
    }
}
