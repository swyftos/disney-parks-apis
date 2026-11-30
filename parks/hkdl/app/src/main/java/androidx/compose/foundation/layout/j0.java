package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \u000b2\u00020\u0001:\u0006\r\u000b\u0013\u0010\u0014\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H ¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0010¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0005\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/layout/j0;", "", "<init>", "()V", "", "size", "Lu3/t;", "layoutDirection", "Landroidx/compose/ui/layout/v;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(ILu3/t;Landroidx/compose/ui/layout/v;I)I", "b", "(Landroidx/compose/ui/layout/v;)Ljava/lang/Integer;", "", "c", "()Z", "isRelative", "e", "f", "d", "Landroidx/compose/foundation/layout/j0$a;", "Landroidx/compose/foundation/layout/j0$c;", "Landroidx/compose/foundation/layout/j0$d;", "Landroidx/compose/foundation/layout/j0$e;", "Landroidx/compose/foundation/layout/j0$f;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j0 f3478b = a.f3481e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final j0 f3479c = e.f3484e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final j0 f3480d = c.f3482e;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/layout/j0$a;", "Landroidx/compose/foundation/layout/j0;", "<init>", "()V", "", "size", "Lu3/t;", "layoutDirection", "Landroidx/compose/ui/layout/v;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(ILu3/t;Landroidx/compose/ui/layout/v;I)I", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a extends j0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f3481e = new a();

        private a() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.j0
        public int a(int size, u3.t layoutDirection, androidx.compose.ui.layout.v placeable, int beforeCrossAxisAlignmentLine) {
            return size / 2;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.j0$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/layout/j0$b;", "", "<init>", "()V", "Ly1/e$c;", "vertical", "Landroidx/compose/foundation/layout/j0;", "b", "(Ly1/e$c;)Landroidx/compose/foundation/layout/j0;", "Ly1/e$b;", "horizontal", "a", "(Ly1/e$b;)Landroidx/compose/foundation/layout/j0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j0 a(y1.e.b horizontal) {
            return new HorizontalCrossAxisAlignment(horizontal);
        }

        public final j0 b(y1.e.c vertical) {
            return new VerticalCrossAxisAlignment(vertical);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/layout/j0$c;", "Landroidx/compose/foundation/layout/j0;", "<init>", "()V", "", "size", "Lu3/t;", "layoutDirection", "Landroidx/compose/ui/layout/v;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(ILu3/t;Landroidx/compose/ui/layout/v;I)I", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class c extends j0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f3482e = new c();

        private c() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.j0
        public int a(int size, u3.t layoutDirection, androidx.compose.ui.layout.v placeable, int beforeCrossAxisAlignmentLine) {
            if (layoutDirection == u3.t.Ltr) {
                return size;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.j0$d, reason: from toString */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/layout/j0$d;", "Landroidx/compose/foundation/layout/j0;", "Ly1/e$b;", "horizontal", "<init>", "(Ly1/e$b;)V", "", "size", "Lu3/t;", "layoutDirection", "Landroidx/compose/ui/layout/v;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(ILu3/t;Landroidx/compose/ui/layout/v;I)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ly1/e$b;", "getHorizontal", "()Ly1/e$b;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class HorizontalCrossAxisAlignment extends j0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final y1.e.b horizontal;

        public HorizontalCrossAxisAlignment(y1.e.b bVar) {
            super(null);
            this.horizontal = bVar;
        }

        @Override // androidx.compose.foundation.layout.j0
        public int a(int size, u3.t layoutDirection, androidx.compose.ui.layout.v placeable, int beforeCrossAxisAlignmentLine) {
            return this.horizontal.a(0, size, layoutDirection);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HorizontalCrossAxisAlignment) && Intrinsics.areEqual(this.horizontal, ((HorizontalCrossAxisAlignment) other).horizontal);
        }

        public int hashCode() {
            return this.horizontal.hashCode();
        }

        public String toString() {
            return "HorizontalCrossAxisAlignment(horizontal=" + this.horizontal + ')';
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/layout/j0$e;", "Landroidx/compose/foundation/layout/j0;", "<init>", "()V", "", "size", "Lu3/t;", "layoutDirection", "Landroidx/compose/ui/layout/v;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(ILu3/t;Landroidx/compose/ui/layout/v;I)I", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class e extends j0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final e f3484e = new e();

        private e() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.j0
        public int a(int size, u3.t layoutDirection, androidx.compose.ui.layout.v placeable, int beforeCrossAxisAlignmentLine) {
            if (layoutDirection == u3.t.Ltr) {
                return 0;
            }
            return size;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.j0$f, reason: from toString */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/layout/j0$f;", "Landroidx/compose/foundation/layout/j0;", "Ly1/e$c;", "vertical", "<init>", "(Ly1/e$c;)V", "", "size", "Lu3/t;", "layoutDirection", "Landroidx/compose/ui/layout/v;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(ILu3/t;Landroidx/compose/ui/layout/v;I)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ly1/e$c;", "getVertical", "()Ly1/e$c;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class VerticalCrossAxisAlignment extends j0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final y1.e.c vertical;

        public VerticalCrossAxisAlignment(y1.e.c cVar) {
            super(null);
            this.vertical = cVar;
        }

        @Override // androidx.compose.foundation.layout.j0
        public int a(int size, u3.t layoutDirection, androidx.compose.ui.layout.v placeable, int beforeCrossAxisAlignmentLine) {
            return this.vertical.a(0, size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VerticalCrossAxisAlignment) && Intrinsics.areEqual(this.vertical, ((VerticalCrossAxisAlignment) other).vertical);
        }

        public int hashCode() {
            return this.vertical.hashCode();
        }

        public String toString() {
            return "VerticalCrossAxisAlignment(vertical=" + this.vertical + ')';
        }
    }

    public /* synthetic */ j0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int a(int size, u3.t layoutDirection, androidx.compose.ui.layout.v placeable, int beforeCrossAxisAlignmentLine);

    public Integer b(androidx.compose.ui.layout.v placeable) {
        return null;
    }

    public boolean c() {
        return false;
    }

    private j0() {
    }
}
