package p171n;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p222r.y;
import p248t.j;
import p261u.O;
import p300x.r;

/* JADX INFO: compiled from: Camera2CaptureRequestBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class D0 {

    /* JADX INFO: compiled from: Camera2CaptureRequestBuilder.java */
    static class a {
        static CaptureRequest.Builder a(CameraDevice cameraDevice, TotalCaptureResult totalCaptureResult) throws CameraAccessException {
            return cameraDevice.createReprocessCaptureRequest(totalCaptureResult);
        }
    }

    private static void a(i iVar, CaptureRequest.Builder builder) {
        if (iVar.e().equals(x.f16918a)) {
            return;
        }
        builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, iVar.e());
    }

    private static void b(CaptureRequest.Builder builder, k kVar) {
        j jVarD = j.a.e(kVar).d();
        for (k.a<?> aVar : jVarD.e()) {
            CaptureRequest.Key key = (CaptureRequest.Key) aVar.d();
            try {
                builder.set(key, jVarD.a(aVar));
            } catch (IllegalArgumentException unused) {
                O.c("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    private static void c(CaptureRequest.Builder builder, int i10, y yVar) {
        for (Map.Entry<CaptureRequest.Key<?>, Object> entry : yVar.a(i10).entrySet()) {
            builder.set(entry.getKey(), entry.getValue());
        }
    }

    static void d(i iVar, CaptureRequest.Builder builder) {
        if (iVar.h() == 1 || iVar.l() == 1) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
        } else if (iVar.h() == 2) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
        } else if (iVar.l() == 2) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
        }
    }

    public static CaptureRequest e(i iVar, CameraDevice cameraDevice, Map<DeferrableSurface, Surface> map, boolean z10, y yVar) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest;
        if (cameraDevice == null) {
            return null;
        }
        List<Surface> listG = g(iVar.i(), map);
        if (listG.isEmpty()) {
            return null;
        }
        r rVarD = iVar.d();
        if (iVar.k() == 5 && rVarD != null && (rVarD.f() instanceof TotalCaptureResult)) {
            O.a("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
            builderCreateCaptureRequest = a.a(cameraDevice, (TotalCaptureResult) rVarD.f());
        } else {
            O.a("Camera2CaptureRequestBuilder", "createCaptureRequest");
            if (iVar.k() == 5) {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(z10 ? 1 : 2);
            } else {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(iVar.k());
            }
        }
        c(builderCreateCaptureRequest, iVar.k(), yVar);
        a(iVar, builderCreateCaptureRequest);
        d(iVar, builderCreateCaptureRequest);
        k kVarG = iVar.g();
        k.a<Integer> aVar = i.f16821i;
        if (kVarG.b(aVar)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) iVar.g().a(aVar));
        }
        k kVarG2 = iVar.g();
        k.a<Integer> aVar2 = i.f16822j;
        if (kVarG2.b(aVar2)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) iVar.g().a(aVar2)).byteValue()));
        }
        b(builderCreateCaptureRequest, iVar.g());
        Iterator<Surface> it = listG.iterator();
        while (it.hasNext()) {
            builderCreateCaptureRequest.addTarget(it.next());
        }
        builderCreateCaptureRequest.setTag(iVar.j());
        return builderCreateCaptureRequest.build();
    }

    public static CaptureRequest f(i iVar, CameraDevice cameraDevice, y yVar) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        O.a("Camera2CaptureRequestBuilder", "template type = " + iVar.k());
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(iVar.k());
        c(builderCreateCaptureRequest, iVar.k(), yVar);
        b(builderCreateCaptureRequest, iVar.g());
        return builderCreateCaptureRequest.build();
    }

    private static List<Surface> g(List<DeferrableSurface> list, Map<DeferrableSurface, Surface> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<DeferrableSurface> it = list.iterator();
        while (it.hasNext()) {
            Surface surface = map.get(it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        return arrayList;
    }
}
