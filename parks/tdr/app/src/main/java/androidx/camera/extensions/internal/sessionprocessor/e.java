package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import java.nio.BufferUnderflowException;
import java.util.Map;
import p098u.O;
import p112x.EnumC1450k;
import p112x.EnumC1451l;
import p112x.EnumC1452m;
import p112x.EnumC1453n;
import p112x.EnumC1454o;
import p112x.EnumC1455p;
import p112x.EnumC1456q;
import p112x.r;
import p112x.w0;

/* JADX INFO: compiled from: KeyValueMapCameraCaptureResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class e implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<CaptureResult.Key, Object> f7653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private w0 f7654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f7655c;

    e(long j5, w0 w0Var, Map<CaptureResult.Key, Object> map) {
        this.f7653a = map;
        this.f7654b = w0Var;
        this.f7655c = j5;
    }

    @Override // p112x.r
    public void a(y.h.b bVar) {
        super.a(bVar);
        try {
            Integer num = (Integer) this.f7653a.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                bVar.m(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            O.l("KeyValueMapCameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l5 = (Long) this.f7653a.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l5 != null) {
            bVar.f(l5.longValue());
        }
        Float f5 = (Float) this.f7653a.get(CaptureResult.LENS_APERTURE);
        if (f5 != null) {
            bVar.l(f5.floatValue());
        }
        Integer numValueOf = (Integer) this.f7653a.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            Integer num2 = (Integer) this.f7653a.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num2 != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num2.intValue() / 100.0f)));
            }
            bVar.k(numValueOf.intValue());
        }
        Float f6 = (Float) this.f7653a.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f6 != null) {
            bVar.h(f6.floatValue());
        }
        Integer num3 = (Integer) this.f7653a.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            y.h.c cVar = y.h.c.AUTO;
            if (num3.intValue() == 0) {
                cVar = y.h.c.MANUAL;
            }
            bVar.n(cVar);
        }
    }

    @Override // p112x.r
    public w0 b() {
        return this.f7654b;
    }

    @Override // p112x.r
    public long c() {
        return this.f7655c;
    }

    @Override // p112x.r
    public EnumC1456q d() {
        Integer num = (Integer) this.f7653a.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return EnumC1456q.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return EnumC1456q.NONE;
        }
        if (iIntValue == 2) {
            return EnumC1456q.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return EnumC1456q.FIRED;
        }
        O.c("KeyValueMapCameraCaptureResult", "Undefined flash state: " + num);
        return EnumC1456q.UNKNOWN;
    }

    @Override // p112x.r
    public EnumC1454o e() {
        Integer num = (Integer) this.f7653a.get(CaptureResult.CONTROL_AWB_MODE);
        if (num == null) {
            return EnumC1454o.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return EnumC1454o.OFF;
            case 1:
                return EnumC1454o.AUTO;
            case 2:
                return EnumC1454o.INCANDESCENT;
            case 3:
                return EnumC1454o.FLUORESCENT;
            case 4:
                return EnumC1454o.WARM_FLUORESCENT;
            case 5:
                return EnumC1454o.DAYLIGHT;
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return EnumC1454o.CLOUDY_DAYLIGHT;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return EnumC1454o.TWILIGHT;
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                return EnumC1454o.SHADE;
            default:
                return EnumC1454o.UNKNOWN;
        }
    }

    @Override // p112x.r
    public CaptureResult f() {
        return null;
    }

    @Override // p112x.r
    public EnumC1450k g() {
        Integer num = (Integer) this.f7653a.get(CaptureResult.CONTROL_AE_MODE);
        if (num == null) {
            return EnumC1450k.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC1450k.OFF;
        }
        if (iIntValue == 1) {
            return EnumC1450k.ON;
        }
        if (iIntValue == 2) {
            return EnumC1450k.ON_AUTO_FLASH;
        }
        if (iIntValue == 3) {
            return EnumC1450k.ON_ALWAYS_FLASH;
        }
        if (iIntValue != 4) {
            return iIntValue != 5 ? EnumC1450k.UNKNOWN : EnumC1450k.ON_EXTERNAL_FLASH;
        }
        return EnumC1450k.ON_AUTO_FLASH_REDEYE;
    }

    @Override // p112x.r
    public EnumC1453n h() {
        Integer num = (Integer) this.f7653a.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return EnumC1453n.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return EnumC1453n.INACTIVE;
            case 1:
            case 3:
                return EnumC1453n.SCANNING;
            case 2:
                return EnumC1453n.PASSIVE_FOCUSED;
            case 4:
                return EnumC1453n.LOCKED_FOCUSED;
            case 5:
                return EnumC1453n.LOCKED_NOT_FOCUSED;
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return EnumC1453n.PASSIVE_NOT_FOCUSED;
            default:
                O.c("KeyValueMapCameraCaptureResult", "Undefined af state: " + num);
                return EnumC1453n.UNKNOWN;
        }
    }

    @Override // p112x.r
    public EnumC1455p i() {
        Integer num = (Integer) this.f7653a.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return EnumC1455p.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC1455p.INACTIVE;
        }
        if (iIntValue == 1) {
            return EnumC1455p.METERING;
        }
        if (iIntValue == 2) {
            return EnumC1455p.CONVERGED;
        }
        if (iIntValue == 3) {
            return EnumC1455p.LOCKED;
        }
        O.c("KeyValueMapCameraCaptureResult", "Undefined awb state: " + num);
        return EnumC1455p.UNKNOWN;
    }

    @Override // p112x.r
    public EnumC1452m j() {
        Integer num = (Integer) this.f7653a.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return EnumC1452m.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return EnumC1452m.ON_MANUAL_AUTO;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return EnumC1452m.ON_CONTINUOUS_AUTO;
            }
            if (iIntValue != 5) {
                O.c("KeyValueMapCameraCaptureResult", "Undefined af mode: " + num);
                return EnumC1452m.UNKNOWN;
            }
        }
        return EnumC1452m.OFF;
    }

    @Override // p112x.r
    public EnumC1451l k() {
        Integer num = (Integer) this.f7653a.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return EnumC1451l.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC1451l.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return EnumC1451l.CONVERGED;
            }
            if (iIntValue == 3) {
                return EnumC1451l.LOCKED;
            }
            if (iIntValue == 4) {
                return EnumC1451l.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                O.c("KeyValueMapCameraCaptureResult", "Undefined ae state: " + num);
                return EnumC1451l.UNKNOWN;
            }
        }
        return EnumC1451l.SEARCHING;
    }
}
