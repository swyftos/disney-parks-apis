package io.flutter.embedding.engine.plugins.service;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface ServiceAware {

    public interface OnModeChangeListener {
        void onMoveToBackground();

        void onMoveToForeground();
    }

    void onAttachedToService(ServicePluginBinding servicePluginBinding);

    void onDetachedFromService();
}
