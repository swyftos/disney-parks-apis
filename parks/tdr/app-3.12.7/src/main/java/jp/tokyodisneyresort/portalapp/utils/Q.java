package jp.tokyodisneyresort.portalapp.utils;

import android.util.Log;
import androidx.p013lifecycle.AbstractC2335h;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: GeneralUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\u001a+\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\t\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\t\u0010\b\u001a>\u0010\r\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0086@¢\u0006\u0004\b\r\u0010\u000e\u001a1\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a9\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0013\"\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a+\u0010\u0018\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0018\u0010\b\u001a\u001b\u0010\u001b\u001a\u00020\u001a2\n\u0010\u0019\u001a\u00060\u0005j\u0002`\u0006H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0019\u001a\u00060\u0005j\u0002`\u0006H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\"\u0011\u0010!\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"", "tag", "Lkotlin/Function0;", "Lza/G;", "runnable", "Ljava/lang/Exception;", "Lkotlin/Exception;", "f", "(Ljava/lang/String;LKa/a;)Ljava/lang/Exception;", "h", "Lkotlin/Function1;", "LCa/e;", "", "c", "(Ljava/lang/String;LKa/l;LCa/e;)Ljava/lang/Object;", "T", "onErrorValue", "g", "(Ljava/lang/String;Ljava/lang/Object;LKa/a;)Ljava/lang/Object;", "", "errorCodes", "Ljp/tokyodisneyresort/portalapp/domain/apis/exceptions/ApiException;", "d", "(Ljava/lang/String;[Ljava/lang/String;LKa/a;)Ljp/tokyodisneyresort/portalapp/domain/apis/exceptions/ApiException;", "e", "exception", "", "i", "(Ljava/lang/Exception;)Z", "b", "(Ljava/lang/String;Ljava/lang/Exception;)V", "a", "()Z", "isForeground", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class Q {

    /* JADX INFO: compiled from: GeneralUtil.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.utils.GeneralUtilKt", f = "GeneralUtil.kt", l = {77}, m = "runSuspendWithExceptionIgnore")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f46845j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f46846k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f46847l;

        a(Ca.e<? super a> eVar) {
            super(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f46846k = obj;
            this.f46847l |= Integer.MIN_VALUE;
            return Q.c(null, null, this);
        }
    }

    public static final boolean a() {
        return androidx.p013lifecycle.x.INSTANCE.a().getLifecycle().getState().b(AbstractC2335h.b.STARTED);
    }

    public static final void b(String tag, Exception exception) {
        C4448t.f(tag, "tag");
        C4448t.f(exception, "exception");
        jc.a.INSTANCE.h(tag).d(exception, exception.getMessage(), new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(String str, Ka.l<? super Ca.e<? super p337za.G>, ? extends Object> lVar, Ca.e<? super Exception> eVar) {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f46847l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f46847l = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f46846k;
        Object objF = Da.b.f();
        int i11 = aVar.f46847l;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p337za.s.b(obj);
                return null;
            }
            p337za.s.b(obj);
            aVar.f46845j = str;
            aVar.f46847l = 1;
            if (lVar.invoke(aVar) == objF) {
                return objF;
            }
            str = null;
            return null;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            b(str, e11);
            return e11;
        }
    }

    public static final ApiException d(String tag, String[] errorCodes, Ka.a<p337za.G> runnable) throws Exception {
        C4448t.f(tag, "tag");
        C4448t.f(errorCodes, "errorCodes");
        C4448t.f(runnable, "runnable");
        try {
            runnable.invoke();
            return null;
        } catch (Exception e10) {
            Log.e(tag, e10.getMessage(), e10);
            if (e10 instanceof ApiException) {
                ApiException apiException = (ApiException) e10;
                if (apiException.c((String[]) Arrays.copyOf(errorCodes, errorCodes.length))) {
                    return apiException;
                }
            }
            throw e10;
        }
    }

    public static final Exception e(String tag, Ka.a<p337za.G> runnable) {
        C4448t.f(tag, "tag");
        C4448t.f(runnable, "runnable");
        try {
            runnable.invoke();
            return null;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            Log.e(tag, e11.getMessage(), e11);
            return e11;
        }
    }

    public static final Exception f(String tag, Ka.a<p337za.G> runnable) {
        C4448t.f(tag, "tag");
        C4448t.f(runnable, "runnable");
        try {
            runnable.invoke();
            return null;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            Log.e(tag, e11.getMessage(), e11);
            return e11;
        }
    }

    public static final <T> T g(String tag, T t10, Ka.a<? extends T> runnable) throws Exception {
        C4448t.f(tag, "tag");
        C4448t.f(runnable, "runnable");
        try {
            return runnable.invoke();
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            if ((e11 instanceof ApiException) && ((ApiException) e11).c("error.invalidRefreshToken", "error.systemMaintenance")) {
                throw e11;
            }
            Log.e(tag, e11.getMessage(), e11);
            return t10;
        }
    }

    public static final Exception h(String tag, Ka.a<p337za.G> runnable) throws Exception {
        C4448t.f(tag, "tag");
        C4448t.f(runnable, "runnable");
        try {
            runnable.invoke();
            return null;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            if (i(e11)) {
                throw e11;
            }
            b(tag, e11);
            return e11;
        }
    }

    public static final boolean i(Exception exception) {
        C4448t.f(exception, "exception");
        if (exception instanceof CancellationException) {
            return true;
        }
        return (exception instanceof ApiException) && ((ApiException) exception).c("error.invalidRefreshToken", "error.systemMaintenance");
    }
}
