package x0;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import g2.e;
import g2.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p001d0.e2;
import p001d0.f2;
import p001d0.y0;
import t2.PointerInputChange;
import t2.c;
import t2.j0;
import t2.o;
import t2.o0;
import t2.q;
import t2.t0;
import t2.v0;
import t2.z;
import z2.k;
import z2.m;
import z2.x1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0015\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\tR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lx0/a;", "Lz2/m;", "Lz2/x1;", "Lg2/e;", "Lg2/p;", "Lkotlin/Function0;", "", "onHandwritingSlopExceeded", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Lg2/q;", "focusState", "H", "(Lg2/q;)V", "Lt2/o;", "pointerEvent", "Lt2/q;", "pass", "Lx3/r;", "bounds", "d1", "(Lt2/o;Lt2/q;J)V", "t0", "()V", "c", "Lkotlin/jvm/functions/Function0;", "T2", "()Lkotlin/jvm/functions/Function0;", "U2", "", "d", "Z", "focused", "Lt2/v0;", "e", "Lt2/v0;", "suspendingPointerInputModifierNode", "Lz2/h2;", "o0", "()J", "touchBoundsExpansion", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class a extends m implements x1, e, p {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function0<Unit> onHandwritingSlopExceeded;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean focused;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v0 suspendingPointerInputModifierNode = (v0) M2(t0.a(new C0277a()));

    /* JADX INFO: renamed from: x0.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C0277a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: x0.a$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1", f = "StylusHandwriting.kt", i = {0, 1, 1, 1, 2, 2}, l = {116, 144, 182}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "firstDown", "pass", "$this$awaitEachGesture", "firstDown"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1"})
        @SourceDebugExtension({"SMAP\nStylusHandwriting.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingNode$suspendingPointerInputModifierNode$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,226:1\n65#2:227\n65#2:230\n69#2:235\n69#2:238\n60#3:228\n60#3:231\n85#3:234\n70#3:236\n70#3:239\n90#3:242\n22#4:229\n22#4:232\n22#4:237\n22#4:240\n54#5:233\n59#5:241\n118#6:243\n35#6,5:244\n119#6:249\n118#6:250\n35#6,5:251\n119#6:256\n*S KotlinDebug\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingNode$suspendingPointerInputModifierNode$1$1\n*L\n125#1:227\n126#1:230\n127#1:235\n128#1:238\n125#1:228\n126#1:231\n126#1:234\n127#1:236\n128#1:239\n128#1:242\n125#1:229\n126#1:232\n127#1:237\n128#1:240\n126#1:233\n128#1:241\n147#1:243\n147#1:244,5\n147#1:249\n184#1:250\n184#1:251,5\n184#1:256\n*E\n"})
        static final class C0278a extends RestrictedSuspendLambda implements Function2<c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f22662o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            Object f22663p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            int f22664q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private /* synthetic */ Object f22665r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ a f22666s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0278a(a aVar, Continuation<? super C0278a> continuation) {
                super(2, continuation);
                this.f22666s = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0278a c0278a = new C0278a(this.f22666s, continuation);
                c0278a.f22665r = obj;
                return c0278a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0059, code lost:
            
                if (r8 == r1) goto L74;
             */
            /* JADX WARN: Code restructure failed: missing block: B:40:0x00f4, code lost:
            
                if (r9 == r1) goto L74;
             */
            /* JADX WARN: Code restructure failed: missing block: B:73:0x01a6, code lost:
            
                if (r5 == r1) goto L74;
             */
            /* JADX WARN: Code restructure failed: missing block: B:74:0x01a8, code lost:
            
                return r1;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00f4 -> B:42:0x00f8). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x01a6 -> B:75:0x01a9). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                c cVar;
                Object objE;
                c cVar2;
                q qVar;
                PointerInputChange pointerInputChange;
                Object objW1;
                c cVar3;
                PointerInputChange pointerInputChange2;
                c cVar4;
                PointerInputChange pointerInputChange3;
                PointerInputChange pointerInputChange4;
                Object objW2;
                PointerInputChange pointerInputChange5;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f22664q;
                int i7 = 2;
                if (i6 != 0) {
                    if (i6 == 1) {
                        cVar = (c) this.f22665r;
                        ResultKt.throwOnFailure(obj);
                        objE = obj;
                    } else if (i6 == 2) {
                        qVar = (q) this.f22663p;
                        pointerInputChange = (PointerInputChange) this.f22662o;
                        cVar2 = (c) this.f22665r;
                        ResultKt.throwOnFailure(obj);
                        objW1 = obj;
                        o oVar = (o) objW1;
                        List<PointerInputChange> listC = oVar.c();
                        int size = listC.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                cVar3 = cVar2;
                                pointerInputChange2 = null;
                                break;
                            }
                            pointerInputChange2 = listC.get(i8);
                            PointerInputChange pointerInputChange6 = pointerInputChange2;
                            if (!pointerInputChange6.p()) {
                                cVar3 = cVar2;
                                if (z.b(pointerInputChange6.getId(), pointerInputChange.getId()) && pointerInputChange6.getPressed()) {
                                    break;
                                }
                            } else {
                                cVar3 = cVar2;
                            }
                            i8++;
                            cVar2 = cVar3;
                        }
                        PointerInputChange pointerInputChange7 = pointerInputChange2;
                        if (pointerInputChange7 == null || pointerInputChange7.getUptimeMillis() - pointerInputChange.getUptimeMillis() >= cVar3.getViewConfiguration().f() || f2.b(oVar)) {
                            pointerInputChange7 = null;
                        } else {
                            if (h2.e.k(h2.e.p(pointerInputChange7.getPosition(), pointerInputChange.getPosition())) <= cVar3.getViewConfiguration().b()) {
                                cVar2 = cVar3;
                                i7 = 2;
                                this.f22665r = cVar2;
                                this.f22662o = pointerInputChange;
                                this.f22663p = qVar;
                                this.f22664q = i7;
                                objW1 = cVar2.W1(qVar, this);
                            }
                            q qVar2 = q.Initial;
                            this.f22665r = cVar4;
                            this.f22662o = pointerInputChange3;
                            pointerInputChange4 = null;
                            this.f22663p = null;
                            this.f22664q = 3;
                            objW2 = cVar4.W1(qVar2, this);
                        }
                        if (pointerInputChange7 == null) {
                            return Unit.INSTANCE;
                        }
                        if (!this.f22666s.focused) {
                            androidx.compose.ui.focus.m.a(this.f22666s);
                        }
                        this.f22666s.T2().invoke();
                        pointerInputChange7.a();
                        cVar4 = cVar3;
                        pointerInputChange3 = pointerInputChange;
                        q qVar3 = q.Initial;
                        this.f22665r = cVar4;
                        this.f22662o = pointerInputChange3;
                        pointerInputChange4 = null;
                        this.f22663p = null;
                        this.f22664q = 3;
                        objW2 = cVar4.W1(qVar3, this);
                    } else {
                        if (i6 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        pointerInputChange3 = (PointerInputChange) this.f22662o;
                        cVar4 = (c) this.f22665r;
                        ResultKt.throwOnFailure(obj);
                        objW2 = obj;
                        pointerInputChange4 = null;
                    }
                    List<PointerInputChange> listC2 = ((o) objW2).c();
                    int size2 = listC2.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size2) {
                            pointerInputChange5 = pointerInputChange4;
                            break;
                        }
                        pointerInputChange5 = listC2.get(i9);
                        PointerInputChange pointerInputChange8 = pointerInputChange5;
                        if (!pointerInputChange8.p() && z.b(pointerInputChange8.getId(), pointerInputChange3.getId()) && pointerInputChange8.getPressed()) {
                            break;
                        }
                        i9++;
                    }
                    PointerInputChange pointerInputChange9 = pointerInputChange5;
                    if (pointerInputChange9 == null) {
                        return Unit.INSTANCE;
                    }
                    pointerInputChange9.a();
                    q qVar4 = q.Initial;
                    this.f22665r = cVar4;
                    this.f22662o = pointerInputChange3;
                    pointerInputChange4 = null;
                    this.f22663p = null;
                    this.f22664q = 3;
                    objW2 = cVar4.W1(qVar4, this);
                } else {
                    ResultKt.throwOnFailure(obj);
                    cVar = (c) this.f22665r;
                    q qVar5 = q.Initial;
                    this.f22665r = cVar;
                    this.f22664q = 1;
                    objE = e2.e(cVar, true, qVar5, this);
                }
                PointerInputChange pointerInputChange10 = (PointerInputChange) objE;
                int type = pointerInputChange10.getType();
                o0.Companion companion = o0.INSTANCE;
                if (!o0.g(type, companion.c()) && !o0.g(pointerInputChange10.getType(), companion.a())) {
                    return Unit.INSTANCE;
                }
                q qVar6 = (this.f22666s.focused || (Float.intBitsToFloat((int) (pointerInputChange10.getPosition() >> 32)) >= 0.0f && Float.intBitsToFloat((int) (pointerInputChange10.getPosition() >> 32)) < ((float) ((int) (cVar.a() >> 32))) && Float.intBitsToFloat((int) (pointerInputChange10.getPosition() & 4294967295L)) >= 0.0f && Float.intBitsToFloat((int) (pointerInputChange10.getPosition() & 4294967295L)) < ((float) ((int) (cVar.a() & 4294967295L))))) ? q.Initial : q.Main;
                cVar2 = cVar;
                qVar = qVar6;
                pointerInputChange = pointerInputChange10;
                this.f22665r = cVar2;
                this.f22662o = pointerInputChange;
                this.f22663p = qVar;
                this.f22664q = i7;
                objW1 = cVar2.W1(qVar, this);
            }

            public final Object invoke(c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        C0277a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            Object objD = y0.d(j0Var, new C0278a(a.this, null), continuation);
            return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
        }
    }

    public a(@NotNull Function0<Unit> function0) {
        this.onHandwritingSlopExceeded = function0;
    }

    @Override // g2.e
    public void H(@NotNull g2.q focusState) {
        this.focused = focusState.isFocused();
    }

    @NotNull
    public final Function0<Unit> T2() {
        return this.onHandwritingSlopExceeded;
    }

    public final void U2(@NotNull Function0<Unit> function0) {
        this.onHandwritingSlopExceeded = function0;
    }

    @Override // z2.x1
    public void d1(@NotNull o pointerEvent, @NotNull q pass, long bounds) {
        this.suspendingPointerInputModifierNode.d1(pointerEvent, pass, bounds);
    }

    @Override // z2.x1
    public long o0() {
        return androidx.compose.foundation.text.handwriting.a.a().a(k.l(this));
    }

    @Override // z2.x1
    public void t0() {
        this.suspendingPointerInputModifierNode.t0();
    }
}
