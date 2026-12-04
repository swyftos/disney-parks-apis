package io.cucumber.datatable;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface TableEntryTransformer<T> {
    T transform(Map<String, String> map) throws Throwable;
}
