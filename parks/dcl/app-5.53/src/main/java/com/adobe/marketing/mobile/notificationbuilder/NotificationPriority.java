package com.adobe.marketing.mobile.notificationbuilder;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: NotificationPriority.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/NotificationPriority;", "", "value", "", "stringValue", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "getValue", "()I", "PRIORITY_DEFAULT", "PRIORITY_MIN", "PRIORITY_LOW", "PRIORITY_HIGH", "PRIORITY_MAX", "Companion", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationPriority.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationPriority.kt\ncom/adobe/marketing/mobile/notificationbuilder/NotificationPriority\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,44:1\n8811#2,2:45\n9071#2,4:47\n8811#2,2:51\n9071#2,4:53\n*S KotlinDebug\n*F\n+ 1 NotificationPriority.kt\ncom/adobe/marketing/mobile/notificationbuilder/NotificationPriority\n*L\n24#1:45,2\n24#1:47,4\n25#1:51,2\n25#1:53,4\n*E\n"})
public enum NotificationPriority {
    PRIORITY_DEFAULT(0, "PRIORITY_DEFAULT"),
    PRIORITY_MIN(-2, "PRIORITY_MIN"),
    PRIORITY_LOW(-1, "PRIORITY_LOW"),
    PRIORITY_HIGH(1, "PRIORITY_HIGH"),
    PRIORITY_MAX(2, "PRIORITY_MAX");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<String, NotificationPriority> mapByString;
    private static final Map<Integer, NotificationPriority> mapByValue;
    private final String stringValue;
    private final int value;

    @JvmStatic
    public static final NotificationPriority fromString(String str) {
        return INSTANCE.fromString(str);
    }

    @JvmStatic
    public static final NotificationPriority fromValue(Integer num) {
        return INSTANCE.fromValue(num);
    }

    NotificationPriority(int i, String str) {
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
        NotificationPriority[] notificationPriorityArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(notificationPriorityArrValues.length), 16));
        for (NotificationPriority notificationPriority : notificationPriorityArrValues) {
            linkedHashMap.put(notificationPriority.stringValue, notificationPriority);
        }
        mapByString = linkedHashMap;
        NotificationPriority[] notificationPriorityArrValues2 = values();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(notificationPriorityArrValues2.length), 16));
        for (NotificationPriority notificationPriority2 : notificationPriorityArrValues2) {
            linkedHashMap2.put(Integer.valueOf(notificationPriority2.value), notificationPriority2);
        }
        mapByValue = linkedHashMap2;
    }

    /* JADX INFO: compiled from: NotificationPriority.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007J\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\u0010\rR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/NotificationPriority$Companion;", "", "()V", "mapByString", "", "", "Lcom/adobe/marketing/mobile/notificationbuilder/NotificationPriority;", "mapByValue", "", "fromString", "priorityString", "fromValue", "value", "(Ljava/lang/Integer;)Lcom/adobe/marketing/mobile/notificationbuilder/NotificationPriority;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nNotificationPriority.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationPriority.kt\ncom/adobe/marketing/mobile/notificationbuilder/NotificationPriority$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final NotificationPriority fromString(String priorityString) {
            NotificationPriority notificationPriority;
            return (priorityString == null || (notificationPriority = (NotificationPriority) NotificationPriority.mapByString.get(priorityString)) == null) ? NotificationPriority.PRIORITY_DEFAULT : notificationPriority;
        }

        @JvmStatic
        public final NotificationPriority fromValue(Integer value) {
            if (value != null) {
                NotificationPriority notificationPriority = (NotificationPriority) NotificationPriority.mapByValue.get(Integer.valueOf(value.intValue()));
                if (notificationPriority != null) {
                    return notificationPriority;
                }
            }
            return NotificationPriority.PRIORITY_DEFAULT;
        }
    }
}
