package androidx.compose.foundation;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/e;", "Landroidx/compose/foundation/y1;", "Landroid/content/Context;", "context", "Lx3/d;", "density", "Landroidx/compose/ui/graphics/i0;", "glowColor", "Landroidx/compose/foundation/layout/s2;", "glowDrawPadding", "<init>", "(Landroid/content/Context;Lx3/d;JLandroidx/compose/foundation/layout/s2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/OverscrollEffect;", "a", "()Landroidx/compose/foundation/OverscrollEffect;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroid/content/Context;", "b", "Lx3/d;", "c", "J", "d", "Landroidx/compose/foundation/layout/s2;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class e implements y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x3.d density;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long glowColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.compose.foundation.layout.s2 glowDrawPadding;

    public /* synthetic */ e(Context context, x3.d dVar, long j6, androidx.compose.foundation.layout.s2 s2Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, dVar, j6, s2Var);
    }

    @Override // androidx.compose.foundation.y1
    @NotNull
    public OverscrollEffect a() {
        return new d(this.context, this.density, this.glowColor, this.glowDrawPadding, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(e.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type androidx.compose.foundation.AndroidEdgeEffectOverscrollFactory");
        e eVar = (e) other;
        return Intrinsics.areEqual(this.context, eVar.context) && Intrinsics.areEqual(this.density, eVar.density) && androidx.compose.ui.graphics.i0.s(this.glowColor, eVar.glowColor) && Intrinsics.areEqual(this.glowDrawPadding, eVar.glowDrawPadding);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.density.hashCode()) * 31) + androidx.compose.ui.graphics.i0.y(this.glowColor)) * 31) + this.glowDrawPadding.hashCode();
    }

    private e(Context context, x3.d dVar, long j6, androidx.compose.foundation.layout.s2 s2Var) {
        this.context = context;
        this.density = dVar;
        this.glowColor = j6;
        this.glowDrawPadding = s2Var;
    }
}
