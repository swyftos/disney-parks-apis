package c6;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class y implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f10976a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g.a f10977b = new g.a() { // from class: c6.x
        @Override // c6.g.a
        public final g createDataSource() {
            return y.k();
        }
    };

    private y() {
    }

    public static /* synthetic */ y k() {
        return new y();
    }

    @Override // c6.g
    public void addTransferListener(d0 d0Var) {
    }

    @Override // c6.g
    public void close() {
    }

    @Override // c6.g
    public Uri getUri() {
        return null;
    }

    @Override // c6.g
    public long open(k kVar) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // x5.h
    public int read(byte[] bArr, int i6, int i7) {
        throw new UnsupportedOperationException();
    }
}
