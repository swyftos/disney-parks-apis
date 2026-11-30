package com.adobe.marketing.mobile.services.ui.message;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.error.InternalSDKError;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: InAppMessageSettings.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0007\u0018\u00002\u00020\u0001:\u00044567B§\u0001\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0017\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00030\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0015¢\u0006\u0002\u0010\u001bR\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0011\u0010\u0013\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u001a\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001d\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00030\u0017¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010+R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010+R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b0\u0010(R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010-R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010+R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010+¨\u00068"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;", "", "content", "", OTUXParamsKeys.OT_UX_WIDTH, "", "maxWidth", OTUXParamsKeys.OT_UX_HEIGHT, "verticalInset", "horizontalInset", "verticalAlignment", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;", "horizontalAlignment", "displayAnimation", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;", "dismissAnimation", "backdropColor", "backdropOpacity", "", "cornerRadius", "shouldTakeOverUi", "", "assetMap", "", "gestureMap", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture;", "fitToContent", "(Ljava/lang/String;IIIIILcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;Ljava/lang/String;FFZLjava/util/Map;Ljava/util/Map;Z)V", "getAssetMap", "()Ljava/util/Map;", "getBackdropColor", "()Ljava/lang/String;", "getBackdropOpacity", "()F", "getContent", "getCornerRadius", "getDismissAnimation", "()Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;", "getDisplayAnimation", "getFitToContent", "()Z", "getGestureMap", "getHeight", "()I", "getHorizontalAlignment", "()Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;", "getHorizontalInset", "getMaxWidth", "getShouldTakeOverUi", "getVerticalAlignment", "getVerticalInset", "getWidth", "Builder", "MessageAlignment", "MessageAnimation", "MessageGesture", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class InAppMessageSettings {
    public static final int $stable = 8;
    private final Map<String, String> assetMap;
    private final String backdropColor;
    private final float backdropOpacity;
    private final String content;
    private final float cornerRadius;
    private final MessageAnimation dismissAnimation;
    private final MessageAnimation displayAnimation;
    private final boolean fitToContent;
    private final Map<MessageGesture, String> gestureMap;
    private final int height;
    private final MessageAlignment horizontalAlignment;
    private final int horizontalInset;
    private final int maxWidth;
    private final boolean shouldTakeOverUi;
    private final MessageAlignment verticalAlignment;
    private final int verticalInset;
    private final int width;

    /* JADX INFO: compiled from: InAppMessageSettings.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;", "", "(Ljava/lang/String;I)V", "CENTER", "LEFT", "RIGHT", "TOP", "BOTTOM", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public enum MessageAlignment {
        CENTER,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM
    }

    /* JADX INFO: compiled from: InAppMessageSettings.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;", "", "(Ljava/lang/String;I)V", InternalSDKError.ErrorCodeNames.NONE, "LEFT", "RIGHT", "TOP", "BOTTOM", "CENTER", "FADE", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public enum MessageAnimation {
        NONE,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        CENTER,
        FADE
    }

    public /* synthetic */ InAppMessageSettings(String str, int i, int i2, int i3, int i4, int i5, MessageAlignment messageAlignment, MessageAlignment messageAlignment2, MessageAnimation messageAnimation, MessageAnimation messageAnimation2, String str2, float f, float f2, boolean z, Map map, Map map2, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, i3, i4, i5, messageAlignment, messageAlignment2, messageAnimation, messageAnimation2, str2, f, f2, z, map, map2, z2);
    }

    private InAppMessageSettings(String str, int i, int i2, int i3, int i4, int i5, MessageAlignment messageAlignment, MessageAlignment messageAlignment2, MessageAnimation messageAnimation, MessageAnimation messageAnimation2, String str2, float f, float f2, boolean z, Map<String, String> map, Map<MessageGesture, String> map2, boolean z2) {
        this.content = str;
        this.width = i;
        this.maxWidth = i2;
        this.height = i3;
        this.verticalInset = i4;
        this.horizontalInset = i5;
        this.verticalAlignment = messageAlignment;
        this.horizontalAlignment = messageAlignment2;
        this.displayAnimation = messageAnimation;
        this.dismissAnimation = messageAnimation2;
        this.backdropColor = str2;
        this.backdropOpacity = f;
        this.cornerRadius = f2;
        this.shouldTakeOverUi = z;
        this.assetMap = map;
        this.gestureMap = map2;
        this.fitToContent = z2;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getMaxWidth() {
        return this.maxWidth;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getVerticalInset() {
        return this.verticalInset;
    }

    public final int getHorizontalInset() {
        return this.horizontalInset;
    }

    public final MessageAlignment getVerticalAlignment() {
        return this.verticalAlignment;
    }

    public final MessageAlignment getHorizontalAlignment() {
        return this.horizontalAlignment;
    }

    public final MessageAnimation getDisplayAnimation() {
        return this.displayAnimation;
    }

    public final MessageAnimation getDismissAnimation() {
        return this.dismissAnimation;
    }

    public final String getBackdropColor() {
        return this.backdropColor;
    }

    public final float getBackdropOpacity() {
        return this.backdropOpacity;
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final boolean getShouldTakeOverUi() {
        return this.shouldTakeOverUi;
    }

    public final Map<String, String> getAssetMap() {
        return this.assetMap;
    }

    public final Map<MessageGesture, String> getGestureMap() {
        return this.gestureMap;
    }

    public final boolean getFitToContent() {
        return this.fitToContent;
    }

    /* JADX INFO: compiled from: InAppMessageSettings.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture;", "", "gestureName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "SWIPE_UP", "SWIPE_DOWN", "SWIPE_LEFT", "SWIPE_RIGHT", "TAP_BACKGROUND", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public enum MessageGesture {
        SWIPE_UP("swipeUp"),
        SWIPE_DOWN("swipeDown"),
        SWIPE_LEFT("swipeLeft"),
        SWIPE_RIGHT("swipeRight"),
        TAP_BACKGROUND("tapBackground");


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Map<String, MessageGesture> gestureToEnumMap;
        private final String gestureName;

        MessageGesture(String str) {
            this.gestureName = str;
        }

        static {
            MessageGesture[] messageGestureArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(messageGestureArrValues.length), 16));
            for (MessageGesture messageGesture : messageGestureArrValues) {
                linkedHashMap.put(messageGesture.gestureName, messageGesture);
            }
            gestureToEnumMap = linkedHashMap;
        }

        /* JADX INFO: compiled from: InAppMessageSettings.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\tR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture$Companion;", "", "()V", "gestureToEnumMap", "", "", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture;", "getGestureForName", "gestureName", "getGestureForName$core_phoneRelease", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final MessageGesture getGestureForName$core_phoneRelease(String gestureName) {
                Intrinsics.checkNotNullParameter(gestureName, "gestureName");
                return (MessageGesture) MessageGesture.gestureToEnumMap.get(gestureName);
            }
        }
    }

    /* JADX INFO: compiled from: InAppMessageSettings.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001cJ\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fJ\u001a\u0010\u001f\u001a\u00020\u00002\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001cJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0013J\u000e\u0010 \u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u000fJ\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0015J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0013J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0013R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$Builder;", "", "()V", "assetMap", "", "", "backdropOpacity", "", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "content", "cornerRadius", "dismissAnimation", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;", "displayAnimation", "fitToContent", "", "gestures", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture;", OTUXParamsKeys.OT_UX_HEIGHT, "", "horizontalAlignment", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;", "horizontalInset", "maxWidth", "shouldTakeOverUi", "verticalAlignment", "verticalInset", OTUXParamsKeys.OT_UX_WIDTH, "", "build", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;", "gestureMap", "shouldFitToContent", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Builder {
        private float backdropOpacity;
        private float cornerRadius;
        private boolean fitToContent;
        private int horizontalInset;
        private boolean shouldTakeOverUi;
        private int verticalInset;
        private static final Companion Companion = new Companion(null);
        public static final int $stable = 8;
        private String content = "";
        private int width = 100;
        private int maxWidth = Integer.MAX_VALUE;
        private int height = 100;
        private MessageAlignment verticalAlignment = MessageAlignment.CENTER;
        private MessageAlignment horizontalAlignment = MessageAlignment.CENTER;
        private MessageAnimation displayAnimation = MessageAnimation.NONE;
        private MessageAnimation dismissAnimation = MessageAnimation.NONE;
        private String backgroundColor = "#000000";
        private Map<String, String> assetMap = new LinkedHashMap();
        private Map<MessageGesture, String> gestures = new LinkedHashMap();

        public final Builder content(String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.content = content;
            return this;
        }

        public final Builder width(int width) {
            this.width = Companion.clipToPercent$default(Companion, width, false, 2, null);
            return this;
        }

        public final Builder maxWidth(int maxWidth) {
            this.maxWidth = maxWidth;
            return this;
        }

        public final Builder height(int height) {
            this.height = Companion.clipToPercent$default(Companion, height, false, 2, null);
            return this;
        }

        public final Builder verticalInset(int verticalInset) {
            this.verticalInset = Companion.clipToPercent(verticalInset, true);
            return this;
        }

        public final Builder horizontalInset(int horizontalInset) {
            this.horizontalInset = Companion.clipToPercent(horizontalInset, true);
            return this;
        }

        public final Builder verticalAlignment(MessageAlignment verticalAlignment) {
            Intrinsics.checkNotNullParameter(verticalAlignment, "verticalAlignment");
            this.verticalAlignment = verticalAlignment;
            return this;
        }

        public final Builder horizontalAlignment(MessageAlignment horizontalAlignment) {
            Intrinsics.checkNotNullParameter(horizontalAlignment, "horizontalAlignment");
            this.horizontalAlignment = horizontalAlignment;
            return this;
        }

        public final Builder displayAnimation(MessageAnimation displayAnimation) {
            Intrinsics.checkNotNullParameter(displayAnimation, "displayAnimation");
            this.displayAnimation = displayAnimation;
            return this;
        }

        public final Builder dismissAnimation(MessageAnimation dismissAnimation) {
            Intrinsics.checkNotNullParameter(dismissAnimation, "dismissAnimation");
            this.dismissAnimation = dismissAnimation;
            return this;
        }

        public final Builder backgroundColor(String backgroundColor) {
            Intrinsics.checkNotNullParameter(backgroundColor, OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            this.backgroundColor = backgroundColor;
            return this;
        }

        public final Builder backdropOpacity(float backdropOpacity) {
            this.backdropOpacity = backdropOpacity;
            return this;
        }

        public final Builder cornerRadius(float cornerRadius) {
            this.cornerRadius = cornerRadius;
            return this;
        }

        public final Builder shouldTakeOverUi(boolean shouldTakeOverUi) {
            this.shouldTakeOverUi = shouldTakeOverUi;
            return this;
        }

        public final Builder shouldFitToContent(boolean fitToContent) {
            this.fitToContent = fitToContent;
            return this;
        }

        public final Builder assetMap(Map<String, String> assetMap) {
            Intrinsics.checkNotNullParameter(assetMap, "assetMap");
            this.assetMap = MapsKt.toMutableMap(assetMap);
            return this;
        }

        public final Builder gestureMap(Map<String, String> gestureMap) {
            Intrinsics.checkNotNullParameter(gestureMap, "gestureMap");
            for (Map.Entry<String, String> entry : gestureMap.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                MessageGesture gestureForName$core_phoneRelease = MessageGesture.INSTANCE.getGestureForName$core_phoneRelease(key);
                if (gestureForName$core_phoneRelease != null) {
                    this.gestures.put(gestureForName$core_phoneRelease, value);
                }
            }
            return this;
        }

        public final InAppMessageSettings build() {
            return new InAppMessageSettings(this.content, this.width, this.maxWidth, this.height, this.verticalInset, this.horizontalInset, this.verticalAlignment, this.horizontalAlignment, this.displayAnimation, this.dismissAnimation, this.backgroundColor, this.backdropOpacity, this.cornerRadius, this.shouldTakeOverUi, this.assetMap, this.gestures, this.fitToContent, null);
        }

        /* JADX INFO: compiled from: InAppMessageSettings.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$Builder$Companion;", "", "()V", "clipToPercent", "", "toClip", "allowNegative", "", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        private static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int clipToPercent(int toClip, boolean allowNegative) {
                if (!allowNegative && toClip <= 0) {
                    return 0;
                }
                if (toClip <= -100) {
                    return -100;
                }
                if (toClip >= 100) {
                    return 100;
                }
                return toClip;
            }

            private Companion() {
            }

            public static /* synthetic */ int clipToPercent$default(Companion companion, int i, boolean z, int i2, Object obj) {
                if ((i2 & 2) != 0) {
                    z = false;
                }
                return companion.clipToPercent(i, z);
            }
        }
    }
}
