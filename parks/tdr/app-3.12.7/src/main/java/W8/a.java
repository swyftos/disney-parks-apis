package W8;

import hc.b;
import hc.c;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: EventBus.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\f\u0010\rR0\u0010\u0011\u001a\u001e\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00010\u0001\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00010\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0012"}, d2 = {"LW8/a;", "", "<init>", "()V", "E", "event", "Lza/G;", "b", "(Ljava/lang/Object;)V", "Ljava/lang/Class;", "clazz", "LTb/c;", "a", "(Ljava/lang/Class;)LTb/c;", "Lhc/c;", "kotlin.jvm.PlatformType", "Lhc/c;", "subject", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12775a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final c<Object, Object> subject = new c<>(b.B());

    private a() {
    }

    public final <E> Tb.c<E> a(Class<E> clazz) {
        C4448t.f(clazz, "clazz");
        Tb.c<E> cVar = (Tb.c<E>) subject.r(clazz);
        C4448t.e(cVar, "ofType(...)");
        return cVar;
    }

    public final <E> void b(E event) {
        subject.e(event);
    }
}
