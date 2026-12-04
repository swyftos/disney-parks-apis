package p070o;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;

/* JADX INFO: compiled from: StreamConfigurationMapCompatApi23Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class w extends x {
    w(StreamConfigurationMap streamConfigurationMap) {
        super(streamConfigurationMap);
    }

    @Override // o.v.a
    public Size[] b(int i5) {
        return this.f19075a.getOutputSizes(i5);
    }
}
