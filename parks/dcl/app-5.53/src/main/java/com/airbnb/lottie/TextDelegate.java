package com.airbnb.lottie;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class TextDelegate {
    private final Map<String, String> stringMap = new HashMap();
    private boolean cacheText = true;
    private final LottieAnimationView animationView = null;
    private final LottieDrawable drawable = null;

    public String getText(String str) {
        return str;
    }

    TextDelegate() {
    }

    public String getText(String str, String str2) {
        return getText(str2);
    }

    public final String getTextInternal(String str, String str2) {
        if (this.cacheText && this.stringMap.containsKey(str2)) {
            return this.stringMap.get(str2);
        }
        String text = getText(str, str2);
        if (this.cacheText) {
            this.stringMap.put(str2, text);
        }
        return text;
    }
}
