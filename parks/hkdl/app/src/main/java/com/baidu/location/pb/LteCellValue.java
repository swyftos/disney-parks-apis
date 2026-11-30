package com.baidu.location.pb;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.google.protobuf.micro.b;
import com.google.protobuf.micro.c;
import com.google.protobuf.micro.d;
import com.google.protobuf.micro.e;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class LteCellValue extends e {
    public static final int BANDWIDTH_FIELD_NUMBER = 5;
    public static final int CI_FIELD_NUMBER = 1;
    public static final int CQI_FIELD_NUMBER = 10;
    public static final int EARFCN_FIELD_NUMBER = 4;
    public static final int PCI_FIELD_NUMBER = 2;
    public static final int RSRP_FIELD_NUMBER = 7;
    public static final int RSRQ_FIELD_NUMBER = 8;
    public static final int RSSI_FIELD_NUMBER = 6;
    public static final int RSSNR_FIELD_NUMBER = 9;
    public static final int TAC_FIELD_NUMBER = 3;
    public static final int TIMINGADVANCE_FIELD_NUMBER = 11;
    private boolean hasBandwidth;
    private boolean hasCi;
    private boolean hasCqi;
    private boolean hasEarfcn;
    private boolean hasPci;
    private boolean hasRsrp;
    private boolean hasRsrq;
    private boolean hasRssi;
    private boolean hasRssnr;
    private boolean hasTac;
    private boolean hasTimingadvance;
    private int ci_ = 0;
    private int pci_ = 0;
    private int tac_ = 0;
    private int earfcn_ = 0;
    private int bandwidth_ = 0;
    private int rssi_ = 0;
    private int rsrp_ = 0;
    private int rsrq_ = 0;
    private int rssnr_ = 0;
    private int cqi_ = 0;
    private int timingadvance_ = 0;
    private int cachedSize = -1;

    public static LteCellValue parseFrom(b bVar) throws IOException {
        return new LteCellValue().m23mergeFrom(bVar);
    }

    public final LteCellValue clear() {
        clearCi();
        clearPci();
        clearTac();
        clearEarfcn();
        clearBandwidth();
        clearRssi();
        clearRsrp();
        clearRsrq();
        clearRssnr();
        clearCqi();
        clearTimingadvance();
        this.cachedSize = -1;
        return this;
    }

    public LteCellValue clearBandwidth() {
        this.hasBandwidth = false;
        this.bandwidth_ = 0;
        return this;
    }

    public LteCellValue clearCi() {
        this.hasCi = false;
        this.ci_ = 0;
        return this;
    }

    public LteCellValue clearCqi() {
        this.hasCqi = false;
        this.cqi_ = 0;
        return this;
    }

    public LteCellValue clearEarfcn() {
        this.hasEarfcn = false;
        this.earfcn_ = 0;
        return this;
    }

    public LteCellValue clearPci() {
        this.hasPci = false;
        this.pci_ = 0;
        return this;
    }

    public LteCellValue clearRsrp() {
        this.hasRsrp = false;
        this.rsrp_ = 0;
        return this;
    }

    public LteCellValue clearRsrq() {
        this.hasRsrq = false;
        this.rsrq_ = 0;
        return this;
    }

    public LteCellValue clearRssi() {
        this.hasRssi = false;
        this.rssi_ = 0;
        return this;
    }

    public LteCellValue clearRssnr() {
        this.hasRssnr = false;
        this.rssnr_ = 0;
        return this;
    }

    public LteCellValue clearTac() {
        this.hasTac = false;
        this.tac_ = 0;
        return this;
    }

    public LteCellValue clearTimingadvance() {
        this.hasTimingadvance = false;
        this.timingadvance_ = 0;
        return this;
    }

    public int getBandwidth() {
        return this.bandwidth_;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getCi() {
        return this.ci_;
    }

    public int getCqi() {
        return this.cqi_;
    }

    public int getEarfcn() {
        return this.earfcn_;
    }

    public int getPci() {
        return this.pci_;
    }

    public int getRsrp() {
        return this.rsrp_;
    }

    public int getRsrq() {
        return this.rsrq_;
    }

    public int getRssi() {
        return this.rssi_;
    }

    public int getRssnr() {
        return this.rssnr_;
    }

    public int getSerializedSize() {
        int iH = hasCi() ? c.h(1, getCi()) : 0;
        if (hasPci()) {
            iH += c.h(2, getPci());
        }
        if (hasTac()) {
            iH += c.h(3, getTac());
        }
        if (hasEarfcn()) {
            iH += c.h(4, getEarfcn());
        }
        if (hasBandwidth()) {
            iH += c.h(5, getBandwidth());
        }
        if (hasRssi()) {
            iH += c.h(6, getRssi());
        }
        if (hasRsrp()) {
            iH += c.h(7, getRsrp());
        }
        if (hasRsrq()) {
            iH += c.h(8, getRsrq());
        }
        if (hasRssnr()) {
            iH += c.h(9, getRssnr());
        }
        if (hasCqi()) {
            iH += c.h(10, getCqi());
        }
        if (hasTimingadvance()) {
            iH += c.h(11, getTimingadvance());
        }
        this.cachedSize = iH;
        return iH;
    }

    public int getTac() {
        return this.tac_;
    }

    public int getTimingadvance() {
        return this.timingadvance_;
    }

    public boolean hasBandwidth() {
        return this.hasBandwidth;
    }

    public boolean hasCi() {
        return this.hasCi;
    }

    public boolean hasCqi() {
        return this.hasCqi;
    }

    public boolean hasEarfcn() {
        return this.hasEarfcn;
    }

    public boolean hasPci() {
        return this.hasPci;
    }

    public boolean hasRsrp() {
        return this.hasRsrp;
    }

    public boolean hasRsrq() {
        return this.hasRsrq;
    }

    public boolean hasRssi() {
        return this.hasRssi;
    }

    public boolean hasRssnr() {
        return this.hasRssnr;
    }

    public boolean hasTac() {
        return this.hasTac;
    }

    public boolean hasTimingadvance() {
        return this.hasTimingadvance;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public LteCellValue m23mergeFrom(b bVar) throws IOException {
        while (true) {
            int iU = bVar.u();
            switch (iU) {
                case 0:
                    break;
                case 8:
                    setCi(bVar.j());
                    break;
                case 16:
                    setPci(bVar.j());
                    break;
                case 24:
                    setTac(bVar.j());
                    break;
                case 32:
                    setEarfcn(bVar.j());
                    break;
                case 40:
                    setBandwidth(bVar.j());
                    break;
                case 48:
                    setRssi(bVar.j());
                    break;
                case 56:
                    setRsrp(bVar.j());
                    break;
                case BmTrackAnimation.TRACK_BACKWARD /* 64 */:
                    setRsrq(bVar.j());
                    break;
                case 72:
                    setRssnr(bVar.j());
                    break;
                case 80:
                    setCqi(bVar.j());
                    break;
                case 88:
                    setTimingadvance(bVar.j());
                    break;
                default:
                    if (!parseUnknownField(bVar, iU)) {
                    }
                    break;
            }
        }
        return this;
    }

    public LteCellValue setBandwidth(int i) {
        this.hasBandwidth = true;
        this.bandwidth_ = i;
        return this;
    }

    public LteCellValue setCi(int i) {
        this.hasCi = true;
        this.ci_ = i;
        return this;
    }

    public LteCellValue setCqi(int i) {
        this.hasCqi = true;
        this.cqi_ = i;
        return this;
    }

    public LteCellValue setEarfcn(int i) {
        this.hasEarfcn = true;
        this.earfcn_ = i;
        return this;
    }

    public LteCellValue setPci(int i) {
        this.hasPci = true;
        this.pci_ = i;
        return this;
    }

    public LteCellValue setRsrp(int i) {
        this.hasRsrp = true;
        this.rsrp_ = i;
        return this;
    }

    public LteCellValue setRsrq(int i) {
        this.hasRsrq = true;
        this.rsrq_ = i;
        return this;
    }

    public LteCellValue setRssi(int i) {
        this.hasRssi = true;
        this.rssi_ = i;
        return this;
    }

    public LteCellValue setRssnr(int i) {
        this.hasRssnr = true;
        this.rssnr_ = i;
        return this;
    }

    public LteCellValue setTac(int i) {
        this.hasTac = true;
        this.tac_ = i;
        return this;
    }

    public LteCellValue setTimingadvance(int i) {
        this.hasTimingadvance = true;
        this.timingadvance_ = i;
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        if (hasCi()) {
            cVar.I(1, getCi());
        }
        if (hasPci()) {
            cVar.I(2, getPci());
        }
        if (hasTac()) {
            cVar.I(3, getTac());
        }
        if (hasEarfcn()) {
            cVar.I(4, getEarfcn());
        }
        if (hasBandwidth()) {
            cVar.I(5, getBandwidth());
        }
        if (hasRssi()) {
            cVar.I(6, getRssi());
        }
        if (hasRsrp()) {
            cVar.I(7, getRsrp());
        }
        if (hasRsrq()) {
            cVar.I(8, getRsrq());
        }
        if (hasRssnr()) {
            cVar.I(9, getRssnr());
        }
        if (hasCqi()) {
            cVar.I(10, getCqi());
        }
        if (hasTimingadvance()) {
            cVar.I(11, getTimingadvance());
        }
    }

    public static LteCellValue parseFrom(byte[] bArr) throws d {
        return (LteCellValue) new LteCellValue().mergeFrom(bArr);
    }
}
