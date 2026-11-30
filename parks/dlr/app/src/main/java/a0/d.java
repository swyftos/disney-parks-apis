package a0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR)\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\nR)\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"Luk0/d;", Utils.Str.EMPTY_STRING, "<init>", "()V", "Lkotlin/Function2;", "Luk0/h;", "Luk0/i;", Utils.Str.EMPTY_STRING, "b", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "Start", "c", "a", "Center", "d", "getEnd", "End", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class d {

    @NotNull
    public static final d a = new d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Function2<h, SnapperLayoutItemInfo, Integer> Start = c.l;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Function2<h, SnapperLayoutItemInfo, Integer> Center = a.l;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final Function2<h, SnapperLayoutItemInfo, Integer> End = b.l;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Luk0/h;", "layout", "Luk0/i;", "item", Utils.Str.EMPTY_STRING, "a", "(Luk0/h;Luk0/i;)Ljava/lang/Integer;"}, k = 3, mv = {1, 6, 0})
    static final class a extends Lambda implements Function2<h, SnapperLayoutItemInfo, Integer> {
        public static final a l = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(@NotNull h layout, @NotNull SnapperLayoutItemInfo item) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(item, "item");
            return Integer.valueOf(layout.g() + (((layout.f() - layout.g()) - item.c()) / 2));
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Luk0/h;", "layout", "Luk0/i;", "item", Utils.Str.EMPTY_STRING, "a", "(Luk0/h;Luk0/i;)Ljava/lang/Integer;"}, k = 3, mv = {1, 6, 0})
    static final class b extends Lambda implements Function2<h, SnapperLayoutItemInfo, Integer> {
        public static final b l = new b();

        b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(@NotNull h layout, @NotNull SnapperLayoutItemInfo item) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(item, "item");
            return Integer.valueOf(layout.f() - item.c());
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Luk0/h;", "layout", "Luk0/i;", "<anonymous parameter 1>", Utils.Str.EMPTY_STRING, "a", "(Luk0/h;Luk0/i;)Ljava/lang/Integer;"}, k = 3, mv = {1, 6, 0})
    static final class c extends Lambda implements Function2<h, SnapperLayoutItemInfo, Integer> {
        public static final c l = new c();

        c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(@NotNull h layout, @NotNull SnapperLayoutItemInfo noName_1) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(noName_1, "$noName_1");
            return Integer.valueOf(layout.g());
        }
    }

    private d() {
    }

    @NotNull
    public final Function2<h, SnapperLayoutItemInfo, Integer> a() {
        return Center;
    }

    @NotNull
    public final Function2<h, SnapperLayoutItemInfo, Integer> b() {
        return Start;
    }
}
