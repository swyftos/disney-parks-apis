package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class g0<E> extends k0 implements Collection<E> {
    protected g0() {
    }

    @Override // java.util.Collection
    public boolean add(E e) {
        return j().add(e);
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        return j().addAll(collection);
    }

    @Override // java.util.Collection
    public void clear() {
        j().clear();
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return j().contains(obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return j().containsAll(collection);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return j().isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return j().iterator();
    }

    protected abstract Collection<E> j();

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        return j().remove(obj);
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        return j().removeAll(collection);
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        return j().retainAll(collection);
    }

    @Override // java.util.Collection
    public int size() {
        return j().size();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return j().toArray();
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) j().toArray(tArr);
    }
}
