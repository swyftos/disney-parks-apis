package androidx.p005lifecycle;

import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p123z0.e;

/* JADX INFO: compiled from: CompositeGeneratedAdaptersObserver.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/lifecycle/CompositeGeneratedAdaptersObserver;", "Landroidx/lifecycle/k;", "", "Landroidx/lifecycle/f;", "generatedAdapters", "<init>", "([Landroidx/lifecycle/f;)V", "Landroidx/lifecycle/m;", "source", "Landroidx/lifecycle/h$a;", "event", "Lza/G;", "h", "(Landroidx/lifecycle/m;Landroidx/lifecycle/h$a;)V", "a", "[Landroidx/lifecycle/f;", "lifecycle-common"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class CompositeGeneratedAdaptersObserver implements InterfaceC0865k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC0860f[] generatedAdapters;

    public CompositeGeneratedAdaptersObserver(InterfaceC0860f[] interfaceC0860fArr) {
        t.f(interfaceC0860fArr, "generatedAdapters");
        this.generatedAdapters = interfaceC0860fArr;
    }

    @Override // androidx.p005lifecycle.InterfaceC0865k
    public void h(InterfaceC0867m source, AbstractC0862h.a event) {
        t.f(source, "source");
        t.f(event, "event");
        s sVar = new s();
        for (InterfaceC0860f interfaceC0860f : this.generatedAdapters) {
            interfaceC0860f.a(source, event, false, sVar);
        }
        for (InterfaceC0860f interfaceC0860f2 : this.generatedAdapters) {
            interfaceC0860f2.a(source, event, true, sVar);
        }
    }
}
