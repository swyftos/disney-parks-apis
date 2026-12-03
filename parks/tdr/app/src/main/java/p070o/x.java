package p070o;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import p098u.O;

/* JADX INFO: compiled from: StreamConfigurationMapCompatBaseImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class x implements v.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final StreamConfigurationMap f19075a;

    /* JADX INFO: compiled from: StreamConfigurationMapCompatBaseImpl.java */
    static class a {
        static Size[] a(StreamConfigurationMap streamConfigurationMap, int i5) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i5);
        }
    }

    x(StreamConfigurationMap streamConfigurationMap) {
        this.f19075a = streamConfigurationMap;
    }

    @Override // o.v.a
    public StreamConfigurationMap a() {
        return this.f19075a;
    }

    @Override // o.v.a
    public int[] c() {
        try {
            return this.f19075a.getOutputFormats();
        } catch (IllegalArgumentException | NullPointerException e5) {
            O.m("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e5);
            return null;
        }
    }

    @Override // o.v.a
    public Size[] d(int i5) {
        return a.a(this.f19075a, i5);
    }
}
