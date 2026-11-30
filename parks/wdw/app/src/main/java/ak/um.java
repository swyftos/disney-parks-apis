package ak;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class um {

    @NotNull
    public final gj.u a;

    @NotNull
    public final po0.d0<t1> b;

    @NotNull
    public final dj.d c;

    @NotNull
    public final jm d;

    @NotNull
    public final bj.a e;

    public static final class a {

        @NotNull
        public final yl a;

        @NotNull
        public final String b;

        public a(@NotNull yl ylVar, @NotNull String str) {
            Intrinsics.checkNotNullParameter(ylVar, "screenCapture");
            Intrinsics.checkNotNullParameter(str, "servicePath");
            this.a = ylVar;
            this.b = str;
        }
    }

    @Instrumented
    @SourceDebugExtension({"SMAP\nScreenCaptureProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenCaptureProcessor.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/ScreenCaptureProcessor$ScreenRecordProcessorRunnable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
    public final class b implements Callable<Boolean> {

        @NotNull
        public final a a;

        @NotNull
        public final bj.a b;

        @NotNull
        public final dj.d c;

        @NotNull
        public final cj.c d;
        public final /* synthetic */ um e;

        public b(um umVar, @NotNull a aVar, @NotNull bj.a aVar2, @NotNull dj.d dVar) {
            Intrinsics.checkNotNullParameter(aVar, "processingData");
            Intrinsics.checkNotNullParameter(aVar2, "httpConnection");
            Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
            this.e = umVar;
            this.a = aVar;
            this.b = aVar2;
            this.c = dVar;
            this.d = new cj.c("ScreenRecordProcessorRunnable");
        }

        @Override // java.util.concurrent.Callable
        public final Boolean call() throws JSONException {
            Object obj;
            Throwable th2;
            List<q8> list;
            a aVar = this.a;
            g gVar = aVar.a.n;
            bj.d dVarG = null;
            String str = gVar != null ? gVar.b : null;
            String str2 = ResidentOffersDataFactory.EMPTY_STRING;
            String str3 = str == null ? ResidentOffersDataFactory.EMPTY_STRING : str;
            boolean z = false;
            boolean zB = this.c.b(dj.c.CLIENT_MODE_SCREENGRAPH_OPTIMIZATION_MODE, false);
            jm jmVar = this.e.d;
            yl ylVar = aVar.a;
            jmVar.getClass();
            Intrinsics.checkNotNullParameter(ylVar, "screenCapture");
            ylVar.a = jmVar.a.t(ylVar.a);
            ylVar.b = jmVar.a.t(ylVar.b);
            Integer num = ylVar.q;
            if (num != null) {
                ylVar.q = Integer.valueOf(jmVar.a.t(num.intValue()));
            }
            g gVar2 = ylVar.n;
            if (gVar2 != null && (list = gVar2.d) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    jmVar.a((q8) it.next());
                }
            }
            yl ylVar2 = aVar.a;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(ylVar2.a(zB));
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            if (Result.isFailure-impl(obj) && (th2 = Result.exceptionOrNull-impl(obj)) != null) {
                cj.c cVar = this.d;
                String message = th2.getMessage();
                if (message != null) {
                    str2 = message;
                }
                cVar.i(th2, str2);
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null) {
                try {
                    bj.a aVar2 = this.b;
                    String str4 = aVar.b;
                    String string = JSONObjectInstrumentation.toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(string, "serializedScreenObject.toString()");
                    dVarG = bj.a.g(aVar2, str4, string, null, 4, null);
                } catch (OutOfMemoryError e) {
                    wd.a(this.d, "Failed to sent the screengraph data to the following service path: " + aVar.b, e);
                    um umVar = this.e;
                    t1.b.f fVar = t1.b.f.a;
                    Intrinsics.checkNotNullParameter(fVar, "reason");
                    Intrinsics.checkNotNullParameter(str3, "screenName");
                    umVar.b.h(new t1.a(fVar, str3));
                }
                if (dVarG != null) {
                    if (dVarG.p()) {
                        this.e.b.h(new t1.h(str3));
                        z = true;
                    } else {
                        Throwable exception = dVarG.getException();
                        String str5 = "Failed to sent the screengraph data to the following service path: " + aVar.b;
                        if (exception == null) {
                            this.d.h(str5);
                        } else {
                            wd.a(this.d, str5, exception);
                        }
                        um umVar2 = this.e;
                        t1.b.c cVar2 = t1.b.c.a;
                        Intrinsics.checkNotNullParameter(cVar2, "reason");
                        Intrinsics.checkNotNullParameter(str3, "screenName");
                        umVar2.b.h(new t1.a(cVar2, str3));
                    }
                }
            } else {
                um umVar3 = this.e;
                t1.b.e eVar = t1.b.e.a;
                Intrinsics.checkNotNullParameter(eVar, "reason");
                Intrinsics.checkNotNullParameter(str3, "screenName");
                umVar3.b.h(new t1.a(eVar, str3));
                this.d.h("Problems serializing the ScreenCapture object");
            }
            return Boolean.valueOf(z);
        }
    }

    public um(gj.u uVar, po0.d0 d0Var, dj.d dVar, jm jmVar) {
        bj.a aVar = new bj.a();
        Intrinsics.checkNotNullParameter(uVar, "executorService");
        Intrinsics.checkNotNullParameter(d0Var, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(jmVar, "screenCaptureConverter");
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        this.a = uVar;
        this.b = d0Var;
        this.c = dVar;
        this.d = jmVar;
        this.e = aVar;
    }
}
