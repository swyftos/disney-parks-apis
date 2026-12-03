package bc;

import java.util.Queue;
import rx.internal.util.unsafe.s;

/* JADX INFO: compiled from: RxRingBuffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class g implements Tb.h {
    private static final Yb.b<Object> a = Yb.b.e();
    static int b;
    public static final int c;
    public static d<Queue<Object>> d;
    public static d<Queue<Object>> e;

    /* JADX INFO: compiled from: RxRingBuffer.java */
    static class a extends d<Queue<Object>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // bc.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public s<Object> a() {
            return new s<>(g.c);
        }
    }

    /* JADX INFO: compiled from: RxRingBuffer.java */
    static class b extends d<Queue<Object>> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // bc.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public rx.internal.util.unsafe.k<Object> a() {
            return new rx.internal.util.unsafe.k<>(g.c);
        }
    }

    static {
        b = 128;
        if (e.c()) {
            b = 16;
        }
        String property = System.getProperty("rx.ring-buffer.size");
        if (property != null) {
            try {
                b = Integer.parseInt(property);
            } catch (Exception e2) {
                System.err.println("Failed to set 'rx.buffer.size' with value " + property + " => " + e2.getMessage());
            }
        }
        c = b;
        d = new a();
        e = new b();
    }
}
