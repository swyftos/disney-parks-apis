package com.adobe.marketing.mobile.notificationbuilder;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: NotificationVisibility.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/NotificationVisibility;", "", "value", "", "stringValue", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "getValue", "()I", "VISIBILITY_PRIVATE", "VISIBILITY_PUBLIC", "VISIBILITY_SECRET", "Companion", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationVisibility.kt\ncom/adobe/marketing/mobile/notificationbuilder/NotificationVisibility\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,45:1\n8811#2,2:46\n9071#2,4:48\n8811#2,2:52\n9071#2,4:54\n*S KotlinDebug\n*F\n+ 1 NotificationVisibility.kt\ncom/adobe/marketing/mobile/notificationbuilder/NotificationVisibility\n*L\n23#1:46,2\n23#1:48,4\n24#1:52,2\n24#1:54,4\n*E\n"})
public enum NotificationVisibility {
    VISIBILITY_PRIVATE(0, "PRIVATE"),
    VISIBILITY_PUBLIC(1, "PUBLIC"),
    VISIBILITY_SECRET(-1, "SECRET");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<String, NotificationVisibility> mapString;
    private static final Map<Integer, NotificationVisibility> mapValue;
    private final String stringValue;
    private final int value;

    @JvmStatic
    public static final NotificationVisibility fromString(String str) {
        return INSTANCE.fromString(str);
    }

    @JvmStatic
    public static final NotificationVisibility fromValue(Integer num) {
        return INSTANCE.fromValue(num);
    }

    NotificationVisibility(int i, String str) {
        this.value = i;
        this.stringValue = str;
    }

    public final String getStringValue() {
        return this.stringValue;
    }

    public final int getValue() {
        return this.value;
    }

    static {
        NotificationVisibility[] notificationVisibilityArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(notificationVisibilityArrValues.length), 16));
        for (NotificationVisibility notificationVisibility : notificationVisibilityArrValues) {
            linkedHashMap.put(notificationVisibility.stringValue, notificationVisibility);
        }
        mapString = linkedHashMap;
        NotificationVisibility[] notificationVisibilityArrValues2 = values();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(notificationVisibilityArrValues2.length), 16));
        for (NotificationVisibility notificationVisibility2 : notificationVisibilityArrValues2) {
            linkedHashMap2.put(Integer.valueOf(notificationVisibility2.value), notificationVisibility2);
        }
        mapValue = linkedHashMap2;
    }

    /* JADX INFO: compiled from: NotificationVisibility.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007J\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\u0010\rR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/NotificationVisibility$Companion;", "", "()V", "mapString", "", "", "Lcom/adobe/marketing/mobile/notificationbuilder/NotificationVisibility;", "mapValue", "", "fromString", "visibilityString", "fromValue", "visibilityValue", "(Ljava/lang/Integer;)Lcom/adobe/marketing/mobile/notificationbuilder/NotificationVisibility;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nNotificationVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationVisibility.kt\ncom/adobe/marketing/mobile/notificationbuilder/NotificationVisibility$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final NotificationVisibility fromString(String visibilityString) {
            NotificationVisibility notificationVisibility;
            return (visibilityString == null || (notificationVisibility = (NotificationVisibility) NotificationVisibility.mapString.get(visibilityString)) == null) ? NotificationVisibility.VISIBILITY_PRIVATE : notificationVisibility;
        }

        @JvmStatic
        public final NotificationVisibility fromValue(Integer visibilityValue) {
            if (visibilityValue != null) {
                NotificationVisibility notificationVisibility = (NotificationVisibility) NotificationVisibility.mapValue.get(Integer.valueOf(visibilityValue.intValue()));
                if (notificationVisibility != null) {
                    return notificationVisibility;
                }
            }
            return NotificationVisibility.VISIBILITY_PRIVATE;
        }
    }
}
