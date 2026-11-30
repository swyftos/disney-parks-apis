package hk0;

import java.io.PrintStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m5 extends o4 {
    public final PrintStream a;

    public m5(PrintStream printStream) {
        this.a = printStream;
    }

    @Override // hk0.o4
    public final o4 a(Object obj) {
        this.a.print(obj);
        return this;
    }
}
