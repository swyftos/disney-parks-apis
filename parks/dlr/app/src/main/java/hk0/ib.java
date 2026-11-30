package hk0;

import android.os.Handler;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ib extends Lambda implements Function0 {
    public final /* synthetic */ o7 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib(o7 o7Var) {
        super(0);
        this.l = o7Var;
    }

    public static final void b(o7 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ma maVar = this$0.p;
        if (maVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordingCallback");
            maVar = null;
        }
        maVar.getClass();
        Object[] args = new Object[0];
        Intrinsics.checkNotNullParameter("MediaRecorderOutputConnector", "tag");
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke() {
        this.l.getClass();
        this.l.getClass();
        Handler handler = this.l.q;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callbackHandler");
            handler = null;
        }
        final o7 o7Var = this.l;
        return Boolean.valueOf(handler.post(new Runnable() { // from class: hk0.hb
            @Override // java.lang.Runnable
            public final void run() {
                ib.b(o7Var);
            }
        }));
    }
}
