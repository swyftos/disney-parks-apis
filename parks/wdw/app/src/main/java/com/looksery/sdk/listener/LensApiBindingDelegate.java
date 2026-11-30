package com.looksery.sdk.listener;

import com.looksery.sdk.LensApiBinder;

/* JADX INFO: loaded from: classes3.dex */
public interface LensApiBindingDelegate {
    void bind(String str, LensApiBinder lensApiBinder);

    Class getExportAnnotationClass();

    Class getImportAnnotationClass();
}
