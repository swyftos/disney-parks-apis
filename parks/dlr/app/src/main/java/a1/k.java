package a1;

import androidx.compose.ui.graphics.h0;
import androidx.compose.ui.graphics.k1;
import b1.Selection;
import b1.b1;
import j3.TextLayoutResult;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.q3;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010$R\u0017\u0010*\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b\u000f\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"La1/k;", "Ln1/q3;", "", "selectableId", "Lb1/b1;", "selectionRegistrar", "Landroidx/compose/ui/graphics/i0;", "backgroundSelectionColor", "La1/m;", "params", "<init>", "(JLb1/b1;JLa1/m;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "d", "()V", "f", "e", "Lj3/b3;", "textLayoutResult", "m", "(Lj3/b3;)V", "Lx2/r;", "coordinates", "l", "(Lx2/r;)V", "Lj2/f;", "drawScope", "g", "(Lj2/f;)V", "a", "J", "b", "Lb1/b1;", "c", "La1/m;", "Lb1/x;", "Lb1/x;", "selectable", "Landroidx/compose/ui/e;", "Landroidx/compose/ui/e;", "h", "()Landroidx/compose/ui/e;", "modifier", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionController.kt\nandroidx/compose/foundation/text/modifiers/SelectionController\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,353:1\n202#2,4:354\n206#2:361\n207#2,3:364\n249#2,14:367\n57#3:358\n61#3:362\n60#4:359\n70#4:363\n22#5:360\n*S KotlinDebug\n*F\n+ 1 SelectionController.kt\nandroidx/compose/foundation/text/modifiers/SelectionController\n*L\n159#1:354,4\n159#1:361\n159#1:364,3\n159#1:367,14\n159#1:358\n159#1:362\n159#1:359\n159#1:363\n159#1:360\n*E\n"})
public final class k implements q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long selectableId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b1 selectionRegistrar;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long backgroundSelectionColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private m params;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private b1.x selectable;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.compose.ui.e modifier;

    public /* synthetic */ k(long j6, b1 b1Var, long j7, m mVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, b1Var, j7, mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x2.r i(k kVar) {
        return kVar.params.getLayoutCoordinates();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x2.r j(k kVar) {
        return kVar.params.getLayoutCoordinates();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextLayoutResult k(k kVar) {
        return kVar.params.getTextLayoutResult();
    }

    @Override // p008n1.q3
    public void d() {
        this.selectable = this.selectionRegistrar.b(new b1.q(this.selectableId, new Function0() { // from class: a1.h
            public final Object invoke() {
                return k.j(this.f540a);
            }
        }, new Function0() { // from class: a1.i
            public final Object invoke() {
                return k.k(this.f541a);
            }
        }));
    }

    @Override // p008n1.q3
    public void e() {
        b1.x xVar = this.selectable;
        if (xVar != null) {
            this.selectionRegistrar.i(xVar);
            this.selectable = null;
        }
    }

    @Override // p008n1.q3
    public void f() {
        b1.x xVar = this.selectable;
        if (xVar != null) {
            this.selectionRegistrar.i(xVar);
            this.selectable = null;
        }
    }

    public final void g(@NotNull j2.f drawScope) {
        Selection selectionB = this.selectionRegistrar.g().b(this.selectableId);
        if (selectionB == null) {
            return;
        }
        int offset = !selectionB.getHandlesCrossed() ? selectionB.getStart().getOffset() : selectionB.getEnd().getOffset();
        int offset2 = !selectionB.getHandlesCrossed() ? selectionB.getEnd().getOffset() : selectionB.getStart().getOffset();
        if (offset == offset2) {
            return;
        }
        b1.x xVar = this.selectable;
        int iA = xVar != null ? xVar.a() : 0;
        k1 k1VarE = this.params.e(RangesKt.coerceAtMost(offset, iA), RangesKt.coerceAtMost(offset2, iA));
        if (k1VarE == null) {
            return;
        }
        if (!this.params.f()) {
            j2.f.f1(drawScope, k1VarE, this.backgroundSelectionColor, 0.0f, null, null, 0, 60, null);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.b() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawScope.b() & 4294967295L));
        int iB = h0.INSTANCE.b();
        j2.d drawContext = drawScope.getDrawContext();
        long jB = drawContext.b();
        drawContext.d().u();
        try {
            drawContext.getTransform().c(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, iB);
            j2.f.f1(drawScope, k1VarE, this.backgroundSelectionColor, 0.0f, null, null, 0, 60, null);
        } finally {
            drawContext.d().o();
            drawContext.e(jB);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final androidx.compose.ui.e getModifier() {
        return this.modifier;
    }

    public final void l(@NotNull x2.r coordinates) {
        this.params = m.c(this.params, coordinates, null, 2, null);
        this.selectionRegistrar.c(this.selectableId);
    }

    public final void m(@NotNull TextLayoutResult textLayoutResult) {
        TextLayoutResult textLayoutResult2 = this.params.getTextLayoutResult();
        if (textLayoutResult2 != null && !Intrinsics.areEqual(textLayoutResult2.getLayoutInput().getText(), textLayoutResult.getLayoutInput().getText())) {
            this.selectionRegistrar.h(this.selectableId);
        }
        this.params = m.c(this.params, null, textLayoutResult, 1, null);
    }

    private k(long j6, b1 b1Var, long j7, m mVar) {
        this.selectableId = j6;
        this.selectionRegistrar = b1Var;
        this.backgroundSelectionColor = j7;
        this.params = mVar;
        this.modifier = t2.w.b(l.b(b1Var, j6, new Function0() { // from class: a1.j
            public final Object invoke() {
                return k.i(this.f542a);
            }
        }), t2.v.INSTANCE.c(), false, 2, null);
    }

    public /* synthetic */ k(long j6, b1 b1Var, long j7, m mVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, b1Var, j7, (i6 & 8) != 0 ? m.INSTANCE.a() : mVar, null);
    }
}
