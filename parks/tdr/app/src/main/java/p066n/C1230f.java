package p066n;

import android.hardware.camera2.CaptureResult;
import java.nio.BufferUnderflowException;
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
import p117y.h;
import p123z0.e;

/* JADX INFO: renamed from: n.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CameraCaptureResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1230f implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w0 f18718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CaptureResult f18719b;

    public C1230f(w0 w0Var, CaptureResult captureResult) {
        this.f18718a = w0Var;
        this.f18719b = captureResult;
    }

    @Override // p112x.r
    public void a(h.b bVar) {
        super.a(bVar);
        try {
            Integer num = (Integer) this.f18719b.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                bVar.m(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            O.l("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l5 = (Long) this.f18719b.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l5 != null) {
            bVar.f(l5.longValue());
        }
        Float f5 = (Float) this.f18719b.get(CaptureResult.LENS_APERTURE);
        if (f5 != null) {
            bVar.l(f5.floatValue());
        }
        Integer numValueOf = (Integer) this.f18719b.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            Integer num2 = (Integer) this.f18719b.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num2 != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num2.intValue() / 100.0f)));
            }
            bVar.k(numValueOf.intValue());
        }
        Float f6 = (Float) this.f18719b.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f6 != null) {
            bVar.h(f6.floatValue());
        }
        Integer num3 = (Integer) this.f18719b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            h.c cVar = h.c.AUTO;
            if (num3.intValue() == 0) {
                cVar = h.c.MANUAL;
            }
            bVar.n(cVar);
        }
    }

    @Override // p112x.r
    public w0 b() {
        return this.f18718a;
    }

    @Override // p112x.r
    public long c() {
        Long l5 = (Long) this.f18719b.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l5 == null) {
            return -1L;
        }
        return l5.longValue();
    }

    @Override // p112x.r
    public EnumC1456q d() {
        Integer num = (Integer) this.f18719b.get(CaptureResult.FLASH_STATE);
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
        O.c("C2CameraCaptureResult", "Undefined flash state: " + num);
        return EnumC1456q.UNKNOWN;
    }

    @Override // p112x.r
    public EnumC1454o e() {
        Integer num = (Integer) this.f18719b.get(CaptureResult.CONTROL_AWB_MODE);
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
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return EnumC1454o.CLOUDY_DAYLIGHT;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                return EnumC1454o.TWILIGHT;
            case e.BYTES_FIELD_NUMBER /* 8 */:
                return EnumC1454o.SHADE;
            default:
                return EnumC1454o.UNKNOWN;
        }
    }

    @Override // p112x.r
    public CaptureResult f() {
        return this.f18719b;
    }

    @Override // p112x.r
    public EnumC1450k g() {
        Integer num = (Integer) this.f18719b.get(CaptureResult.CONTROL_AE_MODE);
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
        Integer num = (Integer) this.f18719b.get(CaptureResult.CONTROL_AF_STATE);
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
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return EnumC1453n.PASSIVE_NOT_FOCUSED;
            default:
                O.c("C2CameraCaptureResult", "Undefined af state: " + num);
                return EnumC1453n.UNKNOWN;
        }
    }

    @Override // p112x.r
    public EnumC1455p i() {
        Integer num = (Integer) this.f18719b.get(CaptureResult.CONTROL_AWB_STATE);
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
        O.c("C2CameraCaptureResult", "Undefined awb state: " + num);
        return EnumC1455p.UNKNOWN;
    }

    @Override // p112x.r
    public EnumC1452m j() {
        Integer num = (Integer) this.f18719b.get(CaptureResult.CONTROL_AF_MODE);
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
                O.c("C2CameraCaptureResult", "Undefined af mode: " + num);
                return EnumC1452m.UNKNOWN;
            }
        }
        return EnumC1452m.OFF;
    }

    @Override // p112x.r
    public EnumC1451l k() {
        Integer num = (Integer) this.f18719b.get(CaptureResult.CONTROL_AE_STATE);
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
                O.c("C2CameraCaptureResult", "Undefined ae state: " + num);
                return EnumC1451l.UNKNOWN;
            }
        }
        return EnumC1451l.SEARCHING;
    }

    public C1230f(CaptureResult captureResult) {
        this(w0.b(), captureResult);
    }
}
