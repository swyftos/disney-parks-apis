package p171n;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import android.util.Size;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.p013lifecycle.LiveData;
import androidx.p013lifecycle.r;
import androidx.p013lifecycle.u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p183o.k;
import p183o.q;
import p248t.h;
import p261u.AbstractC5145q;
import p261u.O;
import p261u.q0;
import p300x.AbstractC5660h;
import p300x.InterfaceC5676y;
import p300x.N;
import p300x.k0;
import p313y.c;

/* JADX INFO: compiled from: Camera2CameraInfoImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class S implements InterfaceC5676y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f48298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f48299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f48300c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C4617t f48302e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a<AbstractC5145q> f48305h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final k0 f48307j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final N f48308k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final q f48309l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f48301d = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a<Integer> f48303f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a<q0> f48304g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<Pair<AbstractC5660h, Executor>> f48306i = null;

    /* JADX INFO: compiled from: Camera2CameraInfoImpl.java */
    static class a<T> extends r<T> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private LiveData<T> f48310m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final T f48311n;

        a(T t10) {
            this.f48311n = t10;
        }

        @Override // androidx.p013lifecycle.LiveData
        public T e() {
            LiveData<T> liveData = this.f48310m;
            return liveData == null ? this.f48311n : liveData.e();
        }

        @Override // androidx.p013lifecycle.r
        public <S> void q(LiveData<S> liveData, u<? super S> uVar) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        void s(LiveData<T> liveData) {
            LiveData<T> liveData2 = this.f48310m;
            if (liveData2 != null) {
                super.r(liveData2);
            }
            this.f48310m = liveData;
            super.q(liveData, new u() { // from class: n.Q
                @Override // androidx.p013lifecycle.u
                public final void b(Object obj) {
                    this.f48283a.p(obj);
                }
            });
        }
    }

    public S(String str, q qVar) throws CameraAccessExceptionCompat {
        String str2 = (String) p146l0.h.g(str);
        this.f48298a = str2;
        this.f48309l = qVar;
        k kVarC = qVar.c(str2);
        this.f48299b = kVarC;
        this.f48300c = new h(this);
        k0 k0VarA = androidx.camera.camera2.internal.compat.quirk.a.a(str, kVarC);
        this.f48307j = k0VarA;
        this.f48308k = new F0(str, k0VarA);
        this.f48305h = new a<>(AbstractC5145q.a(AbstractC5145q.b.CLOSED));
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

    @Override // p261u.InterfaceC5142n
    public int a() {
        return k(0);
    }

    @Override // p300x.InterfaceC5676y
    public String b() {
        return this.f48298a;
    }

    @Override // p300x.InterfaceC5676y
    public void c(Executor executor, AbstractC5660h abstractC5660h) {
        synchronized (this.f48301d) {
            try {
                C4617t c4617t = this.f48302e;
                if (c4617t != null) {
                    c4617t.v(executor, abstractC5660h);
                    return;
                }
                if (this.f48306i == null) {
                    this.f48306i = new ArrayList();
                }
                this.f48306i.add(new Pair<>(abstractC5660h, executor));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p261u.InterfaceC5142n
    public int d() {
        Integer num = (Integer) this.f48299b.a(CameraCharacteristics.LENS_FACING);
        p146l0.h.b(num != null, "Unable to get the lens facing of the camera.");
        return C4619t1.a(num.intValue());
    }

    @Override // p300x.InterfaceC5676y
    public List<Size> e(int i10) {
        Size[] sizeArrA = this.f48299b.b().a(i10);
        return sizeArrA != null ? Arrays.asList(sizeArrA) : Collections.EMPTY_LIST;
    }

    @Override // p300x.InterfaceC5676y
    public k0 f() {
        return this.f48307j;
    }

    @Override // p300x.InterfaceC5676y
    public List<Size> g(int i10) {
        Size[] sizeArrC = this.f48299b.b().c(i10);
        return sizeArrC != null ? Arrays.asList(sizeArrC) : Collections.EMPTY_LIST;
    }

    @Override // p300x.InterfaceC5676y
    public void h(AbstractC5660h abstractC5660h) {
        synchronized (this.f48301d) {
            try {
                C4617t c4617t = this.f48302e;
                if (c4617t != null) {
                    c4617t.S(abstractC5660h);
                    return;
                }
                List<Pair<AbstractC5660h, Executor>> list = this.f48306i;
                if (list == null) {
                    return;
                }
                Iterator<Pair<AbstractC5660h, Executor>> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().first == abstractC5660h) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p261u.InterfaceC5142n
    public String j() {
        return p() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // p261u.InterfaceC5142n
    public int k(int i10) {
        return c.a(c.b(i10), o(), 1 == d());
    }

    @Override // p261u.InterfaceC5142n
    public LiveData<q0> l() {
        synchronized (this.f48301d) {
            try {
                C4617t c4617t = this.f48302e;
                if (c4617t == null) {
                    if (this.f48304g == null) {
                        this.f48304g = new a<>(a2.e(this.f48299b));
                    }
                    return this.f48304g;
                }
                a<q0> aVar = this.f48304g;
                if (aVar != null) {
                    return aVar;
                }
                return c4617t.J().g();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public h m() {
        return this.f48300c;
    }

    public k n() {
        return this.f48299b;
    }

    int o() {
        Integer num = (Integer) this.f48299b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        p146l0.h.g(num);
        return num.intValue();
    }

    int p() {
        Integer num = (Integer) this.f48299b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        p146l0.h.g(num);
        return num.intValue();
    }

    void q(C4617t c4617t) {
        synchronized (this.f48301d) {
            try {
                this.f48302e = c4617t;
                a<q0> aVar = this.f48304g;
                if (aVar != null) {
                    aVar.s(c4617t.J().g());
                }
                a<Integer> aVar2 = this.f48303f;
                if (aVar2 != null) {
                    aVar2.s(this.f48302e.H().c());
                }
                List<Pair<AbstractC5660h, Executor>> list = this.f48306i;
                if (list != null) {
                    for (Pair<AbstractC5660h, Executor> pair : list) {
                        this.f48302e.v((Executor) pair.second, (AbstractC5660h) pair.first);
                    }
                    this.f48306i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        r();
    }

    void t(LiveData<AbstractC5145q> liveData) {
        this.f48305h.s(liveData);
    }
}
