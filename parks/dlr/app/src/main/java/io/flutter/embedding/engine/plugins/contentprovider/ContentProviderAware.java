package io.flutter.embedding.engine.plugins.contentprovider;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface ContentProviderAware {
    void onAttachedToContentProvider(ContentProviderPluginBinding contentProviderPluginBinding);

    void onDetachedFromContentProvider();
}
