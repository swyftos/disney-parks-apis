package com.baidu.location.pb;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.google.protobuf.micro.b;
import com.google.protobuf.micro.c;
import com.google.protobuf.micro.d;
import com.google.protobuf.micro.e;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class NrCellValue extends e {
    public static final int CI_FIELD_NUMBER = 1;
    public static final int CSIRSRP_FIELD_NUMBER = 8;
    public static final int CSIRSRQ_FIELD_NUMBER = 9;
    public static final int CSISINR_FIELD_NUMBER = 10;
    public static final int NRARFCN_FIELD_NUMBER = 4;
    public static final int PCI_FIELD_NUMBER = 2;
    public static final int SSRSRP_FIELD_NUMBER = 5;
    public static final int SSRSRQ_FIELD_NUMBER = 6;
    public static final int SSSINR_FIELD_NUMBER = 7;
    public static final int TAC_FIELD_NUMBER = 3;
    private boolean hasCi;
    private boolean hasCsirsrp;
    private boolean hasCsirsrq;
    private boolean hasCsisinr;
    private boolean hasNrarfcn;
    private boolean hasPci;
    private boolean hasSsrsrp;
    private boolean hasSsrsrq;
    private boolean hasSssinr;
    private boolean hasTac;
    private long ci_ = 0;
    private int pci_ = 0;
    private int tac_ = 0;
    private int nrarfcn_ = 0;
    private int ssrsrp_ = 0;
    private int ssrsrq_ = 0;
    private int sssinr_ = 0;
    private int csirsrp_ = 0;
    private int csirsrq_ = 0;
    private int csisinr_ = 0;
    private int cachedSize = -1;

    public static NrCellValue parseFrom(b bVar) throws IOException {
        return new NrCellValue().m25mergeFrom(bVar);
    }

    public final NrCellValue clear() {
        clearCi();
        clearPci();
        clearTac();
        clearNrarfcn();
        clearSsrsrp();
        clearSsrsrq();
        clearSssinr();
        clearCsirsrp();
        clearCsirsrq();
        clearCsisinr();
        this.cachedSize = -1;
        return this;
    }

    public NrCellValue clearCi() {
        this.hasCi = false;
        this.ci_ = 0L;
        return this;
    }

    public NrCellValue clearCsirsrp() {
        this.hasCsirsrp = false;
        this.csirsrp_ = 0;
        return this;
    }

    public NrCellValue clearCsirsrq() {
        this.hasCsirsrq = false;
        this.csirsrq_ = 0;
        return this;
    }

    public NrCellValue clearCsisinr() {
        this.hasCsisinr = false;
        this.csisinr_ = 0;
        return this;
    }

    public NrCellValue clearNrarfcn() {
        this.hasNrarfcn = false;
        this.nrarfcn_ = 0;
        return this;
    }

    public NrCellValue clearPci() {
        this.hasPci = false;
        this.pci_ = 0;
        return this;
    }

    public NrCellValue clearSsrsrp() {
        this.hasSsrsrp = false;
        this.ssrsrp_ = 0;
        return this;
    }

    public NrCellValue clearSsrsrq() {
        this.hasSsrsrq = false;
        this.ssrsrq_ = 0;
        return this;
    }

    public NrCellValue clearSssinr() {
        this.hasSssinr = false;
        this.sssinr_ = 0;
        return this;
    }

    public NrCellValue clearTac() {
        this.hasTac = false;
        this.tac_ = 0;
        return this;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public long getCi() {
        return this.ci_;
    }

    public int getCsirsrp() {
        return this.csirsrp_;
    }

    public int getCsirsrq() {
        return this.csirsrq_;
    }

    public int getCsisinr() {
        return this.csisinr_;
    }

    public int getNrarfcn() {
        return this.nrarfcn_;
    }

    public int getPci() {
        return this.pci_;
    }

    public int getSerializedSize() {
        int iW = hasCi() ? c.w(1, getCi()) : 0;
        if (hasPci()) {
            iW += c.h(2, getPci());
        }
        if (hasTac()) {
            iW += c.h(3, getTac());
        }
        if (hasNrarfcn()) {
            iW += c.h(4, getNrarfcn());
        }
        if (hasSsrsrp()) {
            iW += c.h(5, getSsrsrp());
        }
        if (hasSsrsrq()) {
            iW += c.h(6, getSsrsrq());
        }
        if (hasSssinr()) {
            iW += c.h(7, getSssinr());
        }
        if (hasCsirsrp()) {
            iW += c.h(8, getCsirsrp());
        }
        if (hasCsirsrq()) {
            iW += c.h(9, getCsirsrq());
        }
        if (hasCsisinr()) {
            iW += c.h(10, getCsisinr());
        }
        this.cachedSize = iW;
        return iW;
    }

    public int getSsrsrp() {
        return this.ssrsrp_;
    }

    public int getSsrsrq() {
        return this.ssrsrq_;
    }

    public int getSssinr() {
        return this.sssinr_;
    }

    public int getTac() {
        return this.tac_;
    }

    public boolean hasCi() {
        return this.hasCi;
    }

    public boolean hasCsirsrp() {
        return this.hasCsirsrp;
    }

    public boolean hasCsirsrq() {
        return this.hasCsirsrq;
    }

    public boolean hasCsisinr() {
        return this.hasCsisinr;
    }

    public boolean hasNrarfcn() {
        return this.hasNrarfcn;
    }

    public boolean hasPci() {
        return this.hasPci;
    }

    public boolean hasSsrsrp() {
        return this.hasSsrsrp;
    }

    public boolean hasSsrsrq() {
        return this.hasSsrsrq;
    }

    public boolean hasSssinr() {
        return this.hasSssinr;
    }

    public boolean hasTac() {
        return this.hasTac;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public NrCellValue m25mergeFrom(b bVar) throws IOException {
        while (true) {
            int iU = bVar.u();
            switch (iU) {
                case 0:
                    break;
                case 8:
                    setCi(bVar.w());
                    break;
                case 16:
                    setPci(bVar.j());
                    break;
                case 24:
                    setTac(bVar.j());
                    break;
                case 32:
                    setNrarfcn(bVar.j());
                    break;
                case 40:
                    setSsrsrp(bVar.j());
                    break;
                case 48:
                    setSsrsrq(bVar.j());
                    break;
                case 56:
                    setSssinr(bVar.j());
                    break;
                case BmTrackAnimation.TRACK_BACKWARD /* 64 */:
                    setCsirsrp(bVar.j());
                    break;
                case 72:
                    setCsirsrq(bVar.j());
                    break;
                case 80:
                    setCsisinr(bVar.j());
                    break;
                default:
                    if (!parseUnknownField(bVar, iU)) {
                    }
                    break;
            }
        }
        return this;
    }

    public NrCellValue setCi(long j) {
        this.hasCi = true;
        this.ci_ = j;
        return this;
    }

    public NrCellValue setCsirsrp(int i) {
        this.hasCsirsrp = true;
        this.csirsrp_ = i;
        return this;
    }

    public NrCellValue setCsirsrq(int i) {
        this.hasCsirsrq = true;
        this.csirsrq_ = i;
        return this;
    }

    public NrCellValue setCsisinr(int i) {
        this.hasCsisinr = true;
        this.csisinr_ = i;
        return this;
    }

    public NrCellValue setNrarfcn(int i) {
        this.hasNrarfcn = true;
        this.nrarfcn_ = i;
        return this;
    }

    public NrCellValue setPci(int i) {
        this.hasPci = true;
        this.pci_ = i;
        return this;
    }

    public NrCellValue setSsrsrp(int i) {
        this.hasSsrsrp = true;
        this.ssrsrp_ = i;
        return this;
    }

    public NrCellValue setSsrsrq(int i) {
        this.hasSsrsrq = true;
        this.ssrsrq_ = i;
        return this;
    }

    public NrCellValue setSssinr(int i) {
        this.hasSssinr = true;
        this.sssinr_ = i;
        return this;
    }

    public NrCellValue setTac(int i) {
        this.hasTac = true;
        this.tac_ = i;
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        if (hasCi()) {
            cVar.c0(1, getCi());
        }
        if (hasPci()) {
            cVar.I(2, getPci());
        }
        if (hasTac()) {
            cVar.I(3, getTac());
        }
        if (hasNrarfcn()) {
            cVar.I(4, getNrarfcn());
        }
        if (hasSsrsrp()) {
            cVar.I(5, getSsrsrp());
        }
        if (hasSsrsrq()) {
            cVar.I(6, getSsrsrq());
        }
        if (hasSssinr()) {
            cVar.I(7, getSssinr());
        }
        if (hasCsirsrp()) {
            cVar.I(8, getCsirsrp());
        }
        if (hasCsirsrq()) {
            cVar.I(9, getCsirsrq());
        }
        if (hasCsisinr()) {
            cVar.I(10, getCsisinr());
        }
    }

    public static NrCellValue parseFrom(byte[] bArr) throws d {
        return (NrCellValue) new NrCellValue().mergeFrom(bArr);
    }
}
