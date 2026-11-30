package net.zetetic.database.sqlcipher;

import java.io.Closeable;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class SQLiteClosable implements Closeable {
    private int a = 1;

    public void a() {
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

    protected abstract void b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        f();
    }

    public void f() {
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
            b();
        }
    }
}
