package hk0;

import android.os.Handler;
import java.io.IOException;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q extends Lambda implements Function0 {
    public final /* synthetic */ o7 l;
    public final /* synthetic */ wh p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(o7 o7Var, wh whVar) {
        super(0);
        this.l = o7Var;
        this.p = whVar;
    }

    public static final void b(o7 this$0, wh failureCode) throws IOException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(failureCode, "$failure");
        ma maVar = this$0.p;
        if (maVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordingCallback");
            maVar = null;
        }
        maVar.getClass();
        Intrinsics.checkNotNullParameter(failureCode, "failureCode");
        Objects.toString(failureCode);
        Object[] args = new Object[0];
        Intrinsics.checkNotNullParameter("MediaRecorderOutputConnector", "tag");
        Intrinsics.checkNotNullParameter(args, "args");
        maVar.a.close();
    }

    public final void a() {
        this.l.getClass();
        this.l.getClass();
        Handler handler = this.l.q;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callbackHandler");
            handler = null;
        }
        final o7 o7Var = this.l;
        final wh whVar = this.p;
        handler.post(new Runnable() { // from class: hk0.p
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                q.b(o7Var, whVar);
            }
        });
        this.l.G = true;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }
}
