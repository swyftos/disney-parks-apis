package ag0;

import java.io.Closeable;
import java.net.URI;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public interface n extends Closeable {

    public static final class a {
        private boolean a;
        private boolean b;
        private Date c;

        public a(boolean z, boolean z2, Date date) {
            this.a = z;
            this.b = z2;
            this.c = date;
        }

        public Date a() {
            return this.c;
        }

        public boolean b() {
            return this.b;
        }
    }

    a k(byte[] bArr, URI uri);

    a l0(byte[] bArr, int i, URI uri);
}
