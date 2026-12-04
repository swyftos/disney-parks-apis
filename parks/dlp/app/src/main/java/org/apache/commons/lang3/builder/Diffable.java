package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes6.dex */
@FunctionalInterface
public interface Diffable<T> {
    DiffResult<T> diff(T t);
}
