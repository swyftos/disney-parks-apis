package org.chromium.base;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class o<E> implements Iterable<E> {
    private int c;
    private int d;
    private boolean e;
    public final List<E> a = new ArrayList();
    private boolean f = true;
    private final ThreadUtils.a b = new ThreadUtils.a();

    private class a implements Iterator {
        private int a;
        private int b;
        private boolean c;

        private void a() {
            if (this.c) {
                return;
            }
            this.c = true;
            o.this.l();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            o.this.i();
            int i = this.b;
            while (i < this.a && o.this.o(i) == null) {
                i++;
            }
            if (i < this.a) {
                return true;
            }
            a();
            return false;
        }

        @Override // java.util.Iterator
        public E next() {
            o.this.i();
            while (true) {
                int i = this.b;
                if (i >= this.a || o.this.o(i) != null) {
                    break;
                }
                this.b++;
            }
            int i2 = this.b;
            if (i2 >= this.a) {
                a();
                throw new NoSuchElementException();
            }
            o oVar = o.this;
            this.b = i2 + 1;
            return (E) oVar.o(i2);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private a() {
            o.this.p();
            this.a = o.this.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.f) {
            try {
                this.b.a();
            } catch (AssertionError e) {
                throw new AssertionError("ObserverList is not thread-safe; Observers MUST be added, removed and will be notified on the thread that created the ObserverList.", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int j() {
        return this.a.size();
    }

    private void k() {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            if (this.a.get(size) == null) {
                this.a.remove(size);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        int i = this.c - 1;
        this.c = i;
        if (i <= 0 && this.e) {
            this.e = false;
            k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public E o(int i) {
        return this.a.get(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        this.c++;
    }

    public boolean h(E e) {
        i();
        if (e == null || this.a.contains(e)) {
            return false;
        }
        this.a.add(e);
        this.d++;
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        i();
        return new a();
    }

    public void m() {
        this.f = false;
    }

    public boolean q(E e) {
        int iIndexOf;
        i();
        if (e == null || (iIndexOf = this.a.indexOf(e)) == -1) {
            return false;
        }
        if (this.c == 0) {
            this.a.remove(iIndexOf);
        } else {
            this.e = true;
            this.a.set(iIndexOf, null);
        }
        this.d--;
        return true;
    }
}
