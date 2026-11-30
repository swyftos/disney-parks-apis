package zg;

import java.io.File;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class e<DataType> implements bh.a.b {
    private final xg.d<DataType> a;
    private final DataType b;
    private final xg.h c;

    e(xg.d<DataType> dVar, DataType datatype, xg.h hVar) {
        this.a = dVar;
        this.b = datatype;
        this.c = hVar;
    }

    @Override // bh.a.b
    public boolean a(File file) {
        return this.a.b(this.b, file, this.c);
    }
}
