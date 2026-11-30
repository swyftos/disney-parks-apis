package js;

import androidx.activity.l0;
import com.disney.wdpro.facility.localization.GlueTextDataMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00032\u00060\u0005j\u0002`\u0006By\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012P\b\u0002\u0010\u0015\u001aJ\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0018\u00010\rj\u0004\u0018\u0001`\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J(\u0010\u001e\u001a\u0004\u0018\u00018\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010\u0019R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010+\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000*\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R#\u00101\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001c\u00102\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00064"}, d2 = {"Ljs/v;", "Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", "T", "Lkotlin/properties/ReadOnlyProperty;", "", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Ljs/w;", "repository", "", "docId", "Ljava/lang/Class;", "clazz", "Lkotlin/Function2;", "Lkotlin/Function0;", "", "Lkotlin/ParameterName;", "name", "onForeground", "onBackground", "Lcom/disney/wdpro/configuration/VisibilityRegistrar;", "registrar", "<init>", "(Ljs/w;Ljava/lang/String;Ljava/lang/Class;Lkotlin/jvm/functions/Function2;)V", "A", "()V", "y", "thisRef", "Lkotlin/reflect/KProperty;", "property", "q", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", "close", "Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "attached", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", "Ljava/util/concurrent/atomic/AtomicReference;", "modelRef", "Ljava/util/concurrent/atomic/AtomicReference;", "Ldp/a;", "Ldp/g;", "listener", "Ldp/a;", "live$delegate", "Lkotlin/Lazy;", "l", "()Ldp/g;", "live", "registration", "Ljava/lang/AutoCloseable;", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class v<T extends GlueTextDataMap> implements ReadOnlyProperty<Object, T>, AutoCloseable {
    private final AtomicBoolean attached;
    private final AtomicBoolean closed;
    private final String docId;
    private dp.a<dp.g<T>> listener;

    /* JADX INFO: renamed from: live$delegate, reason: from kotlin metadata */
    private final Lazy live;
    private final AtomicReference<T> modelRef;
    private final AutoCloseable registration;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        a(Object obj) {
            super(0, obj, v.class, "onAppForeground", "onAppForeground()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m276invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m276invoke() {
            ((v) ((CallableReference) this).receiver).A();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
        b(Object obj) {
            super(0, obj, v.class, "onAppBackground", "onAppBackground()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m277invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m277invoke() {
            ((v) ((CallableReference) this).receiver).y();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v(final w wVar, String str, final Class<T> cls, Function2<? super Function0<Unit>, ? super Function0<Unit>, ? extends AutoCloseable> function2) {
        Intrinsics.checkNotNullParameter(str, "docId");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        this.docId = str;
        this.attached = new AtomicBoolean(true);
        this.closed = new AtomicBoolean(false);
        AtomicReference<T> atomicReference = (AtomicReference<T>) new AtomicReference(null);
        this.modelRef = atomicReference;
        this.live = LazyKt.lazy(new Function0() { // from class: js.t
            public final Object invoke() {
                return v.s(wVar, this, cls);
            }
        });
        this.listener = new dp.a() { // from class: js.u
            @Override // dp.a
            public final void a(Object obj) {
                v.f(this.a, (dp.g) obj);
            }
        };
        dp.g<T> gVarL = l();
        atomicReference.set(gVarL != null ? (GlueTextDataMap) CollectionsKt.lastOrNull(gVarL) : null);
        this.registration = function2 != null ? (AutoCloseable) function2.invoke(new a(this), new b(this)) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A() {
        dp.g<T> gVarL;
        if (this.closed.get() || !this.attached.compareAndSet(false, true) || (gVarL = l()) == null) {
            return;
        }
        gVarL.V(this.listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(v vVar, dp.g gVar) {
        AtomicReference<T> atomicReference = vVar.modelRef;
        Intrinsics.checkNotNull(gVar);
        atomicReference.set((T) CollectionsKt.lastOrNull(gVar));
    }

    private final dp.g<T> l() {
        return (dp.g) this.live.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dp.g s(w wVar, v vVar, Class cls) {
        dp.g<T> gVarA;
        if (wVar == null || (gVarA = wVar.a(vVar.docId, cls)) == null) {
            return null;
        }
        gVarA.V(vVar.listener);
        return gVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y() {
        dp.g<T> gVarL;
        if (!this.attached.compareAndSet(true, false) || (gVarL = l()) == null) {
            return;
        }
        gVarL.y(this.listener);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            y();
            AutoCloseable autoCloseable = this.registration;
            if (autoCloseable != null) {
                l0.a(autoCloseable);
            }
        }
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public T getValue(Object thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.modelRef.get();
    }
}
