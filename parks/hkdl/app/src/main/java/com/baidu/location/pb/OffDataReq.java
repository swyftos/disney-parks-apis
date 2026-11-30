package com.baidu.location.pb;

import com.google.protobuf.micro.a;
import com.google.protobuf.micro.b;
import com.google.protobuf.micro.c;
import com.google.protobuf.micro.d;
import com.google.protobuf.micro.e;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class OffDataReq extends e {
    public static final int AK_FIELD_NUMBER = 2;
    public static final int CLIENT_INFO_FIELD_NUMBER = 6;
    public static final int CU_FIELD_NUMBER = 1;
    public static final int GK_FIELD_NUMBER = 5;
    public static final int SN_FIELD_NUMBER = 3;
    public static final int VKEY_FIELD_NUMBER = 4;
    private a ak_;
    private int cachedSize;
    private a clientInfo_;
    private a cu_;
    private GridKey gk_;
    private boolean hasAk;
    private boolean hasClientInfo;
    private boolean hasCu;
    private boolean hasGk;
    private boolean hasSn;
    private boolean hasVkey;
    private a sn_;
    private a vkey_;

    public OffDataReq() {
        a aVar = a.c;
        this.cu_ = aVar;
        this.ak_ = aVar;
        this.sn_ = aVar;
        this.vkey_ = aVar;
        this.gk_ = null;
        this.clientInfo_ = aVar;
        this.cachedSize = -1;
    }

    public static OffDataReq parseFrom(b bVar) throws IOException {
        return new OffDataReq().m28mergeFrom(bVar);
    }

    public final OffDataReq clear() {
        clearCu();
        clearAk();
        clearSn();
        clearVkey();
        clearGk();
        clearClientInfo();
        this.cachedSize = -1;
        return this;
    }

    public OffDataReq clearAk() {
        this.hasAk = false;
        this.ak_ = a.c;
        return this;
    }

    public OffDataReq clearClientInfo() {
        this.hasClientInfo = false;
        this.clientInfo_ = a.c;
        return this;
    }

    public OffDataReq clearCu() {
        this.hasCu = false;
        this.cu_ = a.c;
        return this;
    }

    public OffDataReq clearGk() {
        this.hasGk = false;
        this.gk_ = null;
        return this;
    }

    public OffDataReq clearSn() {
        this.hasSn = false;
        this.sn_ = a.c;
        return this;
    }

    public OffDataReq clearVkey() {
        this.hasVkey = false;
        this.vkey_ = a.c;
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

    public GridKey getGk() {
        return this.gk_;
    }

    public int getSerializedSize() {
        int iD = hasCu() ? c.d(1, getCu()) : 0;
        if (hasAk()) {
            iD += c.d(2, getAk());
        }
        if (hasSn()) {
            iD += c.d(3, getSn());
        }
        if (hasVkey()) {
            iD += c.d(4, getVkey());
        }
        if (hasGk()) {
            iD += c.l(5, getGk());
        }
        if (hasClientInfo()) {
            iD += c.d(6, getClientInfo());
        }
        this.cachedSize = iD;
        return iD;
    }

    public a getSn() {
        return this.sn_;
    }

    public a getVkey() {
        return this.vkey_;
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

    public boolean hasGk() {
        return this.hasGk;
    }

    public boolean hasSn() {
        return this.hasSn;
    }

    public boolean hasVkey() {
        return this.hasVkey;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public OffDataReq m28mergeFrom(b bVar) throws IOException {
        while (true) {
            int iU = bVar.u();
            if (iU == 0) {
                break;
            }
            if (iU == 10) {
                setCu(bVar.h());
            } else if (iU == 18) {
                setAk(bVar.h());
            } else if (iU == 26) {
                setSn(bVar.h());
            } else if (iU == 34) {
                setVkey(bVar.h());
            } else if (iU == 42) {
                GridKey gridKey = new GridKey();
                bVar.l(gridKey);
                setGk(gridKey);
            } else if (iU == 50) {
                setClientInfo(bVar.h());
            } else if (!parseUnknownField(bVar, iU)) {
                break;
            }
        }
        return this;
    }

    public OffDataReq setAk(a aVar) {
        this.hasAk = true;
        this.ak_ = aVar;
        return this;
    }

    public OffDataReq setClientInfo(a aVar) {
        this.hasClientInfo = true;
        this.clientInfo_ = aVar;
        return this;
    }

    public OffDataReq setCu(a aVar) {
        this.hasCu = true;
        this.cu_ = aVar;
        return this;
    }

    public OffDataReq setGk(GridKey gridKey) {
        if (gridKey == null) {
            return clearGk();
        }
        this.hasGk = true;
        this.gk_ = gridKey;
        return this;
    }

    public OffDataReq setSn(a aVar) {
        this.hasSn = true;
        this.sn_ = aVar;
        return this;
    }

    public OffDataReq setVkey(a aVar) {
        this.hasVkey = true;
        this.vkey_ = aVar;
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        if (hasCu()) {
            cVar.E(1, getCu());
        }
        if (hasAk()) {
            cVar.E(2, getAk());
        }
        if (hasSn()) {
            cVar.E(3, getSn());
        }
        if (hasVkey()) {
            cVar.E(4, getVkey());
        }
        if (hasGk()) {
            cVar.M(5, getGk());
        }
        if (hasClientInfo()) {
            cVar.E(6, getClientInfo());
        }
    }

    public static OffDataReq parseFrom(byte[] bArr) throws d {
        return (OffDataReq) new OffDataReq().mergeFrom(bArr);
    }
}
