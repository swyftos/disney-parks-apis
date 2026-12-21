package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.com.google.gson.annotations.SerializedName;
import com.squareup.otto.Bus;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SessionReplayConfiguration {
    static Double sampleSeed = Double.valueOf(100.0d);
    private Set<String> maskedViewClasses;
    private Set<String> maskedViewTags;
    private Set<String> unmaskedViewClasses;
    private Set<String> unmaskedViewTags;

    @SerializedName("enabled")
    private boolean enabled = false;

    @SerializedName("sampling_rate")
    private double samplingRate = 10.0d;

    @SerializedName("error_sampling_rate")
    private double errorSamplingRate = 100.0d;

    @SerializedName("mode")
    private String mode = Bus.DEFAULT_IDENTIFIER;

    @SerializedName("mask_application_text")
    private boolean maskApplicationText = true;

    @SerializedName("mask_user_input_text")
    private boolean maskUserInputText = true;

    @SerializedName("mask_all_user_touches")
    private boolean maskAllUserTouches = false;

    @SerializedName("mask_all_images")
    private boolean maskAllImages = true;

    @SerializedName("custom_masking_rules")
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
        return this.maskApplicationText;
    }

    public void setMaskApplicationText(boolean z) {
        this.maskApplicationText = z;
        if (z) {
            this.textMaskingStrategy = TextMaskingStrategy.MASK_ALL_TEXT;
        } else if (this.maskUserInputText) {
            this.textMaskingStrategy = TextMaskingStrategy.MASK_USER_INPUT_TEXT;
        } else {
            this.textMaskingStrategy = TextMaskingStrategy.MASK_NO_TEXT;
        }
    }

    public boolean isMaskUserInputText() {
        return this.maskUserInputText;
    }

    public void setMaskUserInputText(boolean z) {
        this.maskUserInputText = z;
        if (this.maskApplicationText) {
            this.textMaskingStrategy = TextMaskingStrategy.MASK_ALL_TEXT;
        } else if (z) {
            this.textMaskingStrategy = TextMaskingStrategy.MASK_USER_INPUT_TEXT;
        } else {
            this.textMaskingStrategy = TextMaskingStrategy.MASK_NO_TEXT;
        }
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

    public void processCustomMaskingRules() {
        Set<String> set = this.maskedViewTags;
        if (set == null) {
            this.maskedViewTags = new HashSet();
        } else {
            set.clear();
        }
        Set<String> set2 = this.unmaskedViewTags;
        if (set2 == null) {
            this.unmaskedViewTags = new HashSet();
        } else {
            set2.clear();
        }
        Set<String> set3 = this.maskedViewClasses;
        if (set3 == null) {
            this.maskedViewClasses = new HashSet();
        } else {
            set3.clear();
        }
        Set<String> set4 = this.unmaskedViewClasses;
        if (set4 == null) {
            this.unmaskedViewClasses = new HashSet();
        } else {
            set4.clear();
        }
        List<CustomMaskingRule> list = this.customMaskingRules;
        if (list != null) {
            list.forEach(new Consumer() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    SessionReplayConfiguration.m1056$r8$lambda$55vy0Esxx3X85nL3B19_wfmN0g(this.f$0, (SessionReplayConfiguration.CustomMaskingRule) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$55vy0-Esxx3X85nL3B19_wfmN0g, reason: not valid java name */
    public static /* synthetic */ void m1056$r8$lambda$55vy0Esxx3X85nL3B19_wfmN0g(SessionReplayConfiguration sessionReplayConfiguration, CustomMaskingRule customMaskingRule) {
        sessionReplayConfiguration.getClass();
        if (customMaskingRule == null || customMaskingRule.getOperator() == null || customMaskingRule.getType() == null || customMaskingRule.getIdentifier() == null) {
            return;
        }
        if (customMaskingRule.getOperator().equals("equals") && customMaskingRule.getType().equals("mask") && customMaskingRule.getIdentifier().equals("tag")) {
            if (customMaskingRule.getName() != null) {
                sessionReplayConfiguration.maskedViewTags.addAll(customMaskingRule.getName());
                return;
            }
            return;
        }
        if (customMaskingRule.getOperator().equals("equals") && customMaskingRule.getType().equals("unmask") && customMaskingRule.getIdentifier().equals("tag")) {
            if (customMaskingRule.getName() != null) {
                sessionReplayConfiguration.unmaskedViewTags.addAll(customMaskingRule.getName());
            }
        } else if (customMaskingRule.getOperator().equals("equals") && customMaskingRule.getType().equals("mask") && customMaskingRule.getIdentifier().equals("class")) {
            if (customMaskingRule.getName() != null) {
                sessionReplayConfiguration.maskedViewClasses.addAll(customMaskingRule.getName());
            }
        } else if (customMaskingRule.getOperator().equals("equals") && customMaskingRule.getType().equals("unmask") && customMaskingRule.getIdentifier().equals("class") && customMaskingRule.getName() != null) {
            sessionReplayConfiguration.unmaskedViewClasses.addAll(customMaskingRule.getName());
        }
    }

    public boolean isSessionReplayEnabled() {
        return this.enabled && isSampled();
    }

    public boolean isSampled() {
        return sampleSeed.doubleValue() <= this.samplingRate;
    }

    public boolean shouldMaskViewTag(String str) {
        Set<String> set = this.maskedViewTags;
        return set != null && set.contains(str);
    }

    public boolean shouldUnmaskViewTag(String str) {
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
            SessionReplayConfiguration sessionReplayConfiguration = (SessionReplayConfiguration) obj;
            if (this.enabled == sessionReplayConfiguration.enabled && Double.compare(sessionReplayConfiguration.samplingRate, this.samplingRate) == 0 && Double.compare(sessionReplayConfiguration.errorSamplingRate, this.errorSamplingRate) == 0 && this.maskApplicationText == sessionReplayConfiguration.maskApplicationText && this.maskUserInputText == sessionReplayConfiguration.maskUserInputText && this.maskAllUserTouches == sessionReplayConfiguration.maskAllUserTouches && this.maskAllImages == sessionReplayConfiguration.maskAllImages && Objects.equals(this.mode, sessionReplayConfiguration.mode) && Objects.equals(this.customMaskingRules, sessionReplayConfiguration.customMaskingRules) && this.textMaskingStrategy == sessionReplayConfiguration.textMaskingStrategy) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.enabled), Double.valueOf(this.samplingRate), Double.valueOf(this.errorSamplingRate), this.mode, Boolean.valueOf(this.maskApplicationText), Boolean.valueOf(this.maskUserInputText), Boolean.valueOf(this.maskAllUserTouches), Boolean.valueOf(this.maskAllImages), this.customMaskingRules, this.textMaskingStrategy);
    }

    public void setConfiguration(SessionReplayConfiguration sessionReplayConfiguration) {
        if (sessionReplayConfiguration.equals(this)) {
            return;
        }
        this.enabled = sessionReplayConfiguration.enabled;
        this.samplingRate = sessionReplayConfiguration.samplingRate;
        this.errorSamplingRate = sessionReplayConfiguration.errorSamplingRate;
        this.mode = sessionReplayConfiguration.mode;
        this.maskApplicationText = sessionReplayConfiguration.maskApplicationText;
        this.maskUserInputText = sessionReplayConfiguration.maskUserInputText;
        this.maskAllUserTouches = sessionReplayConfiguration.maskAllUserTouches;
        this.maskAllImages = sessionReplayConfiguration.maskAllImages;
        this.customMaskingRules = new ArrayList(sessionReplayConfiguration.customMaskingRules);
        this.textMaskingStrategy = sessionReplayConfiguration.textMaskingStrategy;
    }

    public TextMaskingStrategy getTextMaskingStrategy() {
        return this.textMaskingStrategy;
    }

    public void setTextMaskingStrategy(TextMaskingStrategy textMaskingStrategy) {
        this.textMaskingStrategy = textMaskingStrategy;
    }

    public Set<String> getMaskedViewClasses() {
        return this.maskedViewClasses;
    }

    public Set<String> getUnmaskedViewClasses() {
        return this.unmaskedViewClasses;
    }

    public Set<String> getMaskedViewTags() {
        return this.maskedViewTags;
    }

    public Set<String> getUnmaskedViewTags() {
        return this.unmaskedViewTags;
    }

    public String toString() {
        return "MobileSessionReplayConfiguration{enabled=" + this.enabled + ", samplingRate=" + this.samplingRate + ", errorSamplingRate=" + this.errorSamplingRate + ", mode='" + this.mode + "', maskApplicationText=" + this.maskApplicationText + ", maskUserInputText=" + this.maskUserInputText + ", maskAllUserTouches=" + this.maskAllUserTouches + ", maskAllImages=" + this.maskAllImages + ", textMaskingStrategy=" + String.valueOf(this.textMaskingStrategy) + ", customMaskingRules=" + String.valueOf(this.customMaskingRules) + ", maskedViewClasses=" + String.valueOf(this.maskedViewClasses) + ", unmaskedViewClasses=" + String.valueOf(this.unmaskedViewClasses) + ", maskedViewTags=" + String.valueOf(this.maskedViewTags) + ", unmaskedViewTags=" + String.valueOf(this.unmaskedViewTags) + "}";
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

        public String toString() {
            return "CustomMaskingRule{identifier='" + this.identifier + "', name=" + String.valueOf(this.name) + ", operator='" + this.operator + "', type='" + this.type + "'}";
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
