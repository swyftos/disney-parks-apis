package p066n;

import A.n;
import android.annotation.SuppressLint;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.MultiResolutionStreamInfo;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.utils.SurfaceUtil;
import androidx.camera.core.impl.w;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.f;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import p062m0.h;
import p074p.g;
import p074p.j;
import p074p.k;
import p074p.q;
import p084r.s;
import p084r.v;
import p084r.y;
import p084r.z;
import p098u.C1402x;
import p098u.O;
import p112x.AbstractC1447h;
import p112x.k0;
import p123z0.e;

/* JADX INFO: renamed from: n.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSession.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1217a1 implements InterfaceC1220b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f18649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<i> f18650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f18651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    H1.a f18652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    H1 f18653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    w f18654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<DeferrableSurface, Surface> f18655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    List<DeferrableSurface> f18656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    c f18657i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    f<Void> f18658j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    androidx.concurrent.futures.c.a<Void> f18659k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Map<DeferrableSurface, Long> f18660l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final v f18661m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final z f18662n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final s f18663o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final g f18664p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final y f18665q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f18666r;

    /* JADX INFO: renamed from: n.a1$b */
    /* JADX INFO: compiled from: CaptureSession.java */
    class b extends CameraCaptureSession.CaptureCallback {
        b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            synchronized (C1217a1.this.f18649a) {
                try {
                    w wVar = C1217a1.this.f18654f;
                    if (wVar == null) {
                        return;
                    }
                    i iVarK = wVar.k();
                    O.a("CaptureSession", "Submit FLASH_MODE_OFF request");
                    C1217a1 c1217a1 = C1217a1.this;
                    c1217a1.a(Collections.singletonList(c1217a1.f18662n.a(iVarK)));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: n.a1$c */
    /* JADX INFO: compiled from: CaptureSession.java */
    enum c {
        UNINITIALIZED,
        INITIALIZED,
        GET_SURFACE,
        OPENING,
        OPENED,
        CLOSED,
        RELEASING,
        RELEASED
    }

    /* JADX INFO: renamed from: n.a1$d */
    /* JADX INFO: compiled from: CaptureSession.java */
    final class d extends H1.c {
        d() {
        }

        @Override // n.H1.c
        public void r(H1 h5) {
            synchronized (C1217a1.this.f18649a) {
                try {
                    switch (C1217a1.this.f18657i.ordinal()) {
                        case 0:
                        case 1:
                        case 2:
                        case 4:
                            throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + C1217a1.this.f18657i);
                        case 3:
                        case 5:
                        case e.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1217a1.this.s();
                            break;
                        case e.DOUBLE_FIELD_NUMBER /* 7 */:
                            O.a("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                            break;
                    }
                    O.c("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + C1217a1.this.f18657i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // n.H1.c
        public void s(H1 h5) {
            synchronized (C1217a1.this.f18649a) {
                try {
                    switch (C1217a1.this.f18657i.ordinal()) {
                        case 0:
                        case 1:
                        case 2:
                        case 4:
                        case e.DOUBLE_FIELD_NUMBER /* 7 */:
                            throw new IllegalStateException("onConfigured() should not be possible in state: " + C1217a1.this.f18657i);
                        case 3:
                            C1217a1 c1217a1 = C1217a1.this;
                            c1217a1.f18657i = c.OPENED;
                            c1217a1.f18653e = h5;
                            O.a("CaptureSession", "Attempting to send capture request onConfigured");
                            C1217a1 c1217a2 = C1217a1.this;
                            c1217a2.y(c1217a2.f18654f);
                            C1217a1.this.x();
                            break;
                        case 5:
                            C1217a1.this.f18653e = h5;
                            break;
                        case e.STRING_SET_FIELD_NUMBER /* 6 */:
                            h5.close();
                            break;
                    }
                    O.a("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + C1217a1.this.f18657i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // n.H1.c
        public void t(H1 h5) {
            synchronized (C1217a1.this.f18649a) {
                try {
                    if (C1217a1.this.f18657i.ordinal() == 0) {
                        throw new IllegalStateException("onReady() should not be possible in state: " + C1217a1.this.f18657i);
                    }
                    O.a("CaptureSession", "CameraCaptureSession.onReady() " + C1217a1.this.f18657i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // n.H1.c
        /* JADX INFO: renamed from: u */
        public void A(H1 h5) {
            synchronized (C1217a1.this.f18649a) {
                try {
                    if (C1217a1.this.f18657i == c.UNINITIALIZED) {
                        throw new IllegalStateException("onSessionFinished() should not be possible in state: " + C1217a1.this.f18657i);
                    }
                    O.a("CaptureSession", "onSessionFinished()");
                    C1217a1.this.s();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    C1217a1(g gVar) {
        this(gVar, false);
    }

    public static /* synthetic */ void j(C1217a1 c1217a1) {
        synchronized (c1217a1.f18649a) {
            if (c1217a1.f18650b.isEmpty()) {
                return;
            }
            try {
                c1217a1.w(c1217a1.f18650b);
                c1217a1.f18650b.clear();
            } catch (Throwable th) {
                c1217a1.f18650b.clear();
                throw th;
            }
        }
    }

    public static /* synthetic */ Object k(C1217a1 c1217a1, androidx.concurrent.futures.c.a aVar) {
        String str;
        synchronized (c1217a1.f18649a) {
            h.j(c1217a1.f18659k == null, "Release completer expected to be null");
            c1217a1.f18659k = aVar;
            str = "Release[session=" + c1217a1 + "]";
        }
        return str;
    }

    public static /* synthetic */ void m(C1217a1 c1217a1, CameraCaptureSession cameraCaptureSession, int i5, boolean z4) {
        synchronized (c1217a1.f18649a) {
            try {
                if (c1217a1.f18657i == c.OPENED) {
                    c1217a1.y(c1217a1.f18654f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private CameraCaptureSession.CaptureCallback p(List<AbstractC1447h> list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator<AbstractC1447h> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(T0.a(it.next()));
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return T.a(arrayList);
    }

    @SuppressLint({"BanUncheckedReflection"})
    private static List<OutputConfiguration> q(List<MultiResolutionStreamInfo> list, int i5) {
        try {
            return (List) OutputConfiguration.class.getMethod("createInstancesForMultiResolutionOutput", Collection.class, Integer.TYPE).invoke(null, list, Integer.valueOf(i5));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e5) {
            O.c("CaptureSession", "Failed to create instances for multi-resolution output, " + e5.getMessage());
            return null;
        }
    }

    private static Map<w.f, k> r(Map<Integer, List<w.f>> map, Map<DeferrableSurface, Surface> map2) {
        HashMap map3 = new HashMap();
        for (Integer num : map.keySet()) {
            num.intValue();
            ArrayList arrayList = new ArrayList();
            int i5 = 0;
            for (w.f fVar : map.get(num)) {
                SurfaceUtil.a aVarA = SurfaceUtil.a(map2.get(fVar.f()));
                if (i5 == 0) {
                    i5 = aVarA.f7535a;
                }
                V0.a();
                int i6 = aVarA.f7536b;
                int i7 = aVarA.f7537c;
                String strD = fVar.d();
                Objects.requireNonNull(strD);
                arrayList.add(U0.a(i6, i7, strD));
            }
            if (i5 == 0 || arrayList.isEmpty()) {
                O.c("CaptureSession", "Skips to create instances for multi-resolution output. imageFormat: " + i5 + ", streamInfos size: " + arrayList.size());
            } else {
                List<OutputConfiguration> listQ = q(arrayList, i5);
                if (listQ != null) {
                    for (w.f fVar2 : map.get(num)) {
                        OutputConfiguration outputConfigurationRemove = listQ.remove(0);
                        outputConfigurationRemove.addSurface(map2.get(fVar2.f()));
                        map3.put(fVar2, new k(outputConfigurationRemove));
                    }
                }
            }
        }
        return map3;
    }

    private k t(w.f fVar, Map<DeferrableSurface, Surface> map, String str) {
        long jLongValue;
        DynamicRangeProfiles dynamicRangeProfilesD;
        Surface surface = map.get(fVar.f());
        h.h(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        k kVar = new k(fVar.g(), surface);
        if (str != null) {
            kVar.f(str);
        } else {
            kVar.f(fVar.d());
        }
        if (fVar.c() == 0) {
            kVar.e(1);
        } else if (fVar.c() == 1) {
            kVar.e(2);
        }
        if (!fVar.e().isEmpty()) {
            kVar.b();
            Iterator<DeferrableSurface> it = fVar.e().iterator();
            while (it.hasNext()) {
                Surface surface2 = map.get(it.next());
                h.h(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                kVar.a(surface2);
            }
        }
        if (Build.VERSION.SDK_INT < 33 || (dynamicRangeProfilesD = this.f18664p.d()) == null) {
            jLongValue = 1;
        } else {
            C1402x c1402xB = fVar.b();
            Long lA = p074p.d.a(c1402xB, dynamicRangeProfilesD);
            if (lA == null) {
                O.c("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + c1402xB);
                jLongValue = 1;
            } else {
                jLongValue = lA.longValue();
            }
        }
        kVar.d(jLongValue);
        return kVar;
    }

    private List<k> u(List<k> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (k kVar : list) {
            if (!arrayList.contains(kVar.c())) {
                arrayList.add(kVar.c());
                arrayList2.add(kVar);
            }
        }
        return arrayList2;
    }

    private static Map<Integer, List<w.f>> v(Collection<w.f> collection) {
        HashMap map = new HashMap();
        for (w.f fVar : collection) {
            if (fVar.g() > 0 && fVar.e().isEmpty()) {
                List arrayList = (List) map.get(Integer.valueOf(fVar.g()));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(Integer.valueOf(fVar.g()), arrayList);
                }
                arrayList.add(fVar);
            }
        }
        HashMap map2 = new HashMap();
        for (Integer num : map.keySet()) {
            num.intValue();
            if (((List) map.get(num)).size() >= 2) {
                map2.put(num, (List) map.get(num));
            }
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public f<Void> z(List<Surface> list, w wVar, CameraDevice cameraDevice) {
        synchronized (this.f18649a) {
            try {
                int iOrdinal = this.f18657i.ordinal();
                if (iOrdinal != 0 && iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        this.f18655g.clear();
                        for (int i5 = 0; i5 < list.size(); i5++) {
                            this.f18655g.put(this.f18656h.get(i5), list.get(i5));
                        }
                        this.f18657i = c.OPENING;
                        O.a("CaptureSession", "Opening capture session.");
                        H1.c cVarW = S1.w(this.f18651c, new S1.a(wVar.l()));
                        p061m.a aVar = new p061m.a(wVar.f());
                        i.a aVarK = i.a.k(wVar.k());
                        Map map = new HashMap();
                        if (this.f18666r && Build.VERSION.SDK_INT >= 35) {
                            map = r(v(wVar.h()), this.f18655g);
                        }
                        ArrayList arrayList = new ArrayList();
                        String strC0 = aVar.c0(null);
                        for (w.f fVar : wVar.h()) {
                            k kVarT = (!this.f18666r || Build.VERSION.SDK_INT < 35) ? null : (k) map.get(fVar);
                            if (kVarT == null) {
                                kVarT = t(fVar, this.f18655g, strC0);
                                if (this.f18660l.containsKey(fVar.f())) {
                                    kVarT.g(this.f18660l.get(fVar.f()).longValue());
                                }
                            }
                            arrayList.add(kVarT);
                        }
                        q qVarD = this.f18652d.d(wVar.m(), u(arrayList), cVarW);
                        if (wVar.p() == 5 && wVar.g() != null) {
                            qVarD.a(j.b(wVar.g()));
                        }
                        try {
                            CaptureRequest captureRequestF = D0.f(aVarK.h(), cameraDevice, this.f18665q);
                            if (captureRequestF != null) {
                                qVarD.b(captureRequestF);
                            }
                            return this.f18652d.i(cameraDevice, qVarD, this.f18656h);
                        } catch (CameraAccessException e5) {
                            return n.n(e5);
                        }
                    }
                    if (iOrdinal != 4) {
                        return n.n(new CancellationException("openCaptureSession() not execute in state: " + this.f18657i));
                    }
                }
                return n.n(new IllegalStateException("openCaptureSession() should not be possible in state: " + this.f18657i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void A() {
        synchronized (this.f18649a) {
            if (this.f18657i == c.OPENED) {
                try {
                    this.f18653e.a();
                } catch (CameraAccessException e5) {
                    O.d("CaptureSession", "Unable to stop repeating.", e5);
                }
            } else {
                O.c("CaptureSession", "Unable to stop repeating. Incorrect state:" + this.f18657i);
            }
        }
    }

    @Override // p066n.InterfaceC1220b1
    public void a(List<i> list) {
        synchronized (this.f18649a) {
            try {
                switch (this.f18657i.ordinal()) {
                    case 0:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.f18657i);
                    case 1:
                    case 2:
                    case 3:
                        this.f18650b.addAll(list);
                        break;
                    case 4:
                        this.f18650b.addAll(list);
                        x();
                        break;
                    case 5:
                    case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    case e.DOUBLE_FIELD_NUMBER /* 7 */:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p066n.InterfaceC1220b1
    public boolean b() {
        boolean z4;
        synchronized (this.f18649a) {
            try {
                c cVar = this.f18657i;
                z4 = cVar == c.OPENED || cVar == c.OPENING;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    @Override // p066n.InterfaceC1220b1
    public void c() {
        ArrayList<i> arrayList;
        synchronized (this.f18649a) {
            try {
                if (this.f18650b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(this.f18650b);
                    this.f18650b.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null) {
            for (i iVar : arrayList) {
                Iterator<AbstractC1447h> it = iVar.c().iterator();
                while (it.hasNext()) {
                    it.next().a(iVar.f());
                }
            }
        }
    }

    @Override // p066n.InterfaceC1220b1
    public void close() {
        synchronized (this.f18649a) {
            try {
                int iOrdinal = this.f18657i.ordinal();
                if (iOrdinal == 0) {
                    throw new IllegalStateException("close() should not be possible in state: " + this.f18657i);
                }
                if (iOrdinal == 1) {
                    this.f18657i = c.RELEASED;
                } else if (iOrdinal == 2) {
                    h.h(this.f18652d, "The Opener shouldn't null in state:" + this.f18657i);
                    this.f18652d.stop();
                    this.f18657i = c.RELEASED;
                } else if (iOrdinal == 3 || iOrdinal == 4) {
                    h.h(this.f18652d, "The Opener shouldn't null in state:" + this.f18657i);
                    this.f18652d.stop();
                    this.f18657i = c.CLOSED;
                    this.f18663o.g();
                    this.f18654f = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p066n.InterfaceC1220b1
    public f<Void> d(boolean z4) {
        synchronized (this.f18649a) {
            switch (this.f18657i.ordinal()) {
                case 0:
                    throw new IllegalStateException("release() should not be possible in state: " + this.f18657i);
                case 2:
                    h.h(this.f18652d, "The Opener shouldn't null in state:" + this.f18657i);
                    this.f18652d.stop();
                case 1:
                    this.f18657i = c.RELEASED;
                    return n.p(null);
                case 4:
                case 5:
                    H1 h5 = this.f18653e;
                    if (h5 != null) {
                        if (z4) {
                            try {
                                h5.b();
                            } catch (CameraAccessException e5) {
                                O.d("CaptureSession", "Unable to abort captures.", e5);
                            }
                        }
                        this.f18653e.close();
                        break;
                    }
                case 3:
                    this.f18657i = c.RELEASING;
                    this.f18663o.g();
                    h.h(this.f18652d, "The Opener shouldn't null in state:" + this.f18657i);
                    if (this.f18652d.stop()) {
                        s();
                        return n.p(null);
                    }
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (this.f18658j == null) {
                        this.f18658j = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: n.W0
                            @Override // androidx.concurrent.futures.c.InterfaceC0083c
                            public final Object a(c.a aVar) {
                                return C1217a1.k(this.f18581a, aVar);
                            }
                        });
                    }
                    return this.f18658j;
                default:
                    return n.p(null);
            }
        }
    }

    @Override // p066n.InterfaceC1220b1
    public List<i> e() {
        List<i> listUnmodifiableList;
        synchronized (this.f18649a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f18650b);
        }
        return listUnmodifiableList;
    }

    @Override // p066n.InterfaceC1220b1
    public w f() {
        w wVar;
        synchronized (this.f18649a) {
            wVar = this.f18654f;
        }
        return wVar;
    }

    @Override // p066n.InterfaceC1220b1
    public void g(w wVar) {
        synchronized (this.f18649a) {
            try {
                switch (this.f18657i.ordinal()) {
                    case 0:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: " + this.f18657i);
                    case 1:
                    case 2:
                    case 3:
                        this.f18654f = wVar;
                        break;
                    case 4:
                        this.f18654f = wVar;
                        if (wVar == null) {
                            return;
                        }
                        if (!this.f18655g.keySet().containsAll(wVar.o())) {
                            O.c("CaptureSession", "Does not have the proper configured lists");
                            return;
                        } else {
                            O.a("CaptureSession", "Attempting to submit CaptureRequest after setting");
                            y(this.f18654f);
                        }
                        break;
                    case 5:
                    case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    case e.DOUBLE_FIELD_NUMBER /* 7 */:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p066n.InterfaceC1220b1
    public void h(Map<DeferrableSurface, Long> map) {
        synchronized (this.f18649a) {
            this.f18660l = map;
        }
    }

    @Override // p066n.InterfaceC1220b1
    public f<Void> i(final w wVar, final CameraDevice cameraDevice, H1.a aVar) {
        synchronized (this.f18649a) {
            try {
                if (this.f18657i.ordinal() == 1) {
                    this.f18657i = c.GET_SURFACE;
                    ArrayList arrayList = new ArrayList(wVar.o());
                    this.f18656h = arrayList;
                    this.f18652d = aVar;
                    A.d dVarF = A.d.a(aVar.h(arrayList, 5000L)).f(new A.a() { // from class: n.X0
                        @Override // A.a
                        public final f apply(Object obj) {
                            return this.f18583a.z((List) obj, wVar, cameraDevice);
                        }
                    }, this.f18652d.l());
                    n.j(dVarF, new a(), this.f18652d.l());
                    return n.s(dVarF);
                }
                O.c("CaptureSession", "Open not allowed in state: " + this.f18657i);
                return n.n(new IllegalStateException("open() should not allow the state: " + this.f18657i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void n() {
        synchronized (this.f18649a) {
            if (this.f18657i == c.OPENED) {
                try {
                    this.f18653e.b();
                } catch (CameraAccessException e5) {
                    O.d("CaptureSession", "Unable to abort captures.", e5);
                }
            } else {
                O.c("CaptureSession", "Unable to abort captures. Incorrect state:" + this.f18657i);
            }
        }
    }

    void s() {
        c cVar = this.f18657i;
        c cVar2 = c.RELEASED;
        if (cVar == cVar2) {
            O.a("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        this.f18657i = cVar2;
        this.f18653e = null;
        androidx.concurrent.futures.c.a<Void> aVar = this.f18659k;
        if (aVar != null) {
            aVar.c(null);
            this.f18659k = null;
        }
    }

    int w(List<i> list) {
        synchronized (this.f18649a) {
            try {
                if (this.f18657i != c.OPENED) {
                    O.a("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                    return -1;
                }
                if (list.isEmpty()) {
                    return -1;
                }
                try {
                    K0 k5 = new K0();
                    ArrayList arrayList = new ArrayList();
                    O.a("CaptureSession", "Issuing capture request.");
                    boolean z4 = false;
                    for (i iVar : list) {
                        if (!iVar.i().isEmpty()) {
                            Iterator<DeferrableSurface> it = iVar.i().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    if (iVar.k() == 2) {
                                        z4 = true;
                                    }
                                    i.a aVarK = i.a.k(iVar);
                                    if (iVar.k() == 5 && iVar.d() != null) {
                                        aVarK.o(iVar.d());
                                    }
                                    w wVar = this.f18654f;
                                    if (wVar != null) {
                                        aVarK.e(wVar.k().g());
                                    }
                                    aVarK.e(iVar.g());
                                    CaptureRequest captureRequestE = D0.e(aVarK.h(), this.f18653e.f(), this.f18655g, false, this.f18665q);
                                    if (captureRequestE != null) {
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator<AbstractC1447h> it2 = iVar.c().iterator();
                                        while (it2.hasNext()) {
                                            T0.b(it2.next(), arrayList2);
                                        }
                                        k5.a(captureRequestE, arrayList2);
                                        arrayList.add(captureRequestE);
                                        break;
                                    }
                                    O.a("CaptureSession", "Skipping issuing request without surface.");
                                    return -1;
                                }
                                DeferrableSurface next = it.next();
                                if (!this.f18655g.containsKey(next)) {
                                    O.a("CaptureSession", "Skipping capture request with invalid surface: " + next);
                                    break;
                                }
                            }
                        } else {
                            O.a("CaptureSession", "Skipping issuing empty capture request.");
                        }
                    }
                    if (arrayList.isEmpty()) {
                        O.a("CaptureSession", "Skipping issuing burst request due to no valid request elements");
                        return -1;
                    }
                    if (this.f18661m.a(arrayList, z4)) {
                        this.f18653e.a();
                        k5.c(new K0.a() { // from class: n.Z0
                            @Override // n.K0.a
                            public final void a(CameraCaptureSession cameraCaptureSession, int i5, boolean z5) {
                                C1217a1.m(this.f18638a, cameraCaptureSession, i5, z5);
                            }
                        });
                    }
                    if (this.f18662n.b(arrayList, z4)) {
                        k5.a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new b()));
                    }
                    return this.f18653e.j(arrayList, k5);
                } catch (CameraAccessException e5) {
                    O.c("CaptureSession", "Unable to access camera: " + e5.getMessage());
                    Thread.dumpStack();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void x() {
        this.f18663o.e().b(new Runnable() { // from class: n.Y0
            @Override // java.lang.Runnable
            public final void run() {
                C1217a1.j(this.f18588a);
            }
        }, p122z.a.a());
    }

    int y(w wVar) {
        synchronized (this.f18649a) {
            try {
                if (wVar == null) {
                    O.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                    return -1;
                }
                if (this.f18657i != c.OPENED) {
                    O.a("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                    return -1;
                }
                i iVarK = wVar.k();
                if (iVarK.i().isEmpty()) {
                    O.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                    try {
                        this.f18653e.a();
                    } catch (CameraAccessException e5) {
                        O.c("CaptureSession", "Unable to access camera: " + e5.getMessage());
                        Thread.dumpStack();
                    }
                    return -1;
                }
                try {
                    O.a("CaptureSession", "Issuing request for session.");
                    CaptureRequest captureRequestE = D0.e(iVarK, this.f18653e.f(), this.f18655g, true, this.f18665q);
                    if (captureRequestE == null) {
                        O.a("CaptureSession", "Skipping issuing empty request for session.");
                        return -1;
                    }
                    return this.f18653e.g(captureRequestE, this.f18663o.d(p(iVarK.c(), new CameraCaptureSession.CaptureCallback[0])));
                } catch (CameraAccessException e6) {
                    O.c("CaptureSession", "Unable to access camera: " + e6.getMessage());
                    Thread.dumpStack();
                    return -1;
                }
                throw th;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    C1217a1(g gVar, boolean z4) {
        this(gVar, new k0(Collections.EMPTY_LIST), z4);
    }

    C1217a1(g gVar, k0 k0Var) {
        this(gVar, k0Var, false);
    }

    C1217a1(g gVar, k0 k0Var, boolean z4) {
        this.f18649a = new Object();
        this.f18650b = new ArrayList();
        this.f18655g = new HashMap();
        this.f18656h = Collections.EMPTY_LIST;
        this.f18657i = c.UNINITIALIZED;
        this.f18660l = new HashMap();
        this.f18661m = new v();
        this.f18662n = new z();
        this.f18657i = c.INITIALIZED;
        this.f18664p = gVar;
        this.f18651c = new d();
        this.f18663o = new s(k0Var.a(CaptureNoResponseQuirk.class));
        this.f18665q = new y(k0Var);
        this.f18666r = z4;
    }

    /* JADX INFO: renamed from: n.a1$a */
    /* JADX INFO: compiled from: CaptureSession.java */
    class a implements A.c<Void> {
        a() {
        }

        @Override // A.c
        public void a(Throwable th) {
            synchronized (C1217a1.this.f18649a) {
                try {
                    C1217a1.this.f18652d.stop();
                    int iOrdinal = C1217a1.this.f18657i.ordinal();
                    if ((iOrdinal == 3 || iOrdinal == 5 || iOrdinal == 6) && !(th instanceof CancellationException)) {
                        O.m("CaptureSession", "Opening session with fail " + C1217a1.this.f18657i, th);
                        C1217a1.this.s();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r5) {
        }
    }
}
