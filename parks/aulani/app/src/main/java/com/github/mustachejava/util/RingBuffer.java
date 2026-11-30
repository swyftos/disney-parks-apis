package com.github.mustachejava.util;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class RingBuffer {
    private int length = 0;
    private final char[] ring;
    private final int ringHash;
    private final int ringSize;

    public RingBuffer(int i) {
        int i2 = 1;
        while (i2 < i) {
            i2 *= 2;
        }
        this.ringSize = i2;
        this.ringHash = i2 - 1;
        this.ring = new char[i2];
    }

    public void append(char c) {
        char[] cArr = this.ring;
        int i = this.length;
        this.length = i + 1;
        cArr[this.ringHash & i] = c;
    }

    public void clear() {
        this.length = 0;
    }

    public boolean compare(String str, boolean z) {
        char c;
        int length = str.length();
        if (z && length != this.length) {
            return false;
        }
        if (length > this.ringSize) {
            throw new IllegalArgumentException("Ring buffer too small: " + this.ringSize + " < " + str.length());
        }
        int i = this.length;
        if (i < length) {
            return true;
        }
        int i2 = i & this.ringHash;
        int i3 = i2 - length;
        int i4 = 0;
        while (i3 < i2) {
            if (i3 < 0) {
                c = this.ring[this.ringSize + i3];
            } else {
                c = this.ring[i3];
            }
            int i5 = i4 + 1;
            if (str.charAt(i4) != c) {
                return false;
            }
            i3++;
            i4 = i5;
        }
        return true;
    }
}
