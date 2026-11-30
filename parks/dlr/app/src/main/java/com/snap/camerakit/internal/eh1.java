package com.snap.camerakit.internal;

import android.os.Build;
import android.view.MotionEvent;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class eh1 implements hx {
    public long a;
    public final et4 b = new et4(i71.b);

    @Override // com.snap.camerakit.internal.hx
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final MotionEvent a(MotionEvent motionEvent) throws IllegalAccessException, InvocationTargetException {
        vc0.j(motionEvent, "event");
        if (motionEvent.getActionMasked() == 0) {
            this.a = motionEvent.getEventTime();
        }
        if (Build.VERSION.SDK_INT >= 34 && ((Method) this.b.getValue()) != null) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            Method method = (Method) this.b.getValue();
            if (method != null) {
                method.invoke(motionEventObtain, Long.valueOf(this.a));
            }
            vc0.i(motionEventObtain, "copy");
            return motionEventObtain;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[motionEvent.getPointerCount()];
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[motionEvent.getPointerCount()];
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            motionEvent.getPointerProperties(i, pointerProperties);
            pointerPropertiesArr[i] = pointerProperties;
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            motionEvent.getPointerCoords(i, pointerCoords);
            pointerCoordsArr[i] = pointerCoords;
        }
        MotionEvent motionEventObtain2 = MotionEvent.obtain(this.a, motionEvent.getEventTime(), motionEvent.getAction(), motionEvent.getPointerCount(), pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        vc0.i(motionEventObtain2, "obtain(\n                …event.flags\n            )");
        return motionEventObtain2;
    }
}
