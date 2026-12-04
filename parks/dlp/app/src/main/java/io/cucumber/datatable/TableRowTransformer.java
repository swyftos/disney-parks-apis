package io.cucumber.datatable;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface TableRowTransformer<T> {
    T transform(List<String> list) throws Throwable;
}
