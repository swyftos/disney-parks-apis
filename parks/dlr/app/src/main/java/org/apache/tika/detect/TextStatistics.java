package org.apache.tika.detect;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import org.apache.tika.fork.ForkServer;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class TextStatistics {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final int[] counts = new int[256];
    private int total = 0;

    private int countSafeControl() {
        return count(9) + count(10) + count(13) + count(12) + count(27);
    }

    public void addData(byte[] bArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            int[] iArr = this.counts;
            int i4 = bArr[i + i3] & ForkServer.ERROR;
            iArr[i4] = iArr[i4] + 1;
            this.total++;
        }
    }

    public int count() {
        return this.total;
    }

    public int countControl() {
        return count(0, 32) - countSafeControl();
    }

    public int countEightBit() {
        return count(128, 256);
    }

    public int countSafeAscii() {
        return count(32, 128) + countSafeControl();
    }

    public boolean isMostlyAscii() {
        int iCount = count(0, 32);
        int iCount2 = count(32, 128);
        int iCountSafeControl = countSafeControl();
        int i = this.total;
        return i > 0 && (iCount - iCountSafeControl) * 100 < i * 2 && (iCount2 + iCountSafeControl) * 100 > i * 90;
    }

    public boolean looksLikeUTF8() {
        int iCount = count(0, 32);
        int iCount2 = count(32, 128);
        int iCountSafeControl = countSafeControl();
        int[] iArr = {count(PsExtractor.AUDIO_STREAM, 224), count(224, PsExtractor.VIDEO_STREAM_MASK), count(PsExtractor.VIDEO_STREAM_MASK, 248)};
        int i = 0;
        int i2 = 0;
        while (i < 3) {
            int i3 = iArr[i];
            iCount2 += i3;
            i++;
            i2 += i3 * i;
        }
        int iCount3 = count(128, PsExtractor.AUDIO_STREAM);
        return iCount2 > 0 && iCount3 <= i2 && iCount3 >= i2 - 3 && count(248, 256) == 0 && (iCount - iCountSafeControl) * 100 < iCount2 * 2;
    }

    public int count(int i) {
        return this.counts[i & 255];
    }

    private int count(int i, int i2) {
        int i3 = 0;
        while (i < i2) {
            i3 += this.counts[i];
            i++;
        }
        return i3;
    }
}
