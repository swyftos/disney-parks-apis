package p066n;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import android.util.Size;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.p005lifecycle.LiveData;
import androidx.p005lifecycle.r;
import androidx.p005lifecycle.u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p070o.k;
import p070o.q;
import p094t.h;
import p098u.AbstractC1396q;
import p098u.O;
import p098u.q0;
import p112x.AbstractC1447h;
import p112x.InterfaceC1463y;
import p112x.N;
import p112x.k0;
import p117y.c;

/* JADX INFO: compiled from: Camera2CameraInfoImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class S implements InterfaceC1463y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f18551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f18552c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C1271t f18554e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a<AbstractC1396q> f18557h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final k0 f18559j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final N f18560k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final q f18561l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f18553d = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a<Integer> f18555f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a<q0> f18556g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<Pair<AbstractC1447h, Executor>> f18558i = null;

    /* JADX INFO: compiled from: Camera2CameraInfoImpl.java */
    static class a<T> extends r<T> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private LiveData<T> f18562m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final T f18563n;

        a(T t5) {
            this.f18563n = t5;
        }

        @Override // androidx.p005lifecycle.LiveData
        public T e() {
            LiveData<T> liveData = this.f18562m;
            return liveData == null ? this.f18563n : liveData.e();
        }

        @Override // androidx.p005lifecycle.r
        public <S> void q(LiveData<S> liveData, u<? super S> uVar) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        void s(LiveData<T> liveData) {
            LiveData<T> liveData2 = this.f18562m;
            if (liveData2 != null) {
                super.r(liveData2);
            }
            this.f18562m = liveData;
            super.q(liveData, new u() { // from class: n.Q
                @Override // androidx.p005lifecycle.u
                public final void b(Object obj) {
                    this.f18535a.p(obj);
                }
            });
        }
    }

    public S(String str, q qVar) throws CameraAccessExceptionCompat {
        String str2 = (String) p062m0.h.g(str);
        this.f18550a = str2;
        this.f18561l = qVar;
        k kVarC = qVar.c(str2);
        this.f18551b = kVarC;
        this.f18552c = new h(this);
        k0 k0VarA = androidx.camera.camera2.internal.compat.quirk.a.a(str, kVarC);
        this.f18559j = k0VarA;
        this.f18560k = new F0(str, k0VarA);
        this.f18557h = new a<>(AbstractC1396q.a(AbstractC1396q.b.CLOSED));
    }

    private void r() {
        s();
    }

    private void s() {
        String str;
        int iP = p();
        if (iP == 0) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (iP == 1) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (iP == 2) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (iP == 3) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        } else if (iP != 4) {
            str = "Unknown value: " + iP;
        } else {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        }
        O.e("Camera2CameraInfo", "Device Level: " + str);
    }

    @Override // p098u.InterfaceC1393n
    public int a() {
        return k(0);
    }

    @Override // p112x.InterfaceC1463y
    public String b() {
        return this.f18550a;
    }

    @Override // p112x.InterfaceC1463y
    public void c(Executor executor, AbstractC1447h abstractC1447h) {
        synchronized (this.f18553d) {
            try {
                C1271t c1271t = this.f18554e;
                if (c1271t != null) {
                    c1271t.v(executor, abstractC1447h);
                    return;
                }
                if (this.f18558i == null) {
                    this.f18558i = new ArrayList();
                }
                this.f18558i.add(new Pair<>(abstractC1447h, executor));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p098u.InterfaceC1393n
    public int d() {
        Integer num = (Integer) this.f18551b.a(CameraCharacteristics.LENS_FACING);
        p062m0.h.b(num != null, "Unable to get the lens facing of the camera.");
        return C1273t1.a(num.intValue());
    }

    @Override // p112x.InterfaceC1463y
    public List<Size> e(int i5) {
        Size[] sizeArrA = this.f18551b.b().a(i5);
        return sizeArrA != null ? Arrays.asList(sizeArrA) : Collections.EMPTY_LIST;
    }

    @Override // p112x.InterfaceC1463y
    public k0 f() {
        return this.f18559j;
    }

    @Override // p112x.InterfaceC1463y
    public List<Size> g(int i5) {
        Size[] sizeArrC = this.f18551b.b().c(i5);
        return sizeArrC != null ? Arrays.asList(sizeArrC) : Collections.EMPTY_LIST;
    }

    @Override // p112x.InterfaceC1463y
    public void h(AbstractC1447h abstractC1447h) {
        synchronized (this.f18553d) {
            try {
                C1271t c1271t = this.f18554e;
                if (c1271t != null) {
                    c1271t.S(abstractC1447h);
                    return;
                }
                List<Pair<AbstractC1447h, Executor>> list = this.f18558i;
                if (list == null) {
                    return;
                }
                Iterator<Pair<AbstractC1447h, Executor>> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().first == abstractC1447h) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p098u.InterfaceC1393n
    public String j() {
        return p() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // p098u.InterfaceC1393n
    public int k(int i5) {
        return c.a(c.b(i5), o(), 1 == d());
    }

    @Override // p098u.InterfaceC1393n
    public LiveData<q0> l() {
        synchronized (this.f18553d) {
            try {
                C1271t c1271t = this.f18554e;
                if (c1271t == null) {
                    if (this.f18556g == null) {
                        this.f18556g = new a<>(a2.e(this.f18551b));
                    }
                    return this.f18556g;
                }
                a<q0> aVar = this.f18556g;
                if (aVar != null) {
                    return aVar;
                }
                return c1271t.J().g();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public h m() {
        return this.f18552c;
    }

    public k n() {
        return this.f18551b;
    }

    int o() {
        Integer num = (Integer) this.f18551b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        p062m0.h.g(num);
        return num.intValue();
    }

    int p() {
        Integer num = (Integer) this.f18551b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        p062m0.h.g(num);
        return num.intValue();
    }

    void q(C1271t c1271t) {
        synchronized (this.f18553d) {
            try {
                this.f18554e = c1271t;
                a<q0> aVar = this.f18556g;
                if (aVar != null) {
                    aVar.s(c1271t.J().g());
                }
                a<Integer> aVar2 = this.f18555f;
                if (aVar2 != null) {
                    aVar2.s(this.f18554e.H().c());
                }
                List<Pair<AbstractC1447h, Executor>> list = this.f18558i;
                if (list != null) {
                    for (Pair<AbstractC1447h, Executor> pair : list) {
                        this.f18554e.v((Executor) pair.second, (AbstractC1447h) pair.first);
                    }
                    this.f18558i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        r();
    }

    void t(LiveData<AbstractC1396q> liveData) {
        this.f18557h.s(liveData);
    }
}
