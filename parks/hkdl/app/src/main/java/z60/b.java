package z60;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Map;
import vd0.q;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Instrumented
public final class b extends Handler {
    private final a70.c cameraManager;
    private final c70.a captureFragment;
    private final d decodeThread;
    private final c70.b errorHandler;
    private a state = a.NOT_STARTED;

    private enum a {
        NOT_STARTED,
        PREVIEW,
        PAUSED,
        SUCCESS,
        DONE
    }

    b(c70.a aVar, c70.b bVar, Map<vd0.e, ?> map, a70.c cVar) {
        this.captureFragment = aVar;
        this.errorHandler = bVar;
        this.decodeThread = new d(aVar, map);
        this.cameraManager = cVar;
    }

    private synchronized void a() {
        try {
            a aVar = this.state;
            if (aVar == a.PREVIEW || aVar == a.SUCCESS) {
                this.state = a.PAUSED;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void c() {
        try {
            a aVar = this.state;
            if (aVar == a.SUCCESS || aVar == a.PAUSED) {
                this.state = a.PREVIEW;
                this.cameraManager.j(this.decodeThread.a(), ae0.c.b);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void d() {
        if (this.state == a.NOT_STARTED) {
            this.decodeThread.start();
            try {
                this.cameraManager.n();
            } catch (Exception e) {
                this.errorHandler.a(e);
                return;
            }
        }
        this.state = a.SUCCESS;
        c();
    }

    public void b() {
        Handler handlerB;
        this.state = a.DONE;
        try {
            this.cameraManager.o();
            handlerB = this.decodeThread.b();
            if (handlerB != null) {
                Message messageObtain = Message.obtain(handlerB, ae0.c.g);
            }
        } catch (Exception e) {
            this.errorHandler.a(e);
            handlerB = this.decodeThread.b();
            if (handlerB != null) {
            }
        } finally {
            Handler handlerB2 = this.decodeThread.b();
            if (handlerB2 != null) {
                Message.obtain(handlerB2, ae0.c.g).sendToTarget();
            }
            removeMessages(ae0.c.d);
            removeMessages(ae0.c.c);
            removeMessages(ae0.c.b);
            removeMessages(ae0.c.i);
            removeMessages(ae0.c.e);
            removeMessages(ae0.c.h);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        float f;
        int i = message.what;
        if (i == ae0.c.i) {
            d();
            return;
        }
        if (i == ae0.c.e) {
            a();
            return;
        }
        if (i == ae0.c.h) {
            c();
            return;
        }
        Bitmap bitmapCopy = null;
        if (i == ae0.c.d) {
            this.state = a.SUCCESS;
            Bundle data = message.getData();
            if (data != null) {
                byte[] byteArray = data.getByteArray("barcode_bitmap");
                bitmapCopy = byteArray != null ? BitmapFactoryInstrumentation.decodeByteArray(byteArray, 0, byteArray.length, (BitmapFactory.Options) null).copy(Bitmap.Config.ARGB_8888, true) : null;
                f = data.getFloat("barcode_scaled_factor");
            } else {
                f = 1.0f;
            }
            this.captureFragment.n0((q) message.obj, bitmapCopy, f);
            return;
        }
        if (i == ae0.c.c && this.state != a.PAUSED) {
            this.state = a.PREVIEW;
            this.cameraManager.j(this.decodeThread.a(), ae0.c.b);
        } else if (i == ae0.c.a) {
            Bundle data2 = message.getData();
            Throwable th = data2 != null ? (Throwable) data2.getSerializable("EXCEPTION") : null;
            if (th == null) {
                th = new Throwable("Unknown Error!");
            }
            this.errorHandler.b(th);
        }
    }
}
