package com.dylanvann.fastimage;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.ImageViewTarget;
import com.bumptech.glide.request.target.Target;
import com.dylanvann.fastimage.events.FastImageErrorEvent;
import com.dylanvann.fastimage.events.FastImageLoadEndEvent;
import com.dylanvann.fastimage.events.FastImageLoadEvent;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class FastImageRequestListener<T extends Drawable> implements RequestListener<T> {
    static final String REACT_ON_ERROR_EVENT = "onFastImageError";
    static final String REACT_ON_LOAD_END_EVENT = "onFastImageLoadEnd";
    static final String REACT_ON_LOAD_EVENT = "onFastImageLoad";
    private final String key;

    public /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, Target target, DataSource dataSource, boolean z) {
        return onResourceReady((Drawable) obj, obj2, (Target<Drawable>) target, dataSource, z);
    }

    FastImageRequestListener(String str) {
        this.key = str;
    }

    private static WritableMap mapFromResource(Drawable drawable) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt("width", drawable.getIntrinsicWidth());
        writableNativeMap.putInt("height", drawable.getIntrinsicHeight());
        return writableNativeMap;
    }

    public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<T> target, boolean z) {
        FastImageOkHttpProgressGlideModule.forget(this.key);
        if (!(target instanceof ImageViewTarget)) {
            return false;
        }
        AppCompatImageView appCompatImageView = (FastImageViewWithUrl) ((ImageViewTarget) target).getView();
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ThemedReactContext) appCompatImageView.getContext(), appCompatImageView.getId());
        int surfaceId = UIManagerHelper.getSurfaceId((View) appCompatImageView);
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("error", glideException != null ? glideException.getMessage() : "Load Failed");
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new FastImageErrorEvent(surfaceId, appCompatImageView.getId(), writableNativeMap));
            eventDispatcherForReactTag.dispatchEvent(new FastImageLoadEndEvent(surfaceId, appCompatImageView.getId()));
        }
        return false;
    }

    public boolean onResourceReady(T t, Object obj, Target<T> target, DataSource dataSource, boolean z) {
        if (!(target instanceof ImageViewTarget)) {
            return false;
        }
        AppCompatImageView appCompatImageView = (FastImageViewWithUrl) ((ImageViewTarget) target).getView();
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ThemedReactContext) appCompatImageView.getContext(), appCompatImageView.getId());
        int surfaceId = UIManagerHelper.getSurfaceId((View) appCompatImageView);
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new FastImageLoadEvent(surfaceId, appCompatImageView.getId(), t.getIntrinsicWidth(), t.getIntrinsicHeight()));
            eventDispatcherForReactTag.dispatchEvent(new FastImageLoadEndEvent(surfaceId, appCompatImageView.getId()));
        }
        return false;
    }
}
