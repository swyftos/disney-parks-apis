package com.adobe.marketing.mobile.notificationbuilder.internal;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.disney.id.android.error.InternalSDKError;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PushTemplateType.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0080\u0001\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/PushTemplateType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "BASIC", "CAROUSEL", "INPUT_BOX", "ZERO_BEZEL", "PRODUCT_RATING", "PRODUCT_CATALOG", "MULTI_ICON", "TIMER", InternalSDKError.ErrorCodeNames.UNKNOWN, "Companion", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum PushTemplateType {
    BASIC("basic"),
    CAROUSEL("car"),
    INPUT_BOX("input"),
    ZERO_BEZEL("zb"),
    PRODUCT_RATING("rate"),
    PRODUCT_CATALOG("cat"),
    MULTI_ICON("icon"),
    TIMER("timer"),
    UNKNOWN(AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    @JvmStatic
    public static final PushTemplateType fromString(String str) {
        return INSTANCE.fromString(str);
    }

    PushTemplateType(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: compiled from: PushTemplateType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/PushTemplateType$Companion;", "", "()V", "fromString", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/PushTemplateType;", "value", "", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final PushTemplateType fromString(String value) {
            if (value != null) {
                switch (value.hashCode()) {
                    case 3880:
                        if (value.equals("zb")) {
                            return PushTemplateType.ZERO_BEZEL;
                        }
                        break;
                    case 98260:
                        if (value.equals("car")) {
                            return PushTemplateType.CAROUSEL;
                        }
                        break;
                    case 98262:
                        if (value.equals("cat")) {
                            return PushTemplateType.PRODUCT_CATALOG;
                        }
                        break;
                    case 3226745:
                        if (value.equals("icon")) {
                            return PushTemplateType.MULTI_ICON;
                        }
                        break;
                    case 3493088:
                        if (value.equals("rate")) {
                            return PushTemplateType.PRODUCT_RATING;
                        }
                        break;
                    case 93508654:
                        if (value.equals("basic")) {
                            return PushTemplateType.BASIC;
                        }
                        break;
                    case 100358090:
                        if (value.equals("input")) {
                            return PushTemplateType.INPUT_BOX;
                        }
                        break;
                    case 110364485:
                        if (value.equals("timer")) {
                            return PushTemplateType.TIMER;
                        }
                        break;
                }
            }
            return PushTemplateType.UNKNOWN;
        }
    }
}
