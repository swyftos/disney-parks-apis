package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\b\t\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/graphics/g1;", "", "<init>", "()V", "Lh2/g;", "a", "()Lh2/g;", "bounds", "b", "c", "Landroidx/compose/ui/graphics/g1$a;", "Landroidx/compose/ui/graphics/g1$b;", "Landroidx/compose/ui/graphics/g1$c;", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class g1 {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/graphics/g1$a;", "Landroidx/compose/ui/graphics/g1;", "Landroidx/compose/ui/graphics/k1;", "path", "<init>", "(Landroidx/compose/ui/graphics/k1;)V", "a", "Landroidx/compose/ui/graphics/k1;", "b", "()Landroidx/compose/ui/graphics/k1;", "Lh2/g;", "()Lh2/g;", "bounds", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final k1 path;

        public a(@NotNull k1 k1Var) {
            super(null);
            this.path = k1Var;
        }

        @Override // androidx.compose.ui.graphics.g1
        @NotNull
        /* JADX INFO: renamed from: a */
        public h2.g getRect() {
            return this.path.getBounds();
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final k1 getPath() {
            return this.path;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/graphics/g1$b;", "Landroidx/compose/ui/graphics/g1;", "Lh2/g;", "rect", "<init>", "(Lh2/g;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lh2/g;", "b", "()Lh2/g;", "bounds", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final h2.g rect;

        public b(@NotNull h2.g gVar) {
            super(null);
            this.rect = gVar;
        }

        @Override // androidx.compose.ui.graphics.g1
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public h2.g getRect() {
            return this.rect;
        }

        @NotNull
        public final h2.g b() {
            return this.rect;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof b) && Intrinsics.areEqual(this.rect, ((b) other).rect);
        }

        public int hashCode() {
            return this.rect.hashCode();
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/graphics/g1$c;", "Landroidx/compose/ui/graphics/g1;", "Lh2/i;", "roundRect", "<init>", "(Lh2/i;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lh2/i;", "b", "()Lh2/i;", "Landroidx/compose/ui/graphics/k1;", "Landroidx/compose/ui/graphics/k1;", "c", "()Landroidx/compose/ui/graphics/k1;", "roundRectPath", "Lh2/g;", "()Lh2/g;", "bounds", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOutline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Outline.kt\nandroidx/compose/ui/graphics/Outline$Rounded\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,291:1\n1#2:292\n*E\n"})
    public static final class c extends g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final h2.i roundRect;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private final k1 roundRectPath;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(@NotNull h2.i iVar) {
            k1 k1Var = null;
            super(k1Var);
            this.roundRect = iVar;
            if (!h2.j.h(iVar)) {
                k1 k1VarA = s.a();
                k1.r(k1VarA, iVar, null, 2, null);
                k1Var = k1VarA;
            }
            this.roundRectPath = k1Var;
        }

        @Override // androidx.compose.ui.graphics.g1
        @NotNull
        /* JADX INFO: renamed from: a */
        public h2.g getRect() {
            return h2.j.g(this.roundRect);
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final h2.i getRoundRect() {
            return this.roundRect;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final k1 getRoundRectPath() {
            return this.roundRectPath;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof c) && Intrinsics.areEqual(this.roundRect, ((c) other).roundRect);
        }

        public int hashCode() {
            return this.roundRect.hashCode();
        }
    }

    public /* synthetic */ g1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public abstract h2.g getRect();

    private g1() {
    }
}
