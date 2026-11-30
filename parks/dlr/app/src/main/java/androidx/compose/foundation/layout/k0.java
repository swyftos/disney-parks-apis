package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \u000b2\u00020\u0001:\u0007\u0010\r\u0013\u0014\u000b\u0015\u0016B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H ¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0010¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0006\u0017\u0018\u0019\u001a\u001b\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/layout/k0;", "", "<init>", "()V", "", "size", "Lx3/t;", "layoutDirection", "Landroidx/compose/ui/layout/v;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(ILx3/t;Landroidx/compose/ui/layout/v;I)I", "b", "(Landroidx/compose/ui/layout/v;)Ljava/lang/Integer;", "", "c", "()Z", "isRelative", "f", "d", "g", "e", "Landroidx/compose/foundation/layout/k0$a;", "Landroidx/compose/foundation/layout/k0$b;", "Landroidx/compose/foundation/layout/k0$d;", "Landroidx/compose/foundation/layout/k0$e;", "Landroidx/compose/foundation/layout/k0$f;", "Landroidx/compose/foundation/layout/k0$g;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final k0 f3671b = b.f3675e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final k0 f3672c = f.f3678e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final k0 f3673d = d.f3676e;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\bH\u0010¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/layout/k0$a;", "Landroidx/compose/foundation/layout/k0;", "Landroidx/compose/foundation/layout/e;", "alignmentLineProvider", "<init>", "(Landroidx/compose/foundation/layout/e;)V", "Landroidx/compose/ui/layout/v;", "placeable", "", "b", "(Landroidx/compose/ui/layout/v;)Ljava/lang/Integer;", "size", "Lx3/t;", "layoutDirection", "beforeCrossAxisAlignmentLine", "a", "(ILx3/t;Landroidx/compose/ui/layout/v;I)I", "e", "Landroidx/compose/foundation/layout/e;", "getAlignmentLineProvider", "()Landroidx/compose/foundation/layout/e;", "", "c", "()Z", "isRelative", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a extends k0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final e alignmentLineProvider;

        public a(@NotNull e eVar) {
            super(null);
            this.alignmentLineProvider = eVar;
        }

        @Override // androidx.compose.foundation.layout.k0
        public int a(int size, @NotNull x3.t layoutDirection, @NotNull androidx.compose.ui.layout.v placeable, int beforeCrossAxisAlignmentLine) {
            int iA = this.alignmentLineProvider.a(placeable);
            if (iA == Integer.MIN_VALUE) {
                return 0;
            }
            int i6 = beforeCrossAxisAlignmentLine - iA;
            return layoutDirection == x3.t.Rtl ? size - i6 : i6;
        }

        @Override // androidx.compose.foundation.layout.k0
        @NotNull
        public Integer b(@NotNull androidx.compose.ui.layout.v placeable) {
            return Integer.valueOf(this.alignmentLineProvider.a(placeable));
        }

        @Override // androidx.compose.foundation.layout.k0
        public boolean c() {
            return true;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/layout/k0$b;", "Landroidx/compose/foundation/layout/k0;", "<init>", "()V", "", "size", "Lx3/t;", "layoutDirection", "Landroidx/compose/ui/layout/v;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(ILx3/t;Landroidx/compose/ui/layout/v;I)I", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b extends k0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public static final b f3675e = new b();

        private b() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.k0
        public int a(int size, @NotNull x3.t layoutDirection, @NotNull androidx.compose.ui.layout.v placeable, int beforeCrossAxisAlignmentLine) {
            return size / 2;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.k0$c, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/layout/k0$c;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/e;", "alignmentLineProvider", "Landroidx/compose/foundation/layout/k0;", "a", "(Landroidx/compose/foundation/layout/e;)Landroidx/compose/foundation/layout/k0;", "Lb2/e$c;", "vertical", "c", "(Lb2/e$c;)Landroidx/compose/foundation/layout/k0;", "Lb2/e$b;", "horizontal", "b", "(Lb2/e$b;)Landroidx/compose/foundation/layout/k0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final k0 a(@NotNull e alignmentLineProvider) {
            return new a(alignmentLineProvider);
        }

        @NotNull
        public final k0 b(@NotNull b2.e.b horizontal) {
            return new HorizontalCrossAxisAlignment(horizontal);
        }

        @NotNull
        public final k0 c(@NotNull b2.e.c vertical) {
            return new VerticalCrossAxisAlignment(vertical);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/layout/k0$d;", "Landroidx/compose/foundation/layout/k0;", "<init>", "()V", "", "size", "Lx3/t;", "layoutDirection", "Landroidx/compose/ui/layout/v;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(ILx3/t;Landroidx/compose/ui/layout/v;I)I", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class d extends k0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public static final d f3676e = new d();

        private d() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.k0
        public int a(int size, @NotNull x3.t layoutDirection, @NotNull androidx.compose.ui.layout.v placeable, int beforeCrossAxisAlignmentLine) {
            if (layoutDirection == x3.t.Ltr) {
                return size;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.k0$e, reason: from toString */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/layout/k0$e;", "Landroidx/compose/foundation/layout/k0;", "Lb2/e$b;", "horizontal", "<init>", "(Lb2/e$b;)V", "", "size", "Lx3/t;", "layoutDirection", "Landroidx/compose/ui/layout/v;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(ILx3/t;Landroidx/compose/ui/layout/v;I)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Lb2/e$b;", "getHorizontal", "()Lb2/e$b;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class HorizontalCrossAxisAlignment extends k0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        @NotNull
        private final b2.e.b horizontal;

        public HorizontalCrossAxisAlignment(@NotNull b2.e.b bVar) {
            super(null);
            this.horizontal = bVar;
        }

        @Override // androidx.compose.foundation.layout.k0
        public int a(int size, @NotNull x3.t layoutDirection, @NotNull androidx.compose.ui.layout.v placeable, int beforeCrossAxisAlignmentLine) {
            return this.horizontal.a(0, size, layoutDirection);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HorizontalCrossAxisAlignment) && Intrinsics.areEqual(this.horizontal, ((HorizontalCrossAxisAlignment) other).horizontal);
        }

        public int hashCode() {
            return this.horizontal.hashCode();
        }

        @NotNull
        public String toString() {
            return "HorizontalCrossAxisAlignment(horizontal=" + this.horizontal + ')';
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/layout/k0$f;", "Landroidx/compose/foundation/layout/k0;", "<init>", "()V", "", "size", "Lx3/t;", "layoutDirection", "Landroidx/compose/ui/layout/v;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(ILx3/t;Landroidx/compose/ui/layout/v;I)I", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class f extends k0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public static final f f3678e = new f();

        private f() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.k0
        public int a(int size, @NotNull x3.t layoutDirection, @NotNull androidx.compose.ui.layout.v placeable, int beforeCrossAxisAlignmentLine) {
            if (layoutDirection == x3.t.Ltr) {
                return 0;
            }
            return size;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.k0$g, reason: from toString */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/layout/k0$g;", "Landroidx/compose/foundation/layout/k0;", "Lb2/e$c;", "vertical", "<init>", "(Lb2/e$c;)V", "", "size", "Lx3/t;", "layoutDirection", "Landroidx/compose/ui/layout/v;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(ILx3/t;Landroidx/compose/ui/layout/v;I)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Lb2/e$c;", "getVertical", "()Lb2/e$c;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class VerticalCrossAxisAlignment extends k0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        @NotNull
        private final b2.e.c vertical;

        public VerticalCrossAxisAlignment(@NotNull b2.e.c cVar) {
            super(null);
            this.vertical = cVar;
        }

        @Override // androidx.compose.foundation.layout.k0
        public int a(int size, @NotNull x3.t layoutDirection, @NotNull androidx.compose.ui.layout.v placeable, int beforeCrossAxisAlignmentLine) {
            return this.vertical.a(0, size);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VerticalCrossAxisAlignment) && Intrinsics.areEqual(this.vertical, ((VerticalCrossAxisAlignment) other).vertical);
        }

        public int hashCode() {
            return this.vertical.hashCode();
        }

        @NotNull
        public String toString() {
            return "VerticalCrossAxisAlignment(vertical=" + this.vertical + ')';
        }
    }

    public /* synthetic */ k0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int a(int size, @NotNull x3.t layoutDirection, @NotNull androidx.compose.ui.layout.v placeable, int beforeCrossAxisAlignmentLine);

    @Nullable
    public Integer b(@NotNull androidx.compose.ui.layout.v placeable) {
        return null;
    }

    public boolean c() {
        return false;
    }

    private k0() {
    }
}
