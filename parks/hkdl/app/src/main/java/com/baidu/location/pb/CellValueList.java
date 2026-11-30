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
public final class CellValueList extends e {
    public static final int CELL_VALUE_FIELD_NUMBER = 1;
    private List<CellValue> cellValue_ = Collections.EMPTY_LIST;
    private int cachedSize = -1;

    public static CellValueList parseFrom(b bVar) throws IOException {
        return new CellValueList().m15mergeFrom(bVar);
    }

    public CellValueList addCellValue(CellValue cellValue) {
        if (cellValue == null) {
            return this;
        }
        if (this.cellValue_.isEmpty()) {
            this.cellValue_ = new ArrayList();
        }
        this.cellValue_.add(cellValue);
        return this;
    }

    public final CellValueList clear() {
        clearCellValue();
        this.cachedSize = -1;
        return this;
    }

    public CellValueList clearCellValue() {
        this.cellValue_ = Collections.EMPTY_LIST;
        return this;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public CellValue getCellValue(int i) {
        return this.cellValue_.get(i);
    }

    public int getCellValueCount() {
        return this.cellValue_.size();
    }

    public List<CellValue> getCellValueList() {
        return this.cellValue_;
    }

    public int getSerializedSize() {
        Iterator<CellValue> it = getCellValueList().iterator();
        int iL = 0;
        while (it.hasNext()) {
            iL += c.l(1, it.next());
        }
        this.cachedSize = iL;
        return iL;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public CellValueList m15mergeFrom(b bVar) throws IOException {
        while (true) {
            int iU = bVar.u();
            if (iU == 0) {
                break;
            }
            if (iU == 10) {
                CellValue cellValue = new CellValue();
                bVar.l(cellValue);
                addCellValue(cellValue);
            } else if (!parseUnknownField(bVar, iU)) {
                break;
            }
        }
        return this;
    }

    public CellValueList setCellValue(int i, CellValue cellValue) {
        if (cellValue == null) {
            return this;
        }
        this.cellValue_.set(i, cellValue);
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        Iterator<CellValue> it = getCellValueList().iterator();
        while (it.hasNext()) {
            cVar.M(1, it.next());
        }
    }

    public static CellValueList parseFrom(byte[] bArr) throws d {
        return (CellValueList) new CellValueList().mergeFrom(bArr);
    }
}
