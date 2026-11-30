package hk0;

import java.io.PrintWriter;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k6 extends o4 {
    public final PrintWriter a;

    public k6(PrintWriter printWriter) {
        this.a = printWriter;
    }

    @Override // hk0.o4
    public final o4 a(Object obj) {
        this.a.print(obj);
        return this;
    }
}
