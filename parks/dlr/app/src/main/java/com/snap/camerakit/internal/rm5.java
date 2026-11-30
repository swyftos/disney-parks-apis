package com.snap.camerakit.internal;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rm5 {
    public final th4 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final fw1[] i;

    public rm5(th4 th4Var, int i, int i2, int i3, int i4, int i5, int i6, boolean z, fw1[] fw1VarArr) {
        int iMax;
        this.a = th4Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.i = fw1VarArr;
        if (i2 == 0) {
            float f = z ? 8.0f : 1.0f;
            int minBufferSize = AudioTrack.getMinBufferSize(i4, i5, i6);
            if (minBufferSize == -2) {
                throw new IllegalStateException();
            }
            long j = i4;
            int i7 = ((int) ((250000 * j) / 1000000)) * i3;
            int iMax2 = Math.max(minBufferSize, ((int) ((j * 750000) / 1000000)) * i3);
            int i8 = up3.a;
            iMax = Math.max(i7, Math.min(minBufferSize * 4, iMax2));
            if (f != 1.0f) {
                iMax = Math.round(iMax * f);
            }
        } else if (i2 == 1) {
            iMax = a(50000000L);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException();
            }
            iMax = a(250000L);
        }
        this.h = iMax;
    }

    public final int a(long j) {
        int i;
        int i2 = this.g;
        switch (i2) {
            case 5:
                i = 80000;
                break;
            case 6:
            case 18:
                i = 768000;
                break;
            case 7:
                i = 192000;
                break;
            case 8:
                i = 2250000;
                break;
            case 9:
                i = 40000;
                break;
            case 10:
                i = 100000;
                break;
            case 11:
                i = 16000;
                break;
            case 12:
                i = 7000;
                break;
            case 13:
            default:
                throw new IllegalArgumentException();
            case 14:
                i = 3062500;
                break;
            case 15:
                i = 8000;
                break;
            case 16:
                i = 256000;
                break;
            case 17:
                i = 336000;
                break;
        }
        if (i2 == 5) {
            i *= 2;
        }
        return (int) ((j * ((long) i)) / 1000000);
    }

    public final AudioTrack b(boolean z, yv1 yv1Var, int i) {
        try {
            AudioTrack audioTrackC = c(z, yv1Var, i);
            int state = audioTrackC.getState();
            if (state == 1) {
                return audioTrackC;
            }
            try {
                audioTrackC.release();
            } catch (Exception unused) {
            }
            throw new ol3(state, this.e, this.f, this.h, this.a, this.c == 1, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new ol3(0, this.e, this.f, this.h, this.a, this.c == 1, e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final AudioTrack c(boolean z, yv1 yv1Var, int i) {
        int i2;
        int i3 = up3.a;
        int i4 = 0;
        if (i3 >= 29) {
            return new AudioTrack.Builder().setAudioAttributes(z ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : yv1Var.a()).setAudioFormat(new AudioFormat.Builder().setSampleRate(this.e).setChannelMask(this.f).setEncoding(this.g).build()).setTransferMode(1).setBufferSizeInBytes(this.h).setSessionId(i).setOffloadedPlayback(this.c == 1).build();
        }
        if (i3 >= 21) {
            return new AudioTrack(z ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : yv1Var.a(), new AudioFormat.Builder().setSampleRate(this.e).setChannelMask(this.f).setEncoding(this.g).build(), this.h, 1, i);
        }
        int i5 = yv1Var.c;
        if (i5 != 13) {
            switch (i5) {
                case 2:
                    i2 = i4;
                    break;
                case 3:
                    i4 = 8;
                    i2 = i4;
                    break;
                case 4:
                    i4 = 4;
                    i2 = i4;
                    break;
                case 5:
                case 7:
                case 8:
                case 9:
                case 10:
                    i4 = 5;
                    i2 = i4;
                    break;
                case 6:
                    i4 = 2;
                    i2 = i4;
                    break;
                default:
                    i2 = 3;
                    break;
            }
        } else {
            i2 = 1;
        }
        if (i == 0) {
            return new AudioTrack(i2, this.e, this.f, this.g, this.h, 1);
        }
        return new AudioTrack(i2, this.e, this.f, this.g, this.h, 1, i);
    }
}
