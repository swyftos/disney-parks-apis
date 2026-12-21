package com.contentsquare.android.sdk;

import com.contentsquare.android.internal.features.webviewbridge.assets.WebViewAsset;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class L1 extends Lambda implements Function1<Pair<? extends String, ? extends String>, Unit> {
    public final /* synthetic */ K1 a;
    public final /* synthetic */ G2 b;
    public final /* synthetic */ Ref.IntRef c;
    public final /* synthetic */ Ref.IntRef d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L1(K1 k1, G2 g2, Ref.IntRef intRef, Ref.IntRef intRef2) {
        super(1);
        this.a = k1;
        this.b = g2;
        this.c = intRef;
        this.d = intRef2;
    }

    public final Object invoke(Object obj) {
        Ref.IntRef intRef;
        int i;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "result");
        if (Intrinsics.areEqual(pair, K8.d)) {
            this.d.element--;
            intRef = this.c;
            i = intRef.element + 1;
        } else {
            String str = (String) pair.component1();
            String str2 = (String) pair.component2();
            if (str != null) {
                D8 d8 = this.a.b;
                synchronized (d8) {
                    try {
                        Intrinsics.checkNotNullParameter(str, "serializationId");
                        Intrinsics.checkNotNullParameter(str2, "dom");
                        d8.c.d("Start dom replacement for " + str + " serialization id.");
                        while (d8.b < 10) {
                            K k = d8.a;
                            k.getClass();
                            Intrinsics.checkNotNullParameter(str, "serializationId");
                            Collection<WebViewAsset> collectionValues = k.a.values();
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
                                d8.c.d("Assets in cache, replacement will start");
                                String strReplace$default = str2;
                                for (WebViewAsset webViewAsset : arrayList2) {
                                    strReplace$default = StringsKt.replace$default(strReplace$default, webViewAsset.b, "cs://resources/" + webViewAsset.e, false, 4, (Object) null);
                                }
                                str2 = strReplace$default;
                                break;
                            }
                            Thread.sleep(500L);
                            d8.b++;
                            d8.c.d("Assets not in cache for " + str + ", wait and retry");
                        }
                        d8.b = 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            try {
                this.b.d = new JSONObject(str2);
                this.b.g = 2;
            } catch (JSONException e) {
                Q2.a(this.a.c, "Failed to serialize WebView result callback to JSON", e);
                this.c.element++;
            }
            intRef = this.d;
            i = intRef.element - 1;
        }
        intRef.element = i;
        if (this.d.element == 0) {
            this.a.a(this.c.element);
        }
        return Unit.INSTANCE;
    }
}
