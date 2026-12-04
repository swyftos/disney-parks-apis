package com.urbanairship.android.layout.ui;

import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
final class EmbeddedViewModelStoreOwner implements ViewModelStoreOwner {
    public static final EmbeddedViewModelStoreOwner INSTANCE = new EmbeddedViewModelStoreOwner();

    private EmbeddedViewModelStoreOwner() {
    }

    public ViewModelStore getViewModelStore() {
        return EmbeddedViewModelStore.INSTANCE;
    }
}
