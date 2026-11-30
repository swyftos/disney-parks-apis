package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x9 {
    public final int a;
    public final int b;

    public x9(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x9)) {
            return false;
        }
        x9 x9Var = (x9) obj;
        return this.a == x9Var.a && this.b == x9Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + ((Integer.hashCode(this.a) + (Integer.hashCode(44100) * 31)) * 31);
    }

    public final String toString() {
        return "AudioFormat(sampleRateHz=44100, channelCount=" + this.a + ", encodingPcmBytes=" + this.b + ')';
    }
}
