package io.cucumber.datatable.dependency.difflib;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface DiffAlgorithm<T> {
    Patch<T> diff(List<T> list, List<T> list2);

    Patch<T> diff(T[] tArr, T[] tArr2);
}
