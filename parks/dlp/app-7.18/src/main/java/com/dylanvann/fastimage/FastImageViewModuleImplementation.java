package com.dylanvann.fastimage;

import android.app.Activity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.model.GlideUrl;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
class FastImageViewModuleImplementation {
    ReactApplicationContext reactContext;

    FastImageViewModuleImplementation(ReactApplicationContext reactApplicationContext) {
        this.reactContext = reactApplicationContext;
    }

    private Activity getCurrentActivity() {
        return this.reactContext.getCurrentActivity();
    }

    public void preload(final ReadableArray readableArray) {
        final Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        currentActivity.runOnUiThread(new Runnable() { // from class: com.dylanvann.fastimage.FastImageViewModuleImplementation.1
            @Override // java.lang.Runnable
            public void run() {
                GlideUrl uri;
                for (int i = 0; i < readableArray.size(); i++) {
                    ReadableMap map = readableArray.getMap(i);
                    FastImageSource imageSource = FastImageViewConverter.getImageSource(currentActivity, map);
                    if (map == null || !map.hasKey("uri") || map.getString("uri").isEmpty()) {
                        System.out.println("Source is null or URI is empty");
                    } else {
                        RequestManager requestManagerWith = Glide.with(currentActivity.getApplicationContext());
                        if (imageSource.isBase64Resource()) {
                            uri = imageSource.getSource();
                        } else {
                            uri = imageSource.isResource() ? imageSource.getUri() : imageSource.getGlideUrl();
                        }
                        requestManagerWith.load(uri).apply(FastImageViewConverter.getOptions(currentActivity, imageSource, map)).preload();
                    }
                }
            }
        });
    }

    public void clearMemoryCache(final Promise promise) {
        final Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            promise.resolve(null);
        } else {
            currentActivity.runOnUiThread(new Runnable() { // from class: com.dylanvann.fastimage.FastImageViewModuleImplementation.2
                @Override // java.lang.Runnable
                public void run() {
                    Glide.get(currentActivity.getApplicationContext()).clearMemory();
                    promise.resolve(null);
                }
            });
        }
    }

    public void clearDiskCache(Promise promise) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            promise.resolve(null);
        } else {
            Glide.get(currentActivity.getApplicationContext()).clearDiskCache();
            promise.resolve(null);
        }
    }
}
