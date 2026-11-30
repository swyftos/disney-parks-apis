package androidx.compose.foundation.text.modifiers;

import a1.k;
import androidx.compose.ui.graphics.l0;
import androidx.core.app.NotificationCompat;
import h2.g;
import j2.c;
import j3.Placeholder;
import j3.TextLayoutResult;
import j3.TextStyle;
import j3.e;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p009p0.i3;
import x2.c0;
import x2.n;
import x2.o;
import x2.r;
import z2.e0;
import z2.h0;
import z2.m;
import z2.t;
import z2.v;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BÓ\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016\u0012\u001e\b\u0002\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0013\u0010+\u001a\u00020\r*\u00020*H\u0016¢\u0006\u0004\b+\u0010,J#\u00105\u001a\u000202*\u00020-2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b3\u00104J#\u00109\u001a\u00020\u0013*\u0002062\u0006\u0010/\u001a\u0002072\u0006\u00108\u001a\u00020\u0013H\u0016¢\u0006\u0004\b9\u0010:J#\u0010<\u001a\u00020\u0013*\u0002062\u0006\u0010/\u001a\u0002072\u0006\u0010;\u001a\u00020\u0013H\u0016¢\u0006\u0004\b<\u0010:J#\u0010=\u001a\u00020\u0013*\u0002062\u0006\u0010/\u001a\u0002072\u0006\u00108\u001a\u00020\u0013H\u0016¢\u0006\u0004\b=\u0010:J#\u0010>\u001a\u00020\u0013*\u0002062\u0006\u0010/\u001a\u0002072\u0006\u0010;\u001a\u00020\u0013H\u0016¢\u0006\u0004\b>\u0010:J\u00ad\u0001\u0010@\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\u001c\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010?\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b@\u0010AR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Landroidx/compose/foundation/text/modifiers/a;", "Lz2/m;", "Lz2/e0;", "Lz2/t;", "Lz2/v;", "Lj3/e;", "text", "Lj3/g3;", "style", "Ln3/m$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Lj3/b3;", "", "onTextLayout", "Lu3/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "", "Lj3/e$d;", "Lj3/j0;", "placeholders", "Lh2/g;", "onPlaceholderLayout", "La1/k;", "selectionController", "Landroidx/compose/ui/graphics/l0;", "overrideColor", "Lp0/i3;", "autoSize", "Landroidx/compose/foundation/text/modifiers/b$a;", "onShowTranslation", "<init>", "(Lj3/e;Lj3/g3;Ln3/m$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;La1/k;Landroidx/compose/ui/graphics/l0;Lp0/i3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lx2/r;", "coordinates", "x", "(Lx2/r;)V", "Lj2/c;", "q", "(Lj2/c;)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "Lx2/o;", "Lx2/n;", "height", "minIntrinsicWidth", "(Lx2/o;Lx2/n;I)I", "width", "minIntrinsicHeight", "maxIntrinsicWidth", "maxIntrinsicHeight", "color", "S2", "(Lj3/e;Lj3/g3;Ljava/util/List;IIZLn3/m$b;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;La1/k;Landroidx/compose/ui/graphics/l0;Lp0/i3;)V", "c", "La1/k;", "d", "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/foundation/text/modifiers/b;", "e", "Landroidx/compose/foundation/text/modifiers/b;", "textAnnotatedStringNode", "q2", "()Z", "shouldAutoInvalidate", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectableTextAnnotatedStringNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectableTextAnnotatedStringNode.kt\nandroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,167:1\n109#2,5:168\n*S KotlinDebug\n*F\n+ 1 SelectableTextAnnotatedStringNode.kt\nandroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringNode\n*L\n89#1:168,5\n*E\n"})
public final class a extends m implements e0, t, v {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private k selectionController;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super b.TextSubstitutionValue, Unit> onShowTranslation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b textAnnotatedStringNode;

