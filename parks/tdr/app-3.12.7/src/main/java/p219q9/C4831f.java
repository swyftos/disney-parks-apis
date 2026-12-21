package p219q9;

import Ka.l;
import Ta.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5744t;
import p337za.G;

/* JADX INFO: renamed from: q9.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LoadingErrorExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a!\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aA\u0010\u000e\u001a\u00020\f*\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0000\u0012\u0004\u0012\u00020\f0\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\u0006*\u00020\u0001H\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"", "Lq9/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "j", "(Ljava/util/List;)Ljava/lang/Exception;", "", "h", "(Ljava/util/List;)Ljava/lang/String;", "", "savedKeys", "Lkotlin/Function1;", "Lza/G;", "onNewErrors", "d", "(Ljava/util/List;Ljava/util/Set;LKa/l;)V", "g", "(Lq9/a;)Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C4831f {
    public static final void d(List<IgnoredLoadingError> list, Set<String> savedKeys, l<? super List<IgnoredLoadingError>, G> onNewErrors) {
        C4448t.f(list, "<this>");
        C4448t.f(savedKeys, "savedKeys");
        C4448t.f(onNewErrors, "onNewErrors");
        savedKeys.retainAll(m.S(m.I(m.y(C4423q.Y(list), new l() { // from class: q9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C4831f.e((IgnoredLoadingError) obj));
            }
        }), new l() { // from class: q9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C4831f.f((IgnoredLoadingError) obj);
            }
        })));
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            IgnoredLoadingError ignoredLoadingError = (IgnoredLoadingError) obj;
            if (ignoredLoadingError.getException() != null && savedKeys.add(g(ignoredLoadingError))) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        onNewErrors.invoke(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(IgnoredLoadingError it) {
        C4448t.f(it, "it");
        return it.getException() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(IgnoredLoadingError it) {
        C4448t.f(it, "it");
        return g(it);
    }

    public static final String g(IgnoredLoadingError ignoredLoadingError) {
        C4448t.f(ignoredLoadingError, "<this>");
        String strName = ignoredLoadingError.getType().name();
        Throwable exception = ignoredLoadingError.getException();
        String name = exception != null ? exception.getClass().getName() : null;
        Throwable exception2 = ignoredLoadingError.getException();
        return strName + ":" + name + ":" + (exception2 != null ? exception2.getMessage() : null);
    }

    public static final String h(List<IgnoredLoadingError> list) {
        C4448t.f(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((IgnoredLoadingError) obj).getException() != null) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return "[]";
        }
        return "[\n" + C4423q.v0(arrayList, ",\n", null, null, 0, null, new l() { // from class: q9.e
            @Override // Ka.l
            public final Object invoke(Object obj2) {
                return C4831f.i((IgnoredLoadingError) obj2);
            }
        }, 30, null) + "\n]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence i(IgnoredLoadingError error) {
        C4448t.f(error, "error");
        EnumC4827b type = error.getType();
        Throwable exception = error.getException();
        String simpleName = exception != null ? exception.getClass().getSimpleName() : null;
        Throwable exception2 = error.getException();
        String message = exception2 != null ? exception2.getMessage() : null;
        if (message == null) {
            message = "";
        }
        return "type=" + type + " exception=" + simpleName + ":" + message;
    }

    public static final Exception j(List<IgnoredLoadingError> list) {
        C4448t.f(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Throwable exception = ((IgnoredLoadingError) it.next()).getException();
            Exception exc = exception instanceof Exception ? (Exception) exception : null;
            if (exc != null) {
                arrayList.add(exc);
            }
        }
        return C5744t.a(arrayList);
    }
}
