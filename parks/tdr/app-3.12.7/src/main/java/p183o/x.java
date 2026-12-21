package p183o;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import p261u.O;

/* JADX INFO: compiled from: StreamConfigurationMapCompatBaseImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class x implements v.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final StreamConfigurationMap f49214a;

    /* JADX INFO: compiled from: StreamConfigurationMapCompatBaseImpl.java */
    static class a {
        static Size[] a(StreamConfigurationMap streamConfigurationMap, int i10) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i10);
        }
    }

    x(StreamConfigurationMap streamConfigurationMap) {
        this.f49214a = streamConfigurationMap;
    }

    @Override // o.v.a
    public StreamConfigurationMap a() {
        return this.f49214a;
    }

    @Override // o.v.a
    public int[] c() {
        try {
            return this.f49214a.getOutputFormats();
        } catch (IllegalArgumentException | NullPointerException e10) {
            O.m("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e10);
            return null;
        }
    }

    @Override // o.v.a
    public Size[] d(int i10) {
        return a.a(this.f49214a, i10);
    }
}
