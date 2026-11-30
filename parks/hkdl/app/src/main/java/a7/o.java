package a7;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface o {
    public static final o a = new a();

    class a implements o {
        a() {
        }

        @Override // a7.o
        public long a() {
            throw new NoSuchElementException();
        }

        @Override // a7.o
        public long b() {
            throw new NoSuchElementException();
        }

        @Override // a7.o
        public boolean next() {
            return false;
        }
    }

    long a();

    long b();

    boolean next();
}
