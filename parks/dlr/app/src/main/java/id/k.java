package id;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lid/k;", "Lid/a;", "Ljd/b;", "data", "<init>", "(Ljd/b;)V", "Lid/k$a;", "<set-?>", "A", "Lid/k$a;", "z", "()Lid/k$a;", "collapsedStyle", "a", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class k extends id.a {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private a collapsedStyle;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lid/k$a;", "", "", "collapsedStyle", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getCollapsedStyle", "()Ljava/lang/String;", "Companion", "a", "IMAGE", "TEXT", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nZeroBezelPushTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZeroBezelPushTemplate.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/templates/ZeroBezelPushTemplate$ZeroBezelStyle\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,44:1\n8811#2,2:45\n9071#2,4:47\n*S KotlinDebug\n*F\n+ 1 ZeroBezelPushTemplate.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/templates/ZeroBezelPushTemplate$ZeroBezelStyle\n*L\n24#1:45,2\n24#1:47,4\n*E\n"})
    public enum a {
        IMAGE("img"),
        TEXT("txt");


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private static final Map<String, a> zeroBezelStyleMap;

        @NotNull
        private final String collapsedStyle;

        /* JADX INFO: renamed from: id.k$a$a, reason: collision with other inner class name and from kotlin metadata */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lid/k$a$a;", "", "<init>", "()V", "", "style", "Lid/k$a;", "a", "(Ljava/lang/String;)Lid/k$a;", "", "zeroBezelStyleMap", "Ljava/util/Map;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final a a(@NotNull String style) {
                Intrinsics.checkNotNullParameter(style, "style");
                a aVar = (a) a.zeroBezelStyleMap.get(style);
                return aVar == null ? a.TEXT : aVar;
            }

            private Companion() {
            }
        }

        static {
            a[] aVarArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(aVarArrValues.length), 16));
            for (a aVar : aVarArrValues) {
                linkedHashMap.put(aVar.collapsedStyle, aVar);
            }
            zeroBezelStyleMap = linkedHashMap;
        }

        a(String str) {
            this.collapsedStyle = str;
        }

        @NotNull
        public final String getCollapsedStyle() {
            return this.collapsedStyle;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull jd.b bVar) {
        super(bVar, null);
        Intrinsics.checkNotNullParameter(bVar, "data");
        a.Companion companion = a.INSTANCE;
        String string = bVar.getString("adb_col_style");
        this.collapsedStyle = companion.a(string == null ? "txt" : string);
    }

    @NotNull
    /* JADX INFO: renamed from: z, reason: from getter */
    public final a getCollapsedStyle() {
        return this.collapsedStyle;
    }
}
