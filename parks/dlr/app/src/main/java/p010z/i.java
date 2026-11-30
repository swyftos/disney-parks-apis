package p010z;

import androidx.compose.animation.a;
import androidx.compose.animation.h;
import androidx.compose.animation.j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.r2;
import p008n1.y1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0010\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lz/i;", "", "Landroidx/compose/animation/h;", "targetContentEnter", "Landroidx/compose/animation/j;", "initialContentExit", "", "targetContentZIndex", "Lz/u;", "sizeTransform", "<init>", "(Landroidx/compose/animation/h;Landroidx/compose/animation/j;FLz/u;)V", "a", "Landroidx/compose/animation/h;", "c", "()Landroidx/compose/animation/h;", "b", "Landroidx/compose/animation/j;", "()Landroidx/compose/animation/j;", "<set-?>", "Ln1/y1;", "d", "()F", "setTargetContentZIndex", "(F)V", "value", "Lz/u;", "()Lz/u;", "e", "(Lz/u;)V", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/ContentTransform\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,959:1\n81#2:960\n114#2,2:961\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/ContentTransform\n*L\n197#1:960\n197#1:961,2\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final h targetContentEnter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j initialContentExit;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y1 targetContentZIndex;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private u sizeTransform;

    public i(@NotNull h hVar, @NotNull j jVar, float f6, @Nullable u uVar) {
        this.targetContentEnter = hVar;
        this.initialContentExit = jVar;
        this.targetContentZIndex = r2.a(f6);
        this.sizeTransform = uVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final j getInitialContentExit() {
        return this.initialContentExit;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final u getSizeTransform() {
        return this.sizeTransform;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final h getTargetContentEnter() {
        return this.targetContentEnter;
    }

    public final float d() {
        return this.targetContentZIndex.a();
    }

    public final void e(@Nullable u uVar) {
        this.sizeTransform = uVar;
    }

    public /* synthetic */ i(h hVar, j jVar, float f6, u uVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVar, jVar, (i6 & 4) != 0 ? 0.0f : f6, (i6 & 8) != 0 ? a.d(false, null, 3, null) : uVar);
    }
}
