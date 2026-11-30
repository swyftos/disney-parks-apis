package u3;

import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.t1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\b`\u0018\u0000 \u00112\u00020\u0001:\u0002\u0014\u0011J\u0017\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\u0006\u001a\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Lu3/p;", "", "other", "g", "(Lu3/p;)Lu3/p;", "Lkotlin/Function0;", "e", "(Lkotlin/jvm/functions/Function0;)Lu3/p;", "Landroidx/compose/ui/graphics/i0;", "f", "()J", "color", "Landroidx/compose/ui/graphics/a0;", "i", "()Landroidx/compose/ui/graphics/a0;", "brush", "", "a", "()F", "alpha", "b", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f22201a;

    /* JADX INFO: renamed from: u3.p$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lu3/p$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "color", "Lu3/p;", "b", "(J)Lu3/p;", "Landroidx/compose/ui/graphics/a0;", "brush", "", "alpha", "a", "(Landroidx/compose/ui/graphics/a0;F)Lu3/p;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextForegroundStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextForegroundStyle.kt\nandroidx/compose/ui/text/style/TextForegroundStyle$Companion\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,147:1\n635#2:148\n*S KotlinDebug\n*F\n+ 1 TextForegroundStyle.kt\nandroidx/compose/ui/text/style/TextForegroundStyle$Companion\n*L\n78#1:148\n*E\n"})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f22201a = new Companion();

        private Companion() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final p a(@Nullable a0 brush, float alpha) throws NoWhenBranchMatchedException {
            if (brush == null) {
                return b.f22202b;
            }
            if (brush instanceof SolidColor) {
                return b(m.c(((SolidColor) brush).getValue(), alpha));
            }
            if (brush instanceof t1) {
                return new BrushStyle((t1) brush, alpha);
            }
            throw new NoWhenBranchMatchedException();
        }

        @NotNull
        public final p b(long color) {
            return color != 16 ? new ColorStyle(color, null) : b.f22202b;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lu3/p$b;", "Lu3/p;", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "f", "()J", "color", "Landroidx/compose/ui/graphics/a0;", "i", "()Landroidx/compose/ui/graphics/a0;", "brush", "", "a", "()F", "alpha", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final b f22202b = new b();

        private b() {
        }

        @Override // u3.p
        /* JADX INFO: renamed from: a */
        public float getAlpha() {
            return Float.NaN;
        }

        @Override // u3.p
        /* JADX INFO: renamed from: f */
        public long getValue() {
            return i0.INSTANCE.j();
        }

        @Override // u3.p
        @Nullable
        public a0 i() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static p c(p pVar) {
        return pVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static float d(p pVar) {
        return ((BrushStyle) pVar).getAlpha();
    }

    /* JADX INFO: renamed from: a */
    float getAlpha();

    @NotNull
    default p e(@NotNull Function0<? extends p> other) {
        return !Intrinsics.areEqual(this, b.f22202b) ? this : (p) other.invoke();
    }

    /* JADX INFO: renamed from: f */
    long getValue();

    @NotNull
    default p g(@NotNull p other) {
        boolean z5 = other instanceof BrushStyle;
        if (z5 && (this instanceof BrushStyle)) {
            BrushStyle cVar = (BrushStyle) other;
            return new BrushStyle(cVar.getValue(), m.d(cVar.getAlpha(), new Function0() { // from class: u3.n
                public final Object invoke() {
                    return Float.valueOf(p.d(this.f22198a));
                }
            }));
        }
        if (!z5 || (this instanceof BrushStyle)) {
            return (z5 || !(this instanceof BrushStyle)) ? other.e(new Function0() { // from class: u3.o
                public final Object invoke() {
                    return p.c(this.f22199a);
                }
            }) : this;
        }
        return other;
    }

    @Nullable
    a0 i();
}
