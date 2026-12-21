package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class MobileSessionReplayConfiguration {
    static Double sampleSeed = Double.valueOf(100.0d);
    private Set<String> maskedViewClasses;
    private Set<String> maskedViewTags;
    private Set<String> unmaskedViewClasses;
    private Set<String> unmaskedViewTags;

    @SerializedName("enabled")
    private boolean enabled = false;

    @SerializedName("sampling_rate")
    private double samplingRate = 0.0d;

    @SerializedName("error_sampling_rate")
    private double errorSamplingRate = 100.0d;

    @SerializedName("mode")
    private String mode = "custom";

    @SerializedName("maskApplicationText")
    private boolean maskApplicationText = true;

    @SerializedName("maskUserInputText")
    private boolean maskUserInputText = true;

    @SerializedName("maskAllUserTouches")
    private boolean maskAllUserTouches = true;

    @SerializedName("maskAllImages")
    private boolean maskAllImages = true;

    @SerializedName("customMaskingRules")
    private List<CustomMaskingRule> customMaskingRules = new ArrayList();
    private TextMaskingStrategy textMaskingStrategy = TextMaskingStrategy.MASK_ALL_TEXT;

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public double getSamplingRate() {
        return this.samplingRate;
    }

    public void setSamplingRate(double d) {
        this.samplingRate = d;
    }

    public double getErrorSamplingRate() {
        return this.errorSamplingRate;
    }

    public void setErrorSamplingRate(double d) {
        this.errorSamplingRate = d;
    }

    public String getMode() {
        return this.mode;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public boolean isMaskApplicationText() {
        return this.textMaskingStrategy == TextMaskingStrategy.MASK_ALL_TEXT;
    }

    public void setMaskApplicationText(boolean z) {
        if (z) {
            this.textMaskingStrategy = TextMaskingStrategy.MASK_ALL_TEXT;
        } else if (this.maskUserInputText) {
            this.textMaskingStrategy = TextMaskingStrategy.MASK_USER_INPUT_TEXT;
        } else {
            this.textMaskingStrategy = TextMaskingStrategy.MASK_NO_TEXT;
        }
    }

    public boolean isMaskUserInputText() {
        TextMaskingStrategy textMaskingStrategy = this.textMaskingStrategy;
        return textMaskingStrategy == TextMaskingStrategy.MASK_ALL_TEXT || textMaskingStrategy == TextMaskingStrategy.MASK_USER_INPUT_TEXT;
    }

    public void setMaskUserInputText(boolean z) {
        TextMaskingStrategy textMaskingStrategy;
        if (this.textMaskingStrategy == TextMaskingStrategy.MASK_ALL_TEXT) {
            return;
        }
        if (z) {
            textMaskingStrategy = TextMaskingStrategy.MASK_USER_INPUT_TEXT;
        } else {
            textMaskingStrategy = TextMaskingStrategy.MASK_NO_TEXT;
        }
        this.textMaskingStrategy = textMaskingStrategy;
    }

    public boolean isMaskAllUserTouches() {
        return this.maskAllUserTouches;
    }

    public void setMaskAllUserTouches(boolean z) {
        this.maskAllUserTouches = z;
    }

    public boolean isMaskAllImages() {
        return this.maskAllImages;
    }

    public void setMaskAllImages(boolean z) {
        this.maskAllImages = z;
    }

    public List<CustomMaskingRule> getCustomMaskingRules() {
        return this.customMaskingRules;
    }

    public void setCustomMaskingRules(List<CustomMaskingRule> list) {
        this.customMaskingRules = list;
    }

    public boolean isSessionReplayEnabled() {
        return this.enabled && isSampled();
    }

    public boolean isSampled() {
        return sampleSeed.doubleValue() <= this.samplingRate;
    }

    public Set<String> getMaskedViewTags() {
        if (this.maskedViewTags == null) {
            this.maskedViewTags = new HashSet();
        }
        this.customMaskingRules.forEach(new Consumer() { // from class: com.newrelic.agent.android.sessionReplay.MobileSessionReplayConfiguration$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                MobileSessionReplayConfiguration.$r8$lambda$S5Jd6UTXRXa0YFgApItmQUfSy5s(this.f$0, (MobileSessionReplayConfiguration.CustomMaskingRule) obj);
            }
        });
        return this.maskedViewTags;
    }

    public static /* synthetic */ void $r8$lambda$S5Jd6UTXRXa0YFgApItmQUfSy5s(MobileSessionReplayConfiguration mobileSessionReplayConfiguration, CustomMaskingRule customMaskingRule) {
        mobileSessionReplayConfiguration.getClass();
        if (customMaskingRule.getOperator().equals("equals") && customMaskingRule.getType().equals("mask")) {
            mobileSessionReplayConfiguration.maskedViewTags.addAll(customMaskingRule.getName());
        }
    }

    public Set<String> getUnMaskedViewTags() {
        if (this.unmaskedViewTags == null) {
            this.unmaskedViewTags = new HashSet();
        }
        this.customMaskingRules.forEach(new Consumer() { // from class: com.newrelic.agent.android.sessionReplay.MobileSessionReplayConfiguration$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                MobileSessionReplayConfiguration.$r8$lambda$p2wpodwRctwFxnMGt0fC_O2xaQs(this.f$0, (MobileSessionReplayConfiguration.CustomMaskingRule) obj);
            }
        });
        return this.unmaskedViewTags;
    }

    public static /* synthetic */ void $r8$lambda$p2wpodwRctwFxnMGt0fC_O2xaQs(MobileSessionReplayConfiguration mobileSessionReplayConfiguration, CustomMaskingRule customMaskingRule) {
        mobileSessionReplayConfiguration.getClass();
        if (customMaskingRule.getOperator().equals("equals") && customMaskingRule.getType().equals("un-mask")) {
            mobileSessionReplayConfiguration.unmaskedViewTags.addAll(customMaskingRule.getName());
        }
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

    public boolean shouldMaskViewClass(String str) {
        Set<String> set = this.maskedViewClasses;
        return set != null && set.contains(str);
    }

    public boolean shouldUnmaskViewClass(String str) {
        Set<String> set = this.unmaskedViewClasses;
        return set != null && set.contains(str);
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
        getMaskedViewTags();
        Set<String> set = this.maskedViewTags;
        return set != null && set.contains(str);
    }

    public boolean shouldUnmaskViewTag(String str) {
        getUnMaskedViewTags();
        Set<String> set = this.unmaskedViewTags;
        return set != null && set.contains(str);
    }

    public static Double reseed() {
        Double dValueOf = Double.valueOf(Math.round((Math.random() * 100.0d) * 1000000.0d) / 1000000.0d);
        sampleSeed = dValueOf;
        return dValueOf;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            MobileSessionReplayConfiguration mobileSessionReplayConfiguration = (MobileSessionReplayConfiguration) obj;
            if (this.enabled == mobileSessionReplayConfiguration.enabled && Double.compare(mobileSessionReplayConfiguration.samplingRate, this.samplingRate) == 0 && Double.compare(mobileSessionReplayConfiguration.errorSamplingRate, this.errorSamplingRate) == 0 && this.maskApplicationText == mobileSessionReplayConfiguration.maskApplicationText && this.maskUserInputText == mobileSessionReplayConfiguration.maskUserInputText && this.maskAllUserTouches == mobileSessionReplayConfiguration.maskAllUserTouches && this.maskAllImages == mobileSessionReplayConfiguration.maskAllImages && Objects.equals(this.mode, mobileSessionReplayConfiguration.mode) && Objects.equals(this.customMaskingRules, mobileSessionReplayConfiguration.customMaskingRules) && this.textMaskingStrategy == mobileSessionReplayConfiguration.textMaskingStrategy) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.enabled), Double.valueOf(this.samplingRate), Double.valueOf(this.errorSamplingRate), this.mode, Boolean.valueOf(this.maskApplicationText), Boolean.valueOf(this.maskUserInputText), Boolean.valueOf(this.maskAllUserTouches), Boolean.valueOf(this.maskAllImages), this.customMaskingRules, this.textMaskingStrategy);
    }

    public void setConfiguration(MobileSessionReplayConfiguration mobileSessionReplayConfiguration) {
        if (mobileSessionReplayConfiguration.equals(this)) {
            return;
        }
        this.enabled = mobileSessionReplayConfiguration.enabled;
        this.samplingRate = mobileSessionReplayConfiguration.samplingRate;
        this.errorSamplingRate = mobileSessionReplayConfiguration.errorSamplingRate;
        this.mode = mobileSessionReplayConfiguration.mode;
        this.maskApplicationText = mobileSessionReplayConfiguration.maskApplicationText;
        this.maskUserInputText = mobileSessionReplayConfiguration.maskUserInputText;
        this.maskAllUserTouches = mobileSessionReplayConfiguration.maskAllUserTouches;
        this.maskAllImages = mobileSessionReplayConfiguration.maskAllImages;
        this.customMaskingRules = new ArrayList(mobileSessionReplayConfiguration.customMaskingRules);
        this.textMaskingStrategy = mobileSessionReplayConfiguration.textMaskingStrategy;
    }

    public TextMaskingStrategy getTextMaskingStrategy() {
        return this.textMaskingStrategy;
    }

    public void setTextMaskingStrategy(TextMaskingStrategy textMaskingStrategy) {
        this.textMaskingStrategy = textMaskingStrategy;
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

    public static class CustomMaskingRule {

        @SerializedName("identifier")
        private String identifier;

        @SerializedName("name")
        private List<String> name = new ArrayList();

        @SerializedName("operator")
        private String operator;

        @SerializedName(AnalyticsAttribute.TYPE_ATTRIBUTE)
        private String type;

        public String getIdentifier() {
            return this.identifier;
        }

        public void setIdentifier(String str) {
            this.identifier = str;
        }

        public List<String> getName() {
            return this.name;
        }

        public void setName(List<String> list) {
            this.name = list;
        }

        public String getOperator() {
            return this.operator;
        }

        public void setOperator(String str) {
            this.operator = str;
        }

        public String getType() {
            return this.type;
        }

        public void setType(String str) {
            this.type = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                CustomMaskingRule customMaskingRule = (CustomMaskingRule) obj;
                if (Objects.equals(this.identifier, customMaskingRule.identifier) && Objects.equals(this.name, customMaskingRule.name) && Objects.equals(this.operator, customMaskingRule.operator) && Objects.equals(this.type, customMaskingRule.type)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.identifier, this.name, this.operator, this.type);
        }
    }
}
