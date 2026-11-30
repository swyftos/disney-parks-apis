package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.extension.profiling.Profiler;
import java.io.Closeable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i04 implements ImageProcessor {
    public final qy2 a;
    public final ImageProcessor b;
    public final cs1 c;
    public final cs1 d;
    public final cs1 e;
    public final AtomicBoolean f;
    public final r8 g;
    public final r8 h;
    public final LinkedHashMap i;

    public i04(qy2 qy2Var, ImageProcessor imageProcessor, cs1 cs1Var, cs1 cs1Var2, cs1 cs1Var3) {
        AtomicBoolean atomicBoolean = wa4.a;
        ec6 ec6Var = ec6.a;
        a aVar = a.a;
        vc0.j(qy2Var, "lensCore");
        vc0.j(imageProcessor, "imageProcessor");
        vc0.j(atomicBoolean, "warmState");
        this.a = qy2Var;
        this.b = imageProcessor;
        this.c = cs1Var;
        this.d = cs1Var2;
        this.e = cs1Var3;
        this.f = atomicBoolean;
        this.g = ec6Var;
        this.h = aVar;
        this.i = new LinkedHashMap();
    }

    public static final void a(gc0 gc0Var, Closeable closeable, i04 i04Var, long j, ImageProcessor.Input input, af1 af1Var) throws IOException {
        vc0.j(gc0Var, "$lensCoreSubscription");
        vc0.j(closeable, "$inputConnection");
        vc0.j(i04Var, "this$0");
        vc0.j(input, "$input");
        vc0.j(af1Var, "$mutableLensId");
        gc0Var.c();
        closeable.close();
        r8 r8Var = i04Var.g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long jA = r8Var.a(timeUnit) - j;
        cs1 cs1Var = i04Var.e;
        if (cs1Var != null) {
            yp2 yp2VarD = ((b93) input).d();
            if (yp2VarD instanceof g72) {
                cs1Var.a(new Profiler.Event.ImageFrameProcessed.WithBitmap(((g72) yp2VarD).f(), jA, i04Var.h.a(timeUnit)));
            } else if (yp2VarD instanceof eq1) {
                cs1Var.a(new Profiler.Event.ImageFrameProcessed.WithImage(((eq1) yp2VarD).f(), jA, i04Var.h.a(timeUnit)));
            }
        }
        i04Var.c.a(new su4(wa4.a(input), jA / 1000.0d, vk4.IMAGE, b61.a((kw0) af1Var.a), i04Var.h.a(timeUnit)));
    }

    public static final void b(gc0 gc0Var, Closeable closeable, i04 i04Var, long j, q84 q84Var, vk4 vk4Var, af1 af1Var) throws IOException {
        vc0.j(gc0Var, "$lensCoreSubscription");
        vc0.j(closeable, "$outputConnection");
        vc0.j(i04Var, "this$0");
        vc0.j(q84Var, "$inputCameraFacingOnStart");
        vc0.j(vk4Var, "$mediaType");
        vc0.j(af1Var, "$mutableLensId");
        gc0Var.c();
        closeable.close();
        r8 r8Var = i04Var.g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        i04Var.c.a(new su4(q84Var, (r8Var.a(timeUnit) - j) / 1000.0d, vk4Var, b61.a((kw0) af1Var.a), i04Var.h.a(timeUnit)));
    }

    public static final void d(i04 i04Var, Closeable closeable, ImageProcessor.Input input) throws IOException {
        vc0.j(i04Var, "this$0");
        vc0.j(closeable, "$inputConnection");
        vc0.j(input, "$input");
        synchronized (i04Var.i) {
            ImageProcessor.Input input2 = (ImageProcessor.Input) i04Var.i.remove(closeable);
            if (!vc0.f(input2, input)) {
                throw new IllegalStateException("Expected [" + input + "] to be connected by [" + closeable + "] but got [" + input2 + ']');
            }
        }
        closeable.close();
    }

    public final Closeable connectInput(ImageProcessor.Input input) {
        vc0.j(input, "input");
        return connectInput(input, d30.a);
    }

    public final Closeable connectOutput(ImageProcessor.c cVar) {
        vc0.j(cVar, "output");
        return connectOutput(cVar, d30.a);
    }

    public final Closeable observeRequiredCapabilities(Consumer consumer) {
        vc0.j(consumer, "onCapabilitiesRequested");
        return this.b.observeRequiredCapabilities(consumer);
    }

    public final Closeable connectInput(final ImageProcessor.Input input, Set set) {
        vc0.j(input, "input");
        vc0.j(set, "options");
        if (!(input instanceof b93)) {
            final Closeable closeableConnectInput = this.b.connectInput(new fg5(input, this.e, this.d, this.f, this.g, this.h), set);
            synchronized (this.i) {
                this.i.put(closeableConnectInput, input);
            }
            return new Closeable() { // from class: com.snap.camerakit.internal.h04
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() throws IOException {
                    i04.d(this.a, closeableConnectInput, input);
                }
            };
        }
        final long jA = this.g.a(TimeUnit.MILLISECONDS);
        final Closeable closeableConnectInput2 = this.b.connectInput(input, set);
        final af1 af1Var = new af1();
        af1Var.a = sl0.a;
        final gc0 gc0VarI = this.a.h().c().i(new hf3(af1Var), oi4.e, oi4.c);
        return new Closeable() { // from class: com.snap.camerakit.internal.g04
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                i04.a(gc0VarI, closeableConnectInput2, this, jA, input, af1Var);
            }
        };
    }

    public final Closeable connectOutput(ImageProcessor.c cVar, Set set) {
        Object obj;
        q84 q84Var;
        final q84 q84Var2;
        vk4 vk4Var;
        vc0.j(cVar, "output");
        vc0.j(set, "options");
        final Closeable closeableConnectOutput = this.b.connectOutput(cVar, set);
        ImageProcessor.c.f purpose = cVar.getPurpose();
        if (purpose == ImageProcessor.c.f.PREVIEW) {
            return closeableConnectOutput;
        }
        final long jA = this.g.a(TimeUnit.MILLISECONDS);
        final af1 af1Var = new af1();
        af1Var.a = sl0.a;
        final gc0 gc0VarI = this.a.h().c().i(new zp3(af1Var), oi4.e, oi4.c);
        synchronized (this.i) {
            try {
                Collection collectionValues = this.i.values();
                vc0.j(collectionValues, "<this>");
                if (collectionValues instanceof List) {
                    List list = (List) collectionValues;
                    obj = list.isEmpty() ? null : list.get(list.size() - 1);
                } else {
                    Iterator it = collectionValues.iterator();
                    if (it.hasNext()) {
                        Object next = it.next();
                        while (it.hasNext()) {
                            next = it.next();
                        }
                        obj = next;
                    }
                }
                ImageProcessor.Input input = (ImageProcessor.Input) obj;
                if (input != null) {
                    AtomicBoolean atomicBoolean = wa4.a;
                    q84Var = input.c() ? q84.FRONT : q84.BACK;
                    if (q84Var == null) {
                        q84Var = q84.UNKNOWN;
                    }
                } else {
                    q84Var = q84.UNKNOWN;
                }
                q84Var2 = q84Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        int i = c53.a[purpose.ordinal()];
        if (i == 1) {
            vk4Var = vk4.VIDEO;
        } else {
            if (i != 2) {
                throw new IllegalStateException("Unexpected output purpose to report: " + purpose);
            }
            vk4Var = vk4.IMAGE;
        }
        final vk4 vk4Var2 = vk4Var;
        return new Closeable() { // from class: com.snap.camerakit.internal.f04
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                i04.b(gc0VarI, closeableConnectOutput, this, jA, q84Var2, vk4Var2, af1Var);
            }
        };
    }
}
