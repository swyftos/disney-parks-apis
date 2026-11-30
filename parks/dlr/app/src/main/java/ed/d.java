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
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Led/d;", "", "", "value", "", "stringValue", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "I", "getValue", "()I", "Ljava/lang/String;", "getStringValue", "()Ljava/lang/String;", "Companion", "a", "VISIBILITY_PRIVATE", "VISIBILITY_PUBLIC", "VISIBILITY_SECRET", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationVisibility.kt\ncom/adobe/marketing/mobile/notificationbuilder/NotificationVisibility\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,45:1\n8811#2,2:46\n9071#2,4:48\n8811#2,2:52\n9071#2,4:54\n*S KotlinDebug\n*F\n+ 1 NotificationVisibility.kt\ncom/adobe/marketing/mobile/notificationbuilder/NotificationVisibility\n*L\n23#1:46,2\n23#1:48,4\n24#1:52,2\n24#1:54,4\n*E\n"})
public enum d {
    VISIBILITY_PRIVATE(0, "PRIVATE"),
    VISIBILITY_PUBLIC(1, "PUBLIC"),
    VISIBILITY_SECRET(-1, "SECRET");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Map<String, d> mapString;

    @NotNull
    private static final Map<Integer, d> mapValue;

    @NotNull
    private final String stringValue;
    private final int value;

    /* JADX INFO: renamed from: ed.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\fR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Led/d$a;", "", "<init>", "()V", "", "visibilityString", "Led/d;", "a", "(Ljava/lang/String;)Led/d;", "", "visibilityValue", "b", "(Ljava/lang/Integer;)Led/d;", "", "mapString", "Ljava/util/Map;", "mapValue", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nNotificationVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationVisibility.kt\ncom/adobe/marketing/mobile/notificationbuilder/NotificationVisibility$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final d a(@Nullable String visibilityString) {
            d dVar;
            return (visibilityString == null || (dVar = (d) d.mapString.get(visibilityString)) == null) ? d.VISIBILITY_PRIVATE : dVar;
        }

        @JvmStatic
        @NotNull
        public final d b(@Nullable Integer visibilityValue) {
            if (visibilityValue != null) {
                d dVar = (d) d.mapValue.get(Integer.valueOf(visibilityValue.intValue()));
                if (dVar != null) {
                    return dVar;
                }
            }
            return d.VISIBILITY_PRIVATE;
        }

        private Companion() {
        }
    }

    static {
        d[] dVarArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(dVarArrValues.length), 16));
        for (d dVar : dVarArrValues) {
            linkedHashMap.put(dVar.stringValue, dVar);
        }
        mapString = linkedHashMap;
        d[] dVarArrValues2 = values();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(dVarArrValues2.length), 16));
        for (d dVar2 : dVarArrValues2) {
            linkedHashMap2.put(Integer.valueOf(dVar2.value), dVar2);
        }
        mapValue = linkedHashMap2;
    }

    d(int i, String str) {
        this.value = i;
        this.stringValue = str;
    }

    @JvmStatic
    @NotNull
    public static final d fromString(@Nullable String str) {
        return INSTANCE.a(str);
    }

    @JvmStatic
    @NotNull
    public static final d fromValue(@Nullable Integer num) {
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
