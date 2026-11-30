package am0;

import java.io.PrintWriter;

/* JADX INFO: loaded from: classes31.dex */
public final class k6 extends o4 {
    public final PrintWriter a;

    public k6(PrintWriter printWriter) {
        this.a = printWriter;
    }

    @Override // am0.o4
    public final o4 a(Object obj) {
        this.a.print(obj);
        return this;
    }
}
