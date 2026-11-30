package com.adobe.marketing.mobile.notificationbuilder;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.error.InternalSDKError;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: PushTemplateConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001:\u0010\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants;", "", "()V", "CACHE_BASE_DIR", "", "DEFAULT_DELETE_ICON_NAME", "LOG_TAG", "PUSH_IMAGE_CACHE", "ActionButtons", "ActionType", "CarouselItemKeys", "CatalogActionIds", "CatalogItemKeys", "DefaultValues", "FriendlyViewNames", "IntentActions", "IntentKeys", "MethodNames", "MultiIconTemplateKeys", "NotificationAction", "ProductRatingKeys", "PushPayloadKeys", "RatingAction", "TrackingKeys", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class PushTemplateConstants {
    public static final String CACHE_BASE_DIR = "pushtemplates";
    public static final String DEFAULT_DELETE_ICON_NAME = "cross";
    public static final PushTemplateConstants INSTANCE = new PushTemplateConstants();
    public static final String LOG_TAG = "PushTemplates";
    public static final String PUSH_IMAGE_CACHE = "pushimagecache";

    /* JADX INFO: compiled from: PushTemplateConstants.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$ActionType;", "", "(Ljava/lang/String;I)V", "DEEPLINK", "WEBURL", "DISMISS", "OPENAPP", InternalSDKError.ErrorCodeNames.NONE, "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public enum ActionType {
        DEEPLINK,
        WEBURL,
        DISMISS,
        OPENAPP,
        NONE
    }

    private PushTemplateConstants() {
    }

    /* JADX INFO: compiled from: PushTemplateConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$ActionButtons;", "", "()V", "LABEL", "", "TYPE", "URI", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class ActionButtons {
        public static final ActionButtons INSTANCE = new ActionButtons();
        public static final String LABEL = "label";
        public static final String TYPE = "type";
        public static final String URI = "uri";

        private ActionButtons() {
        }
    }

    /* JADX INFO: compiled from: PushTemplateConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$RatingAction;", "", "()V", "TYPE", "", "URI", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class RatingAction {
        public static final RatingAction INSTANCE = new RatingAction();
        public static final String TYPE = "type";
        public static final String URI = "uri";

        private RatingAction() {
        }
    }

    /* JADX INFO: compiled from: PushTemplateConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$NotificationAction;", "", "()V", "CLICKED", "", "DISMISSED", "INPUT_RECEIVED", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class NotificationAction {
        public static final String CLICKED = "Notification Clicked";
        public static final String DISMISSED = "Notification Dismissed";
        public static final String INPUT_RECEIVED = "Input Received";
        public static final NotificationAction INSTANCE = new NotificationAction();

        private NotificationAction() {
        }
    }

    /* JADX INFO: compiled from: PushTemplateConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$TrackingKeys;", "", "()V", "ACTION_ID", "", "ACTION_URI", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class TrackingKeys {
        public static final String ACTION_ID = "actionId";
        public static final String ACTION_URI = "actionUri";
        public static final TrackingKeys INSTANCE = new TrackingKeys();

        private TrackingKeys() {
        }
    }

    /* JADX INFO: compiled from: PushTemplateConstants.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u0016X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$DefaultValues;", "", "()V", "AUTO_CAROUSEL_MODE", "", "CAROUSEL_MAX_BITMAP_HEIGHT", "", "CAROUSEL_MAX_BITMAP_WIDTH", "CAROUSEL_MINIMUM_IMAGE_COUNT", "DEFAULT_CHANNEL_ID", "DEFAULT_CHANNEL_NAME", "DEFAULT_MANUAL_CAROUSEL_MODE", "FILMSTRIP_CAROUSEL_CENTER_INDEX", "FILMSTRIP_CAROUSEL_MODE", "ICON_TEMPLATE_MAX_IMAGE_COUNT", "ICON_TEMPLATE_MIN_IMAGE_COUNT", "INPUT_BOX_DEFAULT_REPLY_TEXT", "MANUAL_CAROUSEL_START_INDEX", "NO_CENTER_INDEX_SET", "PRODUCT_CATALOG_START_INDEX", "PRODUCT_CATALOG_VERTICAL_LAYOUT", "PUSH_NOTIFICATION_IMAGE_CACHE_EXPIRY_IN_MILLISECONDS", "", "getPUSH_NOTIFICATION_IMAGE_CACHE_EXPIRY_IN_MILLISECONDS$notificationbuilder_phoneRelease", "()J", "SILENT_CHANNEL_NAME", "SILENT_NOTIFICATION_CHANNEL_ID", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DefaultValues {
        public static final String AUTO_CAROUSEL_MODE = "auto";
        public static final int CAROUSEL_MAX_BITMAP_HEIGHT = 200;
        public static final int CAROUSEL_MAX_BITMAP_WIDTH = 300;
        public static final int CAROUSEL_MINIMUM_IMAGE_COUNT = 3;
        public static final String DEFAULT_CHANNEL_ID = "AEPSDKPushChannel";
        public static final String DEFAULT_CHANNEL_NAME = "General Notifications";
        public static final String DEFAULT_MANUAL_CAROUSEL_MODE = "default";
        public static final int FILMSTRIP_CAROUSEL_CENTER_INDEX = 1;
        public static final String FILMSTRIP_CAROUSEL_MODE = "filmstrip";
        public static final int ICON_TEMPLATE_MAX_IMAGE_COUNT = 5;
        public static final int ICON_TEMPLATE_MIN_IMAGE_COUNT = 3;
        public static final String INPUT_BOX_DEFAULT_REPLY_TEXT = "Reply";
        public static final int MANUAL_CAROUSEL_START_INDEX = 0;
        public static final int NO_CENTER_INDEX_SET = -1;
        public static final int PRODUCT_CATALOG_START_INDEX = 0;
        public static final String PRODUCT_CATALOG_VERTICAL_LAYOUT = "vertical";
        public static final String SILENT_CHANNEL_NAME = "Silent Notifications";
        public static final String SILENT_NOTIFICATION_CHANNEL_ID = "AEPSDKSilentPushChannel";
        public static final DefaultValues INSTANCE = new DefaultValues();
        private static final long PUSH_NOTIFICATION_IMAGE_CACHE_EXPIRY_IN_MILLISECONDS = TimeUnit.DAYS.toMillis(3);

        private DefaultValues() {
        }

        public final long getPUSH_NOTIFICATION_IMAGE_CACHE_EXPIRY_IN_MILLISECONDS$notificationbuilder_phoneRelease() {
            return PUSH_NOTIFICATION_IMAGE_CACHE_EXPIRY_IN_MILLISECONDS;
        }
    }

    /* JADX INFO: compiled from: PushTemplateConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$MethodNames;", "", "()V", "SET_BACKGROUND_COLOR", "", "SET_TEXT_COLOR", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class MethodNames {
        public static final MethodNames INSTANCE = new MethodNames();
        public static final String SET_BACKGROUND_COLOR = "setBackgroundColor";
        public static final String SET_TEXT_COLOR = "setTextColor";

        private MethodNames() {
        }
    }

    /* JADX INFO: compiled from: PushTemplateConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$FriendlyViewNames;", "", "()V", "CTA_BUTTON", "", "NOTIFICATION_BACKGROUND", "NOTIFICATION_BODY_TEXT", "NOTIFICATION_TITLE", "TIMER_TEXT", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class FriendlyViewNames {
        public static final String CTA_BUTTON = "product catalog cta button";
        public static final FriendlyViewNames INSTANCE = new FriendlyViewNames();
        public static final String NOTIFICATION_BACKGROUND = "notification background";
        public static final String NOTIFICATION_BODY_TEXT = "notification body text";
        public static final String NOTIFICATION_TITLE = "notification title";
        public static final String TIMER_TEXT = "Timer Text";

        private FriendlyViewNames() {
        }
    }

    /* JADX INFO: compiled from: PushTemplateConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b/\bÆ\u0002\u0018\u00002\u00020\u0001:\u00012B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$PushPayloadKeys;", "", "()V", "ACTION_BUTTONS", "", "ACTION_TYPE", "ACTION_URI", "BACKGROUND_COLOR", "BADGE_COUNT", "BODY", "BODY_TEXT_COLOR", "CAROUSEL_ITEMS", "CAROUSEL_LAYOUT", "CAROUSEL_OPERATION_MODE", "CATALOG_CTA_BUTTON_COLOR", "CATALOG_CTA_BUTTON_TEXT", "CATALOG_CTA_BUTTON_TEXT_COLOR", "CATALOG_CTA_BUTTON_URI", "CATALOG_ITEMS", "CATALOG_LAYOUT", "CHANNEL_ID", "EXPANDED_BODY_TEXT", "IMAGE_URL", "INPUT_BOX_FEEDBACK_IMAGE", "INPUT_BOX_FEEDBACK_TEXT", "INPUT_BOX_HINT", "INPUT_BOX_RECEIVER_NAME", "LARGE_ICON", "LEGACY_SMALL_ICON", "MULTI_ICON_CLOSE_BUTTON", "MULTI_ICON_ITEMS", "PRIORITY", "RATING_ACTIONS", "RATING_SELECTED_ICON", "RATING_UNSELECTED_ICON", "REMIND_LATER_DURATION", "REMIND_LATER_TEXT", "REMIND_LATER_TIMESTAMP", "SMALL_ICON", "SMALL_ICON_COLOR", "SOUND", "STICKY", "TAG", "TEMPLATE_TYPE", "TICKER", "TITLE", "TITLE_TEXT_COLOR", "VERSION", "VISIBILITY", "ZERO_BEZEL_COLLAPSED_STYLE", "TimerKeys", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class PushPayloadKeys {
        public static final String ACTION_BUTTONS = "adb_act";
        public static final String ACTION_TYPE = "adb_a_type";
        public static final String ACTION_URI = "adb_uri";
        public static final String BACKGROUND_COLOR = "adb_clr_bg";
        public static final String BADGE_COUNT = "adb_n_count";
        public static final String BODY = "adb_body";
        public static final String BODY_TEXT_COLOR = "adb_clr_body";
        public static final String CAROUSEL_ITEMS = "adb_items";
        public static final String CAROUSEL_LAYOUT = "adb_car_layout";
        public static final String CAROUSEL_OPERATION_MODE = "adb_car_mode";
        public static final String CATALOG_CTA_BUTTON_COLOR = "adb_cta_clr";
        public static final String CATALOG_CTA_BUTTON_TEXT = "adb_cta_txt";
        public static final String CATALOG_CTA_BUTTON_TEXT_COLOR = "adb_cta_txt_clr";
        public static final String CATALOG_CTA_BUTTON_URI = "adb_cta_uri";
        public static final String CATALOG_ITEMS = "adb_items";
        public static final String CATALOG_LAYOUT = "adb_display";
        public static final String CHANNEL_ID = "adb_channel_id";
        public static final String EXPANDED_BODY_TEXT = "adb_body_ex";
        public static final String IMAGE_URL = "adb_image";
        public static final String INPUT_BOX_FEEDBACK_IMAGE = "adb_feedback_img";
        public static final String INPUT_BOX_FEEDBACK_TEXT = "adb_feedback_txt";
        public static final String INPUT_BOX_HINT = "adb_input_txt";
        public static final String INPUT_BOX_RECEIVER_NAME = "adb_input_receiver";
        public static final PushPayloadKeys INSTANCE = new PushPayloadKeys();
        public static final String LARGE_ICON = "adb_large_icon";
        public static final String LEGACY_SMALL_ICON = "adb_icon";
        public static final String MULTI_ICON_CLOSE_BUTTON = "adb_cancel_image";
        public static final String MULTI_ICON_ITEMS = "adb_items";
        public static final String PRIORITY = "adb_n_priority";
        public static final String RATING_ACTIONS = "adb_rate_act";
        public static final String RATING_SELECTED_ICON = "adb_rate_selected_icon";
        public static final String RATING_UNSELECTED_ICON = "adb_rate_unselected_icon";
        public static final String REMIND_LATER_DURATION = "adb_rem_sec";
        public static final String REMIND_LATER_TEXT = "adb_rem_txt";
        public static final String REMIND_LATER_TIMESTAMP = "adb_rem_ts";
        public static final String SMALL_ICON = "adb_small_icon";
        public static final String SMALL_ICON_COLOR = "adb_clr_icon";
        public static final String SOUND = "adb_sound";
        public static final String STICKY = "adb_sticky";
        public static final String TAG = "adb_tag";
        public static final String TEMPLATE_TYPE = "adb_template_type";
        public static final String TICKER = "adb_ticker";
        public static final String TITLE = "adb_title";
        public static final String TITLE_TEXT_COLOR = "adb_clr_title";
        public static final String VERSION = "adb_version";
        public static final String VISIBILITY = "adb_n_visibility";
        public static final String ZERO_BEZEL_COLLAPSED_STYLE = "adb_col_style";

        private PushPayloadKeys() {
        }

        /* JADX INFO: compiled from: PushTemplateConstants.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$PushPayloadKeys$TimerKeys;", "", "()V", "ALTERNATE_BODY", "", "ALTERNATE_EXPANDED_BODY", "ALTERNATE_IMAGE", "ALTERNATE_TITLE", "TIMER_COLOR", "TIMER_DURATION", "TIMER_END_TIME", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class TimerKeys {
            public static final String ALTERNATE_BODY = "adb_body_alt";
            public static final String ALTERNATE_EXPANDED_BODY = "adb_body_ex_alt";
            public static final String ALTERNATE_IMAGE = "adb_image_alt";
            public static final String ALTERNATE_TITLE = "adb_title_alt";
            public static final TimerKeys INSTANCE = new TimerKeys();
            public static final String TIMER_COLOR = "adb_clr_tmr";
            public static final String TIMER_DURATION = "adb_tmr_dur";
            public static final String TIMER_END_TIME = "adb_tmr_end";

            private TimerKeys() {
            }
        }
    }

    /* JADX INFO: compiled from: PushTemplateConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$CarouselItemKeys;", "", "()V", "IMAGE", "", "TEXT", "URI", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class CarouselItemKeys {
        public static final String IMAGE = "img";
        public static final CarouselItemKeys INSTANCE = new CarouselItemKeys();
        public static final String TEXT = "txt";
        public static final String URI = "uri";

        private CarouselItemKeys() {
        }
    }

    /* JADX INFO: compiled from: PushTemplateConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$CatalogItemKeys;", "", "()V", "BODY", "", "IMAGE", "PRICE", "TITLE", "URI", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class CatalogItemKeys {
        public static final String BODY = "body";
        public static final String IMAGE = "img";
        public static final CatalogItemKeys INSTANCE = new CatalogItemKeys();
        public static final String PRICE = "price";
        public static final String TITLE = "title";
        public static final String URI = "uri";

        private CatalogItemKeys() {
        }
    }

    /* JADX INFO: compiled from: PushTemplateConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$CatalogActionIds;", "", "()V", "CTA_BUTTON_CLICKED", "", "PRODUCT_IMAGE_CLICKED", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class CatalogActionIds {
        public static final String CTA_BUTTON_CLICKED = "cta_button_clicked";
        public static final CatalogActionIds INSTANCE = new CatalogActionIds();
        public static final String PRODUCT_IMAGE_CLICKED = "product_image_clicked";

        private CatalogActionIds() {
        }
    }

    /* JADX INFO: compiled from: PushTemplateConstants.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$ProductRatingKeys;", "", "()V", "RATING_UNSELECTED", "", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class ProductRatingKeys {
        public static final ProductRatingKeys INSTANCE = new ProductRatingKeys();
        public static final int RATING_UNSELECTED = -1;

        private ProductRatingKeys() {
        }
    }

    /* JADX INFO: compiled from: PushTemplateConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$IntentActions;", "", "()V", "CATALOG_THUMBNAIL_CLICKED", "", "FILMSTRIP_LEFT_CLICKED", "FILMSTRIP_RIGHT_CLICKED", "INPUT_RECEIVED", "MANUAL_CAROUSEL_LEFT_CLICKED", "MANUAL_CAROUSEL_RIGHT_CLICKED", "RATING_ICON_CLICKED", "REMIND_LATER_CLICKED", "SCHEDULED_NOTIFICATION_BROADCAST", "TIMER_EXPIRED", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class IntentActions {
        public static final String CATALOG_THUMBNAIL_CLICKED = "thumbnail_clicked";
        public static final String FILMSTRIP_LEFT_CLICKED = "filmstrip_left";
        public static final String FILMSTRIP_RIGHT_CLICKED = "filmstrip_right";
        public static final String INPUT_RECEIVED = "input_received";
        public static final IntentActions INSTANCE = new IntentActions();
        public static final String MANUAL_CAROUSEL_LEFT_CLICKED = "manual_left";
        public static final String MANUAL_CAROUSEL_RIGHT_CLICKED = "manual_right";
        public static final String RATING_ICON_CLICKED = "rating_icon_clicked";
        public static final String REMIND_LATER_CLICKED = "remind_clicked";
        public static final String SCHEDULED_NOTIFICATION_BROADCAST = "scheduled_notification_broadcast";
        public static final String TIMER_EXPIRED = "timer_expired";

        private IntentActions() {
        }
    }

    /* JADX INFO: compiled from: PushTemplateConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$IntentKeys;", "", "()V", "CATALOG_ITEM_INDEX", "", "CENTER_IMAGE_INDEX", "RATING_SELECTED", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class IntentKeys {
        public static final String CATALOG_ITEM_INDEX = "catalogItemIndex";
        public static final String CENTER_IMAGE_INDEX = "centerImageIndex";
        public static final IntentKeys INSTANCE = new IntentKeys();
        public static final String RATING_SELECTED = "ratingSelected";

        private IntentKeys() {
        }
    }

    /* JADX INFO: compiled from: PushTemplateConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$MultiIconTemplateKeys;", "", "()V", "IMG", "", "TYPE", "URI", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class MultiIconTemplateKeys {
        public static final String IMG = "img";
        public static final MultiIconTemplateKeys INSTANCE = new MultiIconTemplateKeys();
        public static final String TYPE = "type";
        public static final String URI = "uri";

        private MultiIconTemplateKeys() {
        }
    }
}
