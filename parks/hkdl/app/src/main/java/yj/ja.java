package yj;

import com.contentsquare.android.internal.features.webviewbridge.assets.WebViewAsset;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.ExternalViewsProcessor$processWebView$1$1", f = "ExternalViewsProcessor.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
public final class ja extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ Pair<String, String> k;
    public final /* synthetic */ y9 l;
    public final /* synthetic */ q8 m;
    public final /* synthetic */ Ref.IntRef n;

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.ExternalViewsProcessor$processWebView$1$1$1", f = "ExternalViewsProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public final /* synthetic */ y9 j;
        public final /* synthetic */ Ref.IntRef k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(y9 y9Var, Ref.IntRef intRef, Continuation<? super a> continuation) {
            super(2, continuation);
            this.j = y9Var;
            this.k = intRef;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.j, this.k, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new a(this.j, this.k, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            if (this.j.f.isEmpty()) {
                this.j.a(this.k.element);
            } else {
                this.j.e(this.k.element);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja(Pair<String, String> pair, y9 y9Var, q8 q8Var, Ref.IntRef intRef, Continuation<? super ja> continuation) {
        super(2, continuation);
        this.k = pair;
        this.l = y9Var;
        this.m = q8Var;
        this.n = intRef;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ja(this.k, this.l, this.m, this.n, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.j;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Pair<String, String> pair = this.k;
            String str = (String) pair.component1();
            String str2 = (String) pair.component2();
            if (str != null) {
                o6 o6Var = this.l.b;
                synchronized (o6Var) {
                    try {
                        Intrinsics.checkNotNullParameter(str, "serializationId");
                        Intrinsics.checkNotNullParameter(str2, "dom");
                        o6Var.c.f("Start dom replacement for " + str + " serialization id.");
                        while (o6Var.b < 30) {
                            v2 v2Var = o6Var.a;
                            v2Var.getClass();
                            Intrinsics.checkNotNullParameter(str, "serializationId");
                            Collection<WebViewAsset> collectionValues = v2Var.a.values();
                            Intrinsics.checkNotNullExpressionValue(collectionValues, "cache.values");
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : collectionValues) {
                                if (Intrinsics.areEqual(((WebViewAsset) obj2).g, str)) {
                                    arrayList.add(obj2);
                                }
                            }
                            ArrayList<WebViewAsset> arrayList2 = new ArrayList();
                            for (Object obj3 : arrayList) {
                                if (!StringsKt.endsWith$default(((WebViewAsset) obj3).c, ".css", false, 2, (Object) null)) {
                                    arrayList2.add(obj3);
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                o6Var.c.f("Assets in cache, replacement will start");
                                String strReplace$default = str2;
                                for (WebViewAsset webViewAsset : arrayList2) {
                                    strReplace$default = StringsKt.replace$default(strReplace$default, webViewAsset.b, "cs://resources/" + webViewAsset.e, false, 4, (Object) null);
                                }
                                str2 = strReplace$default;
                                break;
                            }
                            Thread.sleep(500L);
                            o6Var.b++;
                            o6Var.c.f("Assets not in cache for " + str + ", wait and retry");
                        }
                        o6Var.b = 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            try {
                this.m.e = new JSONObject(str2);
                this.m.h = 2;
            } catch (JSONException e) {
                wd.a(this.l.d, "Failed to serialize WebView result callback to JSON", e);
                this.n.element++;
            }
            kotlinx.coroutines.p2 p2VarC = kotlinx.coroutines.g1.c();
            a aVar = new a(this.l, this.n, null);
            this.j = 1;
            if (kotlinx.coroutines.i.g(p2VarC, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
