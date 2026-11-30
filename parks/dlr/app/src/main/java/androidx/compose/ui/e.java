package androidx.compose.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z2.f1;
import z2.j;
import z2.k;
import z2.m1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\bg\u0018\u0000 \u00112\u00020\u0001:\u0003\u0012\u0013\u0011J7\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0004¢\u0006\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/e;", "", "R", "initial", "Lkotlin/Function2;", "Landroidx/compose/ui/e$b;", "operation", "foldIn", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "predicate", "all", "(Lkotlin/jvm/functions/Function1;)Z", "other", "then", "(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;", "a", "b", "c", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f4954d;

    /* JADX INFO: renamed from: androidx.compose.ui.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00028\u00002\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0001H\u0096\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/e$a;", "Landroidx/compose/ui/e;", "<init>", "()V", "R", "initial", "Lkotlin/Function2;", "Landroidx/compose/ui/e$b;", "operation", "foldIn", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "predicate", "all", "(Lkotlin/jvm/functions/Function1;)Z", "other", "then", "(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;", "", "toString", "()Ljava/lang/String;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final /* synthetic */ Companion f4954d = new Companion();

        private Companion() {
        }

        @Override // androidx.compose.ui.e
        public boolean all(@NotNull Function1<? super b, Boolean> predicate) {
            return true;
        }

        @Override // androidx.compose.ui.e
        public <R> R foldIn(R initial, @NotNull Function2<? super R, ? super b, ? extends R> operation) {
            return initial;
        }

        @Override // androidx.compose.ui.e
        @NotNull
        public e then(@NotNull e other) {
            return other;
        }

        @NotNull
        public String toString() {
            return "Modifier";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J7\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0007J#\u0010\f\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000e\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/e$b;", "Landroidx/compose/ui/e;", "R", "initial", "Lkotlin/Function2;", "operation", "foldIn", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "foldOut", "Lkotlin/Function1;", "", "predicate", "any", "(Lkotlin/jvm/functions/Function1;)Z", "all", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b extends e {
        @Override // androidx.compose.ui.e
        default boolean all(@NotNull Function1<? super b, Boolean> predicate) {
            return ((Boolean) predicate.invoke(this)).booleanValue();
        }

        default boolean any(@NotNull Function1<? super b, Boolean> predicate) {
            return ((Boolean) predicate.invoke(this)).booleanValue();
        }

        @Override // androidx.compose.ui.e
        default <R> R foldIn(R initial, @NotNull Function2<? super R, ? super b, ? extends R> operation) {
            return (R) operation.invoke(initial, this);
        }

        default <R> R foldOut(R initial, @NotNull Function2<? super b, ? super R, ? extends R> operation) {
            return (R) operation.invoke(this, initial);
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0019\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u001b\u0010\u0013\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\u0016\u0010\u0017R*\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00008\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010(\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R$\u0010+\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001a\u001a\u0004\b,\u0010\u001c\"\u0004\b-\u0010\u0017R$\u0010.\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001a\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010\u0017R$\u00102\u001a\u0004\u0018\u0001018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0005\u00108\u001a\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010B\u001a\u00020;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bB\u0010=\u001a\u0004\bC\u0010?\"\u0004\bD\u0010AR\u0016\u0010E\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010=R\u0016\u0010F\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010=R*\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010\u0014R$\u0010L\u001a\u00020;2\u0006\u0010\u0018\u001a\u00020;8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bL\u0010=\u001a\u0004\bM\u0010?R\u0011\u0010P\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\bN\u0010OR\u001a\u0010S\u001a\u00020;8VX\u0096\u0004¢\u0006\f\u0012\u0004\bR\u0010\u0003\u001a\u0004\bQ\u0010?¨\u0006T"}, d2 = {"Landroidx/compose/ui/e$c;", "Lz2/j;", "<init>", "()V", "Lz2/f1;", "coordinator", "", "L2", "(Lz2/f1;)V", "t2", "z2", "A2", "u2", "y2", "v2", "w2", "x2", "Lkotlin/Function0;", "effect", "K2", "(Lkotlin/jvm/functions/Function0;)V", "owner", "C2", "(Landroidx/compose/ui/e$c;)V", "value", "node", "Landroidx/compose/ui/e$c;", "getNode", "()Landroidx/compose/ui/e$c;", "getNode$annotations", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "", "kindSet", "I", "n2", "()I", "G2", "(I)V", "aggregateChildKindSet", "i2", "B2", "parent", "p2", "I2", "child", "j2", "D2", "Lz2/m1;", "ownerScope", "Lz2/m1;", "o2", "()Lz2/m1;", "H2", "(Lz2/m1;)V", "Lz2/f1;", "k2", "()Lz2/f1;", "", "insertedNodeAwaitingAttachForInvalidation", "Z", "m2", "()Z", "F2", "(Z)V", "updatedNodeAwaitingAttachForInvalidation", "r2", "J2", "onAttachRunExpected", "onDetachRunExpected", "detachedListener", "Lkotlin/jvm/functions/Function0;", "getDetachedListener$ui_release", "()Lkotlin/jvm/functions/Function0;", "E2", "isAttached", "s2", "l2", "()Lkotlinx/coroutines/p0;", "coroutineScope", "q2", "getShouldAutoInvalidate$annotations", "shouldAutoInvalidate", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,416:1\n1#2:417\n57#3,4:418\n57#3,4:422\n57#3,4:426\n57#3,4:430\n57#3,4:434\n57#3,4:438\n57#3,4:442\n57#3,4:446\n57#3,4:450\n57#3,4:454\n57#3,4:458\n*S KotlinDebug\n*F\n+ 1 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n*L\n250#1:418,4\n251#1:422,4\n259#1:426,4\n262#1:430,4\n271#1:434,4\n272#1:438,4\n275#1:442,4\n285#1:446,4\n286#1:450,4\n289#1:454,4\n301#1:458,4\n*E\n"})
    public static abstract class c implements j {
        public static final int $stable = 8;

        @Nullable
        private c child;

        @Nullable
        private f1 coordinator;

        @Nullable
        private Function0<Unit> detachedListener;
        private boolean insertedNodeAwaitingAttachForInvalidation;
        private boolean isAttached;
        private int kindSet;
        private boolean onAttachRunExpected;
        private boolean onDetachRunExpected;

        @Nullable
        private m1 ownerScope;

        @Nullable
        private c parent;

        @Nullable
        private p0 scope;
        private boolean updatedNodeAwaitingAttachForInvalidation;

        @NotNull
        private c node = this;
        private int aggregateChildKindSet = -1;

        public void A2() {
            if (!this.isAttached) {
                w2.a.b("node detached multiple times");
            }
            if (!(this.coordinator != null)) {
                w2.a.b("detach invoked on a node without a coordinator");
            }
            if (!this.onDetachRunExpected) {
                w2.a.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            }
            this.onDetachRunExpected = false;
            Function0<Unit> function0 = this.detachedListener;
            if (function0 != null) {
                function0.invoke();
            }
            w2();
        }

        public final void B2(int i6) {
            this.aggregateChildKindSet = i6;
        }

        public void C2(@NotNull c owner) {
            this.node = owner;
        }

        public final void D2(@Nullable c cVar) {
            this.child = cVar;
        }

        public final void E2(@Nullable Function0<Unit> function0) {
            this.detachedListener = function0;
        }

        public final void F2(boolean z5) {
            this.insertedNodeAwaitingAttachForInvalidation = z5;
        }

        public final void G2(int i6) {
            this.kindSet = i6;
        }

        public final void H2(@Nullable m1 m1Var) {
            this.ownerScope = m1Var;
        }

        public final void I2(@Nullable c cVar) {
            this.parent = cVar;
        }

        public final void J2(boolean z5) {
            this.updatedNodeAwaitingAttachForInvalidation = z5;
        }

        public final void K2(@NotNull Function0<Unit> effect) {
            k.q(this).H(effect);
        }

        public void L2(@Nullable f1 coordinator) {
            this.coordinator = coordinator;
        }

        @Override // z2.j
        @NotNull
        public final c getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: i2, reason: from getter */
        public final int getAggregateChildKindSet() {
            return this.aggregateChildKindSet;
        }

        @Nullable
        /* JADX INFO: renamed from: j2, reason: from getter */
        public final c getChild() {
            return this.child;
        }

        @Nullable
        /* JADX INFO: renamed from: k2, reason: from getter */
        public final f1 getCoordinator() {
            return this.coordinator;
        }

        @NotNull
        public final p0 l2() {
            p0 p0Var = this.scope;
            if (p0Var != null) {
                return p0Var;
            }
            p0 p0VarA = q0.a(k.q(this).getCoroutineContext().plus(i2.a(k.q(this).getCoroutineContext().get(f2.f0))));
            this.scope = p0VarA;
            return p0VarA;
        }

        /* JADX INFO: renamed from: m2, reason: from getter */
        public final boolean getInsertedNodeAwaitingAttachForInvalidation() {
            return this.insertedNodeAwaitingAttachForInvalidation;
        }

        /* JADX INFO: renamed from: n2, reason: from getter */
        public final int getKindSet() {
            return this.kindSet;
        }

        @Nullable
        /* JADX INFO: renamed from: o2, reason: from getter */
        public final m1 getOwnerScope() {
            return this.ownerScope;
        }

        @Nullable
        /* JADX INFO: renamed from: p2, reason: from getter */
        public final c getParent() {
            return this.parent;
        }

        public boolean q2() {
            return true;
        }

        /* JADX INFO: renamed from: r2, reason: from getter */
        public final boolean getUpdatedNodeAwaitingAttachForInvalidation() {
            return this.updatedNodeAwaitingAttachForInvalidation;
        }

        /* JADX INFO: renamed from: s2, reason: from getter */
        public final boolean getIsAttached() {
            return this.isAttached;
        }

        public void t2() {
            if (this.isAttached) {
                w2.a.b("node attached multiple times");
            }
            if (!(this.coordinator != null)) {
                w2.a.b("attach invoked on a node without a coordinator");
            }
            this.isAttached = true;
            this.onAttachRunExpected = true;
        }

        public void u2() {
            if (!this.isAttached) {
                w2.a.b("Cannot detach a node that is not attached");
            }
            if (this.onAttachRunExpected) {
                w2.a.b("Must run runAttachLifecycle() before markAsDetached()");
            }
            if (this.onDetachRunExpected) {
                w2.a.b("Must run runDetachLifecycle() before markAsDetached()");
            }
            this.isAttached = false;
            p0 p0Var = this.scope;
            if (p0Var != null) {
                q0.d(p0Var, new b2.j());
                this.scope = null;
            }
        }

        public void v2() {
        }

        public void w2() {
        }

        public void x2() {
        }

        public void y2() {
            if (!this.isAttached) {
                w2.a.b("reset() called on an unattached node");
            }
            x2();
        }

        public void z2() {
            if (!this.isAttached) {
                w2.a.b("Must run markAsAttached() prior to runAttachLifecycle");
            }
            if (!this.onAttachRunExpected) {
                w2.a.b("Must run runAttachLifecycle() only once after markAsAttached()");
            }
            this.onAttachRunExpected = false;
            v2();
            this.onDetachRunExpected = true;
        }
    }

    boolean all(@NotNull Function1<? super b, Boolean> predicate);

    <R> R foldIn(R initial, @NotNull Function2<? super R, ? super b, ? extends R> operation);

    @NotNull
    default e then(@NotNull e other) {
        return other == INSTANCE ? this : new a(this, other);
    }
}
