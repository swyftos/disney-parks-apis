package com.baidu.location.pb;

import com.google.protobuf.micro.a;
import com.google.protobuf.micro.b;
import com.google.protobuf.micro.c;
import com.google.protobuf.micro.d;
import com.google.protobuf.micro.e;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class OffStatReq extends e {
    public static final int AK_FIELD_NUMBER = 2;
    public static final int CLIENT_INFO_FIELD_NUMBER = 5;
    public static final int CU_FIELD_NUMBER = 1;
    public static final int SD_FIELD_NUMBER = 4;
    public static final int TS_FIELD_NUMBER = 3;
    private a ak_;
    private int cachedSize;
    private a clientInfo_;
    private a cu_;
    private boolean hasAk;
    private boolean hasClientInfo;
    private boolean hasCu;
    private boolean hasSd;
    private boolean hasTs;
    private StatData sd_;
    private long ts_;

    public OffStatReq() {
        a aVar = a.c;
        this.cu_ = aVar;
        this.ak_ = aVar;
        this.ts_ = 0L;
        this.sd_ = null;
        this.clientInfo_ = aVar;
        this.cachedSize = -1;
    }

    public static OffStatReq parseFrom(b bVar) throws IOException {
        return new OffStatReq().m30mergeFrom(bVar);
    }

    public final OffStatReq clear() {
        clearCu();
        clearAk();
        clearTs();
        clearSd();
        clearClientInfo();
        this.cachedSize = -1;
        return this;
    }

    public OffStatReq clearAk() {
        this.hasAk = false;
        this.ak_ = a.c;
        return this;
    }

    public OffStatReq clearClientInfo() {
        this.hasClientInfo = false;
        this.clientInfo_ = a.c;
        return this;
    }

    public OffStatReq clearCu() {
        this.hasCu = false;
        this.cu_ = a.c;
        return this;
    }

    public OffStatReq clearSd() {
        this.hasSd = false;
        this.sd_ = null;
        return this;
    }

    public OffStatReq clearTs() {
        this.hasTs = false;
        this.ts_ = 0L;
        return this;
    }

    public a getAk() {
        return this.ak_;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public a getClientInfo() {
        return this.clientInfo_;
    }

    public a getCu() {
        return this.cu_;
    }

    public StatData getSd() {
        return this.sd_;
    }

    public int getSerializedSize() {
        int iD = hasCu() ? c.d(1, getCu()) : 0;
        if (hasAk()) {
            iD += c.d(2, getAk());
        }
        if (hasTs()) {
            iD += c.j(3, getTs());
        }
        if (hasSd()) {
            iD += c.l(4, getSd());
        }
        if (hasClientInfo()) {
            iD += c.d(5, getClientInfo());
        }
        this.cachedSize = iD;
        return iD;
    }

    public long getTs() {
        return this.ts_;
    }

    public boolean hasAk() {
        return this.hasAk;
    }

    public boolean hasClientInfo() {
        return this.hasClientInfo;
    }

    public boolean hasCu() {
        return this.hasCu;
    }

    public boolean hasSd() {
        return this.hasSd;
    }

    public boolean hasTs() {
        return this.hasTs;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public OffStatReq m30mergeFrom(b bVar) throws IOException {
        while (true) {
            int iU = bVar.u();
            if (iU == 0) {
                break;
            }
            if (iU == 10) {
                setCu(bVar.h());
            } else if (iU == 18) {
                setAk(bVar.h());
            } else if (iU == 24) {
                setTs(bVar.k());
            } else if (iU == 34) {
                StatData statData = new StatData();
                bVar.l(statData);
                setSd(statData);
            } else if (iU == 42) {
                setClientInfo(bVar.h());
            } else if (!parseUnknownField(bVar, iU)) {
                break;
            }
        }
        return this;
    }

    public OffStatReq setAk(a aVar) {
        this.hasAk = true;
        this.ak_ = aVar;
        return this;
    }

    public OffStatReq setClientInfo(a aVar) {
        this.hasClientInfo = true;
        this.clientInfo_ = aVar;
        return this;
    }

    public OffStatReq setCu(a aVar) {
        this.hasCu = true;
        this.cu_ = aVar;
        return this;
    }

    public OffStatReq setSd(StatData statData) {
        if (statData == null) {
            return clearSd();
        }
        this.hasSd = true;
        this.sd_ = statData;
        return this;
    }

    public OffStatReq setTs(long j) {
        this.hasTs = true;
        this.ts_ = j;
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        if (hasCu()) {
            cVar.E(1, getCu());
        }
        if (hasAk()) {
            cVar.E(2, getAk());
        }
        if (hasTs()) {
            cVar.K(3, getTs());
        }
        if (hasSd()) {
            cVar.M(4, getSd());
        }
        if (hasClientInfo()) {
            cVar.E(5, getClientInfo());
        }
    }

    public static OffStatReq parseFrom(byte[] bArr) throws d {
        return (OffStatReq) new OffStatReq().mergeFrom(bArr);
    }
}
