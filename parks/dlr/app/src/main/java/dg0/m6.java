package dg0;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;

/* JADX INFO: loaded from: classes8.dex */
public final class m6 {
    public final q4 a;
    public Rect b = null;
    public Rect c = null;
    public float d = 0.0f;
    public Rect[] e = null;
    public int f = 0;
    public int g = 0;
    public int h = 0;

    public m6(q4 q4Var) {
        this.a = q4Var;
    }

    public final Rect a(Rect rect) {
        float f = (rect.left + com.google.protobuf.p.c.EDITION_2023_VALUE) / 2000.0f;
        float f2 = (rect.right + com.google.protobuf.p.c.EDITION_2023_VALUE) / 2000.0f;
        float f3 = (rect.top + com.google.protobuf.p.c.EDITION_2023_VALUE) / 2000.0f;
        float f4 = (rect.bottom + com.google.protobuf.p.c.EDITION_2023_VALUE) / 2000.0f;
        Rect rect2 = this.b;
        int iRound = Math.round(f * rect2.width()) + rect2.left;
        Rect rect3 = this.b;
        int iRound2 = Math.round(f2 * rect3.width()) + rect3.left;
        Rect rect4 = this.b;
        int iRound3 = Math.round(f3 * rect4.height()) + rect4.top;
        Rect rect5 = this.b;
        return new Rect(iRound, iRound3, iRound2, Math.round(f4 * rect5.height()) + rect5.top);
    }

    public final void b(CameraCharacteristics cameraCharacteristics) {
        Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        this.c = rect;
        if (rect == null) {
            throw new RuntimeException("Unable to obtain sensor active array size. This is a bug in device!");
        }
        com.microblink.blinkcard.util.b.g(this, "Sensor active array size: {}x{}", Integer.valueOf(rect.width()), Integer.valueOf(this.c.height()));
        Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        Integer num2 = (Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
        Integer num3 = (Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
        if (num == null || num2 == null || num3 == null) {
            throw new RuntimeException("Unable to obtain max number of regions for AF, AE and AWB. This is a bug in device!");
        }
        this.f = num.intValue();
        this.g = num2.intValue();
        this.h = num3.intValue();
        com.microblink.blinkcard.util.b.g(this, "Max AF regions: {}, Max AE regions: {}, Max AWB regions: {}", Integer.valueOf(this.f), Integer.valueOf(this.g), Integer.valueOf(this.h));
        Float f = (Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f == null) {
            throw new RuntimeException("Unable to obtain max digital zoom value. This is a bug in device!");
        }
        this.d = f.floatValue();
        com.microblink.blinkcard.util.b.g(this, "Maximum digital zoom: {}", f);
    }

    public final void c(CaptureRequest.Builder builder, float f) {
        float fE = this.a.e(f);
        if (fE < 0.0f) {
            fE = 0.0f;
        }
        if (fE > 1.0f) {
            fE = 1.0f;
        }
        float f2 = (((this.d - 1.0f) * fE) + 1.0f) * 2.0f;
        int iRound = Math.round(this.c.width() / f2);
        int iRound2 = Math.round(this.c.height() / f2);
        int iWidth = this.c.width() / 2;
        int iHeight = this.c.height() / 2;
        Rect rect = new Rect(iWidth - iRound, iHeight - iRound2, iWidth + iRound, iHeight + iRound2);
        this.b = rect;
        builder.set(CaptureRequest.SCALER_CROP_REGION, rect);
    }

    public final void d(CaptureRequest.Builder builder, Rect[] rectArr) {
        MeteringRectangle[] meteringRectangleArr;
        MeteringRectangle[] meteringRectangleArr2;
        MeteringRectangle[] meteringRectangleArr3;
        if (this.b == null) {
            return;
        }
        MeteringRectangle[] meteringRectangleArr4 = null;
        if (rectArr != null) {
            int length = this.f;
            if (length > 0) {
                if (rectArr.length < length) {
                    length = rectArr.length;
                }
                meteringRectangleArr3 = new MeteringRectangle[length];
            } else {
                meteringRectangleArr3 = null;
            }
            int length2 = this.g;
            if (length2 > 0) {
                if (rectArr.length < length2) {
                    length2 = rectArr.length;
                }
                meteringRectangleArr2 = new MeteringRectangle[length2];
            } else {
                meteringRectangleArr2 = null;
            }
            int length3 = this.h;
            if (length3 > 0) {
                if (rectArr.length < length3) {
                    length3 = rectArr.length;
                }
                meteringRectangleArr4 = new MeteringRectangle[length3];
            }
            for (int i = 0; i < rectArr.length; i++) {
                if (i < this.f) {
                    meteringRectangleArr3[i] = new MeteringRectangle(a(rectArr[i]), com.google.protobuf.p.c.EDITION_2023_VALUE);
                }
                if (i < this.g) {
                    meteringRectangleArr2[i] = new MeteringRectangle(a(rectArr[i]), com.google.protobuf.p.c.EDITION_2023_VALUE);
                }
                if (i < this.h) {
                    meteringRectangleArr4[i] = new MeteringRectangle(a(rectArr[i]), com.google.protobuf.p.c.EDITION_2023_VALUE);
                }
            }
            MeteringRectangle[] meteringRectangleArr5 = meteringRectangleArr3;
            meteringRectangleArr = meteringRectangleArr4;
            meteringRectangleArr4 = meteringRectangleArr5;
        } else {
            meteringRectangleArr = null;
            meteringRectangleArr2 = null;
        }
        if (meteringRectangleArr4 != null) {
            builder.set(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr4);
        } else if (this.f > 0) {
            builder.set(CaptureRequest.CONTROL_AF_REGIONS, new MeteringRectangle[]{new MeteringRectangle(this.b, 0)});
        }
        if (meteringRectangleArr2 != null) {
            builder.set(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2);
        } else if (this.g > 0) {
            builder.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{new MeteringRectangle(this.b, 0)});
        }
        if (meteringRectangleArr != null) {
            builder.set(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr);
        } else if (this.h > 0) {
            builder.set(CaptureRequest.CONTROL_AWB_REGIONS, new MeteringRectangle[]{new MeteringRectangle(this.b, 0)});
        }
        this.e = rectArr;
    }
}
