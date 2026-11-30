package com.baidu.location.pb;

import com.google.protobuf.micro.a;
import com.google.protobuf.micro.b;
import com.google.protobuf.micro.c;
import com.google.protobuf.micro.d;
import com.google.protobuf.micro.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class OffAuthReq extends e {
    public static final int AK_FIELD_NUMBER = 2;
    public static final int CLIENT_INFO_FIELD_NUMBER = 7;
    public static final int CU_FIELD_NUMBER = 1;
    public static final int GTL_FIELD_NUMBER = 8;
    public static final int GT_FIELD_NUMBER = 6;
    public static final int LOC_FIELD_NUMBER = 3;
    public static final int SRC_FIELD_NUMBER = 5;
    public static final int TS_FIELD_NUMBER = 4;
    private a ak_;
    private int cachedSize;
    private a clientInfo_;
    private a cu_;
    private List<Integer> gt_;
    private List<GridTypeLen> gtl_;
    private boolean hasAk;
    private boolean hasClientInfo;
    private boolean hasCu;
    private boolean hasLoc;
    private boolean hasSrc;
    private boolean hasTs;
    private Loc loc_;
    private a src_;
    private long ts_;

    public OffAuthReq() {
        a aVar = a.c;
        this.cu_ = aVar;
        this.ak_ = aVar;
        this.loc_ = null;
        this.ts_ = 0L;
        this.src_ = aVar;
        List list = Collections.EMPTY_LIST;
        this.gt_ = list;
        this.clientInfo_ = aVar;
        this.gtl_ = list;
        this.cachedSize = -1;
    }

    public static OffAuthReq parseFrom(b bVar) throws IOException {
        return new OffAuthReq().m26mergeFrom(bVar);
    }

    public OffAuthReq addGt(int i) {
        if (this.gt_.isEmpty()) {
            this.gt_ = new ArrayList();
        }
        this.gt_.add(Integer.valueOf(i));
        return this;
    }

    public OffAuthReq addGtl(GridTypeLen gridTypeLen) {
        if (gridTypeLen == null) {
            return this;
        }
        if (this.gtl_.isEmpty()) {
            this.gtl_ = new ArrayList();
        }
        this.gtl_.add(gridTypeLen);
        return this;
    }

    public final OffAuthReq clear() {
        clearCu();
        clearAk();
        clearLoc();
        clearTs();
        clearSrc();
        clearGt();
        clearClientInfo();
        clearGtl();
        this.cachedSize = -1;
        return this;
    }

    public OffAuthReq clearAk() {
        this.hasAk = false;
        this.ak_ = a.c;
        return this;
    }

    public OffAuthReq clearClientInfo() {
        this.hasClientInfo = false;
        this.clientInfo_ = a.c;
        return this;
    }

    public OffAuthReq clearCu() {
        this.hasCu = false;
        this.cu_ = a.c;
        return this;
    }

    public OffAuthReq clearGt() {
        this.gt_ = Collections.EMPTY_LIST;
        return this;
    }

    public OffAuthReq clearGtl() {
        this.gtl_ = Collections.EMPTY_LIST;
        return this;
    }

    public OffAuthReq clearLoc() {
        this.hasLoc = false;
        this.loc_ = null;
        return this;
    }

    public OffAuthReq clearSrc() {
        this.hasSrc = false;
        this.src_ = a.c;
        return this;
    }

    public OffAuthReq clearTs() {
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

    public int getGt(int i) {
        return this.gt_.get(i).intValue();
    }

    public int getGtCount() {
        return this.gt_.size();
    }

    public List<Integer> getGtList() {
        return this.gt_;
    }

    public GridTypeLen getGtl(int i) {
        return this.gtl_.get(i);
    }

    public int getGtlCount() {
        return this.gtl_.size();
    }

    public List<GridTypeLen> getGtlList() {
        return this.gtl_;
    }

    public Loc getLoc() {
        return this.loc_;
    }

    public int getSerializedSize() {
        int i = 0;
        int iD = hasCu() ? c.d(1, getCu()) : 0;
        if (hasAk()) {
            iD += c.d(2, getAk());
        }
        if (hasLoc()) {
            iD += c.l(3, getLoc());
        }
        if (hasTs()) {
            iD += c.j(4, getTs());
        }
        if (hasSrc()) {
            iD += c.d(5, getSrc());
        }
        Iterator<Integer> it = getGtList().iterator();
        while (it.hasNext()) {
            i += c.i(it.next().intValue());
        }
        int size = iD + i + getGtList().size();
        if (hasClientInfo()) {
            size += c.d(7, getClientInfo());
        }
        Iterator<GridTypeLen> it2 = getGtlList().iterator();
        while (it2.hasNext()) {
            size += c.l(8, it2.next());
        }
        this.cachedSize = size;
        return size;
    }

    public a getSrc() {
        return this.src_;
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

    public boolean hasLoc() {
        return this.hasLoc;
    }

    public boolean hasSrc() {
        return this.hasSrc;
    }

    public boolean hasTs() {
        return this.hasTs;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public OffAuthReq m26mergeFrom(b bVar) throws IOException {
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
                Loc loc = new Loc();
                bVar.l(loc);
                setLoc(loc);
            } else if (iU == 32) {
                setTs(bVar.k());
            } else if (iU == 42) {
                setSrc(bVar.h());
            } else if (iU == 48) {
                addGt(bVar.j());
            } else if (iU == 58) {
                setClientInfo(bVar.h());
            } else if (iU == 66) {
                GridTypeLen gridTypeLen = new GridTypeLen();
                bVar.l(gridTypeLen);
                addGtl(gridTypeLen);
            } else if (!parseUnknownField(bVar, iU)) {
                break;
            }
        }
        return this;
    }

    public OffAuthReq setAk(a aVar) {
        this.hasAk = true;
        this.ak_ = aVar;
        return this;
    }

    public OffAuthReq setClientInfo(a aVar) {
        this.hasClientInfo = true;
        this.clientInfo_ = aVar;
        return this;
    }

    public OffAuthReq setCu(a aVar) {
        this.hasCu = true;
        this.cu_ = aVar;
        return this;
    }

    public OffAuthReq setGt(int i, int i2) {
        this.gt_.set(i, Integer.valueOf(i2));
        return this;
    }

    public OffAuthReq setGtl(int i, GridTypeLen gridTypeLen) {
        if (gridTypeLen == null) {
            return this;
        }
        this.gtl_.set(i, gridTypeLen);
        return this;
    }

    public OffAuthReq setLoc(Loc loc) {
        if (loc == null) {
            return clearLoc();
        }
        this.hasLoc = true;
        this.loc_ = loc;
        return this;
    }

    public OffAuthReq setSrc(a aVar) {
        this.hasSrc = true;
        this.src_ = aVar;
        return this;
    }

    public OffAuthReq setTs(long j) {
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
        if (hasLoc()) {
            cVar.M(3, getLoc());
        }
        if (hasTs()) {
            cVar.K(4, getTs());
        }
        if (hasSrc()) {
            cVar.E(5, getSrc());
        }
        Iterator<Integer> it = getGtList().iterator();
        while (it.hasNext()) {
            cVar.I(6, it.next().intValue());
        }
        if (hasClientInfo()) {
            cVar.E(7, getClientInfo());
        }
        Iterator<GridTypeLen> it2 = getGtlList().iterator();
        while (it2.hasNext()) {
            cVar.M(8, it2.next());
        }
    }

    public static OffAuthReq parseFrom(byte[] bArr) throws d {
        return (OffAuthReq) new OffAuthReq().mergeFrom(bArr);
    }
}
