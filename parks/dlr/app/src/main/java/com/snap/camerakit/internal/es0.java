package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class es0 {
    public static final es0 e = new es0(-1, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public es0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = up3.v(i3) ? up3.b(i3, i2) : -1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioFormat[sampleRate=");
        sb.append(this.a);
        sb.append(", channelCount=");
        sb.append(this.b);
        sb.append(", encoding=");
        return uh0.a(sb, this.c, ']');
    }
}
