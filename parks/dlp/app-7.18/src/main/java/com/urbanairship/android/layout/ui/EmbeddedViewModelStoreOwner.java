package com.urbanairship.android.layout.ui;

import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class EmbeddedViewModelStoreOwner implements ViewModelStoreOwner {
    public static final EmbeddedViewModelStoreOwner INSTANCE = new EmbeddedViewModelStoreOwner();

    private EmbeddedViewModelStoreOwner() {
    }

    public ViewModelStore getViewModelStore() {
        return EmbeddedViewModelStore.INSTANCE;
    }
}
