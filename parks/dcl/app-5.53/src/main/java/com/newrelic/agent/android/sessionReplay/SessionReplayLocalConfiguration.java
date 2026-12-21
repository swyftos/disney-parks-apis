package com.newrelic.agent.android.sessionReplay;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SessionReplayLocalConfiguration {
    private TextMaskingStrategy textMaskingStrategy = TextMaskingStrategy.MASK_ALL_TEXT;
    private boolean maskAllUserTouches = false;
    private Set<String> maskedViewClasses = new HashSet();
    private Set<String> unmaskedViewClasses = new HashSet();
    private Set<String> maskedViewTags = new HashSet();
    private Set<String> unmaskedViewTags = new HashSet();
    private boolean maskApplicationText = true;
    private boolean maskUserInputText = true;

    public TextMaskingStrategy getTextMaskingStrategy() {
        return this.textMaskingStrategy;
    }

    public void setTextMaskingStrategy(TextMaskingStrategy textMaskingStrategy) {
        this.textMaskingStrategy = textMaskingStrategy;
        if (textMaskingStrategy == TextMaskingStrategy.MASK_ALL_TEXT) {
            this.maskApplicationText = true;
            this.maskUserInputText = true;
        } else if (textMaskingStrategy == TextMaskingStrategy.MASK_USER_INPUT_TEXT) {
            this.maskApplicationText = false;
            this.maskUserInputText = true;
        } else {
            this.maskApplicationText = false;
            this.maskUserInputText = false;
        }
    }

    public boolean isMaskAllUserTouches() {
        return this.maskAllUserTouches;
    }

    public void setMaskAllUserTouches(boolean z) {
        this.maskAllUserTouches = z;
    }

    public Set<String> getMaskedViewClasses() {
        if (this.maskedViewClasses == null) {
            this.maskedViewClasses = new HashSet();
        }
        return this.maskedViewClasses;
    }

    public Set<String> getUnmaskedViewClasses() {
        if (this.unmaskedViewClasses == null) {
            this.unmaskedViewClasses = new HashSet();
        }
        return this.unmaskedViewClasses;
    }

    public Set<String> getMaskedViewTags() {
        if (this.maskedViewTags == null) {
            this.maskedViewTags = new HashSet();
        }
        return this.maskedViewTags;
    }

    public Set<String> getUnmaskedViewTags() {
        if (this.unmaskedViewTags == null) {
            this.unmaskedViewTags = new HashSet();
        }
        return this.unmaskedViewTags;
    }

    public void addMaskViewClass(String str) {
        if (this.maskedViewClasses == null) {
            this.maskedViewClasses = new HashSet();
        }
        this.maskedViewClasses.add(str);
    }

    public void addUnmaskViewClass(String str) {
        if (this.unmaskedViewClasses == null) {
            this.unmaskedViewClasses = new HashSet();
        }
        this.unmaskedViewClasses.add(str);
    }

    public void addMaskViewTag(String str) {
        if (this.maskedViewTags == null) {
            this.maskedViewTags = new HashSet();
        }
        this.maskedViewTags.add(str);
    }

    public void addUnmaskViewTag(String str) {
        if (this.unmaskedViewTags == null) {
            this.unmaskedViewTags = new HashSet();
        }
        this.unmaskedViewTags.add(str);
    }

    public boolean shouldMaskViewTag(String str) {
        Set<String> set = this.maskedViewTags;
        return set != null && set.contains(str);
    }

    public boolean shouldUnmaskViewTag(String str) {
        Set<String> set = this.unmaskedViewTags;
        return set != null && set.contains(str);
    }

    public boolean isMaskApplicationText() {
        return this.maskApplicationText;
    }

    public boolean isMaskUserInputText() {
        return this.maskUserInputText;
    }
}
