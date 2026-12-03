package retrofit2;

import Ca.e;
import Xa.C0525a0;
import Xa.C0550n;
import Xa.InterfaceC0546l;
import java.lang.reflect.Method;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.KotlinNullPointerException;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.d;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.coroutines.jvm.internal.h;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.r;
import p079za.s;

/* JADX INFO: compiled from: KotlinExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u001c\u0010\u0002\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0000*\u00020\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0000*\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005H\u0087@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a)\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0007\u001a\u001b\u0010\u000e\u001a\u00020\r*\u00060\u000bj\u0002`\fH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"T", "Lretrofit2/Retrofit;", "create", "(Lretrofit2/Retrofit;)Ljava/lang/Object;", "", "Lretrofit2/Call;", "await", "(Lretrofit2/Call;LCa/e;)Ljava/lang/Object;", "awaitNullable", "Lretrofit2/Response;", "awaitResponse", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "suspendAndThrow", "(Ljava/lang/Exception;LCa/e;)Ljava/lang/Object;", "retrofit"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 4, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
public final class KotlinExtensions {

    /* JADX INFO: renamed from: retrofit2.KotlinExtensions$suspendAndThrow$1, reason: invalid class name */
    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @f(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", l = {113}, m = "suspendAndThrow")
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00060\u0000j\u0002`\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0080@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ljava/lang/Exception;", "Lkotlin/Exception;", "LCa/e;", "", "continuation", "", "suspendAndThrow", "(Ljava/lang/Exception;LCa/e;)Ljava/lang/Object;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 4, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class AnonymousClass1 extends d {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(e eVar) {
            super(eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KotlinExtensions.suspendAndThrow(null, this);
        }
    }

    public static final <T> Object await(Call<T> call, e<? super T> eVar) {
        final C0550n c0550n = new C0550n(Da.b.c(eVar), 1);
        c0550n.g(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$2$2
            @Override // retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable t) {
                C1346t.g(call2, "call");
                C1346t.g(t, "t");
                InterfaceC0546l interfaceC0546l = c0550n;
                r.Companion companion = r.INSTANCE;
                interfaceC0546l.resumeWith(r.b(s.a(t)));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call2, Response<T> response) {
                C1346t.g(call2, "call");
                C1346t.g(response, "response");
                if (!response.isSuccessful()) {
                    InterfaceC0546l interfaceC0546l = c0550n;
                    HttpException httpException = new HttpException(response);
                    r.Companion companion = r.INSTANCE;
                    interfaceC0546l.resumeWith(r.b(s.a(httpException)));
                    return;
                }
                T tBody = response.body();
                if (tBody != null) {
                    c0550n.resumeWith(r.b(tBody));
                    return;
                }
                Object objI = call2.request().i(Invocation.class);
                if (objI == null) {
                    C1346t.q();
                }
                C1346t.b(objI, "call.request().tag(Invocation::class.java)!!");
                Method method = ((Invocation) objI).method();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Response from ");
                C1346t.b(method, "method");
                Class<?> declaringClass = method.getDeclaringClass();
                C1346t.b(declaringClass, "method.declaringClass");
                sb2.append(declaringClass.getName());
                sb2.append('.');
                sb2.append(method.getName());
                sb2.append(" was null but response body type was declared as non-null");
                KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException(sb2.toString());
                InterfaceC0546l interfaceC0546l2 = c0550n;
                r.Companion companion2 = r.INSTANCE;
                interfaceC0546l2.resumeWith(r.b(s.a(kotlinNullPointerException)));
            }
        });
        Object objY = c0550n.y();
        if (objY == Da.b.f()) {
            h.c(eVar);
        }
        return objY;
    }

    public static final <T> Object awaitNullable(Call<T> call, e<? super T> eVar) {
        final C0550n c0550n = new C0550n(Da.b.c(eVar), 1);
        c0550n.g(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$2(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$4$2
            @Override // retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable t) {
                C1346t.g(call2, "call");
                C1346t.g(t, "t");
                InterfaceC0546l interfaceC0546l = c0550n;
                r.Companion companion = r.INSTANCE;
                interfaceC0546l.resumeWith(r.b(s.a(t)));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call2, Response<T> response) {
                C1346t.g(call2, "call");
                C1346t.g(response, "response");
                if (response.isSuccessful()) {
                    c0550n.resumeWith(r.b(response.body()));
                    return;
                }
                InterfaceC0546l interfaceC0546l = c0550n;
                HttpException httpException = new HttpException(response);
                r.Companion companion = r.INSTANCE;
                interfaceC0546l.resumeWith(r.b(s.a(httpException)));
            }
        });
        Object objY = c0550n.y();
        if (objY == Da.b.f()) {
            h.c(eVar);
        }
        return objY;
    }

    public static final <T> Object awaitResponse(Call<T> call, e<? super Response<T>> eVar) {
        final C0550n c0550n = new C0550n(Da.b.c(eVar), 1);
        c0550n.g(new KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$awaitResponse$2$2
            @Override // retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable t) {
                C1346t.g(call2, "call");
                C1346t.g(t, "t");
                InterfaceC0546l interfaceC0546l = c0550n;
                r.Companion companion = r.INSTANCE;
                interfaceC0546l.resumeWith(r.b(s.a(t)));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call2, Response<T> response) {
                C1346t.g(call2, "call");
                C1346t.g(response, "response");
                c0550n.resumeWith(r.b(response));
            }
        });
        Object objY = c0550n.y();
        if (objY == Da.b.f()) {
            h.c(eVar);
        }
        return objY;
    }

    public static final /* synthetic */ <T> T create(Retrofit create) {
        C1346t.g(create, "$this$create");
        C1346t.k(4, "T");
        return (T) create.create(Object.class);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object suspendAndThrow(final Exception exc, e<?> eVar) {
        final AnonymousClass1 anonymousClass1;
        if (eVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) eVar;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(eVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(eVar);
        }
        Object obj = anonymousClass1.result;
        Object objF = Da.b.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            s.b(obj);
            anonymousClass1.L$0 = exc;
            anonymousClass1.label = 1;
            C0525a0.a().U0(anonymousClass1.getContext(), new Runnable() { // from class: retrofit2.KotlinExtensions$suspendAndThrow$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1
                @Override // java.lang.Runnable
                public final void run() {
                    e eVarC = Da.b.c(anonymousClass1);
                    Exception exc2 = exc;
                    r.Companion companion = r.INSTANCE;
                    eVarC.resumeWith(r.b(s.a(exc2)));
                }
            });
            Object objF2 = Da.b.f();
            if (objF2 == Da.b.f()) {
                h.c(anonymousClass1);
            }
            if (objF2 == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
        }
        return G.a;
    }
}
