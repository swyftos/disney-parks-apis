package K4;

import D6.C0763c;
import D6.C0767g;
import W4.AbstractC2002j;
import android.content.Context;
import com.google.android.gms.common.internal.C2605j;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class M {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AbstractC0950i f4510i = AbstractC0950i.c("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F f4513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final D6.n f4514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC2002j f4515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC2002j f4516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f4517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f4518h;

    public M(Context context, final D6.n nVar, F f10, String str) {
        new HashMap();
        new HashMap();
        this.f4511a = context.getPackageName();
        this.f4512b = C0763c.a(context);
        this.f4514d = nVar;
        this.f4513c = f10;
        X.a();
        this.f4517g = str;
        this.f4515e = C0767g.a().b(new Callable() { // from class: K4.K
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f4508a.a();
            }
        });
        C0767g c0767gA = C0767g.a();
        Objects.requireNonNull(nVar);
        this.f4516f = c0767gA.b(new Callable() { // from class: K4.L
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return nVar.a();
            }
        });
        AbstractC0950i abstractC0950i = f4510i;
        this.f4518h = abstractC0950i.containsKey(str) ? DynamiteModule.c(context, (String) abstractC0950i.get(str)) : -1;
    }

    final /* synthetic */ String a() throws Exception {
        return C2605j.a().b(this.f4517g);
    }
}
