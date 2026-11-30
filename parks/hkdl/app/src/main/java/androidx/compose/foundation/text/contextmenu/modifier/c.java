package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.runtime.d0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import e2.g;
import e2.k;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import p008k1.o1;
import q2.j0;
import q2.t0;
import r0.TextContextMenuData;
import u2.r;
import v0.i;
import v0.j;
import w2.h;
import w2.m;
import w2.v;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u0000 \u001d2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0014\u001eB'\u0012\u001e\u0010\b\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u000f\u001a\u00020\u00062\u001e\u0010\b\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R.\u0010\b\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R/\u0010\u001c\u001a\u0004\u0018\u00010\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u0013¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/c;", "Lw2/m;", "Lw2/h;", "Lw2/v;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "onPreShowContextMenu", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Le2/e;", "localClickOffset", "X2", "(J)V", "Y2", "Lu2/r;", "coordinates", "x", "(Lu2/r;)V", "c", "Lkotlin/jvm/functions/Function1;", "<set-?>", "d", "Lk1/o1;", "V2", "()Lu2/r;", "W2", "localCoordinates", "e", "b", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextContextMenuGesturesModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextContextMenuGesturesModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuGestureNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,124:1\n85#2:125\n117#2,2:126\n*S KotlinDebug\n*F\n+ 1 TextContextMenuGesturesModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuGestureNode\n*L\n88#1:125\n88#1:126,2\n*E\n"})
final class c extends m implements h, v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C0046c f4183e = new C0046c(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Function1<? super Continuation<? super Unit>, ? extends Object> onPreShowContextMenu;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final o1 localCoordinates = d0.h(null, d0.j());

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.modifier.c$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        /* synthetic */ class C0045a extends FunctionReferenceImpl implements Function1<e2.e, Unit> {
            C0045a(Object obj) {
                super(1, obj, c.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0);
            }

            public final void a(long j6) {
                ((c) ((CallableReference) this).receiver).X2(j6);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a(((e2.e) obj).getPackedValue());
                return Unit.INSTANCE;
            }
        }

        a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            Object objC = s0.a.c(j0Var, new C0045a(c.this), continuation);
            return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/c$b;", "Lv0/i;", "Le2/e;", "localClickOffset", "<init>", "(Landroidx/compose/foundation/text/contextmenu/modifier/c;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lu2/r;", "destinationCoordinates", "N", "(Lu2/r;)J", "Le2/g;", "O", "(Lu2/r;)Le2/g;", "Lr0/c;", "S", "()Lr0/c;", "a", "J", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextContextMenuGesturesModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextContextMenuGesturesModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuGestureNode$ClickTextContextMenuDataProvider\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,124:1\n72#2,5:125\n*S KotlinDebug\n*F\n+ 1 TextContextMenuGesturesModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuGestureNode$ClickTextContextMenuDataProvider\n*L\n114#1:125,5\n*E\n"})
    private final class b implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final long localClickOffset;

        public /* synthetic */ b(c cVar, long j6, DefaultConstructorMarker defaultConstructorMarker) {
            this(j6);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // v0.i
        public long N(r destinationCoordinates) throws KotlinNothingValueException {
            r rVarV2 = c.this.V2();
            if (rVarV2 != null) {
                return destinationCoordinates.Y(rVarV2, this.localClickOffset);
            }
            f0.e.d("Tried to open context menu before the anchor was placed.");
            throw new KotlinNothingValueException();
        }

        @Override // v0.i
        public g O(r destinationCoordinates) {
            return e2.h.b(N(destinationCoordinates), k.INSTANCE.b());
        }

        @Override // v0.i
        public TextContextMenuData S() {
            return u0.f.c(c.this);
        }

        private b(long j6) {
            this.localClickOffset = j6;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.modifier.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/c$c;", "", "<init>", "()V", "", "MESSAGE", "Ljava/lang/String;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class C0046c {
        public /* synthetic */ C0046c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0046c() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuGestureNode$tryShowContextMenu$1", f = "TextContextMenuGesturesModifier.kt", i = {}, l = {106, 107}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f4189j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ j f4191l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ b f4192m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(j jVar, b bVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f4191l = jVar;
            this.f4192m = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new d(this.f4191l, this.f4192m, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        
            if (r5.a(r1, r4) == r0) goto L17;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4189j;
            if (i6 != 0) {
                if (i6 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            Function1 function1 = c.this.onPreShowContextMenu;
            if (function1 != null) {
                this.f4189j = 1;
                if (function1.invoke(this) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
            j jVar = this.f4191l;
            b bVar = this.f4192m;
            this.f4189j = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public c(Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        this.onPreShowContextMenu = function1;
        M2(t0.a(new a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final r V2() {
        return (r) this.localCoordinates.getValue();
    }

    private final void W2(r rVar) {
        this.localCoordinates.setValue(rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X2(long localClickOffset) {
        j jVar = (j) w2.i.a(this, v0.m.e());
        if (jVar == null) {
            return;
        }
        kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new d(jVar, new b(this, localClickOffset, null), null), 3, (Object) null);
    }

    public final void Y2(Function1<? super Continuation<? super Unit>, ? extends Object> onPreShowContextMenu) {
        this.onPreShowContextMenu = onPreShowContextMenu;
    }

    @Override // w2.v
    public void x(r coordinates) {
        W2(coordinates);
    }
}
