package j7;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class n implements v {
    private static final int[] t = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    private static final a u = new a(new a.InterfaceC0240a() { // from class: j7.l
        @Override // j7.n.a.InterfaceC0240a
        public final Constructor a() {
            return n.j();
        }
    });
    private static final a v = new a(new a.InterfaceC0240a() { // from class: j7.m
        @Override // j7.n.a.InterfaceC0240a
        public final Constructor a() {
            return n.k();
        }
    });
    private boolean b;
    private boolean c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int l;
    private com.google.common.collect.v0<androidx.media3.common.a> m;
    private int q;
    private int r;
    private int s;
    private int k = 1;
    private int n = 112800;
    private g8.s.a p = new g8.h();
    private boolean o = true;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {
        private final InterfaceC0240a a;
        private final AtomicBoolean b = new AtomicBoolean(false);
        private Constructor<? extends q> c;

        /* JADX INFO: renamed from: j7.n$a$a, reason: collision with other inner class name */
        public interface InterfaceC0240a {
            Constructor<? extends q> a() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException;
        }

        public a(InterfaceC0240a interfaceC0240a) {
            this.a = interfaceC0240a;
        }

        private Constructor<? extends q> b() {
            synchronized (this.b) {
                if (this.b.get()) {
                    return this.c;
                }
                try {
                    return this.a.a();
                } catch (ClassNotFoundException unused) {
                    this.b.set(true);
                    return this.c;
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating extension", e);
                }
            }
        }

        public q a(Object... objArr) {
            Constructor<? extends q> constructorB = b();
            if (constructorB == null) {
                return null;
            }
            try {
                return constructorB.newInstance(objArr);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating extractor", e);
            }
        }
    }

    private void g(int i, List<q> list) {
        switch (i) {
            case 0:
                list.add(new q8.b());
                break;
            case 1:
                list.add(new q8.e());
                break;
            case 2:
                list.add(new q8.h(((this.d | (this.b ? 1 : 0)) == true ? 1 : 0) | (this.c ? 2 : 0)));
                break;
            case 3:
                list.add(new k7.b(this.e | (this.b ? 1 : 0) | (this.c ? 2 : 0)));
                break;
            case 4:
                q qVarA = u.a(Integer.valueOf(this.f));
                if (qVarA == null) {
                    list.add(new o7.d(this.f));
                } else {
                    list.add(qVarA);
                }
                break;
            case 5:
                list.add(new p7.c());
                break;
            case 6:
                list.add(new b8.e(this.p, this.g | (this.o ? 0 : 2)));
                break;
            case 7:
                list.add(new c8.g(this.j | (this.b ? 1 : 0) | (this.c ? 2 : 0)));
                break;
            case 8:
                list.add(new d8.h(this.p, this.i | d8.h.j(this.q) | (this.o ? 0 : 32)));
                list.add(new d8.q(this.p, this.h | d8.q.p(this.q) | (this.o ? 0 : 16)));
                break;
            case 9:
                list.add(new e8.d());
                break;
            case 10:
                list.add(new q8.c0());
                break;
            case 11:
                if (this.m == null) {
                    this.m = com.google.common.collect.v0.y();
                }
                list.add(new q8.k0(this.k, !this.o ? 1 : 0, this.p, new h6.l0(0L), new q8.j(this.l, this.m), this.n));
                break;
            case 12:
                list.add(new r8.b());
                break;
            case 14:
                list.add(new r7.a(this.r));
                break;
            case 15:
                q qVarA2 = v.a(new Object[0]);
                if (qVarA2 != null) {
                    list.add(qVarA2);
                }
                break;
            case 16:
                list.add(new l7.b(!this.o ? 1 : 0, this.p));
                break;
            case 17:
                list.add(new f8.a());
                break;
            case 18:
                list.add(new s8.a());
                break;
            case 19:
                list.add(new n7.a());
                break;
            case 20:
                list.add(new q7.b(this.s));
                break;
            case 21:
                list.add(new m7.a());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor<? extends q> j() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(q.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor<? extends q> k() throws NoSuchMethodException, ClassNotFoundException {
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(q.class).getConstructor(null);
    }

    @Override // j7.v
    public synchronized q[] createExtractors() {
        return createExtractors(Uri.EMPTY, new HashMap());
    }

    @Override // j7.v
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public synchronized n c(int i) {
        this.q = i;
        return this;
    }

    @Override // j7.v
    @Deprecated
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public synchronized n b(boolean z) {
        this.o = z;
        return this;
    }

    public synchronized n l(int i) {
        this.s = i;
        return this;
    }

    public synchronized n m(int i) {
        this.r = i;
        return this;
    }

    @Override // j7.v
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public synchronized n a(g8.s.a aVar) {
        this.p = aVar;
        return this;
    }

    @Override // j7.v
    public synchronized q[] createExtractors(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        try {
            int[] iArr = t;
            arrayList = new ArrayList(iArr.length);
            int iB = e6.m.b(map);
            if (iB != -1) {
                g(iB, arrayList);
            }
            int iC = e6.m.c(uri);
            if (iC != -1 && iC != iB) {
                g(iC, arrayList);
            }
            for (int i : iArr) {
                if (i != iB && i != iC) {
                    g(i, arrayList);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (q[]) arrayList.toArray(new q[0]);
    }
}
