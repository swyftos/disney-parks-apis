package androidx.p005lifecycle;

import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p123z0.e;

/* JADX INFO: compiled from: DefaultLifecycleObserverAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/lifecycle/DefaultLifecycleObserverAdapter;", "Landroidx/lifecycle/k;", "Landroidx/lifecycle/d;", "defaultLifecycleObserver", "lifecycleEventObserver", "<init>", "(Landroidx/lifecycle/d;Landroidx/lifecycle/k;)V", "Landroidx/lifecycle/m;", "source", "Landroidx/lifecycle/h$a;", "event", "Lza/G;", "h", "(Landroidx/lifecycle/m;Landroidx/lifecycle/h$a;)V", "a", "Landroidx/lifecycle/d;", "b", "Landroidx/lifecycle/k;", "lifecycle-common"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class DefaultLifecycleObserverAdapter implements InterfaceC0865k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC0858d defaultLifecycleObserver;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC0865k lifecycleEventObserver;

    /* JADX INFO: compiled from: DefaultLifecycleObserverAdapter.kt */
    @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9648a;

        static {
            int[] iArr = new int[AbstractC0862h.a.values().length];
            try {
                iArr[AbstractC0862h.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC0862h.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC0862h.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC0862h.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC0862h.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AbstractC0862h.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AbstractC0862h.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f9648a = iArr;
        }
    }

    public DefaultLifecycleObserverAdapter(InterfaceC0858d interfaceC0858d, InterfaceC0865k interfaceC0865k) {
        t.f(interfaceC0858d, "defaultLifecycleObserver");
        this.defaultLifecycleObserver = interfaceC0858d;
        this.lifecycleEventObserver = interfaceC0865k;
    }

    @Override // androidx.p005lifecycle.InterfaceC0865k
    public void h(InterfaceC0867m source, AbstractC0862h.a event) {
        t.f(source, "source");
        t.f(event, "event");
        switch (a.f9648a[event.ordinal()]) {
            case 1:
                this.defaultLifecycleObserver.c(source);
                break;
            case 2:
                this.defaultLifecycleObserver.onStart(source);
                break;
            case 3:
                this.defaultLifecycleObserver.onResume(source);
                break;
            case 4:
                this.defaultLifecycleObserver.onPause(source);
                break;
            case 5:
                this.defaultLifecycleObserver.onStop(source);
                break;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                this.defaultLifecycleObserver.onDestroy(source);
                break;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        InterfaceC0865k interfaceC0865k = this.lifecycleEventObserver;
        if (interfaceC0865k != null) {
            interfaceC0865k.h(source, event);
        }
    }
}
