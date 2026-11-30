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
public final class StatData extends e {
    public static final int ACCS_FIELD_NUMBER = 5;
    public static final int COSTS_FIELD_NUMBER = 6;
    public static final int LOAD_FAIL_CNT_FIELD_NUMBER = 2;
    public static final int LOAD_SUCC_CNT_FIELD_NUMBER = 1;
    public static final int LOC_FAIL_CNT_FIELD_NUMBER = 4;
    public static final int LOC_SUCC_CNT_FIELD_NUMBER = 3;
    private List<Integer> accs_;
    private int cachedSize;
    private List<Integer> costs_;
    private boolean hasLoadFailCnt;
    private boolean hasLoadSuccCnt;
    private boolean hasLocFailCnt;
    private boolean hasLocSuccCnt;
    private int loadSuccCnt_ = 0;
    private int loadFailCnt_ = 0;
    private int locSuccCnt_ = 0;
    private int locFailCnt_ = 0;

    public StatData() {
        List<Integer> list = Collections.EMPTY_LIST;
        this.accs_ = list;
        this.costs_ = list;
        this.cachedSize = -1;
    }

    public static StatData parseFrom(b bVar) throws IOException {
        return new StatData().m35mergeFrom(bVar);
    }

    public StatData addAccs(int i) {
        if (this.accs_.isEmpty()) {
            this.accs_ = new ArrayList();
        }
        this.accs_.add(Integer.valueOf(i));
        return this;
    }

    public StatData addCosts(int i) {
        if (this.costs_.isEmpty()) {
            this.costs_ = new ArrayList();
        }
        this.costs_.add(Integer.valueOf(i));
        return this;
    }

    public final StatData clear() {
        clearLoadSuccCnt();
        clearLoadFailCnt();
        clearLocSuccCnt();
        clearLocFailCnt();
        clearAccs();
        clearCosts();
        this.cachedSize = -1;
        return this;
    }

    public StatData clearAccs() {
        this.accs_ = Collections.EMPTY_LIST;
        return this;
    }

    public StatData clearCosts() {
        this.costs_ = Collections.EMPTY_LIST;
        return this;
    }

    public StatData clearLoadFailCnt() {
        this.hasLoadFailCnt = false;
        this.loadFailCnt_ = 0;
        return this;
    }

    public StatData clearLoadSuccCnt() {
        this.hasLoadSuccCnt = false;
        this.loadSuccCnt_ = 0;
        return this;
    }

    public StatData clearLocFailCnt() {
        this.hasLocFailCnt = false;
        this.locFailCnt_ = 0;
        return this;
    }

    public StatData clearLocSuccCnt() {
        this.hasLocSuccCnt = false;
        this.locSuccCnt_ = 0;
        return this;
    }

    public int getAccs(int i) {
        return this.accs_.get(i).intValue();
    }

    public int getAccsCount() {
        return this.accs_.size();
    }

    public List<Integer> getAccsList() {
        return this.accs_;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getCosts(int i) {
        return this.costs_.get(i).intValue();
    }

    public int getCostsCount() {
        return this.costs_.size();
    }

    public List<Integer> getCostsList() {
        return this.costs_;
    }

    public int getLoadFailCnt() {
        return this.loadFailCnt_;
    }

    public int getLoadSuccCnt() {
        return this.loadSuccCnt_;
    }

    public int getLocFailCnt() {
        return this.locFailCnt_;
    }

    public int getLocSuccCnt() {
        return this.locSuccCnt_;
    }

    public int getSerializedSize() {
        int i = 0;
        int iH = hasLoadSuccCnt() ? c.h(1, getLoadSuccCnt()) : 0;
        if (hasLoadFailCnt()) {
            iH += c.h(2, getLoadFailCnt());
        }
        if (hasLocSuccCnt()) {
            iH += c.h(3, getLocSuccCnt());
        }
        if (hasLocFailCnt()) {
            iH += c.h(4, getLocFailCnt());
        }
        Iterator<Integer> it = getAccsList().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 += c.i(it.next().intValue());
        }
        int size = iH + i2 + getAccsList().size();
        Iterator<Integer> it2 = getCostsList().iterator();
        while (it2.hasNext()) {
            i += c.i(it2.next().intValue());
        }
        int size2 = size + i + getCostsList().size();
        this.cachedSize = size2;
        return size2;
    }

    public boolean hasLoadFailCnt() {
        return this.hasLoadFailCnt;
    }

    public boolean hasLoadSuccCnt() {
        return this.hasLoadSuccCnt;
    }

    public boolean hasLocFailCnt() {
        return this.hasLocFailCnt;
    }

    public boolean hasLocSuccCnt() {
        return this.hasLocSuccCnt;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public StatData m35mergeFrom(b bVar) throws IOException {
        while (true) {
            int iU = bVar.u();
            if (iU == 0) {
                break;
            }
            if (iU == 8) {
                setLoadSuccCnt(bVar.j());
            } else if (iU == 16) {
                setLoadFailCnt(bVar.j());
            } else if (iU == 24) {
                setLocSuccCnt(bVar.j());
            } else if (iU == 32) {
                setLocFailCnt(bVar.j());
            } else if (iU == 40) {
                addAccs(bVar.j());
            } else if (iU == 48) {
                addCosts(bVar.j());
            } else if (!parseUnknownField(bVar, iU)) {
                break;
            }
        }
        return this;
    }

    public StatData setAccs(int i, int i2) {
        this.accs_.set(i, Integer.valueOf(i2));
        return this;
    }

    public StatData setCosts(int i, int i2) {
        this.costs_.set(i, Integer.valueOf(i2));
        return this;
    }

    public StatData setLoadFailCnt(int i) {
        this.hasLoadFailCnt = true;
        this.loadFailCnt_ = i;
        return this;
    }

    public StatData setLoadSuccCnt(int i) {
        this.hasLoadSuccCnt = true;
        this.loadSuccCnt_ = i;
        return this;
    }

    public StatData setLocFailCnt(int i) {
        this.hasLocFailCnt = true;
        this.locFailCnt_ = i;
        return this;
    }

    public StatData setLocSuccCnt(int i) {
        this.hasLocSuccCnt = true;
        this.locSuccCnt_ = i;
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        if (hasLoadSuccCnt()) {
            cVar.I(1, getLoadSuccCnt());
        }
        if (hasLoadFailCnt()) {
            cVar.I(2, getLoadFailCnt());
        }
        if (hasLocSuccCnt()) {
            cVar.I(3, getLocSuccCnt());
        }
        if (hasLocFailCnt()) {
            cVar.I(4, getLocFailCnt());
        }
        Iterator<Integer> it = getAccsList().iterator();
        while (it.hasNext()) {
            cVar.I(5, it.next().intValue());
        }
        Iterator<Integer> it2 = getCostsList().iterator();
        while (it2.hasNext()) {
            cVar.I(6, it2.next().intValue());
        }
    }

    public static StatData parseFrom(byte[] bArr) throws d {
        return (StatData) new StatData().mergeFrom(bArr);
    }
}
