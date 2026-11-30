package androidx.compose.animation;

import a0.h0;
import a0.i2;
import a0.p;
import a0.q3;
import a0.t2;
import androidx.collection.g1;
import androidx.collection.t0;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.y1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.j4;
import p008n1.q4;
import p008n1.v4;
import p008n1.w;
import p010z.q;
import p010z.u;
import x2.c0;
import x2.e0;
import x2.o0;
import x3.r;
import x3.t;
import z2.z0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003\u000e<\u0017B'\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000e\u001a\u00020\u000b*\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\b\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R+\u0010+\u001a\u00020#2\u0006\u0010$\u001a\u00020#8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R,\u00101\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0-0,8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010.\u001a\u0004\b/\u00100R*\u00108\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010-8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0014\u0010:\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u00109R\u0014\u0010;\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u00109¨\u0006?²\u0006\u000e\u0010>\u001a\u00020=8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "S", "Landroidx/compose/animation/d;", "La0/i2;", "transition", "Lb2/e;", "contentAlignment", "Lx3/t;", "layoutDirection", "<init>", "(La0/i2;Lb2/e;Lx3/t;)V", "Lz/i;", "Lz/u;", "sizeTransform", "a", "(Lz/i;Lz/u;)Lz/i;", "contentTransform", "Landroidx/compose/ui/e;", "e", "(Lz/i;Ln1/m;I)Landroidx/compose/ui/e;", "La0/i2;", "getTransition$animation", "()La0/i2;", "b", "Lb2/e;", "h", "()Lb2/e;", "k", "(Lb2/e;)V", "c", "Lx3/t;", "getLayoutDirection$animation", "()Lx3/t;", "l", "(Lx3/t;)V", "Lx3/r;", "<set-?>", "d", "Ln1/b2;", "getMeasuredSize-YbymL2g$animation", "()J", "m", "(J)V", "measuredSize", "Landroidx/collection/t0;", "Ln1/v4;", "Landroidx/collection/t0;", "i", "()Landroidx/collection/t0;", "targetSizeMap", "f", "Ln1/v4;", "getAnimatedSize$animation", "()Ln1/v4;", "j", "(Ln1/v4;)V", "animatedSize", "()Ljava/lang/Object;", "initialState", "targetState", "SizeModifierElement", "", "shouldAnimateSize", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,959:1\n1#2:960\n85#3:961\n117#3,2:962\n85#3:976\n117#3,2:977\n1282#4,6:964\n1282#4,6:970\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl\n*L\n547#1:961\n547#1:962,2\n559#1:976\n559#1:977,2\n559#1:964,6\n572#1:970,6\n*E\n"})
public final class AnimatedContentTransitionScopeImpl<S> implements d<S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final i2<S> transition;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private b2.e contentAlignment;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private t layoutDirection;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 measuredSize = q4.d(r.b(r.INSTANCE.a()), null, 2, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t0<S, v4<r>> targetSizeMap = g1.c();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private v4<r> animatedSize;

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002BE\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004R\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u001b*\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R/\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004R\b\u0012\u0004\u0012\u00028\u00010\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierElement;", "S", "Lz2/z0;", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$b;", "La0/i2$a;", "Lx3/r;", "La0/p;", "La0/i2;", "sizeAnimation", "Ln1/v4;", "Lz/u;", "sizeTransform", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "scope", "<init>", "(La0/i2$a;Ln1/v4;Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;)V", "m", "()Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$b;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "node", "", "r", "(Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$b;)V", "Landroidx/compose/ui/platform/y1;", "k", "(Landroidx/compose/ui/platform/y1;)V", "e", "La0/i2$a;", "getSizeAnimation", "()La0/i2$a;", "f", "Ln1/v4;", "getSizeTransform", "()Ln1/v4;", "g", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "getScope", "()Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class SizeModifierElement<S> extends z0<b<S>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private final i2<S>.a<r, p> sizeAnimation;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final v4<u> sizeTransform;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final AnimatedContentTransitionScopeImpl<S> scope;

        /* JADX WARN: Multi-variable type inference failed */
        public SizeModifierElement(@Nullable i2<S>.a<r, p> aVar, @NotNull v4<? extends u> v4Var, @NotNull AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl) {
            this.sizeAnimation = aVar;
            this.sizeTransform = v4Var;
            this.scope = animatedContentTransitionScopeImpl;
        }

        public boolean equals(@Nullable Object other) {
            if (!(other instanceof SizeModifierElement)) {
                return false;
            }
            SizeModifierElement sizeModifierElement = (SizeModifierElement) other;
            return Intrinsics.areEqual(sizeModifierElement.sizeAnimation, this.sizeAnimation) && Intrinsics.areEqual(sizeModifierElement.sizeTransform, this.sizeTransform);
        }

        public int hashCode() {
            int iHashCode = this.scope.hashCode() * 31;
            i2<S>.a<r, p> aVar = this.sizeAnimation;
            return ((iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31) + this.sizeTransform.hashCode();
        }

        @Override // z2.z0
        public void k(@NotNull y1 y1Var) {
            y1Var.d("sizeTransform");
            y1Var.getProperties().a("sizeAnimation", this.sizeAnimation);
            y1Var.getProperties().a("sizeTransform", this.sizeTransform);
            y1Var.getProperties().a("scope", this.scope);
        }

        @Override // z2.z0
        @NotNull
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public b<S> f() {
            return new b<>(this.sizeAnimation, this.sizeTransform, this.scope);
        }

        @Override // z2.z0
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public void l(@NotNull b<S> node) {
            node.R2(this.sizeAnimation);
            node.S2(this.sizeTransform);
            node.Q2(this.scope);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u0007*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR+\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0005¨\u0006\u0011"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$a;", "Lx2/o0;", "", "isTarget", "<init>", "(Z)V", "Lx3/d;", "", "parentData", "v", "(Lx3/d;Ljava/lang/Object;)Ljava/lang/Object;", "<set-?>", "d", "Ln1/b2;", "a", "()Z", "c", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$ChildData\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,959:1\n85#2:960\n117#2,2:961\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$ChildData\n*L\n593#1:960\n593#1:961,2\n*E\n"})
    public static final class a implements o0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final b2 isTarget;

        public a(boolean z5) {
            this.isTarget = q4.d(Boolean.valueOf(z5), null, 2, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean a() {
            return ((Boolean) this.isTarget.getValue()).booleanValue();
        }

        public final void c(boolean z5) {
            this.isTarget.setValue(Boolean.valueOf(z5));
        }

        @Override // x2.o0
        @NotNull
        public Object v(@NotNull x3.d dVar, @Nullable Object obj) {
            return this;
        }
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002BE\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003R\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u001d\u001a\u00020\u001a*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR:\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003R\b\u0012\u0004\u0012\u00028\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$b;", "S", "Lz/q;", "La0/i2$a;", "Lx3/r;", "La0/p;", "La0/i2;", "sizeAnimation", "Ln1/v4;", "Lz/u;", "sizeTransform", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "scope", "<init>", "(La0/i2$a;Ln1/v4;Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;)V", "default", "P2", "(J)J", "", "x2", "()V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "b", "La0/i2$a;", "getSizeAnimation", "()La0/i2$a;", "R2", "(La0/i2$a;)V", "c", "Ln1/v4;", "O2", "()Ln1/v4;", "S2", "(Ln1/v4;)V", "d", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "N2", "()Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "Q2", "(Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;)V", "e", "J", "lastSize", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,959:1\n30#2:960\n30#2:962\n30#2:964\n30#2:966\n80#3:961\n80#3:963\n80#3:965\n80#3:967\n85#3:969\n90#3:971\n54#4:968\n59#4:970\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierNode\n*L\n658#1:960\n661#1:962\n662#1:964\n664#1:966\n658#1:961\n661#1:963\n662#1:965\n664#1:967\n690#1:969\n690#1:971\n690#1:968\n690#1:970\n*E\n"})
    private static final class b<S> extends q {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private i2<S>.a<r, p> sizeAnimation;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private v4<? extends u> sizeTransform;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private AnimatedContentTransitionScopeImpl<S> scope;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private long lastSize = androidx.compose.animation.a.f2774a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
        @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,959:1\n30#2:960\n80#3:961\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$1\n*L\n693#1:960\n693#1:961\n*E\n"})
        static final class a extends Lambda implements Function1<v.a, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ b<S> f2756l;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ v f2757p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ long f2758q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b<S> bVar, v vVar, long j6) {
                super(1);
                this.f2756l = bVar;
                this.f2757p = vVar;
                this.f2758q = j6;
            }

            public final void a(v.a aVar) {
                v.a.M(aVar, this.f2757p, this.f2756l.N2().getContentAlignment().a(r.c((((long) this.f2757p.getWidth()) << 32) | (((long) this.f2757p.getHeight()) & 4294967295L)), this.f2758q, t.Ltr), 0.0f, 2, null);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((v.a) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.animation.AnimatedContentTransitionScopeImpl$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"S", "La0/i2$b;", "La0/h0;", "Lx3/r;", "a", "(La0/i2$b;)La0/h0;"}, k = 3, mv = {2, 0, 0})
        static final class C0020b extends Lambda implements Function1<i2.b<S>, h0<r>> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ b<S> f2759l;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ long f2760p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0020b(b<S> bVar, long j6) {
                super(1);
                this.f2759l = bVar;
                this.f2760p = j6;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final h0<r> invoke(i2.b<S> bVar) {
                long packedValue;
                h0<r> h0VarB;
                if (Intrinsics.areEqual(bVar.d(), this.f2759l.N2().d())) {
                    packedValue = this.f2759l.P2(this.f2760p);
                } else {
                    v4<r> v4VarE = this.f2759l.N2().i().e(bVar.d());
                    packedValue = v4VarE != null ? v4VarE.getValue().getPackedValue() : r.INSTANCE.a();
                }
                v4<r> v4VarE2 = this.f2759l.N2().i().e(bVar.c());
                long packedValue2 = v4VarE2 != null ? v4VarE2.getValue().getPackedValue() : r.INSTANCE.a();
                u value = this.f2759l.O2().getValue();
                return (value == null || (h0VarB = value.b(packedValue, packedValue2)) == null) ? a0.l.j(0.0f, 400.0f, null, 5, null) : h0VarB;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"S", "it", "Lx3/r;", "a", "(Ljava/lang/Object;)J"}, k = 3, mv = {2, 0, 0})
        static final class c extends Lambda implements Function1<S, r> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ b<S> f2761l;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ long f2762p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(b<S> bVar, long j6) {
                super(1);
                this.f2761l = bVar;
                this.f2762p = j6;
            }

            public final long a(S s5) {
                if (Intrinsics.areEqual(s5, this.f2761l.N2().d())) {
                    return this.f2761l.P2(this.f2762p);
                }
                v4<r> v4VarE = this.f2761l.N2().i().e(s5);
                return v4VarE != null ? v4VarE.getValue().getPackedValue() : r.INSTANCE.a();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return r.b(a(obj));
            }
        }

        public b(@Nullable i2<S>.a<r, p> aVar, @NotNull v4<? extends u> v4Var, @NotNull AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl) {
            this.sizeAnimation = aVar;
            this.sizeTransform = v4Var;
            this.scope = animatedContentTransitionScopeImpl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long P2(long j6) {
            return r.e(this.lastSize, androidx.compose.animation.a.f2774a) ? j6 : this.lastSize;
        }

        @NotNull
        public final AnimatedContentTransitionScopeImpl<S> N2() {
            return this.scope;
        }

        @NotNull
        public final v4<u> O2() {
            return this.sizeTransform;
        }

        public final void Q2(@NotNull AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl) {
            this.scope = animatedContentTransitionScopeImpl;
        }

        public final void R2(@Nullable i2<S>.a<r, p> aVar) {
            this.sizeAnimation = aVar;
        }

        public final void S2(@NotNull v4<? extends u> v4Var) {
            this.sizeTransform = v4Var;
        }

        @Override // z2.e0
        @NotNull
        /* JADX INFO: renamed from: measure-3p2s80s */
        public e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull c0 c0Var, long j6) {
            long packedValue;
            v vVarU0 = c0Var.u0(j6);
            if (mVar.m1()) {
                packedValue = r.c((((long) vVarU0.getWidth()) << 32) | (((long) vVarU0.getHeight()) & 4294967295L));
            } else if (this.sizeAnimation == null) {
                packedValue = r.c((((long) vVarU0.getWidth()) << 32) | (((long) vVarU0.getHeight()) & 4294967295L));
                this.lastSize = r.c((((long) vVarU0.getWidth()) << 32) | (((long) vVarU0.getHeight()) & 4294967295L));
            } else {
                long jC = r.c((((long) vVarU0.getWidth()) << 32) | (((long) vVarU0.getHeight()) & 4294967295L));
                i2<S>.a<r, p> aVar = this.sizeAnimation;
                Intrinsics.checkNotNull(aVar);
                v4<r> v4VarA = aVar.a(new C0020b(this, jC), new c(this, jC));
                this.scope.j(v4VarA);
                packedValue = v4VarA.getValue().getPackedValue();
                this.lastSize = v4VarA.getValue().getPackedValue();
            }
            return androidx.compose.ui.layout.m.s1(mVar, (int) (packedValue >> 32), (int) (packedValue & 4294967295L), null, new a(this, vVarU0, packedValue), 4, null);
        }

        @Override // androidx.compose.ui.e.c
        public void x2() {
            super.x2();
            this.lastSize = androidx.compose.animation.a.f2774a;
        }
    }

    public AnimatedContentTransitionScopeImpl(@NotNull i2<S> i2Var, @NotNull b2.e eVar, @NotNull t tVar) {
        this.transition = i2Var;
        this.contentAlignment = eVar;
        this.layoutDirection = tVar;
    }

    private static final boolean f(b2<Boolean> b2Var) {
        return b2Var.getValue().booleanValue();
    }

    private static final void g(b2<Boolean> b2Var, boolean z5) {
        b2Var.setValue(Boolean.valueOf(z5));
    }

    @Override // androidx.compose.animation.d
    @NotNull
    public p010z.i a(@NotNull p010z.i iVar, @Nullable u uVar) {
        iVar.e(uVar);
        return iVar;
    }

    @Override // a0.i2.b
    public S c() {
        return this.transition.u().c();
    }

    @Override // a0.i2.b
    public S d() {
        return this.transition.u().d();
    }

    @NotNull
    public final androidx.compose.ui.e e(@NotNull p010z.i iVar, @Nullable p008n1.m mVar, int i6) {
        androidx.compose.ui.e eVar;
        if (w.P()) {
            w.Y(93755870, i6, -1, "androidx.compose.animation.AnimatedContentTransitionScopeImpl.createSizeAnimationModifier (AnimatedContent.kt:557)");
        }
        boolean zChanged = mVar.changed(this);
        Object objN = mVar.N();
        i2.a aVarR = null;
        if (zChanged || objN == p008n1.m.INSTANCE.a()) {
            objN = q4.d(Boolean.FALSE, null, 2, null);
            mVar.G(objN);
        }
        b2 b2Var = (b2) objN;
        v4 v4VarO = j4.o(iVar.getSizeTransform(), mVar, 0);
        if (Intrinsics.areEqual(this.transition.p(), this.transition.w())) {
            g(b2Var, false);
        } else if (v4VarO.getValue() != null) {
            g(b2Var, true);
        }
        if (f(b2Var)) {
            mVar.s(1353180665);
            aVarR = t2.r(this.transition, q3.T(r.INSTANCE), null, mVar, 0, 2);
            boolean zChanged2 = mVar.changed(aVarR);
            Object objN2 = mVar.N();
            if (zChanged2 || objN2 == p008n1.m.INSTANCE.a()) {
                u uVar = (u) v4VarO.getValue();
                objN2 = (uVar == null || uVar.getClip()) ? f2.e.b(androidx.compose.ui.e.INSTANCE) : androidx.compose.ui.e.INSTANCE;
                mVar.G(objN2);
            }
            eVar = (androidx.compose.ui.e) objN2;
            mVar.q();
        } else {
            mVar.s(1353446707);
            mVar.q();
            this.animatedSize = null;
            eVar = androidx.compose.ui.e.INSTANCE;
        }
        androidx.compose.ui.e eVarThen = eVar.then(new SizeModifierElement(aVarR, v4VarO, this));
        if (w.P()) {
            w.X();
        }
        return eVarThen;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public b2.e getContentAlignment() {
        return this.contentAlignment;
    }

    @NotNull
    public final t0<S, v4<r>> i() {
        return this.targetSizeMap;
    }

    public final void j(@Nullable v4<r> v4Var) {
        this.animatedSize = v4Var;
    }

    public void k(@NotNull b2.e eVar) {
        this.contentAlignment = eVar;
    }

    public final void l(@NotNull t tVar) {
        this.layoutDirection = tVar;
    }

    public final void m(long j6) {
        this.measuredSize.setValue(r.b(j6));
    }
}
