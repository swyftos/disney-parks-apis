package t2;

import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR.\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001b\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u0010\u0010\u001aR \u0010\"\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\u0003\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lt2/k0;", "Lt2/h0;", "<init>", "()V", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "", "d", "Lkotlin/jvm/functions/Function1;", "c", "()Lkotlin/jvm/functions/Function1;", "f", "(Lkotlin/jvm/functions/Function1;)V", "onTouchEvent", "Lt2/r0;", "value", "e", "Lt2/r0;", "getRequestDisallowInterceptTouchEvent", "()Lt2/r0;", "j", "(Lt2/r0;)V", "requestDisallowInterceptTouchEvent", "Z", "a", "()Z", "(Z)V", "disallowIntercept", "Lt2/g0;", "g", "Lt2/g0;", "n", "()Lt2/g0;", "getPointerInputFilter$annotations", "pointerInputFilter", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k0 implements h0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public Function1<? super MotionEvent, Boolean> onTouchEvent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private r0 requestDisallowInterceptTouchEvent;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean disallowIntercept;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final g0 pointerInputFilter = new b();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lt2/k0$a;", "", "<init>", "(Ljava/lang/String;I)V", "Unknown", "Dispatching", "NotDispatching", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private enum a {
        Unknown,
        Dispatching,
        NotDispatching;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0004R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001b¨\u0006\u001d"}, d2 = {"t2/k0$b", "Lt2/g0;", "", "i", "()V", "Lt2/o;", "pointerEvent", "", "shouldConsume", "h", "(Lt2/o;Z)V", "j", "(Lt2/o;)V", "Lt2/q;", "pass", "Lx3/r;", "bounds", "e", "(Lt2/o;Lt2/q;J)V", "d", "Lt2/k0$a;", "b", "Lt2/k0$a;", "state", "c", "Lt2/o;", "lastEventDispatchedToInitialPass", "()Z", "shareWithSiblings", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPointerInteropFilter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerInteropFilter.android.kt\nandroidx/compose/ui/input/pointer/PointerInteropFilter$pointerInputFilter$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,409:1\n88#2:410\n35#2,5:411\n89#2:416\n88#2:417\n35#2,5:418\n89#2:423\n103#2:424\n35#2,5:425\n104#2:430\n35#2,5:431\n88#2:436\n35#2,5:437\n89#2:442\n103#2:443\n35#2,5:444\n104#2:449\n35#2,5:450\n103#2:455\n35#2,5:456\n104#2:461\n35#2,5:462\n35#2,5:467\n*S KotlinDebug\n*F\n+ 1 PointerInteropFilter.android.kt\nandroidx/compose/ui/input/pointer/PointerInteropFilter$pointerInputFilter$1\n*L\n224#1:410\n224#1:411,5\n224#1:416\n228#1:417\n228#1:418,5\n228#1:423\n236#1:424\n236#1:425,5\n236#1:430\n257#1:431,5\n277#1:436\n277#1:437,5\n277#1:442\n289#1:443\n289#1:444,5\n289#1:449\n292#1:450,5\n330#1:455\n330#1:456,5\n330#1:461\n357#1:462,5\n359#1:467,5\n*E\n"})
    public static final class b extends g0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private a state = a.Unknown;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private o lastEventDispatchedToInitialPass;

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/MotionEvent;", "motionEvent", "", "a", "(Landroid/view/MotionEvent;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends Lambda implements Function1<MotionEvent, Unit> {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ k0 f21824p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k0 k0Var) {
                super(1);
                this.f21824p = k0Var;
            }

            public final void a(MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() != 0) {
                    this.f21824p.c().invoke(motionEvent);
                } else {
                    b.this.state = ((Boolean) this.f21824p.c().invoke(motionEvent)).booleanValue() ? a.Dispatching : a.NotDispatching;
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((MotionEvent) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: t2.k0$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/MotionEvent;", "motionEvent", "", "a", "(Landroid/view/MotionEvent;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0267b extends Lambda implements Function1<MotionEvent, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ k0 f21825l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0267b(k0 k0Var) {
                super(1);
                this.f21825l = k0Var;
            }

            public final void a(MotionEvent motionEvent) {
                this.f21825l.c().invoke(motionEvent);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((MotionEvent) obj);
                return Unit.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/MotionEvent;", "motionEvent", "", "a", "(Landroid/view/MotionEvent;)V"}, k = 3, mv = {2, 0, 0})
        static final class c extends Lambda implements Function1<MotionEvent, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ k0 f21826l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(k0 k0Var) {
                super(1);
                this.f21826l = k0Var;
            }

            public final void a(MotionEvent motionEvent) {
                this.f21826l.c().invoke(motionEvent);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((MotionEvent) obj);
                return Unit.INSTANCE;
            }
        }

        b() {
        }

        private final void h(o pointerEvent, boolean shouldConsume) {
            List<PointerInputChange> listC = pointerEvent.c();
            List<PointerInputChange> list = listC;
            int size = list.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                if (listC.get(i7).p()) {
                    j(pointerEvent);
                    return;
                }
            }
            x2.r layoutCoordinates = getLayoutCoordinates();
            if (layoutCoordinates == null) {
                throw new IllegalStateException("layoutCoordinates not set");
            }
            m0.c(pointerEvent, layoutCoordinates.R(h2.e.INSTANCE.c()), new a(k0.this));
            if (this.state == a.Dispatching) {
                if (!b2.h.isPointerInteropFilterDispatchingFixEnabled) {
                    int size2 = list.size();
                    while (i6 < size2) {
                        listC.get(i6).a();
                        i6++;
                    }
                } else if (shouldConsume) {
                    int size3 = list.size();
                    while (i6 < size3) {
                        listC.get(i6).a();
                        i6++;
                    }
                }
                h internalPointerEvent = pointerEvent.getInternalPointerEvent();
                if (internalPointerEvent != null) {
                    internalPointerEvent.e(!k0.this.getDisallowIntercept());
                }
            }
        }

        private final void i() {
            this.state = a.Unknown;
            k0.this.e(false);
            this.lastEventDispatchedToInitialPass = null;
        }

        private final void j(o pointerEvent) {
            if (this.state == a.Dispatching) {
                x2.r layoutCoordinates = getLayoutCoordinates();
                if (layoutCoordinates == null) {
                    throw new IllegalStateException("layoutCoordinates not set");
                }
                m0.b(pointerEvent, layoutCoordinates.R(h2.e.INSTANCE.c()), new c(k0.this));
            }
            this.state = a.NotDispatching;
        }

        @Override // t2.g0
        public boolean c() {
            return true;
        }

        @Override // t2.g0
        public void d() {
            if (this.state == a.Dispatching) {
                m0.a(SystemClock.uptimeMillis(), new C0267b(k0.this));
                i();
            }
        }

        @Override // t2.g0
        public void e(o pointerEvent, q pass, long bounds) {
            boolean z5;
            boolean z6;
            boolean z7;
            List<PointerInputChange> listC = pointerEvent.c();
            List<PointerInputChange> list = listC;
            int size = list.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    z5 = true;
                    break;
                }
                PointerInputChange pointerInputChange = listC.get(i6);
                if (p.b(pointerInputChange) || p.d(pointerInputChange)) {
                    z5 = false;
                    break;
                }
                i6++;
            }
            if (!z5) {
                z6 = false;
                break;
            }
            int size2 = list.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size2) {
                    z6 = true;
                    break;
                } else {
                    if (listC.get(i7).p()) {
                        z6 = false;
                        break;
                    }
                    i7++;
                }
            }
            if (k0.this.getDisallowIntercept()) {
                z7 = true;
                break;
            }
            int size3 = list.size();
            int i8 = 0;
            while (true) {
                if (i8 < size3) {
                    PointerInputChange pointerInputChange2 = listC.get(i8);
                    if (!p.b(pointerInputChange2) && !p.d(pointerInputChange2)) {
                        i8++;
                    }
                } else if (!z6 || !b2.h.isPointerInteropFilterDispatchingFixEnabled) {
                    z7 = false;
                    break;
                }
                z7 = true;
                break;
            }
            if (this.state != a.NotDispatching) {
                if (pass == q.Initial && z7) {
                    this.lastEventDispatchedToInitialPass = pointerEvent;
                    h(pointerEvent, !z5 || k0.this.getDisallowIntercept());
                }
                if (pass == q.Main && z5 && Intrinsics.areEqual(pointerEvent, this.lastEventDispatchedToInitialPass) && k0.this.getDisallowIntercept() && b2.h.isPointerInteropFilterDispatchingFixEnabled) {
                    int size4 = list.size();
                    for (int i9 = 0; i9 < size4; i9++) {
                        listC.get(i9).a();
                    }
                }
                if (!b2.h.isPointerInteropFilterDispatchingFixEnabled ? !(pass != q.Final || z7) : !(pass != q.Final || z7 || Intrinsics.areEqual(pointerEvent, this.lastEventDispatchedToInitialPass))) {
                    h(pointerEvent, true);
                }
            }
            if (pass == q.Final) {
                int size5 = list.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size5) {
                        i();
                        break;
                    } else if (!p.d(listC.get(i10))) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (Intrinsics.areEqual(pointerEvent, this.lastEventDispatchedToInitialPass) && z5 && b2.h.isPointerInteropFilterDispatchingFixEnabled) {
                    int size6 = list.size();
                    for (int i11 = 0; i11 < size6; i11++) {
                        if (listC.get(i11).p()) {
                            if (k0.this.getDisallowIntercept()) {
                                break;
                            }
                            j(pointerEvent);
                            return;
                        }
                    }
                    int size7 = list.size();
                    for (int i12 = 0; i12 < size7; i12++) {
                        listC.get(i12).a();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getDisallowIntercept() {
        return this.disallowIntercept;
    }

    @NotNull
    public final Function1<MotionEvent, Boolean> c() {
        Function1 function1 = this.onTouchEvent;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onTouchEvent");
        return null;
    }

    public final void e(boolean z5) {
        this.disallowIntercept = z5;
    }

    public final void f(@NotNull Function1<? super MotionEvent, Boolean> function1) {
        this.onTouchEvent = function1;
    }

    public final void j(@Nullable r0 r0Var) {
        r0 r0Var2 = this.requestDisallowInterceptTouchEvent;
        if (r0Var2 != null) {
            r0Var2.b(null);
        }
        this.requestDisallowInterceptTouchEvent = r0Var;
        if (r0Var != null) {
            r0Var.b(this);
        }
    }

    @Override // t2.h0
    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public g0 getPointerInputFilter() {
        return this.pointerInputFilter;
    }
}
