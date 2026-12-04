package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.internal.InterfaceC0785d;
import com.google.android.gms.common.api.internal.InterfaceC0792k;
import com.google.android.gms.common.internal.AbstractC0808b;
import com.google.android.gms.common.internal.C0810d;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;
import p070x4.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class a<O extends d> {
    private final AbstractC0051a a;
    private final g b;
    private final String c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static abstract class AbstractC0051a<T extends f, O> extends e<T, O> {
        @Deprecated
        public T a(Context context, Looper looper, C0810d c0810d, O o, com.google.android.gms.common.api.c.a aVar, com.google.android.gms.common.api.c.b bVar) {
            return (T) b(context, looper, c0810d, o, aVar, bVar);
        }

        public T b(Context context, Looper looper, C0810d c0810d, O o, InterfaceC0785d interfaceC0785d, InterfaceC0792k interfaceC0792k) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public interface b {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class c<C extends b> {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public interface d {
        public static final c a = new c(null);

        /* JADX INFO: renamed from: com.google.android.gms.common.api.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
        public interface InterfaceC0052a extends d {
            Account b();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
        public interface b extends d {
            GoogleSignInAccount a();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
        public static final class c implements d {
            private c() {
            }

            /* synthetic */ c(h hVar) {
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static abstract class e<T extends b, O> {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public interface f extends b {
        void a();

        boolean b();

        void c(String str);

        boolean d();

        String e();

        void f(AbstractC0808b.c cVar);

        boolean g();

        boolean h();

        Set<Scope> j();

        void k(IAccountAccessor iAccountAccessor, Set<Scope> set);

        void l(AbstractC0808b.e eVar);

        int n();

        com.google.android.gms.common.d[] o();

        String p();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static final class g<C extends f> extends c<C> {
    }

    public <C extends f> a(String str, AbstractC0051a<C, O> abstractC0051a, g<C> gVar) {
        C0819m.m(abstractC0051a, "Cannot construct an Api with a null ClientBuilder");
        C0819m.m(gVar, "Cannot construct an Api with a null ClientKey");
        this.c = str;
        this.a = abstractC0051a;
        this.b = gVar;
    }

    public final AbstractC0051a a() {
        return this.a;
    }

    public final String b() {
        return this.c;
    }
}
