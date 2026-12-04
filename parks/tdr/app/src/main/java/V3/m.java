package V3;

import android.content.Context;
import com.disney.id.android.InterfaceC1121f;

/* JADX INFO: compiled from: OneIDModule_ProvideEventQueueFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class m implements f7.d<b4.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o7.b<Context> f4672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o7.b<InterfaceC1121f> f4673c;

    public m(C0718e c0718e, o7.b<Context> bVar, o7.b<InterfaceC1121f> bVar2) {
        this.f4671a = c0718e;
        this.f4672b = bVar;
        this.f4673c = bVar2;
    }

    public static m a(C0718e c0718e, o7.b<Context> bVar, o7.b<InterfaceC1121f> bVar2) {
        return new m(c0718e, bVar, bVar2);
    }

    public static b4.d c(C0718e c0718e, Context context, InterfaceC1121f interfaceC1121f) {
        return (b4.d) f7.g.e(c0718e.h(context, interfaceC1121f));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b4.d get() {
        return c(this.f4671a, (Context) this.f4672b.get(), (InterfaceC1121f) this.f4673c.get());
    }
}
