package dk0;

import android.content.Context;
import androidx.lifecycle.e0;
import com.snap.camerakit.Session;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.extension.Extension;
import com.snap.camerakit.internal.ez1;
import com.snap.camerakit.internal.fu0;
import com.snap.camerakit.internal.i42;
import com.snap.camerakit.internal.jr0;
import com.snap.camerakit.internal.mf1;
import com.snap.camerakit.internal.p11;
import com.snap.camerakit.internal.pb1;
import com.snap.camerakit.internal.q72;
import com.snap.camerakit.internal.rj3;
import com.snap.camerakit.internal.rn;
import com.snap.camerakit.internal.sl3;
import com.snap.camerakit.internal.vc0;
import com.snap.camerakit.internal.wf3;
import com.snap.camerakit.internal.wh0;
import com.snap.camerakit.internal.y35;
import com.snap.camerakit.internal.ym3;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroid/content/Context;", "context", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Lcom/snap/camerakit/Session$Builder;", "a", "(Landroid/content/Context;Landroidx/lifecycle/e0;)Lcom/snap/camerakit/Session$Builder;", "", "b", "(Landroid/content/Context;)Z", "camera-kit-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class r {
    public static final Session.Builder a(Context context, e0 e0Var) throws IOException {
        vc0.j(context, "context");
        AtomicBoolean atomicBoolean = wh0.c;
        jr0 jr0Var = new jr0();
        i42 i42Var = i42.q;
        vc0.j(i42Var, "applicationInfo");
        ((p11) jr0Var).c = i42Var;
        jr0Var.h = i42Var;
        jr0Var.i = new sl3();
        Consumer consumer = rj3.a;
        vc0.g(consumer, "null cannot be cast to non-null type com.snap.camerakit.common.Consumer<T of com.snap.camerakit.common.Consumers.empty>");
        pb1 pb1Var = ((p11) jr0Var).e;
        pb1Var.getClass();
        pb1Var.l = consumer;
        CopyOnWriteArraySet copyOnWriteArraySet = wh0.d;
        copyOnWriteArraySet.getClass();
        jr0Var.l = copyOnWriteArraySet;
        Context applicationContext = context.getApplicationContext();
        vc0.i(applicationContext, "context.applicationContext");
        ((p11) jr0Var).d = applicationContext;
        jr0Var.f = applicationContext;
        ((p11) jr0Var).e.a = e0Var;
        Extension.Registry orNull = Extension.Registry.INSTANCE.getOrNull();
        jr0Var.g = orNull;
        if (orNull == null) {
            return jr0Var;
        }
        fu0.a.a("DefaultSession", "Applying extensions with " + orNull, new Object[0]);
        Extension.Point pointExtend = orNull.extend(jr0Var, rn.h(rn.h(ez1.c(Session.Builder.class).toString(), " (Kotlin reflection is not available)", ""), "$", "."), null);
        pointExtend.close();
        return (Session.Builder) pointExtend.getValue();
    }

    public static final boolean b(Context context) {
        vc0.j(context, "context");
        AtomicBoolean atomicBoolean = wh0.c;
        ym3 ym3Var = ym3.GLES30;
        boolean z = mf1.a;
        vc0.j(ym3Var, "glesVersion");
        try {
            new y35(ym3Var, new wf3()).close();
            return true;
        } catch (q72 unused) {
            return false;
        }
    }
}
