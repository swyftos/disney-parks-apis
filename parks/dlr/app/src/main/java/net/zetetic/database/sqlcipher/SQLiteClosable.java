package net.zetetic.database.sqlcipher;

import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class SQLiteClosable implements Closeable {
    private int a = 1;

    public void b() {
        synchronized (this) {
            try {
                int i = this.a;
                if (i <= 0) {
                    throw new IllegalStateException("attempt to re-open an already-closed object: " + this);
                }
                this.a = i + 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        q();
    }

    protected abstract void n();

    public void q() {
        boolean z;
        synchronized (this) {
            z = true;
            int i = this.a - 1;
            this.a = i;
            if (i != 0) {
                z = false;
            }
        }
        if (z) {
            n();
        }
    }
}
