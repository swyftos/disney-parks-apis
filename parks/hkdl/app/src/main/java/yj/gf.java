package yj;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class gf extends Lambda implements Function0<zk0.g> {
    public final /* synthetic */ tf a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf(tf tfVar) {
        super(0);
        this.a = tfVar;
    }

    public static final zk0.b a(tf tfVar, MotionEvent motionEvent, Function1 function1) {
        Intrinsics.checkNotNullParameter(tfVar, "this$0");
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        Intrinsics.checkNotNullParameter(function1, "dispatch");
        tfVar.c.invoke(motionEvent);
        return (zk0.b) function1.invoke(motionEvent);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final zk0.g invoke() {
        final tf tfVar = this.a;
        return new zk0.g() { // from class: yj.ff
            public final zk0.b intercept(MotionEvent motionEvent, Function1 function1) {
                return gf.a(tfVar, motionEvent, function1);
            }
        };
    }
}
