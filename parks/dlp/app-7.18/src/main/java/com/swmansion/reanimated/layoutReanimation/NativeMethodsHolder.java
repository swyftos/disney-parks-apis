package com.swmansion.reanimated.layoutReanimation;

import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public interface NativeMethodsHolder {
    void cancelAnimation(int i);

    void checkDuplicateSharedTag(int i, int i2);

    void clearAnimationConfig(int i);

    int findPrecedingViewTagForTransition(int i);

    int[] getSharedGroup(int i);

    boolean hasAnimation(int i, int i2);

    boolean isLayoutAnimationEnabled();

    boolean shouldAnimateExiting(int i, boolean z);

    void startAnimation(int i, int i2, HashMap<String, Object> map);
}
