package k3;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.m3;
import p008k1.n3;
import p008k1.o1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0002*\u00020\u0004H\u0080@¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R+\u0010(\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00061"}, d2 = {"Lk3/g;", "Lk1/n3;", "", "", "Lk3/k;", "fontList", "initialType", "Lk3/w0;", "typefaceRequest", "Lk3/h;", "asyncTypefaceCache", "Lkotlin/Function1;", "Lk3/z0$b;", "", "onCompletion", "Lk3/k0;", "platformFontLoader", "<init>", "(Ljava/util/List;Ljava/lang/Object;Lk3/w0;Lk3/h;Lkotlin/jvm/functions/Function1;Lk3/k0;)V", "q", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "(Lk3/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/util/List;", "b", "Lk3/w0;", "c", "Lk3/h;", "d", "Lkotlin/jvm/functions/Function1;", "e", "Lk3/k0;", "<set-?>", "f", "Lk1/o1;", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "value", "", "g", "Z", "i", "()Z", "setCacheable$ui_text", "(Z)V", "cacheable", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFontListFontFamilyTypefaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncFontListLoader\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,444:1\n85#2:445\n117#2,2:446\n35#3,5:448\n*S KotlinDebug\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncFontListLoader\n*L\n264#1:445\n264#1:446,2\n271#1:448,5\n*E\n"})
public final class g implements n3<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<k> fontList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TypefaceRequest typefaceRequest;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final h asyncTypefaceCache;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Function1<z0.b, Unit> onCompletion;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final k0 platformFontLoader;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final o1 value;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean cacheable = true;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.text.font.AsyncFontListLoader", f = "FontListFontFamilyTypefaceAdapter.kt", i = {0, 0, 0, 1, 1}, l = {281, 295}, m = "load", n = {"$this$fastForEach$iv", "font", "index$iv", "$this$fastForEach$iv", "index$iv"}, s = {"L$0", "L$1", "I$0", "L$0", "I$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f19328j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f19329k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f19330l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f19331m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f19332n;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f19334p;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f19332n = obj;
            this.f19334p |= Integer.MIN_VALUE;
            return g.this.q(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.text.font.AsyncFontListLoader$load$2$typeface$1", f = "FontListFontFamilyTypefaceAdapter.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function1<Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f19335j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k f19337l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(k kVar, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f19337l = kVar;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return g.this.new b(this.f19337l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f19335j;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            g gVar = g.this;
            k kVar = this.f19337l;
            this.f19335j = 1;
            Object objT = gVar.t(kVar, this);
            return objT == coroutine_suspended ? coroutine_suspended : objT;
        }

        public final Object invoke(Continuation<Object> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.text.font.AsyncFontListLoader", f = "FontListFontFamilyTypefaceAdapter.kt", i = {0}, l = {314}, m = "loadWithTimeoutOrNull$ui_text", n = {"$this$loadWithTimeoutOrNull"}, s = {"L$0"})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f19338j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f19339k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f19341m;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f19339k = obj;
            this.f19341m |= Integer.MIN_VALUE;
            return g.this.t(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Object;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.text.font.AsyncFontListLoader$loadWithTimeoutOrNull$2", f = "FontListFontFamilyTypefaceAdapter.kt", i = {}, l = {315}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f19342j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k f19344l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(k kVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f19344l = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g.this.new d(this.f19344l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f19342j;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            k0 k0Var = g.this.platformFontLoader;
            k kVar = this.f19344l;
            this.f19342j = 1;
            Object objB = k0Var.b(kVar, this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<Object> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(List<? extends k> list, Object obj, TypefaceRequest typefaceRequest, h hVar, Function1<? super z0.b, Unit> function1, k0 k0Var) {
        this.fontList = list;
        this.typefaceRequest = typefaceRequest;
        this.asyncTypefaceCache = hVar;
        this.onCompletion = function1;
        this.platformFontLoader = k0Var;
        this.value = androidx.compose.runtime.k0.d(obj, null, 2, null);
    }

    private void setValue(Object obj) {
        this.value.setValue(obj);
    }

    @Override // p008k1.n3
    public Object getValue() {
        return this.value.getValue();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getCacheable() {
        return this.cacheable;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007e A[Catch: all -> 0x00e9, TRY_LEAVE, TryCatch #0 {all -> 0x00e9, blocks: (B:27:0x0067, B:29:0x007e), top: B:48:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a0 A[Catch: all -> 0x0039, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:14:0x0034, B:34:0x00a0, B:37:0x00d4, B:21:0x0050, B:24:0x005a), top: B:50:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d4 A[Catch: all -> 0x0039, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:14:0x0034, B:34:0x00a0, B:37:0x00d4, B:21:0x0050, B:24:0x005a), top: B:50:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x007c -> B:43:0x00ec). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00e2 -> B:40:0x00e5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object q(kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k3.g.q(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(k kVar, Continuation<Object> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i6 = cVar.f19341m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                cVar.f19341m = i6 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f19339k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = cVar.f19341m;
        try {
            if (i7 != 0) {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            d dVar = new d(kVar, null);
            cVar.f19338j = kVar;
            cVar.f19341m = 1;
            Object objE = m3.e(15000L, dVar, cVar);
            return objE == coroutine_suspended ? coroutine_suspended : objE;
        } catch (CancellationException e7) {
            if (!i2.p(cVar.getContext())) {
                throw e7;
            }
            return null;
        } catch (Exception e8) {
            kotlinx.coroutines.m0 m0Var = cVar.getContext().get(kotlinx.coroutines.m0.w0);
            if (m0Var != null) {
                m0Var.handleException(cVar.getContext(), new IllegalStateException("Unable to load font " + kVar, e8));
            }
            return null;
        }
    }
}
