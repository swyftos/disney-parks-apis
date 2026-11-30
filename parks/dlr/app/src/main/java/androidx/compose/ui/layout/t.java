package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/layout/t;", "Landroidx/compose/ui/e$c;", "Lz2/d0;", "Lkotlin/Function1;", "Lx3/r;", "", "onSizeChanged", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "M2", "size", "t", "(J)V", "a", "Lkotlin/jvm/functions/Function1;", "", "b", "Z", "q2", "()Z", "shouldAutoInvalidate", "c", "J", "previousSize", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOnRemeasuredModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnRemeasuredModifier.kt\nandroidx/compose/ui/layout/OnSizeChangedNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,108:1\n30#2:109\n30#2:111\n80#3:110\n80#3:112\n*S KotlinDebug\n*F\n+ 1 OnRemeasuredModifier.kt\nandroidx/compose/ui/layout/OnSizeChangedNode\n*L\n78#1:109\n84#1:111\n78#1:110\n84#1:112\n*E\n"})
final class t extends androidx.compose.ui.e.c implements z2.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function1<? super x3.r, Unit> onSizeChanged;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private long previousSize;

    public t(@NotNull Function1<? super x3.r, Unit> function1) {
        this.onSizeChanged = function1;
        long j6 = androidx.customview.widget.a.INVALID_ID;
        this.previousSize = x3.r.c((j6 & 4294967295L) | (j6 << 32));
    }

    public final void M2(@NotNull Function1<? super x3.r, Unit> onSizeChanged) {
        this.onSizeChanged = onSizeChanged;
        long j6 = androidx.customview.widget.a.INVALID_ID;
        this.previousSize = x3.r.c((j6 & 4294967295L) | (j6 << 32));
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // z2.d0
    public void t(long size) {
        if (x3.r.e(this.previousSize, size)) {
            return;
        }
        this.onSizeChanged.invoke(x3.r.b(size));
        this.previousSize = size;
    }
}
