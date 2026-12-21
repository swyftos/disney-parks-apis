package p171n;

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
import p146l0.h;
import p196p.g;
import p196p.j;
import p196p.k;
import p196p.q;
import p222r.s;
import p222r.v;
import p222r.y;
import p222r.z;
import p261u.C5151x;
import p261u.O;
import p300x.AbstractC5660h;
import p300x.k0;
import p314y0.e;

/* JADX INFO: renamed from: n.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSession.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C4563a1 implements InterfaceC4566b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f48397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<i> f48398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f48399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    H1.a f48400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    H1 f48401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    w f48402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<DeferrableSurface, Surface> f48403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    List<DeferrableSurface> f48404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    c f48405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    f<Void> f48406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    androidx.concurrent.futures.c.a<Void> f48407k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Map<DeferrableSurface, Long> f48408l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final v f48409m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final z f48410n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final s f48411o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final g f48412p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final y f48413q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f48414r;

    /* JADX INFO: renamed from: n.a1$b */
    /* JADX INFO: compiled from: CaptureSession.java */
    class b extends CameraCaptureSession.CaptureCallback {
        b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            synchronized (C4563a1.this.f48397a) {
                try {
                    w wVar = C4563a1.this.f48402f;
                    if (wVar == null) {
                        return;
                    }
                    i iVarK = wVar.k();
                    O.a("CaptureSession", "Submit FLASH_MODE_OFF request");
                    C4563a1 c4563a1 = C4563a1.this;
                    c4563a1.a(Collections.singletonList(c4563a1.f48410n.a(iVarK)));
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
        public void r(H1 h10) {
            synchronized (C4563a1.this.f48397a) {
                try {
                    switch (C4563a1.this.f48405i.ordinal()) {
                        case 0:
                        case 1:
                        case 2:
                        case 4:
                            throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + C4563a1.this.f48405i);
                        case 3:
                        case 5:
                        case e.STRING_SET_FIELD_NUMBER /* 6 */:
                            C4563a1.this.s();
                            break;
                        case e.DOUBLE_FIELD_NUMBER /* 7 */:
                            O.a("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                            break;
                    }
                    O.c("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + C4563a1.this.f48405i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // n.H1.c
        public void s(H1 h10) {
            synchronized (C4563a1.this.f48397a) {
                try {
                    switch (C4563a1.this.f48405i.ordinal()) {
                        case 0:
                        case 1:
                        case 2:
                        case 4:
                        case e.DOUBLE_FIELD_NUMBER /* 7 */:
                            throw new IllegalStateException("onConfigured() should not be possible in state: " + C4563a1.this.f48405i);
                        case 3:
                            C4563a1 c4563a1 = C4563a1.this;
                            c4563a1.f48405i = c.OPENED;
                            c4563a1.f48401e = h10;
                            O.a("CaptureSession", "Attempting to send capture request onConfigured");
                            C4563a1 c4563a2 = C4563a1.this;
                            c4563a2.y(c4563a2.f48402f);
                            C4563a1.this.x();
                            break;
                        case 5:
                            C4563a1.this.f48401e = h10;
                            break;
                        case e.STRING_SET_FIELD_NUMBER /* 6 */:
                            h10.close();
                            break;
                    }
                    O.a("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + C4563a1.this.f48405i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // n.H1.c
        public void t(H1 h10) {
            synchronized (C4563a1.this.f48397a) {
                try {
                    if (C4563a1.this.f48405i.ordinal() == 0) {
                        throw new IllegalStateException("onReady() should not be possible in state: " + C4563a1.this.f48405i);
                    }
                    O.a("CaptureSession", "CameraCaptureSession.onReady() " + C4563a1.this.f48405i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // n.H1.c
        /* JADX INFO: renamed from: u */
        public void A(H1 h10) {
            synchronized (C4563a1.this.f48397a) {
                try {
                    if (C4563a1.this.f48405i == c.UNINITIALIZED) {
                        throw new IllegalStateException("onSessionFinished() should not be possible in state: " + C4563a1.this.f48405i);
                    }
                    O.a("CaptureSession", "onSessionFinished()");
                    C4563a1.this.s();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    C4563a1(g gVar) {
        this(gVar, false);
    }

    public static /* synthetic */ void j(C4563a1 c4563a1) {
        synchronized (c4563a1.f48397a) {
            if (c4563a1.f48398b.isEmpty()) {
                return;
            }
            try {
                c4563a1.w(c4563a1.f48398b);
                c4563a1.f48398b.clear();
            } catch (Throwable th) {
                c4563a1.f48398b.clear();
                throw th;
            }
        }
    }

    public static /* synthetic */ Object k(C4563a1 c4563a1, androidx.concurrent.futures.c.a aVar) {
        String str;
        synchronized (c4563a1.f48397a) {
            h.j(c4563a1.f48407k == null, "Release completer expected to be null");
            c4563a1.f48407k = aVar;
            str = "Release[session=" + c4563a1 + "]";
        }
        return str;
    }

    public static /* synthetic */ void m(C4563a1 c4563a1, CameraCaptureSession cameraCaptureSession, int i10, boolean z10) {
        synchronized (c4563a1.f48397a) {
            try {
                if (c4563a1.f48405i == c.OPENED) {
                    c4563a1.y(c4563a1.f48402f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private CameraCaptureSession.CaptureCallback p(List<AbstractC5660h> list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator<AbstractC5660h> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(T0.a(it.next()));
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return T.a(arrayList);
    }

    @SuppressLint({"BanUncheckedReflection"})
    private static List<OutputConfiguration> q(List<MultiResolutionStreamInfo> list, int i10) {
        try {
            return (List) OutputConfiguration.class.getMethod("createInstancesForMultiResolutionOutput", Collection.class, Integer.TYPE).invoke(null, list, Integer.valueOf(i10));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            O.c("CaptureSession", "Failed to create instances for multi-resolution output, " + e10.getMessage());
            return null;
        }
    }

    private static Map<w.f, k> r(Map<Integer, List<w.f>> map, Map<DeferrableSurface, Surface> map2) {
        HashMap map3 = new HashMap();
        for (Integer num : map.keySet()) {
            num.intValue();
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (w.f fVar : map.get(num)) {
                SurfaceUtil.a aVarA = SurfaceUtil.a(map2.get(fVar.f()));
                if (i10 == 0) {
                    i10 = aVarA.f16887a;
                }
                V0.a();
                int i11 = aVarA.f16888b;
                int i12 = aVarA.f16889c;
                String strD = fVar.d();
                Objects.requireNonNull(strD);
                arrayList.add(U0.a(i11, i12, strD));
            }
            if (i10 == 0 || arrayList.isEmpty()) {
                O.c("CaptureSession", "Skips to create instances for multi-resolution output. imageFormat: " + i10 + ", streamInfos size: " + arrayList.size());
            } else {
                List<OutputConfiguration> listQ = q(arrayList, i10);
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
        if (Build.VERSION.SDK_INT < 33 || (dynamicRangeProfilesD = this.f48412p.d()) == null) {
            jLongValue = 1;
        } else {
            C5151x c5151xB = fVar.b();
            Long lA = p196p.d.a(c5151xB, dynamicRangeProfilesD);
            if (lA == null) {
                O.c("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + c5151xB);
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
        synchronized (this.f48397a) {
            try {
                int iOrdinal = this.f48405i.ordinal();
                if (iOrdinal != 0 && iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        this.f48403g.clear();
                        for (int i10 = 0; i10 < list.size(); i10++) {
                            this.f48403g.put(this.f48404h.get(i10), list.get(i10));
                        }
                        this.f48405i = c.OPENING;
                        O.a("CaptureSession", "Opening capture session.");
                        H1.c cVarW = S1.w(this.f48399c, new S1.a(wVar.l()));
                        p158m.a aVar = new p158m.a(wVar.f());
                        i.a aVarK = i.a.k(wVar.k());
                        Map map = new HashMap();
                        if (this.f48414r && Build.VERSION.SDK_INT >= 35) {
                            map = r(v(wVar.h()), this.f48403g);
                        }
                        ArrayList arrayList = new ArrayList();
                        String strC0 = aVar.c0(null);
                        for (w.f fVar : wVar.h()) {
                            k kVarT = (!this.f48414r || Build.VERSION.SDK_INT < 35) ? null : (k) map.get(fVar);
                            if (kVarT == null) {
                                kVarT = t(fVar, this.f48403g, strC0);
                                if (this.f48408l.containsKey(fVar.f())) {
                                    kVarT.g(this.f48408l.get(fVar.f()).longValue());
                                }
                            }
                            arrayList.add(kVarT);
                        }
                        q qVarD = this.f48400d.d(wVar.m(), u(arrayList), cVarW);
                        if (wVar.p() == 5 && wVar.g() != null) {
                            qVarD.a(j.b(wVar.g()));
                        }
                        try {
                            CaptureRequest captureRequestF = D0.f(aVarK.h(), cameraDevice, this.f48413q);
                            if (captureRequestF != null) {
                                qVarD.b(captureRequestF);
                            }
                            return this.f48400d.i(cameraDevice, qVarD, this.f48404h);
                        } catch (CameraAccessException e10) {
                            return n.n(e10);
                        }
                    }
                    if (iOrdinal != 4) {
                        return n.n(new CancellationException("openCaptureSession() not execute in state: " + this.f48405i));
                    }
                }
                return n.n(new IllegalStateException("openCaptureSession() should not be possible in state: " + this.f48405i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void A() {
        synchronized (this.f48397a) {
            if (this.f48405i == c.OPENED) {
                try {
                    this.f48401e.a();
                } catch (CameraAccessException e10) {
                    O.d("CaptureSession", "Unable to stop repeating.", e10);
                }
            } else {
                O.c("CaptureSession", "Unable to stop repeating. Incorrect state:" + this.f48405i);
            }
        }
    }

    @Override // p171n.InterfaceC4566b1
    public void a(List<i> list) {
        synchronized (this.f48397a) {
            try {
                switch (this.f48405i.ordinal()) {
                    case 0:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.f48405i);
                    case 1:
                    case 2:
                    case 3:
                        this.f48398b.addAll(list);
                        break;
                    case 4:
                        this.f48398b.addAll(list);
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

    @Override // p171n.InterfaceC4566b1
    public boolean b() {
        boolean z10;
        synchronized (this.f48397a) {
            try {
                c cVar = this.f48405i;
                z10 = cVar == c.OPENED || cVar == c.OPENING;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // p171n.InterfaceC4566b1
    public void c() {
        ArrayList<i> arrayList;
        synchronized (this.f48397a) {
            try {
                if (this.f48398b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(this.f48398b);
                    this.f48398b.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null) {
            for (i iVar : arrayList) {
                Iterator<AbstractC5660h> it = iVar.c().iterator();
                while (it.hasNext()) {
                    it.next().a(iVar.f());
                }
            }
        }
    }

    @Override // p171n.InterfaceC4566b1
    public void close() {
        synchronized (this.f48397a) {
            try {
                int iOrdinal = this.f48405i.ordinal();
                if (iOrdinal == 0) {
                    throw new IllegalStateException("close() should not be possible in state: " + this.f48405i);
                }
                if (iOrdinal == 1) {
                    this.f48405i = c.RELEASED;
                } else if (iOrdinal == 2) {
                    h.h(this.f48400d, "The Opener shouldn't null in state:" + this.f48405i);
                    this.f48400d.stop();
                    this.f48405i = c.RELEASED;
                } else if (iOrdinal == 3 || iOrdinal == 4) {
                    h.h(this.f48400d, "The Opener shouldn't null in state:" + this.f48405i);
                    this.f48400d.stop();
                    this.f48405i = c.CLOSED;
                    this.f48411o.g();
                    this.f48402f = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p171n.InterfaceC4566b1
    public f<Void> d(boolean z10) {
        synchronized (this.f48397a) {
            switch (this.f48405i.ordinal()) {
                case 0:
                    throw new IllegalStateException("release() should not be possible in state: " + this.f48405i);
                case 2:
                    h.h(this.f48400d, "The Opener shouldn't null in state:" + this.f48405i);
                    this.f48400d.stop();
                case 1:
                    this.f48405i = c.RELEASED;
                    return n.p(null);
                case 4:
                case 5:
                    H1 h10 = this.f48401e;
                    if (h10 != null) {
                        if (z10) {
                            try {
                                h10.b();
                            } catch (CameraAccessException e10) {
                                O.d("CaptureSession", "Unable to abort captures.", e10);
                            }
                        }
                        this.f48401e.close();
                        break;
                    }
                case 3:
                    this.f48405i = c.RELEASING;
                    this.f48411o.g();
                    h.h(this.f48400d, "The Opener shouldn't null in state:" + this.f48405i);
                    if (this.f48400d.stop()) {
                        s();
                        return n.p(null);
                    }
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (this.f48406j == null) {
                        this.f48406j = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: n.W0
                            @Override // androidx.concurrent.futures.c.InterfaceC0199c
                            public final Object a(c.a aVar) {
                                return C4563a1.k(this.f48329a, aVar);
                            }
                        });
                    }
                    return this.f48406j;
                default:
                    return n.p(null);
            }
        }
    }

    @Override // p171n.InterfaceC4566b1
    public List<i> e() {
        List<i> listUnmodifiableList;
        synchronized (this.f48397a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f48398b);
        }
        return listUnmodifiableList;
    }

    @Override // p171n.InterfaceC4566b1
    public w f() {
        w wVar;
        synchronized (this.f48397a) {
            wVar = this.f48402f;
        }
        return wVar;
    }

    @Override // p171n.InterfaceC4566b1
    public void g(w wVar) {
        synchronized (this.f48397a) {
            try {
                switch (this.f48405i.ordinal()) {
                    case 0:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: " + this.f48405i);
                    case 1:
                    case 2:
                    case 3:
                        this.f48402f = wVar;
                        break;
                    case 4:
                        this.f48402f = wVar;
                        if (wVar == null) {
                            return;
                        }
                        if (!this.f48403g.keySet().containsAll(wVar.o())) {
                            O.c("CaptureSession", "Does not have the proper configured lists");
                            return;
                        } else {
                            O.a("CaptureSession", "Attempting to submit CaptureRequest after setting");
                            y(this.f48402f);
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

    @Override // p171n.InterfaceC4566b1
    public void h(Map<DeferrableSurface, Long> map) {
        synchronized (this.f48397a) {
            this.f48408l = map;
        }
    }

    @Override // p171n.InterfaceC4566b1
    public f<Void> i(final w wVar, final CameraDevice cameraDevice, H1.a aVar) {
        synchronized (this.f48397a) {
            try {
                if (this.f48405i.ordinal() == 1) {
                    this.f48405i = c.GET_SURFACE;
                    ArrayList arrayList = new ArrayList(wVar.o());
                    this.f48404h = arrayList;
                    this.f48400d = aVar;
                    A.d dVarE = A.d.a(aVar.h(arrayList, 5000L)).e(new A.a() { // from class: n.X0
                        @Override // A.a
                        public final f apply(Object obj) {
                            return this.f48331a.z((List) obj, wVar, cameraDevice);
                        }
                    }, this.f48400d.l());
                    n.j(dVarE, new a(), this.f48400d.l());
                    return n.s(dVarE);
                }
                O.c("CaptureSession", "Open not allowed in state: " + this.f48405i);
                return n.n(new IllegalStateException("open() should not allow the state: " + this.f48405i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void n() {
        synchronized (this.f48397a) {
            if (this.f48405i == c.OPENED) {
                try {
                    this.f48401e.b();
                } catch (CameraAccessException e10) {
                    O.d("CaptureSession", "Unable to abort captures.", e10);
                }
            } else {
                O.c("CaptureSession", "Unable to abort captures. Incorrect state:" + this.f48405i);
            }
        }
    }

    void s() {
        c cVar = this.f48405i;
        c cVar2 = c.RELEASED;
        if (cVar == cVar2) {
            O.a("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        this.f48405i = cVar2;
        this.f48401e = null;
        androidx.concurrent.futures.c.a<Void> aVar = this.f48407k;
        if (aVar != null) {
            aVar.c(null);
            this.f48407k = null;
        }
    }

    int w(List<i> list) {
        synchronized (this.f48397a) {
            try {
                if (this.f48405i != c.OPENED) {
                    O.a("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                    return -1;
                }
                if (list.isEmpty()) {
                    return -1;
                }
                try {
                    K0 k10 = new K0();
                    ArrayList arrayList = new ArrayList();
                    O.a("CaptureSession", "Issuing capture request.");
                    boolean z10 = false;
                    for (i iVar : list) {
                        if (!iVar.i().isEmpty()) {
                            Iterator<DeferrableSurface> it = iVar.i().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    if (iVar.k() == 2) {
                                        z10 = true;
                                    }
                                    i.a aVarK = i.a.k(iVar);
                                    if (iVar.k() == 5 && iVar.d() != null) {
                                        aVarK.o(iVar.d());
                                    }
                                    w wVar = this.f48402f;
                                    if (wVar != null) {
                                        aVarK.e(wVar.k().g());
                                    }
                                    aVarK.e(iVar.g());
                                    CaptureRequest captureRequestE = D0.e(aVarK.h(), this.f48401e.f(), this.f48403g, false, this.f48413q);
                                    if (captureRequestE != null) {
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator<AbstractC5660h> it2 = iVar.c().iterator();
                                        while (it2.hasNext()) {
                                            T0.b(it2.next(), arrayList2);
                                        }
                                        k10.a(captureRequestE, arrayList2);
                                        arrayList.add(captureRequestE);
                                        break;
                                    }
                                    O.a("CaptureSession", "Skipping issuing request without surface.");
                                    return -1;
                                }
                                DeferrableSurface next = it.next();
                                if (!this.f48403g.containsKey(next)) {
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
                    if (this.f48409m.a(arrayList, z10)) {
                        this.f48401e.a();
                        k10.c(new K0.a() { // from class: n.Z0
                            @Override // n.K0.a
                            public final void a(CameraCaptureSession cameraCaptureSession, int i10, boolean z11) {
                                C4563a1.m(this.f48386a, cameraCaptureSession, i10, z11);
                            }
                        });
                    }
                    if (this.f48410n.b(arrayList, z10)) {
                        k10.a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new b()));
                    }
                    return this.f48401e.j(arrayList, k10);
                } catch (CameraAccessException e10) {
                    O.c("CaptureSession", "Unable to access camera: " + e10.getMessage());
                    Thread.dumpStack();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void x() {
        this.f48411o.e().i(new Runnable() { // from class: n.Y0
            @Override // java.lang.Runnable
            public final void run() {
                C4563a1.j(this.f48336a);
            }
        }, p326z.a.a());
    }

    int y(w wVar) {
        synchronized (this.f48397a) {
            try {
                if (wVar == null) {
                    O.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                    return -1;
                }
                if (this.f48405i != c.OPENED) {
                    O.a("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                    return -1;
                }
                i iVarK = wVar.k();
                if (iVarK.i().isEmpty()) {
                    O.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                    try {
                        this.f48401e.a();
                    } catch (CameraAccessException e10) {
                        O.c("CaptureSession", "Unable to access camera: " + e10.getMessage());
                        Thread.dumpStack();
                    }
                    return -1;
                }
                try {
                    O.a("CaptureSession", "Issuing request for session.");
                    CaptureRequest captureRequestE = D0.e(iVarK, this.f48401e.f(), this.f48403g, true, this.f48413q);
                    if (captureRequestE == null) {
                        O.a("CaptureSession", "Skipping issuing empty request for session.");
                        return -1;
                    }
                    return this.f48401e.g(captureRequestE, this.f48411o.d(p(iVarK.c(), new CameraCaptureSession.CaptureCallback[0])));
                } catch (CameraAccessException e11) {
                    O.c("CaptureSession", "Unable to access camera: " + e11.getMessage());
                    Thread.dumpStack();
                    return -1;
                }
                throw th;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    C4563a1(g gVar, boolean z10) {
        this(gVar, new k0(Collections.EMPTY_LIST), z10);
    }

    C4563a1(g gVar, k0 k0Var) {
        this(gVar, k0Var, false);
    }

    C4563a1(g gVar, k0 k0Var, boolean z10) {
        this.f48397a = new Object();
        this.f48398b = new ArrayList();
        this.f48403g = new HashMap();
        this.f48404h = Collections.EMPTY_LIST;
        this.f48405i = c.UNINITIALIZED;
        this.f48408l = new HashMap();
        this.f48409m = new v();
        this.f48410n = new z();
        this.f48405i = c.INITIALIZED;
        this.f48412p = gVar;
        this.f48399c = new d();
        this.f48411o = new s(k0Var.a(CaptureNoResponseQuirk.class));
        this.f48413q = new y(k0Var);
        this.f48414r = z10;
    }

    /* JADX INFO: renamed from: n.a1$a */
    /* JADX INFO: compiled from: CaptureSession.java */
    class a implements A.c<Void> {
        a() {
        }

        @Override // A.c
        public void a(Throwable th) {
            synchronized (C4563a1.this.f48397a) {
                try {
                    C4563a1.this.f48400d.stop();
                    int iOrdinal = C4563a1.this.f48405i.ordinal();
                    if ((iOrdinal == 3 || iOrdinal == 5 || iOrdinal == 6) && !(th instanceof CancellationException)) {
                        O.m("CaptureSession", "Opening session with fail " + C4563a1.this.f48405i, th);
                        C4563a1.this.s();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }
}
