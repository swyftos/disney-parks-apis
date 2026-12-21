package K5;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: ImmutableList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class B<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<E> f4569a;

    private B(List<E> list) {
        this.f4569a = Collections.unmodifiableList(list);
    }

    public static <E> B<E> a(List<E> list) {
        return new B<>(list);
    }

    public static <E> B<E> d(E... eArr) {
        return new B<>(Arrays.asList(eArr));
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(E e10) {
        return this.f4569a.add(e10);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        return this.f4569a.addAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.f4569a.clear();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.f4569a.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.f4569a.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return this.f4569a.equals(obj);
    }

    @Override // java.util.List
    public E get(int i10) {
        return this.f4569a.get(i10);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.f4569a.hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.f4569a.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f4569a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return this.f4569a.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.f4569a.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return this.f4569a.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        return this.f4569a.remove(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        return this.f4569a.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        return this.f4569a.retainAll(collection);
    }

    @Override // java.util.List
    public E set(int i10, E e10) {
        return this.f4569a.set(i10, e10);
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.f4569a.size();
    }

    @Override // java.util.List
    public List<E> subList(int i10, int i11) {
        return this.f4569a.subList(i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.f4569a.toArray();
    }

    @Override // java.util.List
    public void add(int i10, E e10) {
        this.f4569a.add(i10, e10);
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection<? extends E> collection) {
        return this.f4569a.addAll(i10, collection);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i10) {
        return this.f4569a.listIterator(i10);
    }

    @Override // java.util.List
    public E remove(int i10) {
        return this.f4569a.remove(i10);
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.f4569a.toArray(tArr);
    }
}
