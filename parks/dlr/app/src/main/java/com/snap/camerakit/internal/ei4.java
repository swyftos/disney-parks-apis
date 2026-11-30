package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ei4 {
    public final int a;

    public ei4(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ei4) && this.a == ((ei4) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a) + xn2.a(2, xn2.a(1, Integer.hashCode(44100) * 31, 31), 31);
    }

    public final String toString() {
        return uh0.a(new StringBuilder("AudioFormat(sampleRate=44100, channels=1, bytesPerChannel=2, bufferSize="), this.a, ')');
    }
}
