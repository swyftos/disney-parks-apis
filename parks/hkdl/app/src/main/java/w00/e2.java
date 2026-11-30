package w00;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class e2 implements dl0.e<Function1<Uri, IntentNavigationEntry>> {
    private final dl0.j<Context> contextProvider;
    private final k1 module;

    private e2(k1 k1Var, dl0.j<Context> jVar) {
        this.module = k1Var;
        this.contextProvider = jVar;
    }

    public static e2 a(k1 k1Var, dl0.j<Context> jVar) {
        return new e2(k1Var, jVar);
    }

    public static Function1<Uri, IntentNavigationEntry> c(k1 k1Var, Context context) {
        return (Function1) dl0.i.e(k1Var.S(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Function1<Uri, IntentNavigationEntry> get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
