package L4;

import H6.C0183c;
import H6.C0187g;
import X4.AbstractC0766j;
import android.content.Context;
import com.google.android.gms.common.internal.C0816j;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class M {
    private static final AbstractC0200i i = AbstractC0200i.c("optional-module-barcode", "com.google.android.gms.vision.barcode");
    private final String a;
    private final String b;
    private final F c;
    private final H6.n d;
    private final AbstractC0766j e;
    private final AbstractC0766j f;
    private final String g;
    private final int h;

    public M(Context context, final H6.n nVar, F f, String str) {
        new HashMap();
        new HashMap();
        this.a = context.getPackageName();
        this.b = C0183c.a(context);
        this.d = nVar;
        this.c = f;
        X.a();
        this.g = str;
        this.e = C0187g.a().b(new Callable() { // from class: L4.K
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a();
            }
        });
        C0187g c0187gA = C0187g.a();
        Objects.requireNonNull(nVar);
        this.f = c0187gA.b(new Callable() { // from class: L4.L
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return nVar.a();
            }
        });
        AbstractC0200i abstractC0200i = i;
        this.h = abstractC0200i.containsKey(str) ? DynamiteModule.c(context, (String) abstractC0200i.get(str)) : -1;
    }

    final /* synthetic */ String a() throws Exception {
        return C0816j.a().b(this.g);
    }
}
