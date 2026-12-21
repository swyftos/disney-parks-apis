package p171n;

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
import p183o.k;
import p261u.O;
import p300x.AbstractC5660h;
import p300x.S;
import p300x.T;

/* JADX INFO: compiled from: ZslControlImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class g2 implements c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f48488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final d f48489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f48490c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f48491d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f48492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f48493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    q f48494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AbstractC5660h f48495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeferrableSurface f48496i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    ImageWriter f48497j;

    g2(k kVar) {
        this.f48492e = false;
        this.f48493f = false;
        this.f48488a = kVar;
        this.f48492e = h2.a(kVar, 4);
        this.f48493f = b.b(ZslDisablerQuirk.class) != null;
        this.f48489b = new d(3, new F.b() { // from class: n.d2
            @Override // F.b
            public final void a(Object obj) {
                ((n) obj).close();
            }
        });
    }

    public static /* synthetic */ void h(g2 g2Var, S s10) {
        g2Var.getClass();
        try {
            n nVarC = s10.c();
            if (nVarC != null) {
                g2Var.f48489b.d(nVarC);
            }
        } catch (IllegalStateException e10) {
            O.c("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e10.getMessage());
        }
    }

    private void j() {
        d dVar = this.f48489b;
        while (!dVar.c()) {
            dVar.a().close();
        }
        DeferrableSurface deferrableSurface = this.f48496i;
        if (deferrableSurface != null) {
            q qVar = this.f48494g;
            if (qVar != null) {
                deferrableSurface.k().i(new f2(qVar), p326z.a.d());
                this.f48494g = null;
            }
            deferrableSurface.d();
            this.f48496i = null;
        }
        ImageWriter imageWriter = this.f48497j;
        if (imageWriter != null) {
            imageWriter.close();
            this.f48497j = null;
        }
    }

    private Map<Integer, Size> k(k kVar) {
        StreamConfigurationMap streamConfigurationMap;
        try {
            streamConfigurationMap = (StreamConfigurationMap) kVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e10) {
            O.c("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e10.getMessage());
            streamConfigurationMap = null;
        }
        if (streamConfigurationMap == null || streamConfigurationMap.getInputFormats() == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        for (int i10 : streamConfigurationMap.getInputFormats()) {
            Size[] inputSizes = streamConfigurationMap.getInputSizes(i10);
            if (inputSizes != null) {
                Arrays.sort(inputSizes, new p313y.d(true));
                map.put(Integer.valueOf(i10), inputSizes[0]);
            }
        }
        return map;
    }

    private boolean l(k kVar, int i10) {
        int[] validOutputFormatsForInput;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) kVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(i10)) == null) {
            return false;
        }
        for (int i11 : validOutputFormatsForInput) {
            if (i11 == 256) {
                return true;
            }
        }
        return false;
    }

    @Override // p171n.c2
    public void a(w.b bVar) {
        j();
        if (this.f48490c) {
            bVar.w(1);
            return;
        }
        if (this.f48493f) {
            bVar.w(1);
            return;
        }
        Map<Integer, Size> mapK = k(this.f48488a);
        if (!this.f48492e || mapK.isEmpty() || !mapK.containsKey(34) || !l(this.f48488a, 34)) {
            bVar.w(1);
            return;
        }
        Size size = mapK.get(34);
        p pVar = new p(size.getWidth(), size.getHeight(), 34, 9);
        this.f48495h = pVar.p();
        this.f48494g = new q(pVar);
        pVar.f(new S.a() { // from class: n.e2
            @Override // x.S.a
            public final void a(S s10) {
                g2.h(this.f48465a, s10);
            }
        }, p326z.a.c());
        T t10 = new T(this.f48494g.a(), new Size(this.f48494g.j(), this.f48494g.g()), 34);
        this.f48496i = t10;
        q qVar = this.f48494g;
        f<Void> fVarK = t10.k();
        Objects.requireNonNull(qVar);
        fVarK.i(new f2(qVar), p326z.a.d());
        bVar.l(this.f48496i);
        bVar.e(this.f48495h);
        bVar.k(new a());
        bVar.t(new InputConfiguration(this.f48494g.j(), this.f48494g.g(), this.f48494g.d()));
    }

    @Override // p171n.c2
    public boolean b() {
        return this.f48490c;
    }

    @Override // p171n.c2
    public void c(boolean z10) {
        this.f48491d = z10;
    }

    @Override // p171n.c2
    public void d(boolean z10) {
        this.f48490c = z10;
    }

    @Override // p171n.c2
    public n e() {
        try {
            return this.f48489b.a();
        } catch (NoSuchElementException unused) {
            O.c("ZslControlImpl", "dequeueImageFromBuffer no such element");
            return null;
        }
    }

    @Override // p171n.c2
    public boolean f(n nVar) {
        Image imageQ0 = nVar.Q0();
        ImageWriter imageWriter = this.f48497j;
        if (imageWriter != null && imageQ0 != null) {
            try {
                C.a.d(imageWriter, imageQ0);
                return true;
            } catch (IllegalStateException e10) {
                O.c("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e10.getMessage());
            }
        }
        return false;
    }

    @Override // p171n.c2
    public boolean g() {
        return this.f48491d;
    }

    /* JADX INFO: compiled from: ZslControlImpl.java */
    class a extends CameraCaptureSession.StateCallback {
        a() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            Surface inputSurface = cameraCaptureSession.getInputSurface();
            if (inputSurface != null) {
                g2.this.f48497j = C.a.c(inputSurface, 1);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        }
    }
}
