package p286vb;

import java.io.IOException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p221qb.D;
import p221qb.w;
import p299wb.g;
import p314y0.e;

/* JADX INFO: compiled from: ConnectInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lvb/a;", "Lqb/w;", "<init>", "()V", "Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class a implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f57645a = new a();

    private a() {
    }

    @Override // p221qb.w
    public D a(w.a chain) throws IOException {
        C4448t.f(chain, "chain");
        g gVar = (g) chain;
        return g.d(gVar, 0, gVar.getCall().v(gVar), null, 0, 0, 0, 61, null).b(gVar.getRequest());
    }
}
