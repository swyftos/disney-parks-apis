package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.internal.InterfaceC2574d;
import com.google.android.gms.common.api.internal.InterfaceC2581k;
import com.google.android.gms.common.internal.AbstractC2597b;
import com.google.android.gms.common.internal.C2599d;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;
import p292w4.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class a<O extends d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0285a f26363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f26364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f26365c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static abstract class AbstractC0285a<T extends f, O> extends e<T, O> {
        @Deprecated
        public T a(Context context, Looper looper, C2599d c2599d, O o10, com.google.android.gms.common.api.c.a aVar, com.google.android.gms.common.api.c.b bVar) {
            return (T) b(context, looper, c2599d, o10, aVar, bVar);
        }

        public T b(Context context, Looper looper, C2599d c2599d, O o10, InterfaceC2574d interfaceC2574d, InterfaceC2581k interfaceC2581k) {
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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f26366a = new c(null);

        /* JADX INFO: renamed from: com.google.android.gms.common.api.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
        public interface InterfaceC0286a extends d {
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

        void f(AbstractC2597b.c cVar);

        boolean g();

        boolean h();

        Set<Scope> j();

        void k(IAccountAccessor iAccountAccessor, Set<Scope> set);

        void l(AbstractC2597b.e eVar);

        int n();

        com.google.android.gms.common.d[] o();

        String p();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static final class g<C extends f> extends c<C> {
    }

    public <C extends f> a(String str, AbstractC0285a<C, O> abstractC0285a, g<C> gVar) {
        C2608m.m(abstractC0285a, "Cannot construct an Api with a null ClientBuilder");
        C2608m.m(gVar, "Cannot construct an Api with a null ClientKey");
        this.f26365c = str;
        this.f26363a = abstractC0285a;
        this.f26364b = gVar;
    }

    public final AbstractC0285a a() {
        return this.f26363a;
    }

    public final String b() {
        return this.f26365c;
    }
}
