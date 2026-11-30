package c2;

import androidx.compose.ui.graphics.v0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\t2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\r\u001a\u00020\t2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\r\u0010\u000bR\"\u0010\u0015\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010,\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0011\u0010/\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010.R\u0011\u00103\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u00109\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00106¨\u0006:"}, d2 = {"Lc2/d;", "Lu3/d;", "<init>", "()V", "Lkotlin/Function1;", "Lg2/f;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lc2/i;", "j", "(Lkotlin/jvm/functions/Function1;)Lc2/i;", "Lg2/c;", "q", "Lc2/b;", "a", "Lc2/b;", "getCacheParams$ui_release", "()Lc2/b;", "t", "(Lc2/b;)V", "cacheParams", "b", "Lc2/i;", "e", "()Lc2/i;", "x", "(Lc2/i;)V", "drawResult", "c", "Lg2/c;", "getContentDrawScope$ui_release", "()Lg2/c;", "u", "(Lg2/c;)V", "contentDrawScope", "Lkotlin/Function0;", "Landroidx/compose/ui/graphics/v0;", "d", "Lkotlin/jvm/functions/Function0;", "getGraphicsContextProvider$ui_release", "()Lkotlin/jvm/functions/Function0;", "C", "(Lkotlin/jvm/functions/Function0;)V", "graphicsContextProvider", "Le2/k;", "()J", "size", "Lu3/t;", "getLayoutDirection", "()Lu3/t;", "layoutDirection", "", "getDensity", "()F", "density", "R1", "fontScale", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,475:1\n1#2:476\n*E\n"})
public final class d implements u3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b cacheParams = j.f10516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private i drawResult;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private g2.c contentDrawScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Function0<? extends v0> graphicsContextProvider;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lg2/c;", "", "a", "(Lg2/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<g2.c, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<g2.f, Unit> f10513a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super g2.f, Unit> function1) {
            super(1);
            this.f10513a = function1;
        }

        public final void a(g2.c cVar) {
            this.f10513a.invoke(cVar);
            cVar.M0();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((g2.c) obj);
            return Unit.INSTANCE;
        }
    }

    public final void C(Function0<? extends v0> function0) {
        this.graphicsContextProvider = function0;
    }

    @Override // u3.l
    /* JADX INFO: renamed from: R1 */
    public float getFontScale() {
        return this.cacheParams.getDensity().getFontScale();
    }

    public final long b() {
        return this.cacheParams.b();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final i getDrawResult() {
        return this.drawResult;
    }

    @Override // u3.d
    public float getDensity() {
        return this.cacheParams.getDensity().getDensity();
    }

    public final t getLayoutDirection() {
        return this.cacheParams.getLayoutDirection();
    }

    public final i j(Function1<? super g2.f, Unit> block) {
        return q(new a(block));
    }

    public final i q(Function1<? super g2.c, Unit> block) {
        i iVar = new i(block);
        this.drawResult = iVar;
        return iVar;
    }

    public final void t(b bVar) {
        this.cacheParams = bVar;
    }

    public final void u(g2.c cVar) {
        this.contentDrawScope = cVar;
    }

    public final void x(i iVar) {
        this.drawResult = iVar;
    }
}
