package io.flutter.embedding.engine.renderer;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface RenderSurface {
    void attachToRenderer(FlutterRenderer flutterRenderer);

    void detachFromRenderer();

    FlutterRenderer getAttachedRenderer();

    void pause();

    void resume();
}
