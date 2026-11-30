package wg;

import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class e<DataType> implements yg.a.b {
    private final ug.d<DataType> a;
    private final DataType b;
    private final ug.i c;

    e(ug.d<DataType> dVar, DataType datatype, ug.i iVar) {
        this.a = dVar;
        this.b = datatype;
        this.c = iVar;
    }

    @Override // yg.a.b
    public boolean a(File file) {
        return this.a.a(this.b, file, this.c);
    }
}
