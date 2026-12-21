package com.contentsquare.rn.masking;

import android.view.View;
import androidx.annotation.NonNull;
import com.contentsquare.android.Contentsquare;
import com.contentsquare.rn.utils.ReactNativeViewFinder;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class ViewMasker {

    @NonNull
    private final ReactNativeViewFinder mReactNativeViewFinder;

    public ViewMasker(@NonNull ReactNativeViewFinder reactNativeViewFinder) {
        this.mReactNativeViewFinder = reactNativeViewFinder;
    }

    public void maskView(@NonNull ReactApplicationContext reactApplicationContext, int i) {
        if (reactApplicationContext.getCurrentActivity() == null) {
            return;
        }
        this.mReactNativeViewFinder.findView(reactApplicationContext, i, new ReactNativeViewFinder.OnViewFoundListener() { // from class: com.contentsquare.rn.masking.ViewMasker$$ExternalSyntheticLambda1
            @Override // com.contentsquare.rn.utils.ReactNativeViewFinder.OnViewFoundListener
            public final void onViewFound(View view) {
                Contentsquare.mask(view);
            }
        });
    }

    public void unmaskView(@NonNull ReactApplicationContext reactApplicationContext, int i) {
        if (reactApplicationContext.getCurrentActivity() == null) {
            return;
        }
        this.mReactNativeViewFinder.findView(reactApplicationContext, i, new ReactNativeViewFinder.OnViewFoundListener() { // from class: com.contentsquare.rn.masking.ViewMasker$$ExternalSyntheticLambda0
            @Override // com.contentsquare.rn.utils.ReactNativeViewFinder.OnViewFoundListener
            public final void onViewFound(View view) {
                Contentsquare.unMask(view);
            }
        });
    }
}
