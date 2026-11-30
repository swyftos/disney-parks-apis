package androidx.compose.animation;

import androidx.collection.g1;
import androidx.collection.t0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.k0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.y1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.n3;
import p008k1.o1;
import p010y.q;
import p010y.u;
import u2.c0;
import u2.e0;
import u2.o0;
import u3.r;
import u3.t;
import w2.z0;
import z.h0;
import z.h2;
import z.p;
import z.p3;
import z.s2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003\u000e<\u0017B'\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000e\u001a\u00020\u000b*\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\b\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R+\u0010+\u001a\u00020#2\u0006\u0010$\u001a\u00020#8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R,\u00101\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0-0,8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010.\u001a\u0004\b/\u00100R*\u00108\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010-8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0014\u0010:\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u00109R\u0014\u0010;\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u00109¨\u0006?²\u0006\u000e\u0010>\u001a\u00020=8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "S", "Landroidx/compose/animation/d;", "Lz/h2;", "transition", "Ly1/e;", "contentAlignment", "Lu3/t;", "layoutDirection", "<init>", "(Lz/h2;Ly1/e;Lu3/t;)V", "Ly/i;", "Ly/u;", "sizeTransform", "a", "(Ly/i;Ly/u;)Ly/i;", "contentTransform", "Landroidx/compose/ui/Modifier;", "e", "(Ly/i;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "Lz/h2;", "getTransition$animation", "()Lz/h2;", "b", "Ly1/e;", "h", "()Ly1/e;", "k", "(Ly1/e;)V", "c", "Lu3/t;", "getLayoutDirection$animation", "()Lu3/t;", "l", "(Lu3/t;)V", "Lu3/r;", "<set-?>", "d", "Lk1/o1;", "getMeasuredSize-YbymL2g$animation", "()J", "m", "(J)V", "measuredSize", "Landroidx/collection/t0;", "Lk1/n3;", "Landroidx/collection/t0;", "i", "()Landroidx/collection/t0;", "targetSizeMap", "f", "Lk1/n3;", "getAnimatedSize$animation", "()Lk1/n3;", "j", "(Lk1/n3;)V", "animatedSize", "()Ljava/lang/Object;", "initialState", "targetState", "SizeModifierElement", "", "shouldAnimateSize", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,959:1\n1#2:960\n85#3:961\n117#3,2:962\n85#3:976\n117#3,2:977\n1282#4,6:964\n1282#4,6:970\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl\n*L\n547#1:961\n547#1:962,2\n559#1:976\n559#1:977,2\n559#1:964,6\n572#1:970,6\n*E\n"})
public final class AnimatedContentTransitionScopeImpl<S> implements d<S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h2<S> transition;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private y1.e contentAlignment;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private t layoutDirection;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final o1 measuredSize = k0.d(r.b(r.INSTANCE.a()), null, 2, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final t0<S, n3<r>> targetSizeMap = g1.c();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private n3<r> animatedSize;

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002BE\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004R\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u001b*\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R/\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004R\b\u0012\u0004\u0012\u00028\u00010\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierElement;", "S", "Lw2/z0;", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$b;", "Lz/h2$a;", "Lu3/r;", "Lz/p;", "Lz/h2;", "sizeAnimation", "Lk1/n3;", "Ly/u;", "sizeTransform", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "scope", "<init>", "(Lz/h2$a;Lk1/n3;Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;)V", "p", "()Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$b;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "node", "", "s", "(Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$b;)V", "Landroidx/compose/ui/platform/y1;", "m", "(Landroidx/compose/ui/platform/y1;)V", "e", "Lz/h2$a;", "getSizeAnimation", "()Lz/h2$a;", "f", "Lk1/n3;", "getSizeTransform", "()Lk1/n3;", "g", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "getScope", "()Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class SizeModifierElement<S> extends z0<b<S>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final h2<S>.a<r, p> sizeAnimation;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final n3<u> sizeTransform;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final AnimatedContentTransitionScopeImpl<S> scope;

        /* JADX WARN: Multi-variable type inference failed */
        public SizeModifierElement(h2<S>.a<r, p> aVar, n3<? extends u> n3Var, AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl) {
            this.sizeAnimation = aVar;
            this.sizeTransform = n3Var;
            this.scope = animatedContentTransitionScopeImpl;
        }

        public boolean equals(Object other) {
            if (!(other instanceof SizeModifierElement)) {
                return false;
            }
            SizeModifierElement sizeModifierElement = (SizeModifierElement) other;
            return Intrinsics.areEqual(sizeModifierElement.sizeAnimation, this.sizeAnimation) && Intrinsics.areEqual(sizeModifierElement.sizeTransform, this.sizeTransform);
        }

        public int hashCode() {
            int iHashCode = this.scope.hashCode() * 31;
            h2<S>.a<r, p> aVar = this.sizeAnimation;
            return ((iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31) + this.sizeTransform.hashCode();
        }

        @Override // w2.z0
        public void m(y1 y1Var) {
            y1Var.d("sizeTransform");
            y1Var.getProperties().a("sizeAnimation", this.sizeAnimation);
            y1Var.getProperties().a("sizeTransform", this.sizeTransform);
            y1Var.getProperties().a("scope", this.scope);
        }

        @Override // w2.z0
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b<S> i() {
            return new b<>(this.sizeAnimation, this.sizeTransform, this.scope);
        }

        @Override // w2.z0
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void o(b<S> node) {
            node.R2(this.sizeAnimation);
            node.S2(this.sizeTransform);
            node.Q2(this.scope);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u0007*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR+\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0005¨\u0006\u0011"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$a;", "Lu2/o0;", "", "isTarget", "<init>", "(Z)V", "Lu3/d;", "", "parentData", "e", "(Lu3/d;Ljava/lang/Object;)Ljava/lang/Object;", "<set-?>", "d", "Lk1/o1;", "a", "()Z", "g", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$ChildData\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,959:1\n85#2:960\n117#2,2:961\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$ChildData\n*L\n593#1:960\n593#1:961,2\n*E\n"})
    public static final class a implements o0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final o1 isTarget;

        public a(boolean z6) {
            this.isTarget = k0.d(Boolean.valueOf(z6), null, 2, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean a() {
            return ((Boolean) this.isTarget.getValue()).booleanValue();
        }

        @Override // u2.o0
        public Object e(u3.d dVar, Object obj) {
            return this;
        }

        public final void g(boolean z6) {
            this.isTarget.setValue(Boolean.valueOf(z6));
        }
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002BE\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003R\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u001d\u001a\u00020\u001a*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR:\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003R\b\u0012\u0004\u0012\u00028\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$b;", "S", "Ly/q;", "Lz/h2$a;", "Lu3/r;", "Lz/p;", "Lz/h2;", "sizeAnimation", "Lk1/n3;", "Ly/u;", "sizeTransform", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "scope", "<init>", "(Lz/h2$a;Lk1/n3;Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;)V", "default", "P2", "(J)J", "", "x2", "()V", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "b", "Lz/h2$a;", "getSizeAnimation", "()Lz/h2$a;", "R2", "(Lz/h2$a;)V", "c", "Lk1/n3;", "O2", "()Lk1/n3;", "S2", "(Lk1/n3;)V", "d", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "N2", "()Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "Q2", "(Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;)V", "e", "J", "lastSize", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,959:1\n30#2:960\n30#2:962\n30#2:964\n30#2:966\n80#3:961\n80#3:963\n80#3:965\n80#3:967\n85#3:969\n90#3:971\n54#4:968\n59#4:970\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierNode\n*L\n658#1:960\n661#1:962\n662#1:964\n664#1:966\n658#1:961\n661#1:963\n662#1:965\n664#1:967\n690#1:969\n690#1:971\n690#1:968\n690#1:970\n*E\n"})
    private static final class b<S> extends q {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private h2<S>.a<r, p> sizeAnimation;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private n3<? extends u> sizeTransform;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private AnimatedContentTransitionScopeImpl<S> scope;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private long lastSize = androidx.compose.animation.a.f2598a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
        @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,959:1\n30#2:960\n80#3:961\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$1\n*L\n693#1:960\n693#1:961\n*E\n"})
        static final class a extends Lambda implements Function1<v.a, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b<S> f2580a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ v f2581b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long f2582c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b<S> bVar, v vVar, long j6) {
                super(1);
                this.f2580a = bVar;
                this.f2581b = vVar;
                this.f2582c = j6;
            }

            public final void a(v.a aVar) {
                v.a.N(aVar, this.f2581b, this.f2580a.N2().getContentAlignment().a(r.c((((long) this.f2581b.getWidth()) << 32) | (((long) this.f2581b.getHeight()) & 4294967295L)), this.f2582c, t.Ltr), 0.0f, 2, null);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((v.a) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.animation.AnimatedContentTransitionScopeImpl$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"S", "Lz/h2$b;", "Lz/h0;", "Lu3/r;", "a", "(Lz/h2$b;)Lz/h0;"}, k = 3, mv = {2, 0, 0})
        static final class C0023b extends Lambda implements Function1<h2.b<S>, h0<r>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b<S> f2583a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f2584b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0023b(b<S> bVar, long j6) {
                super(1);
                this.f2583a = bVar;
                this.f2584b = j6;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final h0<r> invoke(h2.b<S> bVar) {
                long packedValue;
                h0<r> h0VarB;
                if (Intrinsics.areEqual(bVar.d(), this.f2583a.N2().d())) {
                    packedValue = this.f2583a.P2(this.f2584b);
                } else {
                    n3<r> n3VarE = this.f2583a.N2().i().e(bVar.d());
                    packedValue = n3VarE != null ? n3VarE.getValue().getPackedValue() : r.INSTANCE.a();
                }
                n3<r> n3VarE2 = this.f2583a.N2().i().e(bVar.c());
                long packedValue2 = n3VarE2 != null ? n3VarE2.getValue().getPackedValue() : r.INSTANCE.a();
                u value = this.f2583a.O2().getValue();
                return (value == null || (h0VarB = value.b(packedValue, packedValue2)) == null) ? z.l.j(0.0f, 400.0f, null, 5, null) : h0VarB;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"S", "it", "Lu3/r;", "a", "(Ljava/lang/Object;)J"}, k = 3, mv = {2, 0, 0})
        static final class c extends Lambda implements Function1<S, r> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b<S> f2585a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f2586b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(b<S> bVar, long j6) {
                super(1);
                this.f2585a = bVar;
                this.f2586b = j6;
            }

            public final long a(S s6) {
                if (Intrinsics.areEqual(s6, this.f2585a.N2().d())) {
                    return this.f2585a.P2(this.f2586b);
                }
                n3<r> n3VarE = this.f2585a.N2().i().e(s6);
                return n3VarE != null ? n3VarE.getValue().getPackedValue() : r.INSTANCE.a();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return r.b(a(obj));
            }
        }

        public b(h2<S>.a<r, p> aVar, n3<? extends u> n3Var, AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl) {
            this.sizeAnimation = aVar;
            this.sizeTransform = n3Var;
            this.scope = animatedContentTransitionScopeImpl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long P2(long j6) {
            return r.e(this.lastSize, androidx.compose.animation.a.f2598a) ? j6 : this.lastSize;
        }

        public final AnimatedContentTransitionScopeImpl<S> N2() {
            return this.scope;
        }

        public final n3<u> O2() {
            return this.sizeTransform;
        }

        public final void Q2(AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl) {
            this.scope = animatedContentTransitionScopeImpl;
        }

        public final void R2(h2<S>.a<r, p> aVar) {
            this.sizeAnimation = aVar;
        }

        public final void S2(n3<? extends u> n3Var) {
            this.sizeTransform = n3Var;
        }

        @Override // w2.e0
        /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
        public e0 mo3measure3p2s80s(androidx.compose.ui.layout.m mVar, c0 c0Var, long j6) {
            long packedValue;
            v vVarN0 = c0Var.n0(j6);
            if (mVar.i1()) {
                packedValue = r.c((((long) vVarN0.getWidth()) << 32) | (((long) vVarN0.getHeight()) & 4294967295L));
            } else if (this.sizeAnimation == null) {
                packedValue = r.c((((long) vVarN0.getWidth()) << 32) | (((long) vVarN0.getHeight()) & 4294967295L));
                this.lastSize = r.c((((long) vVarN0.getWidth()) << 32) | (((long) vVarN0.getHeight()) & 4294967295L));
            } else {
                long jC = r.c((((long) vVarN0.getWidth()) << 32) | (((long) vVarN0.getHeight()) & 4294967295L));
                h2<S>.a<r, p> aVar = this.sizeAnimation;
                Intrinsics.checkNotNull(aVar);
                n3<r> n3VarA = aVar.a(new C0023b(this, jC), new c(this, jC));
                this.scope.j(n3VarA);
                packedValue = n3VarA.getValue().getPackedValue();
                this.lastSize = n3VarA.getValue().getPackedValue();
            }
            return androidx.compose.ui.layout.m.q1(mVar, (int) (packedValue >> 32), (int) (packedValue & 4294967295L), null, new a(this, vVarN0, packedValue), 4, null);
        }

        @Override // androidx.compose.ui.Modifier.c
        public void x2() {
            super.x2();
            this.lastSize = androidx.compose.animation.a.f2598a;
        }
    }

    public AnimatedContentTransitionScopeImpl(h2<S> h2Var, y1.e eVar, t tVar) {
        this.transition = h2Var;
        this.contentAlignment = eVar;
        this.layoutDirection = tVar;
    }

    private static final boolean f(o1<Boolean> o1Var) {
        return o1Var.getValue().booleanValue();
    }

    private static final void g(o1<Boolean> o1Var, boolean z6) {
        o1Var.setValue(Boolean.valueOf(z6));
    }

    @Override // androidx.compose.animation.d
    public p010y.i a(p010y.i iVar, u uVar) {
        iVar.e(uVar);
        return iVar;
    }

    @Override // z.h2.b
    public S c() {
        return this.transition.u().c();
    }

    @Override // z.h2.b
    public S d() {
        return this.transition.u().d();
    }

    public final Modifier e(p010y.i iVar, Composer composer, int i6) {
        Modifier modifier;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(93755870, i6, -1, "androidx.compose.animation.AnimatedContentTransitionScopeImpl.createSizeAnimationModifier (AnimatedContent.kt:557)");
        }
        boolean zChanged = composer.changed(this);
        Object objO = composer.O();
        h2.a aVarR = null;
        if (zChanged || objO == Composer.INSTANCE.a()) {
            objO = k0.d(Boolean.FALSE, null, 2, null);
            composer.I(objO);
        }
        o1 o1Var = (o1) objO;
        n3 n3VarO = d0.o(iVar.getSizeTransform(), composer, 0);
        if (Intrinsics.areEqual(this.transition.p(), this.transition.w())) {
            g(o1Var, false);
        } else if (n3VarO.getValue() != null) {
            g(o1Var, true);
        }
        if (f(o1Var)) {
            composer.v(1353180665);
            aVarR = s2.r(this.transition, p3.T(r.INSTANCE), null, composer, 0, 2);
            boolean zChanged2 = composer.changed(aVarR);
            Object objO2 = composer.O();
            if (zChanged2 || objO2 == Composer.INSTANCE.a()) {
                u uVar = (u) n3VarO.getValue();
                objO2 = (uVar == null || uVar.getClip()) ? c2.e.b(Modifier.INSTANCE) : Modifier.INSTANCE;
                composer.I(objO2);
            }
            modifier = (Modifier) objO2;
            composer.t();
        } else {
            composer.v(1353446707);
            composer.t();
            this.animatedSize = null;
            modifier = Modifier.INSTANCE;
        }
        Modifier modifierThen = modifier.then(new SizeModifierElement(aVarR, n3VarO, this));
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return modifierThen;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public y1.e getContentAlignment() {
        return this.contentAlignment;
    }

    public final t0<S, n3<r>> i() {
        return this.targetSizeMap;
    }

    public final void j(n3<r> n3Var) {
        this.animatedSize = n3Var;
    }

    public void k(y1.e eVar) {
        this.contentAlignment = eVar;
    }

    public final void l(t tVar) {
        this.layoutDirection = tVar;
    }

    public final void m(long j6) {
        this.measuredSize.setValue(r.b(j6));
    }
}
