package com.adobe.marketing.mobile.notificationbuilder.internal.templates;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ZeroBezelPushTemplate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\nB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ZeroBezelPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/AEPPushTemplate;", "data", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;", "(Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;)V", "<set-?>", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ZeroBezelPushTemplate$ZeroBezelStyle;", "collapsedStyle", "getCollapsedStyle$notificationbuilder_phoneRelease", "()Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ZeroBezelPushTemplate$ZeroBezelStyle;", "ZeroBezelStyle", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ZeroBezelPushTemplate extends AEPPushTemplate {
    private ZeroBezelStyle collapsedStyle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZeroBezelPushTemplate(NotificationData notificationData) {
        super(notificationData, null);
        Intrinsics.checkNotNullParameter(notificationData, "data");
        ZeroBezelStyle.Companion companion = ZeroBezelStyle.INSTANCE;
        String string = notificationData.getString(PushTemplateConstants.PushPayloadKeys.ZERO_BEZEL_COLLAPSED_STYLE);
        this.collapsedStyle = companion.getCollapsedStyleFromString$notificationbuilder_phoneRelease(string == null ? PushTemplateConstants.CarouselItemKeys.TEXT : string);
    }

    /* JADX INFO: compiled from: ZeroBezelPushTemplate.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ZeroBezelPushTemplate$ZeroBezelStyle;", "", "collapsedStyle", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getCollapsedStyle", "()Ljava/lang/String;", "IMAGE", "TEXT", "Companion", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nZeroBezelPushTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZeroBezelPushTemplate.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/templates/ZeroBezelPushTemplate$ZeroBezelStyle\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,44:1\n8811#2,2:45\n9071#2,4:47\n*S KotlinDebug\n*F\n+ 1 ZeroBezelPushTemplate.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/templates/ZeroBezelPushTemplate$ZeroBezelStyle\n*L\n24#1:45,2\n24#1:47,4\n*E\n"})
    public enum ZeroBezelStyle {
        IMAGE("img"),
        TEXT(PushTemplateConstants.CarouselItemKeys.TEXT);


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Map<String, ZeroBezelStyle> zeroBezelStyleMap;
        private final String collapsedStyle;

        ZeroBezelStyle(String str) {
            this.collapsedStyle = str;
        }

        public final String getCollapsedStyle() {
            return this.collapsedStyle;
        }

        static {
            ZeroBezelStyle[] zeroBezelStyleArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(zeroBezelStyleArrValues.length), 16));
            for (ZeroBezelStyle zeroBezelStyle : zeroBezelStyleArrValues) {
                linkedHashMap.put(zeroBezelStyle.collapsedStyle, zeroBezelStyle);
            }
            zeroBezelStyleMap = linkedHashMap;
        }

        /* JADX INFO: compiled from: ZeroBezelPushTemplate.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\tR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ZeroBezelPushTemplate$ZeroBezelStyle$Companion;", "", "()V", "zeroBezelStyleMap", "", "", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ZeroBezelPushTemplate$ZeroBezelStyle;", "getCollapsedStyleFromString", MessagingConstants.ContentCard.UIKeys.STYLE, "getCollapsedStyleFromString$notificationbuilder_phoneRelease", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ZeroBezelStyle getCollapsedStyleFromString$notificationbuilder_phoneRelease(String style) {
                Intrinsics.checkNotNullParameter(style, MessagingConstants.ContentCard.UIKeys.STYLE);
                ZeroBezelStyle zeroBezelStyle = (ZeroBezelStyle) ZeroBezelStyle.zeroBezelStyleMap.get(style);
                return zeroBezelStyle == null ? ZeroBezelStyle.TEXT : zeroBezelStyle;
            }
        }
    }

    /* JADX INFO: renamed from: getCollapsedStyle$notificationbuilder_phoneRelease, reason: from getter */
    public final ZeroBezelStyle getCollapsedStyle() {
        return this.collapsedStyle;
    }
}
