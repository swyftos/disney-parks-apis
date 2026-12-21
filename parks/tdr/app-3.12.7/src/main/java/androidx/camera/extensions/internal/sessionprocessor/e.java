package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import java.nio.BufferUnderflowException;
import java.util.Map;
import p261u.O;
import p300x.EnumC5663k;
import p300x.EnumC5664l;
import p300x.EnumC5665m;
import p300x.EnumC5666n;
import p300x.EnumC5667o;
import p300x.EnumC5668p;
import p300x.EnumC5669q;
import p300x.r;
import p300x.w0;

/* JADX INFO: compiled from: KeyValueMapCameraCaptureResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class e implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<CaptureResult.Key, Object> f17005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private w0 f17006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f17007c;

    e(long j10, w0 w0Var, Map<CaptureResult.Key, Object> map) {
        this.f17005a = map;
        this.f17006b = w0Var;
        this.f17007c = j10;
    }

    @Override // p300x.r
    public void a(y.h.b bVar) {
        super.a(bVar);
        try {
            Integer num = (Integer) this.f17005a.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                bVar.m(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            O.l("KeyValueMapCameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l10 = (Long) this.f17005a.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l10 != null) {
            bVar.f(l10.longValue());
        }
        Float f10 = (Float) this.f17005a.get(CaptureResult.LENS_APERTURE);
        if (f10 != null) {
            bVar.l(f10.floatValue());
        }
        Integer numValueOf = (Integer) this.f17005a.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            Integer num2 = (Integer) this.f17005a.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num2 != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num2.intValue() / 100.0f)));
            }
            bVar.k(numValueOf.intValue());
        }
        Float f11 = (Float) this.f17005a.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f11 != null) {
            bVar.h(f11.floatValue());
        }
        Integer num3 = (Integer) this.f17005a.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            y.h.c cVar = y.h.c.AUTO;
            if (num3.intValue() == 0) {
                cVar = y.h.c.MANUAL;
            }
            bVar.n(cVar);
        }
    }

    @Override // p300x.r
    public w0 b() {
        return this.f17006b;
    }

    @Override // p300x.r
    public long c() {
        return this.f17007c;
    }

    @Override // p300x.r
    public EnumC5669q d() {
        Integer num = (Integer) this.f17005a.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return EnumC5669q.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return EnumC5669q.NONE;
        }
        if (iIntValue == 2) {
            return EnumC5669q.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return EnumC5669q.FIRED;
        }
        O.c("KeyValueMapCameraCaptureResult", "Undefined flash state: " + num);
        return EnumC5669q.UNKNOWN;
    }

    @Override // p300x.r
    public EnumC5667o e() {
        Integer num = (Integer) this.f17005a.get(CaptureResult.CONTROL_AWB_MODE);
        if (num == null) {
            return EnumC5667o.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return EnumC5667o.OFF;
            case 1:
                return EnumC5667o.AUTO;
            case 2:
                return EnumC5667o.INCANDESCENT;
            case 3:
                return EnumC5667o.FLUORESCENT;
            case 4:
                return EnumC5667o.WARM_FLUORESCENT;
            case 5:
                return EnumC5667o.DAYLIGHT;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return EnumC5667o.CLOUDY_DAYLIGHT;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return EnumC5667o.TWILIGHT;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                return EnumC5667o.SHADE;
            default:
                return EnumC5667o.UNKNOWN;
        }
    }

    @Override // p300x.r
    public CaptureResult f() {
        return null;
    }

    @Override // p300x.r
    public EnumC5663k g() {
        Integer num = (Integer) this.f17005a.get(CaptureResult.CONTROL_AE_MODE);
        if (num == null) {
            return EnumC5663k.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC5663k.OFF;
        }
        if (iIntValue == 1) {
            return EnumC5663k.ON;
        }
        if (iIntValue == 2) {
            return EnumC5663k.ON_AUTO_FLASH;
        }
        if (iIntValue == 3) {
            return EnumC5663k.ON_ALWAYS_FLASH;
        }
        if (iIntValue != 4) {
            return iIntValue != 5 ? EnumC5663k.UNKNOWN : EnumC5663k.ON_EXTERNAL_FLASH;
        }
        return EnumC5663k.ON_AUTO_FLASH_REDEYE;
    }

    @Override // p300x.r
    public EnumC5666n h() {
        Integer num = (Integer) this.f17005a.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return EnumC5666n.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return EnumC5666n.INACTIVE;
            case 1:
            case 3:
                return EnumC5666n.SCANNING;
            case 2:
                return EnumC5666n.PASSIVE_FOCUSED;
            case 4:
                return EnumC5666n.LOCKED_FOCUSED;
            case 5:
                return EnumC5666n.LOCKED_NOT_FOCUSED;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return EnumC5666n.PASSIVE_NOT_FOCUSED;
            default:
                O.c("KeyValueMapCameraCaptureResult", "Undefined af state: " + num);
                return EnumC5666n.UNKNOWN;
        }
    }

    @Override // p300x.r
    public EnumC5668p i() {
        Integer num = (Integer) this.f17005a.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return EnumC5668p.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC5668p.INACTIVE;
        }
        if (iIntValue == 1) {
            return EnumC5668p.METERING;
        }
        if (iIntValue == 2) {
            return EnumC5668p.CONVERGED;
        }
        if (iIntValue == 3) {
            return EnumC5668p.LOCKED;
        }
        O.c("KeyValueMapCameraCaptureResult", "Undefined awb state: " + num);
        return EnumC5668p.UNKNOWN;
    }

    @Override // p300x.r
    public EnumC5665m j() {
        Integer num = (Integer) this.f17005a.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return EnumC5665m.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return EnumC5665m.ON_MANUAL_AUTO;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return EnumC5665m.ON_CONTINUOUS_AUTO;
            }
            if (iIntValue != 5) {
                O.c("KeyValueMapCameraCaptureResult", "Undefined af mode: " + num);
                return EnumC5665m.UNKNOWN;
            }
        }
        return EnumC5665m.OFF;
    }

    @Override // p300x.r
    public EnumC5664l k() {
        Integer num = (Integer) this.f17005a.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return EnumC5664l.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC5664l.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return EnumC5664l.CONVERGED;
            }
            if (iIntValue == 3) {
                return EnumC5664l.LOCKED;
            }
            if (iIntValue == 4) {
                return EnumC5664l.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                O.c("KeyValueMapCameraCaptureResult", "Undefined ae state: " + num);
                return EnumC5664l.UNKNOWN;
            }
        }
        return EnumC5664l.SEARCHING;
    }
}
