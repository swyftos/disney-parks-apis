package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.http.HttpConnection;
import com.contentsquare.android.core.features.http.HttpResponse;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.core.utils.ThreadExecutor;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class S4 {

    @NotNull
    public final ThreadExecutor a;

    @NotNull
    public final MutableStateFlow<Z4> b;

    @NotNull
    public final PreferencesStore c;

    @NotNull
    public final R4 d;

    @NotNull
    public final HttpConnection e;

    public static final class a {

        @NotNull
        public final Q4 a;

        @NotNull
        public final String b;

        public a(@NotNull Q4 q4, @NotNull String str) {
            Intrinsics.checkNotNullParameter(q4, "screenCapture");
            Intrinsics.checkNotNullParameter(str, "servicePath");
            this.a = q4;
            this.b = str;
        }
    }

    @SourceDebugExtension({"SMAP\nScreenCaptureProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenCaptureProcessor.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/ScreenCaptureProcessor$ScreenRecordProcessorRunnable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
    public final class b implements Callable<Boolean> {

        @NotNull
        public final a a;

        @NotNull
        public final HttpConnection b;

        @NotNull
        public final PreferencesStore c;

        @NotNull
        public final Logger d;
        public final /* synthetic */ S4 e;

        public b(S4 s4, @NotNull a aVar, @NotNull HttpConnection httpConnection, @NotNull PreferencesStore preferencesStore) {
            Intrinsics.checkNotNullParameter(aVar, "processingData");
            Intrinsics.checkNotNullParameter(httpConnection, "httpConnection");
            Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
            this.e = s4;
            this.a = aVar;
            this.b = httpConnection;
            this.c = preferencesStore;
            this.d = new Logger("ScreenRecordProcessorRunnable");
        }

        @Override // java.util.concurrent.Callable
        public final Boolean call() throws JSONException {
            Object obj;
            Throwable th;
            List<G2> list;
            a aVar = this.a;
            U4 u4 = aVar.a.n;
            HttpResponse httpResponsePerformPostWithJson$default = null;
            String str = u4 != null ? u4.b : null;
            if (str == null) {
                str = "";
            }
            boolean z = false;
            boolean z2 = this.c.getBoolean(PreferencesKey.CLIENT_MODE_SCREENGRAPH_OPTIMIZATION_MODE, false);
            R4 r4 = this.e.d;
            Q4 q4 = aVar.a;
            r4.getClass();
            Intrinsics.checkNotNullParameter(q4, "screenCapture");
            q4.a = r4.a.pixelsToDp(q4.a);
            q4.b = r4.a.pixelsToDp(q4.b);
            U4 u5 = q4.n;
            if (u5 != null && (list = u5.d) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    r4.a((G2) it.next());
                }
            }
            Q4 q5 = aVar.a;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(q5.a(z2));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj) && (th = Result.exceptionOrNull-impl(obj)) != null) {
                Logger logger = this.d;
                String message = th.getMessage();
                logger.e(th, message != null ? message : "");
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null) {
                try {
                    HttpConnection httpConnection = this.b;
                    String str2 = aVar.b;
                    String string = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "serializedScreenObject.toString()");
                    httpResponsePerformPostWithJson$default = HttpConnection.performPostWithJson$default(httpConnection, str2, string, null, 4, null);
                } catch (OutOfMemoryError e) {
                    Q2.a(this.d, "Failed to sent the screengraph data to the following service path: " + aVar.b, e);
                    S4 s4 = this.e;
                    Z4.b.f fVar = Z4.b.f.a;
                    s4.getClass();
                    Intrinsics.checkNotNullParameter(fVar, "reason");
                    Intrinsics.checkNotNullParameter(str, "screenName");
                    s4.b.tryEmit(new Z4.a(fVar, str));
                }
                if (httpResponsePerformPostWithJson$default != null) {
                    if (httpResponsePerformPostWithJson$default.success()) {
                        this.e.b.tryEmit(new Z4.h(str));
                        z = true;
                    } else {
                        Throwable exception = httpResponsePerformPostWithJson$default.getException();
                        String str3 = "Failed to sent the screengraph data to the following service path: " + aVar.b;
                        Logger logger2 = this.d;
                        if (exception == null) {
                            logger2.e(str3);
                        } else {
                            Q2.a(logger2, str3, exception);
                        }
                        S4 s5 = this.e;
                        Z4.b.c cVar = Z4.b.c.a;
                        s5.getClass();
                        Intrinsics.checkNotNullParameter(cVar, "reason");
                        Intrinsics.checkNotNullParameter(str, "screenName");
                        s5.b.tryEmit(new Z4.a(cVar, str));
                    }
                }
            } else {
                S4 s6 = this.e;
                Z4.b.e eVar = Z4.b.e.a;
                s6.getClass();
                Intrinsics.checkNotNullParameter(eVar, "reason");
                Intrinsics.checkNotNullParameter(str, "screenName");
                s6.b.tryEmit(new Z4.a(eVar, str));
                this.d.e("Problems serializing the ScreenCapture object");
            }
            return Boolean.valueOf(z);
        }
    }

    public S4(ThreadExecutor threadExecutor, MutableStateFlow mutableStateFlow, PreferencesStore preferencesStore, R4 r4) {
        HttpConnection httpConnection = new HttpConnection();
        Intrinsics.checkNotNullParameter(threadExecutor, "executorService");
        Intrinsics.checkNotNullParameter(mutableStateFlow, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        Intrinsics.checkNotNullParameter(r4, "screenCaptureConverter");
        Intrinsics.checkNotNullParameter(httpConnection, "httpConnection");
        this.a = threadExecutor;
        this.b = mutableStateFlow;
        this.c = preferencesStore;
        this.d = r4;
        this.e = httpConnection;
    }
}
