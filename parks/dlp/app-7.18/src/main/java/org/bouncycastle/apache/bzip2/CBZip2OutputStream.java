package org.bouncycastle.apache.bzip2;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.util.Vector;
import org.bouncycastle.bcpg.PublicKeyAlgorithmTags;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class CBZip2OutputStream extends OutputStream implements BZip2Constants {
    protected static final int CLEARMASK = -2097153;
    protected static final int DEPTH_THRESH = 10;
    protected static final int GREATER_ICOST = 15;
    protected static final int LESSER_ICOST = 0;
    protected static final int SETMASK = 2097152;
    protected static final int SMALL_THRESH = 20;
    private final int allowableBlockSize;
    private byte[] blockBytes;
    private int blockCRC;
    boolean blockRandomised;
    int blockSize100k;
    int bsBuff;
    int bsLive;
    private OutputStream bsStream;
    boolean closed;
    private int combinedCRC;
    int count;
    private int currentByte;
    private boolean finished;
    private boolean firstAttempt;
    private int[] ftab;
    private boolean[] inUse;
    private int[] incs;
    CRC mCrc;
    private int[] mtfFreq;
    private int nInUse;
    private int nMTF;
    int origPtr;
    private short[] quadrantShorts;
    private int runLength;
    private char[] selector;
    private char[] selectorMtf;
    private char[] seqToUnseq;
    private int[] szptr;
    private char[] unseqToSeq;
    private int workDone;
    private int workFactor;
    private int workLimit;
    private int[] zptr;

    private static class StackElem {
        int dd;
        int hh;
        int ll;

        private StackElem() {
        }
    }

    public CBZip2OutputStream(OutputStream outputStream) throws IOException {
        this(outputStream, 9);
    }

    public CBZip2OutputStream(OutputStream outputStream, int i) throws IOException {
        this.mCrc = new CRC();
        this.inUse = new boolean[256];
        this.seqToUnseq = new char[256];
        this.unseqToSeq = new char[256];
        this.selector = new char[BZip2Constants.MAX_SELECTORS];
        this.selectorMtf = new char[BZip2Constants.MAX_SELECTORS];
        this.mtfFreq = new int[BZip2Constants.MAX_ALPHA_SIZE];
        this.currentByte = -1;
        this.runLength = 0;
        this.closed = false;
        this.incs = new int[]{1, 4, 13, 40, 121, 364, 1093, 3280, 9841, 29524, 88573, 265720, 797161, 2391484};
        this.blockBytes = null;
        this.quadrantShorts = null;
        this.zptr = null;
        this.ftab = null;
        outputStream.write(66);
        outputStream.write(90);
        bsSetStream(outputStream);
        this.workFactor = 50;
        i = i > 9 ? 9 : i;
        int i2 = i >= 1 ? i : 1;
        this.blockSize100k = i2;
        this.allowableBlockSize = (i2 * BZip2Constants.baseBlockSize) - 20;
        allocateCompressStructures();
        initialize();
        initBlock();
    }

    private void allocateCompressStructures() {
        int i = this.blockSize100k * BZip2Constants.baseBlockSize;
        int i2 = i + 21;
        this.blockBytes = new byte[i2];
        this.quadrantShorts = new short[i2];
        int[] iArr = new int[i];
        this.zptr = iArr;
        this.ftab = new int[65537];
        this.szptr = iArr;
    }

    private void bsFinishedWithStream() throws IOException {
        while (this.bsLive > 0) {
            this.bsStream.write(this.bsBuff >> 24);
            this.bsBuff <<= 8;
            this.bsLive -= 8;
        }
    }

    private void bsPutIntVS(int i, int i2) throws IOException {
        bsW(i, i2);
    }

    private void bsPutUChar(int i) throws IOException {
        bsW(8, i);
    }

    private void bsPutint(int i) throws IOException {
        bsW(8, (i >> 24) & 255);
        bsW(8, (i >> 16) & 255);
        bsW(8, (i >> 8) & 255);
        bsW(8, i & 255);
    }

    private void bsSetStream(OutputStream outputStream) {
        this.bsStream = outputStream;
        this.bsLive = 0;
        this.bsBuff = 0;
    }

    private void bsW(int i, int i2) throws IOException {
        while (true) {
            int i3 = this.bsLive;
            if (i3 < 8) {
                this.bsBuff = (i2 << ((32 - i3) - i)) | this.bsBuff;
                this.bsLive = i3 + i;
                return;
            } else {
                this.bsStream.write(this.bsBuff >> 24);
                this.bsBuff <<= 8;
                this.bsLive -= 8;
            }
        }
    }

    private void doReversibleTransformation() {
        this.workLimit = this.workFactor * (this.count - 1);
        this.workDone = 0;
        this.blockRandomised = false;
        this.firstAttempt = true;
        mainSort();
        if (this.workDone > this.workLimit && this.firstAttempt) {
            randomiseBlock();
            this.workDone = 0;
            this.workLimit = 0;
            this.blockRandomised = true;
            this.firstAttempt = false;
            mainSort();
        }
        this.origPtr = -1;
        for (int i = 0; i < this.count; i++) {
            if (this.zptr[i] == 0) {
                this.origPtr = i;
                break;
            }
        }
        if (this.origPtr == -1) {
            panic();
        }
    }

    private void endBlock() throws IOException {
        int finalCRC = this.mCrc.getFinalCRC();
        this.blockCRC = finalCRC;
        int i = this.combinedCRC;
        this.combinedCRC = finalCRC ^ ((i >>> 31) | (i << 1));
        doReversibleTransformation();
        bsPutUChar(49);
        bsPutUChar(65);
        bsPutUChar(89);
        bsPutUChar(38);
        bsPutUChar(83);
        bsPutUChar(89);
        bsPutint(this.blockCRC);
        bsW(1, this.blockRandomised ? 1 : 0);
        moveToFrontCodeAndSend();
    }

    private void endCompression() throws IOException {
        bsPutUChar(23);
        bsPutUChar(114);
        bsPutUChar(69);
        bsPutUChar(56);
        bsPutUChar(80);
        bsPutUChar(144);
        bsPutint(this.combinedCRC);
        bsFinishedWithStream();
    }

    private boolean fullGtU(int i, int i2) {
        byte[] bArr = this.blockBytes;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i2 + 1] & 255;
        if (i3 != i4) {
            return i3 > i4;
        }
        int i5 = bArr[i + 2] & 255;
        int i6 = bArr[i2 + 2] & 255;
        if (i5 != i6) {
            return i5 > i6;
        }
        int i7 = bArr[i + 3] & 255;
        int i8 = bArr[i2 + 3] & 255;
        if (i7 != i8) {
            return i7 > i8;
        }
        int i9 = bArr[i + 4] & 255;
        int i10 = bArr[i2 + 4] & 255;
        if (i9 != i10) {
            return i9 > i10;
        }
        int i11 = bArr[i + 5] & 255;
        int i12 = bArr[i2 + 5] & 255;
        if (i11 != i12) {
            return i11 > i12;
        }
        int i13 = i + 6;
        int i14 = bArr[i13] & 255;
        int i15 = i2 + 6;
        int i16 = bArr[i15] & 255;
        if (i14 != i16) {
            return i14 > i16;
        }
        int i17 = this.count;
        do {
            byte[] bArr2 = this.blockBytes;
            int i18 = i13 + 1;
            int i19 = bArr2[i18] & 255;
            int i20 = i15 + 1;
            int i21 = bArr2[i20] & 255;
            if (i19 != i21) {
                return i19 > i21;
            }
            short[] sArr = this.quadrantShorts;
            int i22 = sArr[i18] & 65535;
            int i23 = sArr[i20] & 65535;
            if (i22 != i23) {
                return i22 > i23;
            }
            int i24 = i13 + 2;
            int i25 = bArr2[i24] & 255;
            int i26 = i15 + 2;
            int i27 = bArr2[i26] & 255;
            if (i25 != i27) {
                return i25 > i27;
            }
            int i28 = sArr[i24] & 65535;
            int i29 = sArr[i26] & 65535;
            if (i28 != i29) {
                return i28 > i29;
            }
            int i30 = i13 + 3;
            int i31 = bArr2[i30] & 255;
            int i32 = i15 + 3;
            int i33 = bArr2[i32] & 255;
            if (i31 != i33) {
                return i31 > i33;
            }
            int i34 = sArr[i30] & 65535;
            int i35 = sArr[i32] & 65535;
            if (i34 != i35) {
                return i34 > i35;
            }
            i13 += 4;
            int i36 = bArr2[i13] & 255;
            i15 += 4;
            int i37 = bArr2[i15] & 255;
            if (i36 != i37) {
                return i36 > i37;
            }
            int i38 = sArr[i13] & 65535;
            int i39 = sArr[i15] & 65535;
            if (i38 != i39) {
                return i38 > i39;
            }
            int i40 = this.count;
            if (i13 >= i40) {
                i13 -= i40;
            }
            if (i15 >= i40) {
                i15 -= i40;
            }
            i17 -= 4;
            this.workDone++;
        } while (i17 >= 0);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0077 A[LOOP:4: B:20:0x004f->B:29:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b9 A[LOOP:5: B:34:0x0092->B:43:0x00b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x0075 A[EDGE_INSN: B:52:0x0075->B:28:0x0075 BREAK  A[LOOP:4: B:20:0x004f->B:29:0x0077], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd A[EDGE_INSN: B:53:0x00bd->B:44:0x00bd BREAK  A[LOOP:5: B:34:0x0092->B:43:0x00b9], SYNTHETIC] */
    private void generateMTFValues() {
        int i;
        int i2;
        char[] cArr = new char[256];
        makeMaps();
        int i3 = this.nInUse + 1;
        for (int i4 = 0; i4 <= i3; i4++) {
            this.mtfFreq[i4] = 0;
        }
        for (int i5 = 0; i5 < this.nInUse; i5++) {
            cArr[i5] = (char) i5;
        }
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < this.count; i8++) {
            char c = this.unseqToSeq[this.blockBytes[this.zptr[i8]] & 255];
            char c2 = cArr[0];
            int i9 = 0;
            while (c != c2) {
                i9++;
                char c3 = cArr[i9];
                cArr[i9] = c2;
                c2 = c3;
            }
            cArr[0] = c2;
            if (i9 == 0) {
                i6++;
            } else {
                if (i6 > 0) {
                    int i10 = i6 - 1;
                    while (true) {
                        int i11 = i10 % 2;
                        if (i11 != 0) {
                            if (i11 == 1) {
                                i2 = i7 + 1;
                                this.szptr[i7] = 1;
                                int[] iArr = this.mtfFreq;
                                iArr[1] = iArr[1] + 1;
                            }
                            if (i10 < 2) {
                                break;
                            } else {
                                i10 = (i10 - 2) / 2;
                            }
                        } else {
                            i2 = i7 + 1;
                            this.szptr[i7] = 0;
                            int[] iArr2 = this.mtfFreq;
                            iArr2[0] = iArr2[0] + 1;
                        }
                        i7 = i2;
                        if (i10 < 2) {
                            break;
                            break;
                        }
                        i10 = (i10 - 2) / 2;
                    }
                    i6 = 0;
                }
                int i12 = i7 + 1;
                int i13 = i9 + 1;
                this.szptr[i7] = i13;
                int[] iArr3 = this.mtfFreq;
                iArr3[i13] = iArr3[i13] + 1;
                i7 = i12;
            }
        }
        if (i6 > 0) {
            int i14 = i6 - 1;
            while (true) {
                int i15 = i14 % 2;
                if (i15 != 0) {
                    if (i15 == 1) {
                        i = i7 + 1;
                        this.szptr[i7] = 1;
                        int[] iArr4 = this.mtfFreq;
                        iArr4[1] = iArr4[1] + 1;
                    }
                    if (i14 < 2) {
                        break;
                    } else {
                        i14 = (i14 - 2) / 2;
                    }
                } else {
                    i = i7 + 1;
                    this.szptr[i7] = 0;
                    int[] iArr5 = this.mtfFreq;
                    iArr5[0] = iArr5[0] + 1;
                }
                i7 = i;
                if (i14 < 2) {
                    break;
                    break;
                }
                i14 = (i14 - 2) / 2;
            }
        }
        this.szptr[i7] = i3;
        int[] iArr6 = this.mtfFreq;
        iArr6[i3] = iArr6[i3] + 1;
        this.nMTF = i7 + 1;
    }

    private void hbAssignCodes(int[] iArr, byte[] bArr, int i, int i2, int i3) {
        int i4 = 0;
        while (i <= i2) {
            for (int i5 = 0; i5 < i3; i5++) {
                if ((bArr[i5] & 255) == i) {
                    iArr[i5] = i4;
                    i4++;
                }
            }
            i4 <<= 1;
            i++;
        }
    }

    protected static void hbMakeCodeLengths(byte[] bArr, int[] iArr, int i, int i2) {
        int i3 = 260;
        int[] iArr2 = new int[260];
        int i4 = 516;
        int[] iArr3 = new int[516];
        int[] iArr4 = new int[516];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int i7 = 1;
            if (i6 >= i) {
                break;
            }
            int i8 = i6 + 1;
            int i9 = iArr[i6];
            if (i9 != 0) {
                i7 = i9;
            }
            iArr3[i8] = i7 << 8;
            i6 = i8;
        }
        while (true) {
            iArr2[i5] = i5;
            iArr3[i5] = i5;
            iArr4[i5] = -2;
            int i10 = i5;
            for (int i11 = 1; i11 <= i; i11++) {
                iArr4[i11] = -1;
                i10++;
                iArr2[i10] = i11;
                int i12 = i10;
                while (true) {
                    int i13 = iArr3[i11];
                    int i14 = i12 >> 1;
                    int i15 = iArr2[i14];
                    if (i13 < iArr3[i15]) {
                        iArr2[i12] = i15;
                        i12 = i14;
                    }
                }
                iArr2[i12] = i11;
            }
            if (i10 >= i3) {
                panic();
            }
            int i16 = i;
            while (i10 > 1) {
                int i17 = iArr2[1];
                int i18 = iArr2[i10];
                iArr2[1] = i18;
                int i19 = i10 - 1;
                int i20 = 1;
                while (true) {
                    int i21 = i20 << 1;
                    if (i21 > i19) {
                        break;
                    }
                    if (i21 < i19) {
                        int i22 = i21 + 1;
                        if (iArr3[iArr2[i22]] < iArr3[iArr2[i21]]) {
                            i21 = i22;
                        }
                    }
                    int i23 = iArr3[i18];
                    int i24 = iArr2[i21];
                    if (i23 < iArr3[i24]) {
                        break;
                    }
                    iArr2[i20] = i24;
                    i20 = i21;
                }
                iArr2[i20] = i18;
                int i25 = iArr2[1];
                int i26 = iArr2[i19];
                iArr2[1] = i26;
                int i27 = i10 - 2;
                int i28 = 1;
                while (true) {
                    int i29 = i28 << 1;
                    if (i29 > i27) {
                        break;
                    }
                    if (i29 < i27) {
                        int i30 = i29 + 1;
                        if (iArr3[iArr2[i30]] < iArr3[iArr2[i29]]) {
                            i29 = i30;
                        }
                    }
                    int i31 = iArr3[i26];
                    int i32 = iArr2[i29];
                    if (i31 < iArr3[i32]) {
                        break;
                    }
                    iArr2[i28] = i32;
                    i28 = i29;
                }
                iArr2[i28] = i26;
                i16++;
                iArr4[i25] = i16;
                iArr4[i17] = i16;
                int i33 = iArr3[i17];
                int i34 = iArr3[i25];
                iArr3[i16] = (((i33 & 255) > (i34 & 255) ? i33 & 255 : i34 & 255) + 1) | ((i33 & (-256)) + (i34 & (-256)));
                iArr4[i16] = -1;
                i10--;
                iArr2[i10] = i16;
                int i35 = i10;
                while (true) {
                    int i36 = iArr3[i16];
                    int i37 = i35 >> 1;
                    int i38 = iArr2[i37];
                    if (i36 < iArr3[i38]) {
                        iArr2[i35] = i38;
                        i35 = i37;
                    }
                }
                iArr2[i35] = i16;
                i4 = 516;
            }
            int i39 = i4;
            if (i16 >= i39) {
                panic();
            }
            boolean z = false;
            for (int i40 = 1; i40 <= i; i40++) {
                int i41 = i40;
                int i42 = 0;
                while (true) {
                    i41 = iArr4[i41];
                    if (i41 < 0) {
                        break;
                    } else {
                        i42++;
                    }
                }
                bArr[i40 - 1] = (byte) i42;
                if (i42 > i2) {
                    z = true;
                }
            }
            if (!z) {
                return;
            }
            for (int i43 = 1; i43 < i; i43++) {
                iArr3[i43] = (((iArr3[i43] >> 8) / 2) + 1) << 8;
            }
            i4 = i39;
            i3 = 260;
            i5 = 0;
        }
    }

    private void initBlock() {
        this.mCrc.initialiseCRC();
        this.count = 0;
        for (int i = 0; i < 256; i++) {
            this.inUse[i] = false;
        }
    }

    private void initialize() throws IOException {
        bsPutUChar(PublicKeyAlgorithmTags.EXPERIMENTAL_5);
        bsPutUChar(this.blockSize100k + 48);
        this.combinedCRC = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r8v12, types: [int] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v17 */
    private void mainSort() {
        char c;
        boolean z;
        int i;
        int i2;
        int[] iArr = new int[256];
        int[] iArr2 = new int[256];
        boolean[] zArr = new boolean[256];
        int i3 = 0;
        int i4 = 0;
        while (true) {
            c = 20;
            z = true;
            if (i4 >= 20) {
                break;
            }
            byte[] bArr = this.blockBytes;
            int i5 = this.count;
            bArr[i5 + i4 + 1] = bArr[(i4 % i5) + 1];
            i4++;
        }
        int i6 = 0;
        while (true) {
            i = this.count;
            if (i6 > i + 20) {
                break;
            }
            this.quadrantShorts[i6] = 0;
            i6++;
        }
        byte[] bArr2 = this.blockBytes;
        bArr2[0] = bArr2[i];
        if (i > 4000) {
            for (int i7 = 0; i7 <= 255; i7++) {
                zArr[i7] = false;
            }
            for (int i8 = 0; i8 <= 65536; i8++) {
                this.ftab[i8] = 0;
            }
            int i9 = this.blockBytes[0] & 255;
            int i10 = 0;
            while (i10 < this.count) {
                i10++;
                int i11 = this.blockBytes[i10] & 255;
                int[] iArr3 = this.ftab;
                int i12 = (i9 << 8) + i11;
                iArr3[i12] = iArr3[i12] + 1;
                i9 = i11;
            }
            for (int i13 = 1; i13 <= 65536; i13++) {
                int[] iArr4 = this.ftab;
                iArr4[i13] = iArr4[i13] + iArr4[i13 - 1];
            }
            int i14 = this.blockBytes[1] & 255;
            int i15 = 0;
            while (true) {
                i2 = this.count;
                if (i15 >= i2 - 1) {
                    break;
                }
                int i16 = this.blockBytes[i15 + 2] & 255;
                int i17 = (i14 << 8) + i16;
                int[] iArr5 = this.ftab;
                int i18 = iArr5[i17] - 1;
                iArr5[i17] = i18;
                this.zptr[i18] = i15;
                i15++;
                i14 = i16;
            }
            byte[] bArr3 = this.blockBytes;
            int i19 = ((bArr3[i2] & 255) << 8) + (bArr3[1] & 255);
            int[] iArr6 = this.ftab;
            int i20 = iArr6[i19] - 1;
            iArr6[i19] = i20;
            this.zptr[i20] = i2 - 1;
            for (int i21 = 0; i21 <= 255; i21++) {
                iArr[i21] = i21;
            }
            int i22 = 1;
            do {
                i22 = (i22 * 3) + 1;
            } while (i22 <= 256);
            do {
                i22 /= 3;
                for (int i23 = i22; i23 <= 255; i23++) {
                    int i24 = iArr[i23];
                    int i25 = i23;
                    while (true) {
                        int[] iArr7 = this.ftab;
                        int i26 = i25 - i22;
                        int i27 = iArr[i26];
                        if (iArr7[(i27 + 1) << 8] - iArr7[i27 << 8] <= iArr7[(i24 + 1) << 8] - iArr7[i24 << 8]) {
                            break;
                        }
                        iArr[i25] = i27;
                        if (i26 <= i22 - 1) {
                            i25 = i26;
                            break;
                        }
                        i25 = i26;
                    }
                    iArr[i25] = i24;
                }
            } while (i22 != 1);
            int i28 = 0;
            while (i28 <= 255) {
                int i29 = iArr[i28];
                for (int i30 = i3; i30 <= 255; i30++) {
                    int i31 = (i29 << 8) + i30;
                    int[] iArr8 = this.ftab;
                    int i32 = iArr8[i31];
                    if ((i32 & 2097152) != 2097152) {
                        int i33 = i32 & CLEARMASK;
                        int i34 = (CLEARMASK & iArr8[i31 + 1]) - (z ? 1 : 0);
                        if (i34 > i33) {
                            qSort3(i33, i34, 2);
                            if (this.workDone > this.workLimit && this.firstAttempt) {
                                return;
                            }
                        }
                        int[] iArr9 = this.ftab;
                        iArr9[i31] = 2097152 | iArr9[i31];
                    }
                }
                zArr[i29] = z;
                if (i28 < 255) {
                    int[] iArr10 = this.ftab;
                    int i35 = iArr10[i29 << 8] & CLEARMASK;
                    int i36 = (iArr10[(i29 + 1) << 8] & CLEARMASK) - i35;
                    int i37 = 0;
                    while ((i36 >> i37) > 65534) {
                        i37++;
                    }
                    int i38 = 0;
                    ?? r8 = z;
                    while (i38 < i36) {
                        ?? r15 = this.zptr[i35 + i38] + r8;
                        short s = (short) (i38 >> i37);
                        short[] sArr = this.quadrantShorts;
                        sArr[r15] = s;
                        if (r15 <= c) {
                            sArr[r15 + this.count] = s;
                        }
                        i38++;
                        c = 20;
                        r8 = 1;
                    }
                    if (((i36 - 1) >> i37) > 65535) {
                        panic();
                    }
                }
                for (int i39 = 0; i39 <= 255; i39++) {
                    iArr2[i39] = this.ftab[(i39 << 8) + i29] & CLEARMASK;
                }
                for (int i40 = this.ftab[i29 << 8] & CLEARMASK; i40 < (this.ftab[(i29 + 1) << 8] & CLEARMASK); i40++) {
                    byte[] bArr4 = this.blockBytes;
                    int[] iArr11 = this.zptr;
                    int i41 = iArr11[i40];
                    int i42 = bArr4[i41] & 255;
                    if (!zArr[i42]) {
                        int i43 = iArr2[i42];
                        if (i41 == 0) {
                            i41 = this.count;
                        }
                        iArr11[i43] = i41 - 1;
                        iArr2[i42] = iArr2[i42] + 1;
                    }
                }
                for (int i44 = 0; i44 <= 255; i44++) {
                    int[] iArr12 = this.ftab;
                    int i45 = (i44 << 8) + i29;
                    iArr12[i45] = iArr12[i45] | 2097152;
                }
                i28++;
                z = true;
                i3 = 0;
                c = 20;
            }
            return;
        }
        int i46 = 0;
        while (true) {
            int i47 = this.count;
            if (i46 >= i47) {
                this.firstAttempt = false;
                this.workLimit = 0;
                this.workDone = 0;
                simpleSort(0, i47 - 1, 0);
                return;
            }
            this.zptr[i46] = i46;
            i46++;
        }
    }

    private void makeMaps() {
        this.nInUse = 0;
        for (int i = 0; i < 256; i++) {
            if (this.inUse[i]) {
                char[] cArr = this.seqToUnseq;
                int i2 = this.nInUse;
                cArr[i2] = (char) i;
                this.unseqToSeq[i] = (char) i2;
                this.nInUse = i2 + 1;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x000b, code lost:
    
        if (r3 > r2) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int med3(int i, int i2, int i3) {
        if (i > i2) {
            if (i3 >= i2) {
                if (i3 > i) {
                    return i;
                }
                return i3;
            }
            return i2;
        }
        if (i3 < i) {
            return i;
        }
    }

    private void moveToFrontCodeAndSend() throws IOException {
        bsPutIntVS(24, this.origPtr);
        generateMTFValues();
        sendMTFValues();
    }

    private static void panic() {
        throw new IllegalStateException();
    }

    private static void pushStackElem(Vector vector, int i, int i2, int i3, int i4) {
        StackElem stackElem;
        if (i < vector.size()) {
            stackElem = (StackElem) vector.elementAt(i);
        } else {
            StackElem stackElem2 = new StackElem();
            vector.addElement(stackElem2);
            stackElem = stackElem2;
        }
        stackElem.ll = i2;
        stackElem.hh = i3;
        stackElem.dd = i4;
    }

    private void qSort3(int i, int i2, int i3) {
        Vector vector = new Vector();
        int i4 = i2;
        int i5 = i3;
        int i6 = 0;
        int i7 = i;
        while (true) {
            if (i4 - i7 < 20 || i5 > 10) {
                simpleSort(i7, i4, i5);
                if (i6 < 1) {
                    return;
                }
                if (this.workDone > this.workLimit && this.firstAttempt) {
                    return;
                }
                i6--;
                StackElem stackElem = (StackElem) vector.elementAt(i6);
                int i8 = stackElem.ll;
                int i9 = stackElem.hh;
                i5 = stackElem.dd;
                i7 = i8;
                i4 = i9;
            } else {
                int i10 = i5 + 1;
                byte[] bArr = this.blockBytes;
                int[] iArr = this.zptr;
                int iMed3 = med3(bArr[iArr[i7] + i10] & 255, bArr[iArr[i4] + i10] & 255, bArr[iArr[(i7 + i4) >>> 1] + i10] & 255);
                int i11 = i7;
                int i12 = i11;
                int i13 = i4;
                int i14 = i13;
                while (true) {
                    if (i11 <= i13) {
                        int[] iArr2 = this.zptr;
                        int i15 = iArr2[i11];
                        int i16 = (this.blockBytes[i15 + i10] & 255) - iMed3;
                        if (i16 <= 0) {
                            if (i16 == 0) {
                                iArr2[i11] = iArr2[i12];
                                iArr2[i12] = i15;
                                i12++;
                            }
                            i11++;
                        }
                    }
                    while (i11 <= i13) {
                        int[] iArr3 = this.zptr;
                        int i17 = iArr3[i13];
                        int i18 = (this.blockBytes[i17 + i10] & 255) - iMed3;
                        if (i18 < 0) {
                            break;
                        }
                        if (i18 == 0) {
                            iArr3[i13] = iArr3[i14];
                            iArr3[i14] = i17;
                            i14--;
                        }
                        i13--;
                    }
                    if (i11 > i13) {
                        break;
                    }
                    int[] iArr4 = this.zptr;
                    int i19 = iArr4[i11];
                    iArr4[i11] = iArr4[i13];
                    iArr4[i13] = i19;
                    i13--;
                    i11++;
                }
                if (i14 < i12) {
                    i5 = i10;
                } else {
                    int i20 = i12 - i7;
                    int i21 = i11 - i12;
                    int iMin = Math.min(i20, i21);
                    vswap(i7, i11 - iMin, iMin);
                    int i22 = i4 - i14;
                    int i23 = i14 - i13;
                    int iMin2 = Math.min(i22, i23);
                    vswap(i11, (i4 - iMin2) + 1, iMin2);
                    int i24 = i21 + i7;
                    int i25 = i4 - i23;
                    int i26 = i6 + 1;
                    pushStackElem(vector, i6, i7, i24 - 1, i5);
                    i6 += 2;
                    pushStackElem(vector, i26, i24, i25, i10);
                    i7 = i25 + 1;
                }
            }
        }
    }

    private void randomiseBlock() {
        for (int i = 0; i < 256; i++) {
            this.inUse[i] = false;
        }
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < this.count) {
            if (i3 == 0) {
                i3 = (char) BZip2Constants.rNums[i4];
                i4++;
                if (i4 == 512) {
                    i4 = 0;
                }
            }
            i3--;
            byte[] bArr = this.blockBytes;
            i2++;
            byte b = (byte) (bArr[i2] ^ (i3 == 1 ? (byte) 1 : (byte) 0));
            bArr[i2] = b;
            this.inUse[b & 255] = true;
        }
    }

    private void sendMTFValues() throws IOException {
        int i;
        byte[] bArr;
        int i2;
        short s = 0;
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 6, BZip2Constants.MAX_ALPHA_SIZE);
        int i3 = this.nInUse;
        int i4 = i3 + 2;
        for (int i5 = 0; i5 < 6; i5++) {
            byte[] bArr3 = bArr2[i5];
            for (int i6 = 0; i6 < i4; i6++) {
                bArr3[i6] = 15;
            }
        }
        if (this.nMTF <= 0) {
            panic();
        }
        int i7 = this.nMTF;
        if (i7 < 200) {
            i = 2;
        } else if (i7 < 600) {
            i = 3;
        } else if (i7 < 1200) {
            i = 4;
        } else {
            i = i7 < 2400 ? 5 : 6;
        }
        int i8 = 0;
        int i9 = i;
        while (i9 > 0) {
            int i10 = i7 / i9;
            int i11 = 0;
            int i12 = i8 - 1;
            while (i11 < i10 && i12 < i3 + 1) {
                i12++;
                i11 += this.mtfFreq[i12];
            }
            if (i12 > i8 && i9 != i && i9 != 1 && (i - i9) % 2 == 1) {
                i11 -= this.mtfFreq[i12];
                i12--;
            }
            byte[] bArr4 = bArr2[i9 - 1];
            for (int i13 = 0; i13 < i4; i13++) {
                if (i13 < i8 || i13 > i12) {
                    bArr4[i13] = 15;
                } else {
                    bArr4[i13] = 0;
                }
            }
            i9--;
            i8 = i12 + 1;
            i7 -= i11;
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 6, BZip2Constants.MAX_ALPHA_SIZE);
        int[] iArr2 = new int[6];
        short[] sArr = new short[6];
        byte[] bArr5 = bArr2[0];
        byte[] bArr6 = bArr2[1];
        byte[] bArr7 = bArr2[2];
        byte[] bArr8 = bArr2[3];
        byte[] bArr9 = bArr2[4];
        byte[] bArr10 = bArr2[5];
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 4; i14 < i16; i16 = 4) {
            for (int i17 = s; i17 < i; i17++) {
                iArr2[i17] = s;
                int[] iArr3 = iArr[i17];
                for (int i18 = s; i18 < i4; i18++) {
                    iArr3[i18] = s;
                }
            }
            int i19 = s;
            i15 = i19;
            while (true) {
                int i20 = this.nMTF;
                if (i19 >= i20) {
                    break;
                }
                int iMin = Math.min(i19 + 49, i20 - 1);
                if (i == 6) {
                    int i21 = i19;
                    short s2 = s;
                    short s3 = s2;
                    short s4 = s3;
                    short s5 = s4;
                    short s6 = s5;
                    short s7 = s6;
                    while (i21 <= iMin) {
                        int i22 = this.szptr[i21];
                        int i23 = i19;
                        short s8 = (short) (s2 + (bArr5[i22] & 255));
                        byte[] bArr11 = bArr5;
                        short s9 = (short) (s3 + (bArr6[i22] & 255));
                        short s10 = (short) (s4 + (bArr7[i22] & 255));
                        short s11 = (short) (s5 + (bArr8[i22] & 255));
                        i21++;
                        s6 = (short) (s6 + (bArr9[i22] & 255));
                        s7 = (short) (s7 + (bArr10[i22] & 255));
                        s5 = s11;
                        bArr5 = bArr11;
                        s = 0;
                        s4 = s10;
                        s3 = s9;
                        s2 = s8;
                        i19 = i23;
                    }
                    bArr = bArr5;
                    i2 = i19;
                    sArr[s] = s2;
                    sArr[1] = s3;
                    sArr[2] = s4;
                    sArr[3] = s5;
                    sArr[4] = s6;
                    sArr[5] = s7;
                } else {
                    bArr = bArr5;
                    i2 = i19;
                    short s12 = s;
                    int i24 = s12;
                    while (i24 < i) {
                        sArr[i24] = s12;
                        i24++;
                        s12 = 0;
                    }
                    for (int i25 = i2; i25 <= iMin; i25++) {
                        int i26 = this.szptr[i25];
                        for (int i27 = 0; i27 < i; i27++) {
                            sArr[i27] = (short) (sArr[i27] + (bArr2[i27][i26] & 255));
                        }
                    }
                }
                int i28 = -1;
                short s13 = 999999999;
                for (int i29 = 0; i29 < i; i29++) {
                    short s14 = sArr[i29];
                    if (s14 < s13) {
                        i28 = i29;
                        s13 = s14;
                    }
                }
                iArr2[i28] = iArr2[i28] + 1;
                this.selector[i15] = (char) i28;
                i15++;
                int[] iArr4 = iArr[i28];
                for (int i30 = i2; i30 <= iMin; i30++) {
                    int i31 = this.szptr[i30];
                    iArr4[i31] = iArr4[i31] + 1;
                }
                i19 = iMin + 1;
                bArr5 = bArr;
                s = 0;
            }
            byte[] bArr12 = bArr5;
            for (int i32 = 0; i32 < i; i32++) {
                hbMakeCodeLengths(bArr2[i32], iArr[i32], i4, 20);
            }
            i14++;
            bArr5 = bArr12;
            s = 0;
        }
        if (i >= 8) {
            panic();
        }
        int i33 = i15;
        if (i33 >= 32768 || i33 > 18002) {
            panic();
        }
        char[] cArr = new char[6];
        for (int i34 = 0; i34 < i; i34++) {
            cArr[i34] = (char) i34;
        }
        for (int i35 = 0; i35 < i33; i35++) {
            char c = this.selector[i35];
            char c2 = cArr[0];
            int i36 = 0;
            while (c != c2) {
                i36++;
                char c3 = cArr[i36];
                cArr[i36] = c2;
                c2 = c3;
            }
            cArr[0] = c2;
            this.selectorMtf[i35] = (char) i36;
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 6, BZip2Constants.MAX_ALPHA_SIZE);
        for (int i37 = 0; i37 < i; i37++) {
            byte[] bArr13 = bArr2[i37];
            int i38 = 32;
            int i39 = 0;
            for (int i40 = 0; i40 < i4; i40++) {
                int i41 = bArr13[i40] & 255;
                if (i41 > i39) {
                    i39 = i41;
                }
                if (i41 < i38) {
                    i38 = i41;
                }
            }
            if (i39 > 20) {
                panic();
            }
            if (i38 < 1) {
                panic();
            }
            hbAssignCodes(iArr5[i37], bArr2[i37], i38, i39, i4);
        }
        boolean[] zArr = new boolean[16];
        for (int i42 = 0; i42 < 16; i42++) {
            zArr[i42] = false;
            int i43 = i42 * 16;
            for (int i44 = 0; i44 < 16; i44++) {
                if (this.inUse[i43 + i44]) {
                    zArr[i42] = true;
                    break;
                }
            }
        }
        for (int i45 = 0; i45 < 16; i45++) {
            bsW(1, zArr[i45] ? 1 : 0);
        }
        for (int i46 = 0; i46 < 16; i46++) {
            if (zArr[i46]) {
                int i47 = i46 * 16;
                for (int i48 = 0; i48 < 16; i48++) {
                    bsW(1, this.inUse[i47 + i48] ? 1 : 0);
                }
            }
        }
        bsW(3, i);
        bsW(15, i33);
        for (int i49 = 0; i49 < i33; i49++) {
            int i50 = this.selectorMtf[i49];
            while (i50 >= 24) {
                bsW(24, 16777215);
                i50 -= 24;
            }
            int i51 = i50 + 1;
            bsW(i51, (1 << i51) - 2);
        }
        for (int i52 = 0; i52 < i; i52++) {
            byte[] bArr14 = bArr2[i52];
            int i53 = bArr14[0] & 255;
            bsW(5, i53);
            for (int i54 = 0; i54 < i4; i54++) {
                int i55 = bArr14[i54] & 255;
                while (i53 < i55) {
                    bsW(2, 2);
                    i53++;
                }
                while (i53 > i55) {
                    bsW(2, 3);
                    i53--;
                }
                bsW(1, 0);
            }
        }
        int i56 = 0;
        int i57 = 0;
        while (true) {
            int i58 = this.nMTF;
            if (i56 >= i58) {
                break;
            }
            int iMin2 = Math.min(i56 + 49, i58 - 1);
            char c4 = this.selector[i57];
            byte[] bArr15 = bArr2[c4];
            int[] iArr6 = iArr5[c4];
            while (i56 <= iMin2) {
                int i59 = this.szptr[i56];
                bsW(bArr15[i59] & 255, iArr6[i59]);
                i56++;
            }
            i56 = iMin2 + 1;
            i57++;
        }
        if (i57 != i33) {
            panic();
        }
    }

    private void simpleSort(int i, int i2, int i3) {
        int i4 = (i2 - i) + 1;
        if (i4 < 2) {
            return;
        }
        int i5 = 0;
        while (this.incs[i5] < i4) {
            i5++;
        }
        while (true) {
            i5--;
            if (i5 < 0) {
                return;
            }
            int i6 = this.incs[i5];
            int i7 = i + i6;
            int i8 = i7;
            while (i8 <= i2) {
                int i9 = this.zptr[i8];
                int i10 = i8;
                while (true) {
                    int i11 = i10 - i6;
                    if (!fullGtU(this.zptr[i11] + i3, i9 + i3)) {
                        break;
                    }
                    int[] iArr = this.zptr;
                    iArr[i10] = iArr[i11];
                    if (i11 <= i7 - 1) {
                        i10 = i11;
                        break;
                    }
                    i10 = i11;
                }
                int[] iArr2 = this.zptr;
                iArr2[i10] = i9;
                int i12 = i8 + 1;
                if (i12 > i2) {
                    break;
                }
                int i13 = iArr2[i12];
                while (true) {
                    int i14 = i12 - i6;
                    if (!fullGtU(this.zptr[i14] + i3, i13 + i3)) {
                        break;
                    }
                    int[] iArr3 = this.zptr;
                    iArr3[i12] = iArr3[i14];
                    if (i14 <= i7 - 1) {
                        i12 = i14;
                        break;
                    }
                    i12 = i14;
                }
                int[] iArr4 = this.zptr;
                iArr4[i12] = i13;
                int i15 = i8 + 2;
                if (i15 > i2) {
                    break;
                }
                int i16 = iArr4[i15];
                while (true) {
                    int i17 = i15 - i6;
                    if (!fullGtU(this.zptr[i17] + i3, i16 + i3)) {
                        break;
                    }
                    int[] iArr5 = this.zptr;
                    iArr5[i15] = iArr5[i17];
                    if (i17 <= i7 - 1) {
                        i15 = i17;
                        break;
                    }
                    i15 = i17;
                }
                this.zptr[i15] = i16;
                i8 += 3;
                if (this.workDone > this.workLimit && this.firstAttempt) {
                    return;
                }
            }
        }
    }

    private void vswap(int i, int i2, int i3) {
        while (true) {
            i3--;
            if (i3 < 0) {
                return;
            }
            int[] iArr = this.zptr;
            int i4 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i4;
            i2++;
            i++;
        }
    }

    private void writeRun() throws IOException {
        int i;
        if (this.count > this.allowableBlockSize) {
            endBlock();
            initBlock();
        }
        this.inUse[this.currentByte] = true;
        int i2 = 0;
        while (true) {
            i = this.runLength;
            if (i2 >= i) {
                break;
            }
            this.mCrc.updateCRC(this.currentByte);
            i2++;
        }
        if (i == 1) {
            byte[] bArr = this.blockBytes;
            int i3 = this.count + 1;
            this.count = i3;
            bArr[i3] = (byte) this.currentByte;
            return;
        }
        if (i == 2) {
            byte[] bArr2 = this.blockBytes;
            int i4 = this.count;
            int i5 = i4 + 1;
            this.count = i5;
            int i6 = this.currentByte;
            bArr2[i5] = (byte) i6;
            int i7 = i4 + 2;
            this.count = i7;
            bArr2[i7] = (byte) i6;
            return;
        }
        if (i == 3) {
            byte[] bArr3 = this.blockBytes;
            int i8 = this.count;
            int i9 = i8 + 1;
            this.count = i9;
            int i10 = this.currentByte;
            bArr3[i9] = (byte) i10;
            int i11 = i8 + 2;
            this.count = i11;
            bArr3[i11] = (byte) i10;
            int i12 = i8 + 3;
            this.count = i12;
            bArr3[i12] = (byte) i10;
            return;
        }
        this.inUse[i - 4] = true;
        byte[] bArr4 = this.blockBytes;
        int i13 = this.count;
        int i14 = i13 + 1;
        this.count = i14;
        int i15 = this.currentByte;
        bArr4[i14] = (byte) i15;
        int i16 = i13 + 2;
        this.count = i16;
        bArr4[i16] = (byte) i15;
        int i17 = i13 + 3;
        this.count = i17;
        bArr4[i17] = (byte) i15;
        int i18 = i13 + 4;
        this.count = i18;
        bArr4[i18] = (byte) i15;
        int i19 = i13 + 5;
        this.count = i19;
        bArr4[i19] = (byte) (i - 4);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        finish();
        this.closed = true;
        super.close();
        this.bsStream.close();
    }

    protected void finalize() throws Throwable {
        close();
        super.finalize();
    }

    public void finish() throws IOException {
        if (this.finished) {
            return;
        }
        if (this.runLength > 0) {
            writeRun();
        }
        this.currentByte = -1;
        if (this.count > 0) {
            endBlock();
        }
        endCompression();
        this.finished = true;
        flush();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        super.flush();
        this.bsStream.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        int i2;
        int i3 = i & 255;
        int i4 = this.currentByte;
        if (i4 == i3) {
            int i5 = this.runLength + 1;
            this.runLength = i5;
            if (i5 <= 254) {
                return;
            }
            writeRun();
            this.currentByte = -1;
            i2 = 0;
        } else {
            if (i4 != -1) {
                writeRun();
                this.runLength = 1;
                this.currentByte = i3;
                return;
            }
            this.currentByte = i3;
            i2 = this.runLength + 1;
        }
        this.runLength = i2;
    }
}
