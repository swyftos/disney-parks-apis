package com.disney.wdpro.dash.couchbase;

import com.google.common.collect.i1;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
class c0<E> extends ArrayList<E> {
    private static final long serialVersionUID = 1;
    private final Iterator<E> iterable;
    private final Runnable onInitEndCallback;
    private volatile AtomicBoolean initialized = new AtomicBoolean(false);
    private final transient Object lock = new Object();

    private final class a implements Iterator<E> {
        private int size;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return c0.this.iterable.hasNext() || this.size < c0.super.size();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.util.Iterator
        public E next() {
            synchronized (c0.this.lock) {
                try {
                    int i = this.size;
                    this.size = i + 1;
                    if (i < c0.super.size()) {
                        return (E) c0.super.get(i);
                    }
                    E e = (E) c0.this.iterable.next();
                    c0.this.add(e);
                    return e;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private a(int i) {
            this.size = i;
        }
    }

    public c0(Iterable<E> iterable, Runnable runnable) {
        com.google.common.base.s.s(iterable);
        this.iterable = iterable.iterator();
        this.onInitEndCallback = runnable;
    }

    private void h() {
        if (this.initialized.get()) {
            return;
        }
        synchronized (this.lock) {
            try {
                if (!this.initialized.get()) {
                    while (this.iterable.hasNext()) {
                        super.add(this.iterable.next());
                    }
                    this.initialized.set(true);
                    Runnable runnable = this.onInitEndCallback;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public E get(int i) {
        h();
        return (E) super.get(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        synchronized (this.lock) {
            try {
                Iterator<E> it = super.iterator();
                try {
                    if (!this.iterable.hasNext()) {
                        return it;
                    }
                    a aVar = new a(super.size());
                    if (!it.hasNext()) {
                        return aVar;
                    }
                    return i1.f(n1.k(it).iterator(), aVar);
                } catch (Exception e) {
                    e.printStackTrace();
                    return it;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        h();
        return super.size();
    }
}
