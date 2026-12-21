package com.disney.wdpro.dash.couchbase;

import com.disney.wdpro.dlog.DLog;
import com.google.common.base.Preconditions;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
class LazyList<E> extends ArrayList<E> {
    private static final long serialVersionUID = 1;
    private final Iterator<E> iterable;
    private final Runnable onInitEndCallback;
    private volatile AtomicBoolean initialized = new AtomicBoolean(false);
    private final transient Object lock = new Object();

    public LazyList(Iterable<E> iterable, Runnable runnable) {
        Preconditions.checkNotNull(iterable);
        this.iterable = iterable.iterator();
        this.onInitEndCallback = runnable;
    }

    private void init() {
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
        init();
        return (E) super.get(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        init();
        return super.size();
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
                    LazyIterator lazyIterator = new LazyIterator(super.size());
                    if (!it.hasNext()) {
                        return lazyIterator;
                    }
                    return Iterators.concat(Lists.newArrayList(it).iterator(), lazyIterator);
                } catch (Exception e) {
                    e.printStackTrace();
                    DLog.e(1, e, "Error calling iterator()", new Object[0]);
                    return it;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final class LazyIterator implements Iterator<E> {
        private int size;

        private LazyIterator(int i) {
            this.size = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return LazyList.this.iterable.hasNext() || this.size < LazyList.super.size();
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
            synchronized (LazyList.this.lock) {
                try {
                    int i = this.size;
                    this.size = i + 1;
                    if (i < LazyList.super.size()) {
                        return (E) LazyList.super.get(i);
                    }
                    E e = (E) LazyList.this.iterable.next();
                    LazyList.this.add(e);
                    return e;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
