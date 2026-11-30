package f2;

import androidx.compose.ui.graphics.v0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.t;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\t2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\r\u001a\u00020\t2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\r\u0010\u000bR\"\u0010\u0015\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010,\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0011\u0010/\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010.R\u0011\u00103\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u00109\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00106¨\u0006:"}, d2 = {"Lf2/d;", "Lx3/d;", "<init>", "()V", "Lkotlin/Function1;", "Lj2/f;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lf2/i;", "j", "(Lkotlin/jvm/functions/Function1;)Lf2/i;", "Lj2/c;", "q", "Lf2/b;", "a", "Lf2/b;", "getCacheParams$ui_release", "()Lf2/b;", "t", "(Lf2/b;)V", "cacheParams", "b", "Lf2/i;", "g", "()Lf2/i;", "x", "(Lf2/i;)V", "drawResult", "c", "Lj2/c;", "getContentDrawScope$ui_release", "()Lj2/c;", "v", "(Lj2/c;)V", "contentDrawScope", "Lkotlin/Function0;", "Landroidx/compose/ui/graphics/v0;", "d", "Lkotlin/jvm/functions/Function0;", "getGraphicsContextProvider$ui_release", "()Lkotlin/jvm/functions/Function0;", "E", "(Lkotlin/jvm/functions/Function0;)V", "graphicsContextProvider", "Lh2/k;", "()J", "size", "Lx3/t;", "getLayoutDirection", "()Lx3/t;", "layoutDirection", "", "getDensity", "()F", "density", "Q1", "fontScale", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,475:1\n1#2:476\n*E\n"})
public final class d implements x3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private b cacheParams = j.f11375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private i drawResult;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private j2.c contentDrawScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function0<? extends v0> graphicsContextProvider;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lj2/c;", "", "a", "(Lj2/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<j2.c, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1<j2.f, Unit> f11372l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super j2.f, Unit> function1) {
            super(1);
            this.f11372l = function1;
        }

        public final void a(j2.c cVar) {
            this.f11372l.invoke(cVar);
            cVar.O0();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((j2.c) obj);
            return Unit.INSTANCE;
        }
    }

    public final void E(@Nullable Function0<? extends v0> function0) {
        this.graphicsContextProvider = function0;
    }

    @Override // x3.l
    /* JADX INFO: renamed from: Q1 */
    public float getFontScale() {
        return this.cacheParams.getDensity().getFontScale();
    }

    public final long b() {
        return this.cacheParams.b();
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final i getDrawResult() {
        return this.drawResult;
    }

    @Override // x3.d
    public float getDensity() {
        return this.cacheParams.getDensity().getDensity();
    }

    @NotNull
    public final t getLayoutDirection() {
        return this.cacheParams.getLayoutDirection();
    }

    @NotNull
    public final i j(@NotNull Function1<? super j2.f, Unit> block) {
        return q(new a(block));
    }

    @NotNull
    public final i q(@NotNull Function1<? super j2.c, Unit> block) {
        i iVar = new i(block);
        this.drawResult = iVar;
        return iVar;
    }

    public final void t(@NotNull b bVar) {
        this.cacheParams = bVar;
    }

    public final void v(@Nullable j2.c cVar) {
        this.contentDrawScope = cVar;
    }

    public final void x(@Nullable i iVar) {
        this.drawResult = iVar;
    }
}
