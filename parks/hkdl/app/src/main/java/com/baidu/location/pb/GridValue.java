package com.baidu.location.pb;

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
public final class GridValue extends e {
    public static final int DV_FIELD_NUMBER = 2;
    public static final int GK_FIELD_NUMBER = 1;
    public static final int IS_COMPRESSED_FIELD_NUMBER = 4;
    public static final int LEN_FIELD_NUMBER = 3;
    public static final int ORIG_FIELD_NUMBER = 5;
    private boolean hasGk;
    private boolean hasIsCompressed;
    private boolean hasLen;
    private boolean hasOrig;
    private GridKey gk_ = null;
    private List<DataValue> dv_ = Collections.EMPTY_LIST;
    private int len_ = 0;
    private boolean isCompressed_ = false;
    private Loc orig_ = null;
    private int cachedSize = -1;

    public static GridValue parseFrom(b bVar) throws IOException {
        return new GridValue().m19mergeFrom(bVar);
    }

    public GridValue addDv(DataValue dataValue) {
        if (dataValue == null) {
            return this;
        }
        if (this.dv_.isEmpty()) {
            this.dv_ = new ArrayList();
        }
        this.dv_.add(dataValue);
        return this;
    }

    public final GridValue clear() {
        clearGk();
        clearDv();
        clearLen();
        clearIsCompressed();
        clearOrig();
        this.cachedSize = -1;
        return this;
    }

    public GridValue clearDv() {
        this.dv_ = Collections.EMPTY_LIST;
        return this;
    }

    public GridValue clearGk() {
        this.hasGk = false;
        this.gk_ = null;
        return this;
    }

    public GridValue clearIsCompressed() {
        this.hasIsCompressed = false;
        this.isCompressed_ = false;
        return this;
    }

    public GridValue clearLen() {
        this.hasLen = false;
        this.len_ = 0;
        return this;
    }

    public GridValue clearOrig() {
        this.hasOrig = false;
        this.orig_ = null;
        return this;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public DataValue getDv(int i) {
        return this.dv_.get(i);
    }

    public int getDvCount() {
        return this.dv_.size();
    }

    public List<DataValue> getDvList() {
        return this.dv_;
    }

    public GridKey getGk() {
        return this.gk_;
    }

    public boolean getIsCompressed() {
        return this.isCompressed_;
    }

    public int getLen() {
        return this.len_;
    }

    public Loc getOrig() {
        return this.orig_;
    }

    public int getSerializedSize() {
        int iL = hasGk() ? c.l(1, getGk()) : 0;
        Iterator<DataValue> it = getDvList().iterator();
        while (it.hasNext()) {
            iL += c.l(2, it.next());
        }
        if (hasLen()) {
            iL += c.h(3, getLen());
        }
        if (hasIsCompressed()) {
            iL += c.b(4, getIsCompressed());
        }
        if (hasOrig()) {
            iL += c.l(5, getOrig());
        }
        this.cachedSize = iL;
        return iL;
    }

    public boolean hasGk() {
        return this.hasGk;
    }

    public boolean hasIsCompressed() {
        return this.hasIsCompressed;
    }

    public boolean hasLen() {
        return this.hasLen;
    }

    public boolean hasOrig() {
        return this.hasOrig;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public GridValue m19mergeFrom(b bVar) throws IOException {
        while (true) {
            int iU = bVar.u();
            if (iU == 0) {
                break;
            }
            if (iU == 10) {
                GridKey gridKey = new GridKey();
                bVar.l(gridKey);
                setGk(gridKey);
            } else if (iU == 18) {
                DataValue dataValue = new DataValue();
                bVar.l(dataValue);
                addDv(dataValue);
            } else if (iU == 24) {
                setLen(bVar.j());
            } else if (iU == 32) {
                setIsCompressed(bVar.g());
            } else if (iU == 42) {
                Loc loc = new Loc();
                bVar.l(loc);
                setOrig(loc);
            } else if (!parseUnknownField(bVar, iU)) {
                break;
            }
        }
        return this;
    }

    public GridValue setDv(int i, DataValue dataValue) {
        if (dataValue == null) {
            return this;
        }
        this.dv_.set(i, dataValue);
        return this;
    }

    public GridValue setGk(GridKey gridKey) {
        if (gridKey == null) {
            return clearGk();
        }
        this.hasGk = true;
        this.gk_ = gridKey;
        return this;
    }

    public GridValue setIsCompressed(boolean z) {
        this.hasIsCompressed = true;
        this.isCompressed_ = z;
        return this;
    }

    public GridValue setLen(int i) {
        this.hasLen = true;
        this.len_ = i;
        return this;
    }

    public GridValue setOrig(Loc loc) {
        if (loc == null) {
            return clearOrig();
        }
        this.hasOrig = true;
        this.orig_ = loc;
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        if (hasGk()) {
            cVar.M(1, getGk());
        }
        Iterator<DataValue> it = getDvList().iterator();
        while (it.hasNext()) {
            cVar.M(2, it.next());
        }
        if (hasLen()) {
            cVar.I(3, getLen());
        }
        if (hasIsCompressed()) {
            cVar.C(4, getIsCompressed());
        }
        if (hasOrig()) {
            cVar.M(5, getOrig());
        }
    }

    public static GridValue parseFrom(byte[] bArr) throws d {
        return (GridValue) new GridValue().mergeFrom(bArr);
    }
}
