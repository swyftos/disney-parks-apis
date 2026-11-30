package com.baidu.location.pb;

import com.google.protobuf.micro.b;
import com.google.protobuf.micro.c;
import com.google.protobuf.micro.d;
import com.google.protobuf.micro.e;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class GridKey extends e {
    public static final int GT_FIELD_NUMBER = 3;
    public static final int GX_FIELD_NUMBER = 1;
    public static final int GY_FIELD_NUMBER = 2;
    public static final int LEN_FIELD_NUMBER = 4;
    private boolean hasGt;
    private boolean hasGx;
    private boolean hasGy;
    private boolean hasLen;
    private int gx_ = 0;
    private int gy_ = 0;
    private int gt_ = 0;
    private int len_ = 0;
    private int cachedSize = -1;

    public static GridKey parseFrom(b bVar) throws IOException {
        return new GridKey().m17mergeFrom(bVar);
    }

    public final GridKey clear() {
        clearGx();
        clearGy();
        clearGt();
        clearLen();
        this.cachedSize = -1;
        return this;
    }

    public GridKey clearGt() {
        this.hasGt = false;
        this.gt_ = 0;
        return this;
    }

    public GridKey clearGx() {
        this.hasGx = false;
        this.gx_ = 0;
        return this;
    }

    public GridKey clearGy() {
        this.hasGy = false;
        this.gy_ = 0;
        return this;
    }

    public GridKey clearLen() {
        this.hasLen = false;
        this.len_ = 0;
        return this;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getGt() {
        return this.gt_;
    }

    public int getGx() {
        return this.gx_;
    }

    public int getGy() {
        return this.gy_;
    }

    public int getLen() {
        return this.len_;
    }

    public int getSerializedSize() {
        int iH = hasGx() ? c.h(1, getGx()) : 0;
        if (hasGy()) {
            iH += c.h(2, getGy());
        }
        if (hasGt()) {
            iH += c.h(3, getGt());
        }
        if (hasLen()) {
            iH += c.h(4, getLen());
        }
        this.cachedSize = iH;
        return iH;
    }

    public boolean hasGt() {
        return this.hasGt;
    }

    public boolean hasGx() {
        return this.hasGx;
    }

    public boolean hasGy() {
        return this.hasGy;
    }

    public boolean hasLen() {
        return this.hasLen;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public GridKey m17mergeFrom(b bVar) throws IOException {
        while (true) {
            int iU = bVar.u();
            if (iU == 0) {
                break;
            }
            if (iU == 8) {
                setGx(bVar.j());
            } else if (iU == 16) {
                setGy(bVar.j());
            } else if (iU == 24) {
                setGt(bVar.j());
            } else if (iU == 32) {
                setLen(bVar.j());
            } else if (!parseUnknownField(bVar, iU)) {
                break;
            }
        }
        return this;
    }

    public GridKey setGt(int i) {
        this.hasGt = true;
        this.gt_ = i;
        return this;
    }

    public GridKey setGx(int i) {
        this.hasGx = true;
        this.gx_ = i;
        return this;
    }

    public GridKey setGy(int i) {
        this.hasGy = true;
        this.gy_ = i;
        return this;
    }

    public GridKey setLen(int i) {
        this.hasLen = true;
        this.len_ = i;
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        if (hasGx()) {
            cVar.I(1, getGx());
        }
        if (hasGy()) {
            cVar.I(2, getGy());
        }
        if (hasGt()) {
            cVar.I(3, getGt());
        }
        if (hasLen()) {
            cVar.I(4, getLen());
        }
    }

    public static GridKey parseFrom(byte[] bArr) throws d {
        return (GridKey) new GridKey().mergeFrom(bArr);
    }
}
