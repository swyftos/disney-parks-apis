package com.couchbase.lite.internal.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface Fn {

    @FunctionalInterface
    public interface BiFunction<T1, T2, R> {
        R apply(T1 t1, T2 t2);
    }

    @FunctionalInterface
    public interface Consumer<T> {
        void accept(T t);
    }

    @FunctionalInterface
    public interface ConsumerThrows<T, E extends Exception> {
        void accept(T t) throws Exception;
    }

    @FunctionalInterface
    @Deprecated
    public interface Function<T, R> {
        R apply(T t);
    }

    @FunctionalInterface
    @Deprecated
    public interface FunctionThrows<T, R, E extends Exception> {
        R apply(T t) throws Exception;
    }

    @FunctionalInterface
    public interface LongProviderThrows<E extends Exception> {
        long get() throws Exception;
    }

    @FunctionalInterface
    public interface NonNullFunction<T, R> {
        R apply(T t);
    }

    @FunctionalInterface
    public interface NonNullFunctionThrows<T, R, E extends Exception> {
        R apply(T t) throws Exception;
    }

    @FunctionalInterface
    public interface NullableConsumer<T> {
        void accept(T t);
    }

    @FunctionalInterface
    public interface NullableFunction<T, R> {
        R apply(T t);
    }

    @FunctionalInterface
    public interface NullableFunctionThrows<T, R, E extends Exception> {
        R apply(T t) throws Exception;
    }

    @FunctionalInterface
    public interface NullablePredicate<T> {
        boolean test(T t);
    }

    @FunctionalInterface
    public interface Predicate<T> {
        boolean test(T t);
    }

    @FunctionalInterface
    public interface Provider<T> {
        T get();
    }

    @FunctionalInterface
    public interface ProviderThrows<T, E extends Exception> {
        T get() throws Exception;
    }

    @FunctionalInterface
    public interface Runner {
        void run(Runnable runnable);
    }

    @FunctionalInterface
    public interface TaskThrows<E extends Exception> {
        void run() throws Exception;
    }

    static <T> void forAll(Collection<? extends T> collection, Consumer<T> consumer) {
        Iterator<? extends T> it = collection.iterator();
        while (it.hasNext()) {
            consumer.accept(it.next());
        }
    }

    static <T> T firstOrNull(Collection<? extends T> collection, Predicate<T> predicate) {
        for (T t : collection) {
            if (predicate.test(t)) {
                return t;
            }
        }
        return null;
    }

    static <T, R> R foldR(Collection<? extends T> collection, R r, BiFunction<R, T, R> biFunction) {
        Iterator<? extends T> it = collection.iterator();
        while (it.hasNext()) {
            r = biFunction.apply(r, it.next());
        }
        return r;
    }

    static <T> List<T> filterToList(Collection<? extends T> collection, NullablePredicate<T> nullablePredicate) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t : collection) {
            if (nullablePredicate.test(t)) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    static <T> Set<T> filterToSet(Collection<? extends T> collection, Predicate<T> predicate) {
        HashSet hashSet = new HashSet(collection.size());
        for (T t : collection) {
            if (predicate.test(t)) {
                hashSet.add(t);
            }
        }
        return hashSet;
    }

    static <T, R, E extends Exception> List<R> mapToList(Collection<? extends T> collection, NonNullFunctionThrows<T, R, E> nonNullFunctionThrows) throws Exception {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<? extends T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(nonNullFunctionThrows.apply(it.next()));
        }
        return arrayList;
    }

    static <T, R, E extends Exception> Set<R> mapToSet(Collection<? extends T> collection, NonNullFunctionThrows<T, R, E> nonNullFunctionThrows) throws Exception {
        HashSet hashSet = new HashSet(collection.size());
        Iterator<? extends T> it = collection.iterator();
        while (it.hasNext()) {
            hashSet.add(nonNullFunctionThrows.apply(it.next()));
        }
        return hashSet;
    }
}