    public /* synthetic */ a(e eVar, TextStyle textStyle, n3.m.b bVar, Function1 function1, int i6, boolean z5, int i7, int i8, List list, Function1 function2, k kVar, l0 l0Var, i3 i3Var, Function1 function3, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, textStyle, bVar, function1, i6, z5, i7, i8, list, function2, kVar, l0Var, i3Var, function3);
    }

    public final void S2(@NotNull e text, @NotNull TextStyle style, @Nullable List<e.Range<Placeholder>> placeholders, int minLines, int maxLines, boolean softWrap, @NotNull n3.m.b fontFamilyResolver, int overflow, @Nullable Function1<? super TextLayoutResult, Unit> onTextLayout, @Nullable Function1<? super List<g>, Unit> onPlaceholderLayout, @Nullable k selectionController, @Nullable l0 color, @Nullable i3 autoSize) {
        b bVar = this.textAnnotatedStringNode;
        bVar.W2(bVar.j3(color, style), this.textAnnotatedStringNode.l3(text), this.textAnnotatedStringNode.k3(style, placeholders, minLines, maxLines, softWrap, fontFamilyResolver, overflow, autoSize), this.textAnnotatedStringNode.i3(onTextLayout, onPlaceholderLayout, selectionController, this.onShowTranslation));
        this.selectionController = selectionController;
        h0.b(this);
    }

    @Override // z2.e0
    public int maxIntrinsicHeight(@NotNull o oVar, @NotNull n nVar, int i6) {
        return this.textAnnotatedStringNode.b3(oVar, nVar, i6);
    }

    @Override // z2.e0
    public int maxIntrinsicWidth(@NotNull o oVar, @NotNull n nVar, int i6) {
        return this.textAnnotatedStringNode.c3(oVar, nVar, i6);
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull c0 c0Var, long j6) {
        return this.textAnnotatedStringNode.d3(mVar, c0Var, j6);
    }

    @Override // z2.e0
    public int minIntrinsicHeight(@NotNull o oVar, @NotNull n nVar, int i6) {
        return this.textAnnotatedStringNode.f3(oVar, nVar, i6);
    }

    @Override // z2.e0
    public int minIntrinsicWidth(@NotNull o oVar, @NotNull n nVar, int i6) {
        return this.textAnnotatedStringNode.g3(oVar, nVar, i6);
    }

    @Override // z2.t
    public void q(@NotNull c cVar) {
        this.textAnnotatedStringNode.X2(cVar);
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // z2.v
    public void x(@NotNull r coordinates) {
        k kVar = this.selectionController;
        if (kVar != null) {
            kVar.l(coordinates);
        }
    }

    public /* synthetic */ a(e eVar, TextStyle textStyle, n3.m.b bVar, Function1 function1, int i6, boolean z5, int i7, int i8, List list, Function1 function2, k kVar, l0 l0Var, i3 i3Var, Function1 function3, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, textStyle, bVar, (i9 & 8) != 0 ? null : function1, (i9 & 16) != 0 ? u3.v.INSTANCE.a() : i6, (i9 & 32) != 0 ? true : z5, (i9 & 64) != 0 ? Integer.MAX_VALUE : i7, (i9 & 128) != 0 ? 1 : i8, (i9 & 256) != 0 ? null : list, (i9 & 512) != 0 ? null : function2, (i9 & 1024) != 0 ? null : kVar, (i9 & 2048) != 0 ? null : l0Var, (i9 & NotificationCompat.FLAG_BUBBLE) != 0 ? null : i3Var, (i9 & 8192) != 0 ? null : function3, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private a(e eVar, TextStyle textStyle, n3.m.b bVar, Function1<? super TextLayoutResult, Unit> function1, int i6, boolean z5, int i7, int i8, List<e.Range<Placeholder>> list, Function1<? super List<g>, Unit> function2, k kVar, l0 l0Var, i3 i3Var, Function1<? super b.TextSubstitutionValue, Unit> function3) throws KotlinNothingValueException {
        this.selectionController = kVar;
        this.onShowTranslation = function3;
        this.textAnnotatedStringNode = (b) M2(new b(eVar, textStyle, bVar, function1, i6, z5, i7, i8, list, function2, this.selectionController, l0Var, i3Var, this.onShowTranslation, null));
        if (this.selectionController != null) {
            return;
        }
        g0.e.b("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        throw new KotlinNothingValueException();
    }
}
