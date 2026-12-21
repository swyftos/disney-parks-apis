package org.bouncycastle.apache.bzip2;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Array;
import org.bouncycastle.bcpg.PublicKeyAlgorithmTags;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class CBZip2OutputStream extends OutputStream implements BZip2Constants {
    protected static final int CLEARMASK = -2097153;
    protected static final int DEPTH_THRESH = 10;
    protected static final int GREATER_ICOST = 15;
    protected static final int LESSER_ICOST = 0;
    protected static final int QSORT_STACK_SIZE = 1000;
    protected static final int SETMASK = 2097152;
    protected static final int SMALL_THRESH = 20;
    private int allowableBlockSize;
    private char[] block;
    private int blockCRC;
    boolean blockRandomised;
    int blockSize100k;
    int bsBuff;
    int bsLive;
    private OutputStream bsStream;
    int bytesOut;
    boolean closed;
    private int combinedCRC;
    private int currentChar;
    private boolean finished;
    private boolean firstAttempt;
    private int[] ftab;
    private boolean[] inUse;
    private int[] incs;
    int last;
    CRC mCrc;
    private int[] mtfFreq;
    private int nBlocksRandomised;
    private int nInUse;
    private int nMTF;
    int origPtr;
    private int[] quadrant;
    private int runLength;
    private char[] selector;
    private char[] selectorMtf;
    private char[] seqToUnseq;
    private short[] szptr;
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
        this.currentChar = -1;
        this.runLength = 0;
        this.closed = false;
        this.incs = new int[]{1, 4, 13, 40, 121, 364, 1093, 3280, 9841, 29524, 88573, 265720, 797161, 2391484};
        this.block = null;
        this.quadrant = null;
        this.zptr = null;
        this.ftab = null;
        outputStream.write(66);
        outputStream.write(90);
        bsSetStream(outputStream);
        this.workFactor = 50;
        i = i > 9 ? 9 : i;
        this.blockSize100k = i < 1 ? 1 : i;
        allocateCompressStructures();
        initialize();
        initBlock();
    }

    private void allocateCompressStructures() {
        int i = this.blockSize100k;
        int i2 = BZip2Constants.baseBlockSize * i;
        this.block = new char[i2 + 21];
        this.quadrant = new int[i2 + 20];
        this.zptr = new int[i2];
        this.ftab = new int[65537];
        this.szptr = new short[i * 200000];
    }

    private void bsFinishedWithStream() throws IOException {
        while (this.bsLive > 0) {
            this.bsStream.write(this.bsBuff >> 24);
            this.bsBuff <<= 8;
            this.bsLive -= 8;
            this.bytesOut++;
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
        this.bytesOut = 0;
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
                this.bytesOut++;
            }
        }
    }

    private void doReversibleTransformation() {
        this.workLimit = this.workFactor * this.last;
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
        for (int i = 0; i <= this.last; i++) {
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
        if (this.blockRandomised) {
            bsW(1, 1);
            this.nBlocksRandomised++;
        } else {
            bsW(1, 0);
        }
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
        char[] cArr = this.block;
        char c = cArr[i + 1];
        char c2 = cArr[i2 + 1];
        if (c != c2) {
            return c > c2;
        }
        char c3 = cArr[i + 2];
        char c4 = cArr[i2 + 2];
        if (c3 != c4) {
            return c3 > c4;
        }
        char c5 = cArr[i + 3];
        char c6 = cArr[i2 + 3];
        if (c5 != c6) {
            return c5 > c6;
        }
        char c7 = cArr[i + 4];
        char c8 = cArr[i2 + 4];
        if (c7 != c8) {
            return c7 > c8;
        }
        char c9 = cArr[i + 5];
        char c10 = cArr[i2 + 5];
        if (c9 != c10) {
            return c9 > c10;
        }
        int i3 = i + 6;
        char c11 = cArr[i3];
        int i4 = i2 + 6;
        char c12 = cArr[i4];
        if (c11 != c12) {
            return c11 > c12;
        }
        int i5 = this.last + 1;
        do {
            char[] cArr2 = this.block;
            int i6 = i3 + 1;
            char c13 = cArr2[i6];
            int i7 = i4 + 1;
            char c14 = cArr2[i7];
            if (c13 != c14) {
                return c13 > c14;
            }
            int[] iArr = this.quadrant;
            int i8 = iArr[i3];
            int i9 = iArr[i4];
            if (i8 != i9) {
                return i8 > i9;
            }
            int i10 = i3 + 2;
            char c15 = cArr2[i10];
            int i11 = i4 + 2;
            char c16 = cArr2[i11];
            if (c15 != c16) {
                return c15 > c16;
            }
            int i12 = iArr[i6];
            int i13 = iArr[i7];
            if (i12 != i13) {
                return i12 > i13;
            }
            int i14 = i3 + 3;
            char c17 = cArr2[i14];
            int i15 = i4 + 3;
            char c18 = cArr2[i15];
            if (c17 != c18) {
                return c17 > c18;
            }
            int i16 = iArr[i10];
            int i17 = iArr[i11];
            if (i16 != i17) {
                return i16 > i17;
            }
            i3 += 4;
            char c19 = cArr2[i3];
            i4 += 4;
            char c20 = cArr2[i4];
            if (c19 != c20) {
                return c19 > c20;
            }
            int i18 = iArr[i14];
            int i19 = iArr[i15];
            if (i18 != i19) {
                return i18 > i19;
            }
            int i20 = this.last;
            if (i3 > i20) {
                i3 = (i3 - i20) - 1;
            }
            if (i4 > i20) {
                i4 = (i4 - i20) - 1;
            }
            i5 -= 4;
            this.workDone++;
        } while (i5 >= 0);
        return false;
    }

    private void generateMTFValues() {
        char[] cArr = new char[256];
        makeMaps();
        int i = this.nInUse + 1;
        for (int i2 = 0; i2 <= i; i2++) {
            this.mtfFreq[i2] = 0;
        }
        for (int i3 = 0; i3 < this.nInUse; i3++) {
            cArr[i3] = (char) i3;
        }
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 <= this.last; i6++) {
            char c = this.unseqToSeq[this.block[this.zptr[i6]]];
            char c2 = cArr[0];
            int i7 = 0;
            while (c != c2) {
                i7++;
                char c3 = cArr[i7];
                cArr[i7] = c2;
                c2 = c3;
            }
            cArr[0] = c2;
            if (i7 == 0) {
                i4++;
            } else {
                if (i4 > 0) {
                    int i8 = i4 - 1;
                    while (true) {
                        int i9 = i8 % 2;
                        if (i9 == 0) {
                            this.szptr[i5] = 0;
                            i5++;
                            int[] iArr = this.mtfFreq;
                            iArr[0] = iArr[0] + 1;
                        } else if (i9 == 1) {
                            this.szptr[i5] = 1;
                            i5++;
                            int[] iArr2 = this.mtfFreq;
                            iArr2[1] = iArr2[1] + 1;
                        }
                        if (i8 < 2) {
                            break;
                        } else {
                            i8 = (i8 - 2) / 2;
                        }
                    }
                    i4 = 0;
                }
                int i10 = i7 + 1;
                this.szptr[i5] = (short) i10;
                i5++;
                int[] iArr3 = this.mtfFreq;
                iArr3[i10] = iArr3[i10] + 1;
            }
        }
        if (i4 > 0) {
            int i11 = i4 - 1;
            while (true) {
                int i12 = i11 % 2;
                if (i12 == 0) {
                    this.szptr[i5] = 0;
                    i5++;
                    int[] iArr4 = this.mtfFreq;
                    iArr4[0] = iArr4[0] + 1;
                } else if (i12 == 1) {
                    this.szptr[i5] = 1;
                    i5++;
                    int[] iArr5 = this.mtfFreq;
                    iArr5[1] = iArr5[1] + 1;
                }
                if (i11 < 2) {
                    break;
                } else {
                    i11 = (i11 - 2) / 2;
                }
            }
        }
        this.szptr[i5] = (short) i;
        int[] iArr6 = this.mtfFreq;
        iArr6[i] = iArr6[i] + 1;
        this.nMTF = i5 + 1;
    }

    private void hbAssignCodes(int[] iArr, char[] cArr, int i, int i2, int i3) {
        int i4 = 0;
        while (i <= i2) {
            for (int i5 = 0; i5 < i3; i5++) {
                if (cArr[i5] == i) {
                    iArr[i5] = i4;
                    i4++;
                }
            }
            i4 <<= 1;
            i++;
        }
    }

    protected static void hbMakeCodeLengths(char[] cArr, int[] iArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 260;
        int[] iArr2 = new int[260];
        int[] iArr3 = new int[516];
        int[] iArr4 = new int[516];
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i3 = 1;
            if (i9 >= i) {
                break;
            }
            int i10 = i9 + 1;
            int i11 = iArr[i9];
            if (i11 != 0) {
                i3 = i11;
            }
            iArr3[i10] = i3 << 8;
            i9 = i10;
        }
        while (true) {
            iArr2[i8] = i8;
            iArr3[i8] = i8;
            iArr4[i8] = -2;
            int i12 = i8;
            int i13 = i3;
            while (true) {
                i4 = -1;
                if (i13 > i) {
                    break;
                }
                iArr4[i13] = -1;
                i12++;
                iArr2[i12] = i13;
                int i14 = i12;
                while (true) {
                    int i15 = iArr3[i13];
                    int i16 = i14 >> 1;
                    int i17 = iArr2[i16];
                    if (i15 < iArr3[i17]) {
                        iArr2[i14] = i17;
                        i14 = i16;
                    }
                }
                iArr2[i14] = i13;
                i13++;
            }
            if (i12 >= i7) {
                panic();
            }
            int i18 = i;
            while (i12 > i3) {
                int i19 = iArr2[i3];
                int i20 = iArr2[i12];
                iArr2[i3] = i20;
                int i21 = i12 - 1;
                int i22 = i3;
                while (true) {
                    int i23 = i22 << 1;
                    if (i23 > i21) {
                        i5 = i3;
                        break;
                    }
                    if (i23 < i21) {
                        int i24 = i23 + 1;
                        if (iArr3[iArr2[i24]] < iArr3[iArr2[i23]]) {
                            i23 = i24;
                        }
                    }
                    int i25 = iArr3[i20];
                    int i26 = iArr2[i23];
                    i5 = i3;
                    if (i25 < iArr3[i26]) {
                        break;
                    }
                    iArr2[i22] = i26;
                    i22 = i23;
                    i3 = i5;
                }
                iArr2[i22] = i20;
                int i27 = iArr2[i5];
                int i28 = iArr2[i21];
                iArr2[i5] = i28;
                int i29 = i12 - 2;
                int i30 = i5;
                while (true) {
                    int i31 = i30 << 1;
                    if (i31 > i29) {
                        i6 = i4;
                        break;
                    }
                    if (i31 < i29) {
                        int i32 = i31 + 1;
                        i6 = i4;
                        if (iArr3[iArr2[i32]] < iArr3[iArr2[i31]]) {
                            i31 = i32;
                        }
                    } else {
                        i6 = i4;
                    }
                    int i33 = iArr3[i28];
                    int i34 = iArr2[i31];
                    if (i33 < iArr3[i34]) {
                        break;
                    }
                    iArr2[i30] = i34;
                    i4 = i6;
                    i30 = i31;
                }
                iArr2[i30] = i28;
                i18++;
                iArr4[i27] = i18;
                iArr4[i19] = i18;
                int i35 = iArr3[i19];
                int i36 = iArr3[i27];
                iArr3[i18] = (((i35 & 255) > (i36 & 255) ? i35 & 255 : i36 & 255) + 1) | ((i35 & (-256)) + (i36 & (-256)));
                iArr4[i18] = i6;
                i12--;
                iArr2[i12] = i18;
                int i37 = i12;
                while (true) {
                    int i38 = iArr3[i18];
                    int i39 = i37 >> 1;
                    int i40 = iArr2[i39];
                    if (i38 < iArr3[i40]) {
                        iArr2[i37] = i40;
                        i37 = i39;
                    }
                }
                iArr2[i37] = i18;
                i4 = i6;
                i3 = i5;
            }
            int i41 = i3;
            if (i18 >= 516) {
                panic();
            }
            int i42 = 0;
            for (int i43 = i41; i43 <= i; i43++) {
                int i44 = i43;
                int i45 = 0;
                while (true) {
                    i44 = iArr4[i44];
                    if (i44 < 0) {
                        break;
                    } else {
                        i45++;
                    }
                }
                cArr[i43 - 1] = (char) i45;
                if (i45 > i2) {
                    i42 = i41;
                }
            }
            if (i42 == 0) {
                return;
            }
            for (int i46 = i41; i46 < i; i46++) {
                iArr3[i46] = (((iArr3[i46] >> 8) / 2) + 1) << 8;
            }
            i3 = i41;
            i7 = 260;
            i8 = 0;
        }
    }

    private void initBlock() {
        this.mCrc.initialiseCRC();
        this.last = -1;
        for (int i = 0; i < 256; i++) {
            this.inUse[i] = false;
        }
        this.allowableBlockSize = (this.blockSize100k * BZip2Constants.baseBlockSize) - 20;
    }

    private void initialize() throws IOException {
        this.bytesOut = 0;
        this.nBlocksRandomised = 0;
        bsPutUChar(PublicKeyAlgorithmTags.EXPERIMENTAL_5);
        bsPutUChar(this.blockSize100k + 48);
        this.combinedCRC = 0;
    }

    private void mainSort() {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int[] iArr = new int[256];
        int[] iArr2 = new int[256];
        boolean[] zArr = new boolean[256];
        int i6 = 0;
        while (true) {
            i = 2;
            i2 = 20;
            z = true;
            if (i6 >= 20) {
                break;
            }
            char[] cArr = this.block;
            int i7 = this.last;
            cArr[i7 + i6 + 2] = cArr[(i6 % (i7 + 1)) + 1];
            i6++;
        }
        int i8 = 0;
        while (true) {
            i3 = this.last;
            if (i8 > i3 + 20) {
                break;
            }
            this.quadrant[i8] = 0;
            i8++;
        }
        char[] cArr2 = this.block;
        cArr2[0] = cArr2[i3 + 1];
        if (i3 >= 4000) {
            for (int i9 = 0; i9 <= 255; i9++) {
                zArr[i9] = false;
            }
            for (int i10 = 0; i10 <= 65536; i10++) {
                this.ftab[i10] = 0;
            }
            char c = this.block[0];
            int i11 = 0;
            while (i11 <= this.last) {
                i11++;
                char c2 = this.block[i11];
                int[] iArr3 = this.ftab;
                int i12 = (c << '\b') + c2;
                iArr3[i12] = iArr3[i12] + 1;
                c = c2;
            }
            for (int i13 = 1; i13 <= 65536; i13++) {
                int[] iArr4 = this.ftab;
                iArr4[i13] = iArr4[i13] + iArr4[i13 - 1];
            }
            char c3 = this.block[1];
            int i14 = 0;
            while (true) {
                i4 = this.last;
                if (i14 >= i4) {
                    break;
                }
                char c4 = this.block[i14 + 2];
                int i15 = (c3 << '\b') + c4;
                int[] iArr5 = this.ftab;
                int i16 = iArr5[i15] - 1;
                iArr5[i15] = i16;
                this.zptr[i16] = i14;
                i14++;
                c3 = c4;
            }
            char[] cArr3 = this.block;
            int i17 = (cArr3[i4 + 1] << '\b') + cArr3[1];
            int[] iArr6 = this.ftab;
            int i18 = iArr6[i17] - 1;
            iArr6[i17] = i18;
            this.zptr[i18] = i4;
            for (int i19 = 0; i19 <= 255; i19++) {
                iArr[i19] = i19;
            }
            int i20 = 1;
            do {
                i20 = (i20 * 3) + 1;
            } while (i20 <= 256);
            do {
                i20 /= 3;
                for (int i21 = i20; i21 <= 255; i21++) {
                    int i22 = iArr[i21];
                    int i23 = i21;
                    do {
                        int[] iArr7 = this.ftab;
                        i5 = i23 - i20;
                        int i24 = iArr[i5];
                        if (iArr7[(i24 + 1) << 8] - iArr7[i24 << 8] <= iArr7[(i22 + 1) << 8] - iArr7[i22 << 8]) {
                            break;
                        }
                        iArr[i23] = i24;
                        i23 = i5;
                    } while (i5 > i20 - 1);
                    iArr[i23] = i22;
                }
            } while (i20 != 1);
            int i25 = 0;
            while (i25 <= 255) {
                int i26 = iArr[i25];
                int i27 = 0;
                while (i27 <= 255) {
                    int i28 = (i26 << 8) + i27;
                    int[] iArr8 = this.ftab;
                    int i29 = iArr8[i28];
                    boolean z2 = z;
                    if ((i29 & 2097152) != 2097152) {
                        int i30 = i29 & CLEARMASK;
                        int i31 = (CLEARMASK & iArr8[i28 + 1]) - 1;
                        if (i31 > i30) {
                            qSort3(i30, i31, i);
                            if (this.workDone > this.workLimit && this.firstAttempt) {
                                return;
                            }
                        }
                        int[] iArr9 = this.ftab;
                        iArr9[i28] = 2097152 | iArr9[i28];
                    }
                    i27++;
                    z = z2;
                }
                boolean z3 = z;
                zArr[i26] = z3;
                if (i25 < 255) {
                    int[] iArr10 = this.ftab;
                    int i32 = iArr10[i26 << 8] & CLEARMASK;
                    int i33 = (iArr10[(i26 + 1) << 8] & CLEARMASK) - i32;
                    int i34 = 0;
                    while ((i33 >> i34) > 65534) {
                        i34++;
                    }
                    int i35 = 0;
                    while (i35 < i33) {
                        int i36 = this.zptr[i32 + i35];
                        int i37 = i35 >> i34;
                        int[] iArr11 = this.quadrant;
                        iArr11[i36] = i37;
                        if (i36 < i2) {
                            iArr11[i36 + this.last + 1] = i37;
                        }
                        i35++;
                        i2 = 20;
                    }
                    if (((i33 - 1) >> i34) > 65535) {
                        panic();
                    }
                }
                for (int i38 = 0; i38 <= 255; i38++) {
                    iArr2[i38] = this.ftab[(i38 << 8) + i26] & CLEARMASK;
                }
                for (int i39 = this.ftab[i26 << 8] & CLEARMASK; i39 < (this.ftab[(i26 + 1) << 8] & CLEARMASK); i39++) {
                    char[] cArr4 = this.block;
                    int[] iArr12 = this.zptr;
                    int i40 = iArr12[i39];
                    char c5 = cArr4[i40];
                    if (!zArr[c5]) {
                        iArr12[iArr2[c5]] = i40 == 0 ? this.last : i40 - 1;
                        iArr2[c5] = iArr2[c5] + 1;
                    }
                }
                for (int i41 = 0; i41 <= 255; i41++) {
                    int[] iArr13 = this.ftab;
                    int i42 = (i41 << 8) + i26;
                    iArr13[i42] = iArr13[i42] | 2097152;
                }
                i25++;
                z = z3;
                i = 2;
                i2 = 20;
            }
            return;
        }
        int i43 = 0;
        while (true) {
            int i44 = this.last;
            if (i43 > i44) {
                this.firstAttempt = false;
                this.workLimit = 0;
                this.workDone = 0;
                simpleSort(0, i44, 0);
                return;
            }
            this.zptr[i43] = i43;
            i43++;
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

    private char med3(char c, char c2, char c3) {
        if (c <= c2) {
            c2 = c;
            c = c2;
        }
        if (c <= c3) {
            c3 = c;
        }
        return c2 > c3 ? c2 : c3;
    }

    private void moveToFrontCodeAndSend() throws IOException {
        bsPutIntVS(24, this.origPtr);
        generateMTFValues();
        sendMTFValues();
    }

    private static void panic() {
        System.out.println("panic");
    }

    private void qSort3(int i, int i2, int i3) {
        StackElem[] stackElemArr = new StackElem[QSORT_STACK_SIZE];
        for (int i4 = 0; i4 < QSORT_STACK_SIZE; i4++) {
            stackElemArr[i4] = new StackElem();
        }
        StackElem stackElem = stackElemArr[0];
        stackElem.ll = i;
        stackElem.hh = i2;
        stackElem.dd = i3;
        int i5 = 1;
        while (i5 > 0) {
            if (i5 >= QSORT_STACK_SIZE) {
                panic();
            }
            int i6 = i5 - 1;
            StackElem stackElem2 = stackElemArr[i6];
            int i7 = stackElem2.ll;
            int i8 = stackElem2.hh;
            int i9 = stackElem2.dd;
            if (i8 - i7 < 20 || i9 > 10) {
                simpleSort(i7, i8, i9);
                if (this.workDone > this.workLimit && this.firstAttempt) {
                    return;
                } else {
                    i5 = i6;
                }
            } else {
                char[] cArr = this.block;
                int[] iArr = this.zptr;
                char cMed3 = med3(cArr[iArr[i7] + i9 + 1], cArr[iArr[i8] + i9 + 1], cArr[iArr[(i7 + i8) >> 1] + i9 + 1]);
                int i10 = i7;
                int i11 = i10;
                int i12 = i8;
                int i13 = i12;
                while (true) {
                    if (i10 <= i12) {
                        char[] cArr2 = this.block;
                        int[] iArr2 = this.zptr;
                        int i14 = iArr2[i10];
                        int i15 = cArr2[(i14 + i9) + 1] - cMed3;
                        if (i15 == 0) {
                            iArr2[i10] = iArr2[i11];
                            iArr2[i11] = i14;
                            i11++;
                        } else if (i15 > 0) {
                        }
                        i10++;
                    }
                    while (i10 <= i12) {
                        char[] cArr3 = this.block;
                        int[] iArr3 = this.zptr;
                        int i16 = iArr3[i12];
                        int i17 = cArr3[(i16 + i9) + 1] - cMed3;
                        if (i17 != 0) {
                            if (i17 < 0) {
                                break;
                            }
                        } else {
                            iArr3[i12] = iArr3[i13];
                            iArr3[i13] = i16;
                            i13--;
                        }
                        i12--;
                    }
                    if (i10 > i12) {
                        break;
                    }
                    int[] iArr4 = this.zptr;
                    int i18 = iArr4[i10];
                    iArr4[i10] = iArr4[i12];
                    iArr4[i12] = i18;
                    i10++;
                    i12--;
                }
                if (i13 < i11) {
                    StackElem stackElem3 = stackElemArr[i6];
                    stackElem3.ll = i7;
                    stackElem3.hh = i8;
                    stackElem3.dd = i9 + 1;
                } else {
                    int i19 = i11 - i7;
                    int i20 = i10 - i11;
                    if (i19 >= i20) {
                        i19 = i20;
                    }
                    vswap(i7, i10 - i19, i19);
                    int i21 = i8 - i13;
                    int i22 = i13 - i12;
                    if (i21 >= i22) {
                        i21 = i22;
                    }
                    vswap(i10, (i8 - i21) + 1, i21);
                    int i23 = (i10 + i7) - i11;
                    int i24 = i8 - i22;
                    StackElem stackElem4 = stackElemArr[i6];
                    stackElem4.ll = i7;
                    stackElem4.hh = i23 - 1;
                    stackElem4.dd = i9;
                    StackElem stackElem5 = stackElemArr[i5];
                    stackElem5.ll = i23;
                    stackElem5.hh = i24;
                    stackElem5.dd = i9 + 1;
                    StackElem stackElem6 = stackElemArr[i5 + 1];
                    stackElem6.ll = i24 + 1;
                    stackElem6.hh = i8;
                    stackElem6.dd = i9;
                    i5 += 2;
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
        while (i2 <= this.last) {
            if (i3 == 0) {
                i3 = (char) BZip2Constants.rNums[i4];
                i4++;
                if (i4 == 512) {
                    i4 = 0;
                }
            }
            i3--;
            char[] cArr = this.block;
            i2++;
            char c = (char) (cArr[i2] ^ (i3 == 1 ? (char) 1 : (char) 0));
            cArr[i2] = c;
            char c2 = (char) (c & 255);
            cArr[i2] = c2;
            this.inUse[c2] = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10, types: [int] */
    /* JADX WARN: Type inference failed for: r14v11, types: [int] */
    /* JADX WARN: Type inference failed for: r14v12, types: [int] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v32 */
    private void sendMTFValues() throws IOException {
        char c;
        int i;
        int i2;
        int i3;
        int[][] iArr;
        int i4;
        char c2;
        int i5 = 2;
        char c3 = 1;
        ?? r8 = 0;
        int i6 = 6;
        char[][] cArr = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 6, BZip2Constants.MAX_ALPHA_SIZE);
        int i7 = this.nInUse;
        int i8 = i7 + 2;
        int i9 = 0;
        while (true) {
            c = 15;
            if (i9 >= 6) {
                break;
            }
            for (int i10 = 0; i10 < i8; i10++) {
                cArr[i9][i10] = 15;
            }
            i9++;
        }
        if (this.nMTF <= 0) {
            panic();
        }
        int i11 = this.nMTF;
        char c4 = 4;
        if (i11 < 200) {
            i = 2;
        } else if (i11 < 600) {
            i = 3;
        } else if (i11 < 1200) {
            i = 4;
        } else {
            i = i11 < 2400 ? 5 : 6;
        }
        int i12 = 0;
        int i13 = i;
        while (i13 > 0) {
            int i14 = i11 / i13;
            ?? r14 = r8;
            char c5 = c;
            int i15 = i12 - 1;
            while (true) {
                c2 = r8;
                if (r14 >= i14 || i15 >= i7 + 1) {
                    break;
                }
                i15++;
                r14 += this.mtfFreq[i15];
                r8 = c2;
            }
            if (i15 > i12 && i13 != i && i13 != 1 && (i - i13) % 2 == 1) {
                r14 -= this.mtfFreq[i15];
                i15--;
            }
            for (int i16 = c2; i16 < i8; i16++) {
                if (i16 < i12 || i16 > i15) {
                    cArr[i13 - 1][i16] = c5;
                } else {
                    cArr[i13 - 1][i16] = c2;
                }
            }
            i13--;
            i12 = i15 + 1;
            i11 -= r14;
            c = c5;
            r8 = c2;
        }
        boolean z = r8;
        char c6 = c;
        int i17 = 5;
        int[] iArr2 = new int[2];
        iArr2[1] = 258;
        iArr2[z ? 1 : 0] = 6;
        Class cls = Integer.TYPE;
        int[][] iArr3 = (int[][]) Array.newInstance((Class<?>) cls, iArr2);
        int[] iArr4 = new int[6];
        short[] sArr = new short[6];
        int i18 = z ? 1 : 0;
        int i19 = i18;
        while (true) {
            int i20 = 20;
            if (i18 >= c4) {
                break;
            }
            for (int i21 = z ? 1 : 0; i21 < i; i21++) {
                iArr4[i21] = z ? 1 : 0;
            }
            for (int i22 = z ? 1 : 0; i22 < i; i22++) {
                for (int i23 = z ? 1 : 0; i23 < i8; i23++) {
                    iArr3[i22][i23] = z ? 1 : 0;
                }
            }
            char c7 = c4;
            i19 = z ? 1 : 0;
            int i24 = i19;
            while (true) {
                int i25 = this.nMTF;
                if (i24 >= i25) {
                    break;
                }
                char c8 = c3;
                int i26 = i24 + 49;
                if (i26 >= i25) {
                    i26 = i25 - 1;
                }
                for (int i27 = z ? 1 : 0; i27 < i; i27++) {
                    sArr[i27] = z ? (short) 1 : (short) 0;
                }
                if (i == i6) {
                    int i28 = i24;
                    short s = z ? 1 : 0;
                    short s2 = s;
                    short s3 = s2;
                    short s4 = s3;
                    short s5 = s4;
                    short s6 = s5;
                    while (i28 <= i26) {
                        int i29 = i5;
                        short s7 = this.szptr[i28];
                        s = (short) (s + cArr[z ? 1 : 0][s7]);
                        short s8 = (short) (s2 + cArr[c8][s7]);
                        s3 = (short) (s3 + cArr[i29][s7]);
                        s4 = (short) (s4 + cArr[3][s7]);
                        i28++;
                        s5 = (short) (s5 + cArr[c7][s7]);
                        s2 = s8;
                        s6 = (short) (s6 + cArr[5][s7]);
                        i5 = i29;
                        iArr3 = iArr3;
                    }
                    iArr = iArr3;
                    i4 = i5;
                    sArr[z ? 1 : 0] = s;
                    sArr[c8] = s2;
                    sArr[i4] = s3;
                    sArr[3] = s4;
                    sArr[c7] = s5;
                    sArr[5] = s6;
                } else {
                    iArr = iArr3;
                    i4 = i5;
                    for (int i30 = i24; i30 <= i26; i30++) {
                        short s9 = this.szptr[i30];
                        for (int i31 = z ? 1 : 0; i31 < i; i31++) {
                            sArr[i31] = (short) (sArr[i31] + cArr[i31][s9]);
                        }
                    }
                }
                int i32 = -1;
                short s10 = 999999999;
                for (int i33 = z ? 1 : 0; i33 < i; i33++) {
                    short s11 = sArr[i33];
                    if (s11 < s10) {
                        i32 = i33;
                        s10 = s11;
                    }
                }
                iArr4[i32 == true ? 1 : 0] = iArr4[i32 == true ? 1 : 0] + 1;
                this.selector[i19 == true ? 1 : 0] = i32 == true ? (char) 1 : (char) 0;
                i19 = (i19 == true ? 1 : 0) + 1;
                while (i24 <= i26) {
                    int[] iArr5 = iArr[i32 == true ? 1 : 0];
                    short s12 = this.szptr[i24];
                    iArr5[s12] = iArr5[s12] + 1;
                    i24++;
                }
                i24 = i26 + 1;
                c3 = c8;
                i5 = i4;
                iArr3 = iArr;
                i6 = 6;
                i20 = 20;
            }
            int i34 = z ? 1 : 0;
            while (i34 < i) {
                hbMakeCodeLengths(cArr[i34], iArr3[i34], i8, i20);
                i34++;
                c3 = c3;
            }
            i18++;
            c4 = c7;
        }
        int i35 = i5;
        char c9 = c3;
        if (i >= 8) {
            panic();
        }
        if (i19 >= 32768 || i19 > 18002) {
            panic();
        }
        char[] cArr2 = new char[6];
        for (int i36 = z ? 1 : 0; i36 < i; i36++) {
            cArr2[i36] = (char) i36;
        }
        for (int i37 = z ? 1 : 0; i37 < i19; i37++) {
            char c10 = this.selector[i37];
            char c11 = cArr2[z ? 1 : 0];
            int i38 = z ? 1 : 0;
            while (c10 != c11) {
                i38++;
                char c12 = cArr2[i38];
                cArr2[i38] = c11;
                c11 = c12;
            }
            cArr2[z ? 1 : 0] = c11;
            this.selectorMtf[i37] = (char) i38;
        }
        int[] iArr6 = new int[i35];
        iArr6[c9] = 258;
        iArr6[z ? 1 : 0] = 6;
        int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) cls, iArr6);
        int i39 = z ? 1 : 0;
        while (i39 < i) {
            char c13 = ' ';
            int i40 = z ? 1 : 0;
            int i41 = i40;
            while (i40 < i8) {
                char c14 = cArr[i39][i40];
                if (c14 > i41) {
                    i3 = i41;
                    i3 = c14;
                }
                if (c14 < c13) {
                    c13 = c14;
                }
                i40++;
                i41 = i3;
            }
            if (i41 > 20) {
                panic();
            }
            if (c13 < c9) {
                panic();
            }
            hbAssignCodes(iArr7[i39], cArr[i39], c13 == true ? 1 : 0, i41 == true ? 1 : 0, i8);
            i39++;
            c9 = 1;
        }
        boolean[] zArr = new boolean[16];
        for (int i42 = z ? 1 : 0; i42 < 16; i42++) {
            zArr[i42] = z;
            for (int i43 = z ? 1 : 0; i43 < 16; i43++) {
                if (this.inUse[(i42 * 16) + i43]) {
                    zArr[i42] = true;
                }
            }
        }
        int i44 = z ? 1 : 0;
        while (i44 < 16) {
            if (zArr[i44]) {
                bsW(1, 1);
            } else {
                bsW(1, z ? 1 : 0);
            }
            i44++;
            z = false;
        }
        for (int i45 = 0; i45 < 16; i45++) {
            if (zArr[i45]) {
                for (int i46 = 0; i46 < 16; i46++) {
                    if (this.inUse[(i45 * 16) + i46]) {
                        bsW(1, 1);
                    } else {
                        bsW(1, 0);
                    }
                }
            }
        }
        bsW(3, i);
        bsW(c6, i19);
        for (int i47 = 0; i47 < i19; i47++) {
            for (int i48 = 0; i48 < this.selectorMtf[i47]; i48++) {
                bsW(1, 1);
            }
            bsW(1, 0);
        }
        int i49 = 0;
        int i50 = 0;
        while (i50 < i) {
            char c15 = cArr[i50][i49];
            int i51 = i17;
            bsW(i51, c15);
            int i52 = 0;
            while (i52 < i8) {
                while (true) {
                    i2 = c15;
                    if (i2 >= cArr[i50][i52]) {
                        break;
                    }
                    bsW(2, 2);
                    i2++;
                }
                int i53 = i2;
                while (i53 > cArr[i50][i52]) {
                    bsW(2, 3);
                    i53--;
                }
                bsW(1, 0);
                i52++;
                i2 = i53;
            }
            i2 = c15;
            i50++;
            i17 = i51;
            i49 = 0;
        }
        int i54 = i49;
        int i55 = i54;
        while (true) {
            int i56 = this.nMTF;
            if (i55 >= i56) {
                break;
            }
            int i57 = i55 + 49;
            if (i57 >= i56) {
                i57 = i56 - 1;
            }
            while (i55 <= i57) {
                char c16 = this.selector[i54];
                char[] cArr3 = cArr[c16];
                short s13 = this.szptr[i55];
                bsW(cArr3[s13], iArr7[c16][s13]);
                i55++;
            }
            i55 = i57 + 1;
            i54++;
        }
        if (i54 != i19) {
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
        while (i3 > 0) {
            int[] iArr = this.zptr;
            int i4 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i4;
            i++;
            i2++;
            i3--;
        }
    }

    private void writeRun() throws IOException {
        int i;
        if (this.last >= this.allowableBlockSize) {
            endBlock();
            initBlock();
            writeRun();
            return;
        }
        this.inUse[this.currentChar] = true;
        int i2 = 0;
        while (true) {
            i = this.runLength;
            if (i2 >= i) {
                break;
            }
            this.mCrc.updateCRC((char) this.currentChar);
            i2++;
        }
        if (i == 1) {
            int i3 = this.last;
            this.last = i3 + 1;
            this.block[i3 + 2] = (char) this.currentChar;
            return;
        }
        if (i == 2) {
            int i4 = this.last;
            this.last = i4 + 1;
            char[] cArr = this.block;
            int i5 = this.currentChar;
            cArr[i4 + 2] = (char) i5;
            this.last = i4 + 2;
            cArr[i4 + 3] = (char) i5;
            return;
        }
        if (i == 3) {
            int i6 = this.last;
            this.last = i6 + 1;
            char[] cArr2 = this.block;
            int i7 = this.currentChar;
            cArr2[i6 + 2] = (char) i7;
            this.last = i6 + 2;
            cArr2[i6 + 3] = (char) i7;
            this.last = i6 + 3;
            cArr2[i6 + 4] = (char) i7;
            return;
        }
        this.inUse[i - 4] = true;
        int i8 = this.last;
        this.last = i8 + 1;
        char[] cArr3 = this.block;
        int i9 = this.currentChar;
        cArr3[i8 + 2] = (char) i9;
        this.last = i8 + 2;
        cArr3[i8 + 3] = (char) i9;
        this.last = i8 + 3;
        cArr3[i8 + 4] = (char) i9;
        this.last = i8 + 4;
        cArr3[i8 + 5] = (char) i9;
        this.last = i8 + 5;
        cArr3[i8 + 6] = (char) (i - 4);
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
        this.currentChar = -1;
        endBlock();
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
        int i2 = (i + 256) % 256;
        int i3 = this.currentChar;
        if (i3 == -1) {
            this.currentChar = i2;
            this.runLength++;
            return;
        }
        if (i3 != i2) {
            writeRun();
            this.runLength = 1;
            this.currentChar = i2;
            return;
        }
        int i4 = this.runLength + 1;
        this.runLength = i4;
        if (i4 > 254) {
            writeRun();
            this.currentChar = -1;
            this.runLength = 0;
        }
    }
}
