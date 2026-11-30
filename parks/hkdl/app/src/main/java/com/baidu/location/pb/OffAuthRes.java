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
public final class OffAuthRes extends e {
    public static final int ERRMSG_FIELD_NUMBER = 2;
    public static final int ERRNUM_FIELD_NUMBER = 1;
    public static final int GKS_FIELD_NUMBER = 5;
    public static final int SN_FIELD_NUMBER = 4;
    public static final int VKEY_FIELD_NUMBER = 3;
    private int cachedSize;
    private a errmsg_;
    private int errnum_ = 0;
    private List<GridKey> gks_;
    private boolean hasErrmsg;
    private boolean hasErrnum;
    private boolean hasSn;
    private boolean hasVkey;
    private a sn_;
    private a vkey_;

    public OffAuthRes() {
        a aVar = a.c;
        this.errmsg_ = aVar;
        this.vkey_ = aVar;
        this.sn_ = aVar;
        this.gks_ = Collections.EMPTY_LIST;
        this.cachedSize = -1;
    }

    public static OffAuthRes parseFrom(b bVar) throws IOException {
        return new OffAuthRes().m27mergeFrom(bVar);
    }

    public OffAuthRes addGks(GridKey gridKey) {
        if (gridKey == null) {
            return this;
        }
        if (this.gks_.isEmpty()) {
            this.gks_ = new ArrayList();
        }
        this.gks_.add(gridKey);
        return this;
    }

    public final OffAuthRes clear() {
        clearErrnum();
        clearErrmsg();
        clearVkey();
        clearSn();
        clearGks();
        this.cachedSize = -1;
        return this;
    }

    public OffAuthRes clearErrmsg() {
        this.hasErrmsg = false;
        this.errmsg_ = a.c;
        return this;
    }

    public OffAuthRes clearErrnum() {
        this.hasErrnum = false;
        this.errnum_ = 0;
        return this;
    }

    public OffAuthRes clearGks() {
        this.gks_ = Collections.EMPTY_LIST;
        return this;
    }

    public OffAuthRes clearSn() {
        this.hasSn = false;
        this.sn_ = a.c;
        return this;
    }

    public OffAuthRes clearVkey() {
        this.hasVkey = false;
        this.vkey_ = a.c;
        return this;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public a getErrmsg() {
        return this.errmsg_;
    }

    public int getErrnum() {
        return this.errnum_;
    }

    public GridKey getGks(int i) {
        return this.gks_.get(i);
    }

    public int getGksCount() {
        return this.gks_.size();
    }

    public List<GridKey> getGksList() {
        return this.gks_;
    }

    public int getSerializedSize() {
        int iH = hasErrnum() ? c.h(1, getErrnum()) : 0;
        if (hasErrmsg()) {
            iH += c.d(2, getErrmsg());
        }
        if (hasVkey()) {
            iH += c.d(3, getVkey());
        }
        if (hasSn()) {
            iH += c.d(4, getSn());
        }
        Iterator<GridKey> it = getGksList().iterator();
        while (it.hasNext()) {
            iH += c.l(5, it.next());
        }
        this.cachedSize = iH;
        return iH;
    }

    public a getSn() {
        return this.sn_;
    }

    public a getVkey() {
        return this.vkey_;
    }

    public boolean hasErrmsg() {
        return this.hasErrmsg;
    }

    public boolean hasErrnum() {
        return this.hasErrnum;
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
    public OffAuthRes m27mergeFrom(b bVar) throws IOException {
        while (true) {
            int iU = bVar.u();
            if (iU == 0) {
                break;
            }
            if (iU == 8) {
                setErrnum(bVar.j());
            } else if (iU == 18) {
                setErrmsg(bVar.h());
            } else if (iU == 26) {
                setVkey(bVar.h());
            } else if (iU == 34) {
                setSn(bVar.h());
            } else if (iU == 42) {
                GridKey gridKey = new GridKey();
                bVar.l(gridKey);
                addGks(gridKey);
            } else if (!parseUnknownField(bVar, iU)) {
                break;
            }
        }
        return this;
    }

    public OffAuthRes setErrmsg(a aVar) {
        this.hasErrmsg = true;
        this.errmsg_ = aVar;
        return this;
    }

    public OffAuthRes setErrnum(int i) {
        this.hasErrnum = true;
        this.errnum_ = i;
        return this;
    }

    public OffAuthRes setGks(int i, GridKey gridKey) {
        if (gridKey == null) {
            return this;
        }
        this.gks_.set(i, gridKey);
        return this;
    }

    public OffAuthRes setSn(a aVar) {
        this.hasSn = true;
        this.sn_ = aVar;
        return this;
    }

    public OffAuthRes setVkey(a aVar) {
        this.hasVkey = true;
        this.vkey_ = aVar;
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        if (hasErrnum()) {
            cVar.I(1, getErrnum());
        }
        if (hasErrmsg()) {
            cVar.E(2, getErrmsg());
        }
        if (hasVkey()) {
            cVar.E(3, getVkey());
        }
        if (hasSn()) {
            cVar.E(4, getSn());
        }
        Iterator<GridKey> it = getGksList().iterator();
        while (it.hasNext()) {
            cVar.M(5, it.next());
        }
    }

    public static OffAuthRes parseFrom(byte[] bArr) throws d {
        return (OffAuthRes) new OffAuthRes().mergeFrom(bArr);
    }
}
