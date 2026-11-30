package io.flutter.embedding.engine.plugins.contentprovider;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface ContentProviderAware {
    void onAttachedToContentProvider(ContentProviderPluginBinding contentProviderPluginBinding);

    void onDetachedFromContentProvider();
}
