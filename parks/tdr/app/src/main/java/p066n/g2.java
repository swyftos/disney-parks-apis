package p066n;

import F.d;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.w;
import androidx.camera.core.n;
import androidx.camera.core.p;
import androidx.camera.core.q;
import com.google.common.util.concurrent.f;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import p070o.k;
import p098u.O;
import p112x.AbstractC1447h;
import p112x.S;
import p112x.T;

/* JADX INFO: compiled from: ZslControlImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class g2 implements c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f18740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final d f18741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f18742c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18743d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f18744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    q f18746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AbstractC1447h f18747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeferrableSurface f18748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    ImageWriter f18749j;

    g2(k kVar) {
        this.f18744e = false;
        this.f18745f = false;
        this.f18740a = kVar;
        this.f18744e = h2.a(kVar, 4);
        this.f18745f = b.b(ZslDisablerQuirk.class) != null;
        this.f18741b = new d(3, new F.b() { // from class: n.d2
            @Override // F.b
            public final void a(Object obj) {
                ((n) obj).close();
            }
        });
    }

    public static /* synthetic */ void h(g2 g2Var, S s5) {
        g2Var.getClass();
        try {
            n nVarC = s5.c();
            if (nVarC != null) {
                g2Var.f18741b.d(nVarC);
            }
        } catch (IllegalStateException e5) {
            O.c("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e5.getMessage());
        }
    }

    private void j() {
        d dVar = this.f18741b;
        while (!dVar.c()) {
            dVar.a().close();
        }
        DeferrableSurface deferrableSurface = this.f18748i;
        if (deferrableSurface != null) {
            q qVar = this.f18746g;
            if (qVar != null) {
                deferrableSurface.k().b(new f2(qVar), p122z.a.d());
                this.f18746g = null;
            }
            deferrableSurface.d();
            this.f18748i = null;
        }
        ImageWriter imageWriter = this.f18749j;
        if (imageWriter != null) {
            imageWriter.close();
            this.f18749j = null;
        }
    }

    private Map<Integer, Size> k(k kVar) {
        StreamConfigurationMap streamConfigurationMap;
        try {
            streamConfigurationMap = (StreamConfigurationMap) kVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e5) {
            O.c("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e5.getMessage());
            streamConfigurationMap = null;
        }
        if (streamConfigurationMap == null || streamConfigurationMap.getInputFormats() == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        for (int i5 : streamConfigurationMap.getInputFormats()) {
            Size[] inputSizes = streamConfigurationMap.getInputSizes(i5);
            if (inputSizes != null) {
                Arrays.sort(inputSizes, new p117y.d(true));
                map.put(Integer.valueOf(i5), inputSizes[0]);
            }
        }
        return map;
    }

    private boolean l(k kVar, int i5) {
        int[] validOutputFormatsForInput;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) kVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(i5)) == null) {
            return false;
        }
        for (int i6 : validOutputFormatsForInput) {
            if (i6 == 256) {
                return true;
            }
        }
        return false;
    }

    @Override // p066n.c2
    public void a(w.b bVar) {
        j();
        if (this.f18742c) {
            bVar.w(1);
            return;
        }
        if (this.f18745f) {
            bVar.w(1);
            return;
        }
        Map<Integer, Size> mapK = k(this.f18740a);
        if (!this.f18744e || mapK.isEmpty() || !mapK.containsKey(34) || !l(this.f18740a, 34)) {
            bVar.w(1);
            return;
        }
        Size size = mapK.get(34);
        p pVar = new p(size.getWidth(), size.getHeight(), 34, 9);
        this.f18747h = pVar.p();
        this.f18746g = new q(pVar);
        pVar.f(new S.a() { // from class: n.e2
            @Override // x.S.a
            public final void a(S s5) {
                g2.h(this.f18717a, s5);
            }
        }, p122z.a.c());
        T t5 = new T(this.f18746g.a(), new Size(this.f18746g.j(), this.f18746g.g()), 34);
        this.f18748i = t5;
        q qVar = this.f18746g;
        f<Void> fVarK = t5.k();
        Objects.requireNonNull(qVar);
        fVarK.b(new f2(qVar), p122z.a.d());
        bVar.l(this.f18748i);
        bVar.e(this.f18747h);
        bVar.k(new a());
        bVar.t(new InputConfiguration(this.f18746g.j(), this.f18746g.g(), this.f18746g.d()));
    }

    @Override // p066n.c2
    public boolean b() {
        return this.f18742c;
    }

    @Override // p066n.c2
    public void c(boolean z4) {
        this.f18743d = z4;
    }

    @Override // p066n.c2
    public void d(boolean z4) {
        this.f18742c = z4;
    }

    @Override // p066n.c2
    public n e() {
        try {
            return this.f18741b.a();
        } catch (NoSuchElementException unused) {
            O.c("ZslControlImpl", "dequeueImageFromBuffer no such element");
            return null;
        }
    }

    @Override // p066n.c2
    public boolean f(n nVar) {
        Image imageQ0 = nVar.Q0();
        ImageWriter imageWriter = this.f18749j;
        if (imageWriter != null && imageQ0 != null) {
            try {
                C.a.d(imageWriter, imageQ0);
                return true;
            } catch (IllegalStateException e5) {
                O.c("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e5.getMessage());
            }
        }
        return false;
    }

    @Override // p066n.c2
    public boolean g() {
        return this.f18743d;
    }

    /* JADX INFO: compiled from: ZslControlImpl.java */
    class a extends CameraCaptureSession.StateCallback {
        a() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            Surface inputSurface = cameraCaptureSession.getInputSurface();
            if (inputSurface != null) {
                g2.this.f18749j = C.a.c(inputSurface, 1);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        }
    }
}
