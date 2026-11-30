package io.flutter.embedding.engine.plugins.contentprovider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface ContentProviderAware {
    void onAttachedToContentProvider(ContentProviderPluginBinding contentProviderPluginBinding);

    void onDetachedFromContentProvider();
}
