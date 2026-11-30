package ed;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Led/c;", "", "", "value", "", "stringValue", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "I", "getValue", "()I", "Ljava/lang/String;", "getStringValue", "()Ljava/lang/String;", "Companion", "a", "PRIORITY_DEFAULT", "PRIORITY_MIN", "PRIORITY_LOW", "PRIORITY_HIGH", "PRIORITY_MAX", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationPriority.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationPriority.kt\ncom/adobe/marketing/mobile/notificationbuilder/NotificationPriority\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,44:1\n8811#2,2:45\n9071#2,4:47\n8811#2,2:51\n9071#2,4:53\n*S KotlinDebug\n*F\n+ 1 NotificationPriority.kt\ncom/adobe/marketing/mobile/notificationbuilder/NotificationPriority\n*L\n24#1:45,2\n24#1:47,4\n25#1:51,2\n25#1:53,4\n*E\n"})
public enum c {
    PRIORITY_DEFAULT(0, "PRIORITY_DEFAULT"),
    PRIORITY_MIN(-2, "PRIORITY_MIN"),
    PRIORITY_LOW(-1, "PRIORITY_LOW"),
    PRIORITY_HIGH(1, "PRIORITY_HIGH"),
    PRIORITY_MAX(2, "PRIORITY_MAX");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Map<String, c> mapByString;

    @NotNull
    private static final Map<Integer, c> mapByValue;

    @NotNull
    private final String stringValue;
    private final int value;

    /* JADX INFO: renamed from: ed.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\fR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Led/c$a;", "", "<init>", "()V", "", "priorityString", "Led/c;", "a", "(Ljava/lang/String;)Led/c;", "", "value", "b", "(Ljava/lang/Integer;)Led/c;", "", "mapByString", "Ljava/util/Map;", "mapByValue", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nNotificationPriority.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationPriority.kt\ncom/adobe/marketing/mobile/notificationbuilder/NotificationPriority$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final c a(@Nullable String priorityString) {
            c cVar;
            return (priorityString == null || (cVar = (c) c.mapByString.get(priorityString)) == null) ? c.PRIORITY_DEFAULT : cVar;
        }

        @JvmStatic
        @NotNull
        public final c b(@Nullable Integer value) {
            if (value != null) {
                c cVar = (c) c.mapByValue.get(Integer.valueOf(value.intValue()));
                if (cVar != null) {
                    return cVar;
                }
            }
            return c.PRIORITY_DEFAULT;
        }

        private Companion() {
        }
    }

    static {
        c[] cVarArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(cVarArrValues.length), 16));
        for (c cVar : cVarArrValues) {
            linkedHashMap.put(cVar.stringValue, cVar);
        }
        mapByString = linkedHashMap;
        c[] cVarArrValues2 = values();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(cVarArrValues2.length), 16));
        for (c cVar2 : cVarArrValues2) {
            linkedHashMap2.put(Integer.valueOf(cVar2.value), cVar2);
        }
        mapByValue = linkedHashMap2;
    }

    c(int i, String str) {
        this.value = i;
        this.stringValue = str;
    }

    @JvmStatic
    @NotNull
    public static final c fromString(@Nullable String str) {
        return INSTANCE.a(str);
    }

    @JvmStatic
    @NotNull
    public static final c fromValue(@Nullable Integer num) {
        return INSTANCE.b(num);
    }

    @NotNull
    public final String getStringValue() {
        return this.stringValue;
    }

    public final int getValue() {
        return this.value;
    }
}
