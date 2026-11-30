package com.baidu.location.pb;

import com.google.protobuf.micro.a;
import com.google.protobuf.micro.b;
import com.google.protobuf.micro.c;
import com.google.protobuf.micro.d;
import com.google.protobuf.micro.e;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class OffDataRes extends e {
    public static final int ERRMSG_FIELD_NUMBER = 2;
    public static final int ERRNUM_FIELD_NUMBER = 1;
    public static final int GV_FIELD_NUMBER = 3;
    private int cachedSize;
    private a errmsg_;
    private int errnum_ = 0;
    private a gv_;
    private boolean hasErrmsg;
    private boolean hasErrnum;
    private boolean hasGv;

    public OffDataRes() {
        a aVar = a.c;
        this.errmsg_ = aVar;
        this.gv_ = aVar;
        this.cachedSize = -1;
    }

    public static OffDataRes parseFrom(b bVar) throws IOException {
        return new OffDataRes().m29mergeFrom(bVar);
    }

    public final OffDataRes clear() {
        clearErrnum();
        clearErrmsg();
        clearGv();
        this.cachedSize = -1;
        return this;
    }

    public OffDataRes clearErrmsg() {
        this.hasErrmsg = false;
        this.errmsg_ = a.c;
        return this;
    }

    public OffDataRes clearErrnum() {
        this.hasErrnum = false;
        this.errnum_ = 0;
        return this;
    }

    public OffDataRes clearGv() {
        this.hasGv = false;
        this.gv_ = a.c;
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

    public a getGv() {
        return this.gv_;
    }

    public int getSerializedSize() {
        int iH = hasErrnum() ? c.h(1, getErrnum()) : 0;
        if (hasErrmsg()) {
            iH += c.d(2, getErrmsg());
        }
        if (hasGv()) {
            iH += c.d(3, getGv());
        }
        this.cachedSize = iH;
        return iH;
    }

    public boolean hasErrmsg() {
        return this.hasErrmsg;
    }

    public boolean hasErrnum() {
        return this.hasErrnum;
    }

    public boolean hasGv() {
        return this.hasGv;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public OffDataRes m29mergeFrom(b bVar) throws IOException {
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
                setGv(bVar.h());
            } else if (!parseUnknownField(bVar, iU)) {
                break;
            }
        }
        return this;
    }

    public OffDataRes setErrmsg(a aVar) {
        this.hasErrmsg = true;
        this.errmsg_ = aVar;
        return this;
    }

    public OffDataRes setErrnum(int i) {
        this.hasErrnum = true;
        this.errnum_ = i;
        return this;
    }

    public OffDataRes setGv(a aVar) {
        this.hasGv = true;
        this.gv_ = aVar;
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        if (hasErrnum()) {
            cVar.I(1, getErrnum());
        }
        if (hasErrmsg()) {
            cVar.E(2, getErrmsg());
        }
        if (hasGv()) {
            cVar.E(3, getGv());
        }
    }

    public static OffDataRes parseFrom(byte[] bArr) throws d {
        return (OffDataRes) new OffDataRes().mergeFrom(bArr);
    }
}
