package org.chromium.base;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class p<E> implements Iterable<E> {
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
            p.this.m();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            p.this.h();
            int i = this.b;
            while (i < this.a && p.this.o(i) == null) {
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
            p.this.h();
            while (true) {
                int i = this.b;
                if (i >= this.a || p.this.o(i) != null) {
                    break;
                }
                this.b++;
            }
            int i2 = this.b;
            if (i2 >= this.a) {
                a();
                throw new NoSuchElementException();
            }
            p pVar = p.this;
            this.b = i2 + 1;
            return (E) pVar.o(i2);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private a() {
            p.this.p();
            this.a = p.this.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.f) {
            try {
                this.b.a();
            } catch (AssertionError e) {
                throw new AssertionError("ObserverList is not thread-safe; Observers MUST be added, removed and will be notified on the thread that created the ObserverList.", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int i() {
        return this.a.size();
    }

    private void j() {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            if (this.a.get(size) == null) {
                this.a.remove(size);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        int i = this.c - 1;
        this.c = i;
        if (i <= 0 && this.e) {
            this.e = false;
            j();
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

    public boolean g(E e) {
        h();
        if (e == null || this.a.contains(e)) {
            return false;
        }
        this.a.add(e);
        this.d++;
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        h();
        return new a();
    }

    public void n() {
        this.f = false;
    }

    public boolean q(E e) {
        int iIndexOf;
        h();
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
