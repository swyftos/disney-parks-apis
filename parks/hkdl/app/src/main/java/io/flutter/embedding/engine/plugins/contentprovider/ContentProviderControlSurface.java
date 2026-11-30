package io.flutter.embedding.engine.plugins.contentprovider;

import android.content.ContentProvider;
import androidx.lifecycle.u;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface ContentProviderControlSurface {
    void attachToContentProvider(ContentProvider contentProvider, u uVar);

    void detachFromContentProvider();
}
