package z2;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\fJ\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0011\u0010\u001f\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0014¨\u0006 "}, d2 = {"Lz2/p;", "", "", "extraAssertions", "<init>", "(Z)V", "Lz2/j0;", "node", "affectsLookahead", "f", "(Lz2/j0;Z)Z", "e", "(Lz2/j0;)Z", "Lz2/b0;", "invalidation", "", "d", "(Lz2/j0;Lz2/b0;)V", "j", "h", "()Z", "i", "Lz2/n;", "a", "Lz2/n;", "lookaheadAndAncestorMeasureSet", "b", "lookaheadAndAncestorPlaceSet", "c", "approachSet", "g", "affectsLookaheadMeasure", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthSortedSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSetsForDifferentPasses\n+ 2 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSet\n*L\n1#1,265:1\n107#2:266\n107#2:267\n107#2:268\n107#2:269\n107#2:270\n*S KotlinDebug\n*F\n+ 1 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSetsForDifferentPasses\n*L\n226#1:266\n231#1:267\n235#1:268\n257#1:269\n261#1:270\n*E\n"})
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n lookaheadAndAncestorMeasureSet;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n lookaheadAndAncestorPlaceSet;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n approachSet;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23441a;

        static {
            int[] iArr = new int[b0.values().length];
            try {
                iArr[b0.LookaheadMeasurement.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b0.LookaheadPlacement.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b0.Measurement.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b0.Placement.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f23441a = iArr;
        }
    }

    public p(boolean z5) {
        this.lookaheadAndAncestorMeasureSet = new n(z5);
        this.lookaheadAndAncestorPlaceSet = new n(z5);
        this.approachSet = new n(z5);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void d(@NotNull j0 node, @NotNull b0 invalidation) throws NoWhenBranchMatchedException {
        int i6 = a.f23441a[invalidation.ordinal()];
        if (i6 == 1) {
            this.lookaheadAndAncestorMeasureSet.a(node);
            this.approachSet.a(node);
            return;
        }
        if (i6 == 2) {
            this.lookaheadAndAncestorPlaceSet.a(node);
            this.approachSet.a(node);
            return;
        }
        if (i6 == 3) {
            if (node.getLookaheadRoot() != null) {
                this.approachSet.a(node);
                return;
            } else {
                this.lookaheadAndAncestorMeasureSet.a(node);
                return;
            }
        }
        if (i6 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (node.getLookaheadRoot() != null) {
            this.approachSet.a(node);
        } else {
            this.lookaheadAndAncestorPlaceSet.a(node);
        }
    }

    public final boolean e(@NotNull j0 node) {
        return this.lookaheadAndAncestorMeasureSet.b(node) || this.lookaheadAndAncestorPlaceSet.b(node) || this.approachSet.b(node);
    }

    public final boolean f(@NotNull j0 node, boolean affectsLookahead) {
        boolean z5 = node.getLookaheadRoot() == null;
        boolean z6 = this.lookaheadAndAncestorMeasureSet.b(node) || this.lookaheadAndAncestorPlaceSet.b(node);
        if (affectsLookahead) {
            return !z5 && z6;
        }
        return (z5 && z6) || this.approachSet.b(node);
    }

    public final boolean g() {
        return (this.approachSet.c() || this.lookaheadAndAncestorMeasureSet.c()) ? false : true;
    }

    public final boolean h() {
        return this.lookaheadAndAncestorMeasureSet.c() && this.approachSet.c() && this.lookaheadAndAncestorPlaceSet.c();
    }

    public final boolean i() {
        return !h();
    }

    public final boolean j(@NotNull j0 node) {
        return this.approachSet.e(node) || this.lookaheadAndAncestorMeasureSet.e(node) || this.lookaheadAndAncestorPlaceSet.e(node);
    }
}
