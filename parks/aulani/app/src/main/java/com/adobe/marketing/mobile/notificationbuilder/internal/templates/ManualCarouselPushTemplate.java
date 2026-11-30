package com.adobe.marketing.mobile.notificationbuilder.internal.templates;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.internal.util.IntentData;
import com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData;
import com.disney.id.android.Guest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManualCarouselPushTemplate.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ManualCarouselPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/CarouselPushTemplate;", Guest.DATA, "Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;", "(Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;)V", PushTemplateConstants.IntentKeys.CENTER_IMAGE_INDEX, "", "getCenterImageIndex$notificationbuilder_phoneRelease", "()I", "setCenterImageIndex$notificationbuilder_phoneRelease", "(I)V", "<set-?>", "", "intentAction", "getIntentAction$notificationbuilder_phoneRelease", "()Ljava/lang/String;", "Companion", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ManualCarouselPushTemplate extends CarouselPushTemplate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int centerImageIndex;
    private String intentAction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManualCarouselPushTemplate(NotificationData notificationData) {
        super(notificationData, null);
        Intrinsics.checkNotNullParameter(notificationData, Guest.DATA);
        this.centerImageIndex = -1;
        Companion companion = INSTANCE;
        this.centerImageIndex = companion.getDefaultCarouselIndex(getCarouselLayout());
        if (notificationData instanceof IntentData) {
            IntentData intentData = (IntentData) notificationData;
            if (intentData.getActionName() != null) {
                this.intentAction = intentData.getActionName();
                Integer integer = notificationData.getInteger(PushTemplateConstants.IntentKeys.CENTER_IMAGE_INDEX);
                this.centerImageIndex = integer != null ? integer.intValue() : companion.getDefaultCarouselIndex(getCarouselLayout());
            }
        }
    }

    /* JADX INFO: renamed from: getIntentAction$notificationbuilder_phoneRelease, reason: from getter */
    public final String getIntentAction() {
        return this.intentAction;
    }

    /* JADX INFO: renamed from: getCenterImageIndex$notificationbuilder_phoneRelease, reason: from getter */
    public final int getCenterImageIndex() {
        return this.centerImageIndex;
    }

    public final void setCenterImageIndex$notificationbuilder_phoneRelease(int i) {
        this.centerImageIndex = i;
    }

    /* JADX INFO: compiled from: ManualCarouselPushTemplate.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ManualCarouselPushTemplate$Companion;", "", "()V", "getDefaultCarouselIndex", "", "carouselLayoutType", "", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getDefaultCarouselIndex(String carouselLayoutType) {
            return Intrinsics.areEqual(carouselLayoutType, PushTemplateConstants.DefaultValues.FILMSTRIP_CAROUSEL_MODE) ? 1 : 0;
        }
    }
}
