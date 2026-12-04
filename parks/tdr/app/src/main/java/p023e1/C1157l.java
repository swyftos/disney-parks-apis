package p023e1;

import B1.h;
import B1.s;
import K0.p;
import K0.r;
import K1.C;
import K1.C0407b;
import K1.C0410e;
import K1.C0413h;
import K1.C0415j;
import K1.J;
import N0.B;
import android.net.Uri;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p028f1.b;
import p048j1.d;
import p114x1.f;
import p119y1.m;
import p123z0.e;
import v5.t;

/* JADX INFO: renamed from: e1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultExtractorsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1157l implements u {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f17122r = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final a f17123s = new a(new a.InterfaceC0172a() { // from class: e1.j
        @Override // p023e1.C1157l.a.InterfaceC0172a
        public final Constructor a() {
            return C1157l.j();
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final a f17124t = new a(new a.InterfaceC0172a() { // from class: e1.k
        @Override // p023e1.C1157l.a.InterfaceC0172a
        public final Constructor a() {
            return C1157l.k();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f17132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f17133j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f17135l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private t<r> f17136m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f17140q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f17134k = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f17137n = 112800;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private B1.r.a f17139p = new h();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f17138o = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e1.l$a */
    /* JADX INFO: compiled from: DefaultExtractorsFactory.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0172a f17141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f17142b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Constructor<? extends InterfaceC1161p> f17143c;

        /* JADX INFO: renamed from: e1.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DefaultExtractorsFactory.java */
        public interface InterfaceC0172a {
            Constructor<? extends InterfaceC1161p> a() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException;
        }

        public a(InterfaceC0172a interfaceC0172a) {
            this.f17141a = interfaceC0172a;
        }

        private Constructor<? extends InterfaceC1161p> b() {
            synchronized (this.f17142b) {
                if (this.f17142b.get()) {
                    return this.f17143c;
                }
                try {
                    return this.f17141a.a();
                } catch (ClassNotFoundException unused) {
                    this.f17142b.set(true);
                    return this.f17143c;
                } catch (Exception e5) {
                    throw new RuntimeException("Error instantiating extension", e5);
                }
            }
        }

        public InterfaceC1161p a(Object... objArr) {
            Constructor<? extends InterfaceC1161p> constructorB = b();
            if (constructorB == null) {
                return null;
            }
            try {
                return constructorB.newInstance(objArr);
            } catch (Exception e5) {
                throw new IllegalStateException("Unexpected error creating extractor", e5);
            }
        }
    }

    private void h(int i5, List<InterfaceC1161p> list) {
        switch (i5) {
            case 0:
                list.add(new C0407b());
                break;
            case 1:
                list.add(new C0410e());
                break;
            case 2:
                list.add(new C0413h(((this.f17127d | (this.f17125b ? 1 : 0)) == true ? 1 : 0) | (this.f17126c ? 2 : 0)));
                break;
            case 3:
                list.add(new b(this.f17128e | (this.f17125b ? 1 : 0) | (this.f17126c ? 2 : 0)));
                break;
            case 4:
                InterfaceC1161p interfaceC1161pA = f17123s.a(Integer.valueOf(this.f17129f));
                if (interfaceC1161pA == null) {
                    list.add(new d(this.f17129f));
                } else {
                    list.add(interfaceC1161pA);
                }
                break;
            case 5:
                list.add(new androidx.media3.extractor.flv.b());
                break;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                list.add(new p109w1.e(this.f17139p, this.f17130g | (this.f17138o ? 0 : 2)));
                break;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                list.add(new f(this.f17133j | (this.f17125b ? 1 : 0) | (this.f17126c ? 2 : 0)));
                break;
            case e.BYTES_FIELD_NUMBER /* 8 */:
                list.add(new p119y1.h(this.f17139p, this.f17132i | (this.f17138o ? 0 : 32)));
                list.add(new m(this.f17139p, this.f17131h | (this.f17138o ? 0 : 16)));
                break;
            case 9:
                list.add(new p124z1.d());
                break;
            case 10:
                list.add(new C());
                break;
            case 11:
                if (this.f17136m == null) {
                    this.f17136m = t.z();
                }
                list.add(new J(this.f17134k, !this.f17138o ? 1 : 0, this.f17139p, new B(0L), new C0415j(this.f17135l, this.f17136m), this.f17137n));
                break;
            case 12:
                list.add(new L1.b());
                break;
            case 14:
                list.add(new p063m1.a(this.f17140q));
                break;
            case 15:
                InterfaceC1161p interfaceC1161pA2 = f17124t.a(new Object[0]);
                if (interfaceC1161pA2 != null) {
                    list.add(interfaceC1161pA2);
                }
                break;
            case 16:
                list.add(new p033g1.b(!this.f17138o ? 1 : 0, this.f17139p));
                break;
            case 17:
                list.add(new A1.a());
                break;
            case 18:
                list.add(new M1.a());
                break;
            case 19:
                list.add(new p043i1.a());
                break;
            case 20:
                int i6 = this.f17131h;
                if ((i6 & 2) == 0 && (i6 & 4) == 0) {
                    list.add(new p058l1.a());
                    break;
                }
                break;
            case 21:
                list.add(new p038h1.a());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor<? extends InterfaceC1161p> j() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(InterfaceC1161p.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor<? extends InterfaceC1161p> k() throws NoSuchMethodException, ClassNotFoundException {
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(InterfaceC1161p.class).getConstructor(new Class[0]);
    }

    @Override // p023e1.u
    public synchronized InterfaceC1161p[] c(Uri uri, Map<String, List<String>> map) {
        InterfaceC1161p[] interfaceC1161pArr;
        try {
            int[] iArr = f17122r;
            ArrayList arrayList = new ArrayList(iArr.length);
            int iB = p.b(map);
            if (iB != -1) {
                h(iB, arrayList);
            }
            int iC = p.c(uri);
            if (iC != -1 && iC != iB) {
                h(iC, arrayList);
            }
            for (int i5 : iArr) {
                if (i5 != iB && i5 != iC) {
                    h(i5, arrayList);
                }
            }
            interfaceC1161pArr = new InterfaceC1161p[arrayList.size()];
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                InterfaceC1161p sVar = arrayList.get(i6);
                if (this.f17138o && !(sVar.f() instanceof p119y1.h) && !(sVar.f() instanceof m) && !(sVar.f() instanceof J) && !(sVar.f() instanceof p033g1.b) && !(sVar.f() instanceof p109w1.e)) {
                    sVar = new s(sVar, this.f17139p);
                }
                interfaceC1161pArr[i6] = sVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return interfaceC1161pArr;
    }

    @Override // p023e1.u
    public synchronized InterfaceC1161p[] e() {
        return c(Uri.EMPTY, new HashMap());
    }

    @Override // p023e1.u
    @Deprecated
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public synchronized C1157l b(boolean z4) {
        this.f17138o = z4;
        return this;
    }

    public synchronized C1157l l(int i5) {
        this.f17140q = i5;
        return this;
    }

    @Override // p023e1.u
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public synchronized C1157l a(B1.r.a aVar) {
        this.f17139p = aVar;
        return this;
    }
}
