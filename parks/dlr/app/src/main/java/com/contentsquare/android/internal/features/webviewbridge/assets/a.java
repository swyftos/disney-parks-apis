package com.contentsquare.android.internal.features.webviewbridge.assets;

import ak.a9;
import ak.c0;
import ak.ga;
import ak.l3;
import ak.lm;
import ak.m0;
import ak.m9;
import ak.pg;
import ak.s5;
import ak.v2;
import cj.c;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.android.internal.features.srm.SrmKeysCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@SourceDebugExtension({"SMAP\nWebViewAssetsProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewAssetsProcessor.kt\ncom/contentsquare/android/internal/features/webviewbridge/assets/WebViewAssetsProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n1855#2,2:135\n1855#2,2:137\n1855#2,2:139\n1549#2:141\n1620#2,3:142\n819#2:145\n847#2,2:146\n*S KotlinDebug\n*F\n+ 1 WebViewAssetsProcessor.kt\ncom/contentsquare/android/internal/features/webviewbridge/assets/WebViewAssetsProcessor\n*L\n69#1:135,2\n73#1:137,2\n75#1:139,2\n108#1:141\n108#1:142,3\n120#1:145\n120#1:146,2\n*E\n"})
public final class a {

    @NotNull
    public static final c d = new c("WebViewAssetsProcessor");

    @NotNull
    public final v2 a;

    @NotNull
    public final m0 b;

    @NotNull
    public final m9 c;

    public a(@NotNull v2 v2Var, @NotNull m0 m0Var, @NotNull m9 m9Var) {
        Intrinsics.checkNotNullParameter(v2Var, "webViewAssetsCache");
        Intrinsics.checkNotNullParameter(m0Var, "staticResourceManager");
        Intrinsics.checkNotNullParameter(m9Var, "cssProcessor");
        this.a = v2Var;
        this.b = m0Var;
        this.c = m9Var;
    }

    public static void b(ArrayList arrayList) {
        pg.k.getClass();
        pg pgVar = pg.l;
        if (pgVar == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((WebViewAsset) obj).e != null) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty()) {
            l3 l3Var = new l3(arrayList2);
            Intrinsics.checkNotNullParameter(l3Var, "event");
            s5 s5Var = pgVar.e;
            Intrinsics.checkNotNullParameter(l3Var, "newEvent");
            a9 a9Var = s5Var.a;
            synchronized (a9Var) {
                Intrinsics.checkNotNullParameter(l3Var, "event");
                a9Var.a.add(l3Var);
            }
        }
        d.f("Sent " + arrayList2.size() + " asset hash events to SR");
    }

    public final void a(WebViewAsset webViewAsset) {
        JsonConfig.StaticResourceManager staticResourceManager;
        JsonConfig.ProjectConfiguration projectConfigurationB = this.b.e.b();
        if (!((projectConfigurationB == null || (staticResourceManager = projectConfigurationB.getStaticResourceManager()) == null) ? false : staticResourceManager.getEnabled())) {
            d.f("Static Resource Manager feature disabled");
            return;
        }
        String str = webViewAsset.e;
        WebViewAssetContent webViewAssetContent = webViewAsset.d;
        byte[] bArr = webViewAssetContent != null ? webViewAssetContent.c : null;
        String str2 = webViewAssetContent != null ? webViewAssetContent.a : null;
        if (str == null || bArr == null || str2 == null) {
            d.f("Asset " + webViewAsset.a + " not sent to SRM: hash, payload or mimeType are null");
            return;
        }
        m0 m0Var = this.b;
        synchronized (m0Var) {
            try {
                Intrinsics.checkNotNullParameter(str, "key");
                Intrinsics.checkNotNullParameter(bArr, "data");
                Intrinsics.checkNotNullParameter(str2, "mimeType");
                SrmKeysCache srmKeysCache = m0Var.b;
                srmKeysCache.getClass();
                Intrinsics.checkNotNullParameter(str, "element");
                LinkedHashSet linkedHashSet = srmKeysCache.d;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(linkedHashSet, 10));
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((SrmKeysCache.Key) it.next()).a);
                }
                if (!arrayList.contains(str)) {
                    m0Var.i.add(new lm(str, bArr, str2));
                    if (m0Var.i.size() >= m0Var.d) {
                        m0Var.f.f("Max bucket size reached");
                        JsonConfig.ProjectConfiguration projectConfigurationB2 = m0Var.e.b();
                        if (projectConfigurationB2 != null) {
                            i.d(m0Var.h, (CoroutineContext) null, (r0) null, new c0(m0Var, CollectionsKt.toList(m0Var.i), projectConfigurationB2.getCsProjectId(), null), 3, (Object) null);
                            m0Var.i.clear();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        webViewAsset.d = null;
        v2 v2Var = this.a;
        String str3 = webViewAsset.a;
        v2Var.getClass();
        Intrinsics.checkNotNullParameter(str3, "assetId");
        if (!v2Var.a.containsKey(str3)) {
            v2 v2Var2 = this.a;
            v2Var2.getClass();
            Intrinsics.checkNotNullParameter(webViewAsset, "asset");
            v2Var2.a.put(webViewAsset.a, webViewAsset);
        }
        d.f("Asset sent to SRM: " + webViewAsset.a + " => " + webViewAsset.e);
    }

    public final void c(@NotNull List<WebViewAsset> list, @Nullable String str, boolean z) {
        Intrinsics.checkNotNullParameter(list, "assets");
        if (z) {
            for (WebViewAsset webViewAsset : list) {
                webViewAsset.d = null;
                v2 v2Var = this.a;
                String str2 = webViewAsset.a;
                v2Var.getClass();
                Intrinsics.checkNotNullParameter(str2, "assetId");
                if (!v2Var.a.containsKey(str2)) {
                    v2 v2Var2 = this.a;
                    v2Var2.getClass();
                    Intrinsics.checkNotNullParameter(webViewAsset, "asset");
                    v2Var2.a.put(webViewAsset.a, webViewAsset);
                }
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (WebViewAsset webViewAsset2 : list) {
            v2 v2Var3 = this.a;
            String str3 = webViewAsset2.a;
            v2Var3.getClass();
            Intrinsics.checkNotNullParameter(str3, "assetId");
            WebViewAsset webViewAsset3 = v2Var3.a.get(str3);
            if (webViewAsset3 != null) {
                if (webViewAsset3.f == WebViewAsset.a.DATA_CSS && str != null) {
                    webViewAsset3 = null;
                }
                if (webViewAsset3 != null) {
                    webViewAsset2 = webViewAsset3;
                }
            }
            webViewAsset2.g = str;
            int iOrdinal = webViewAsset2.f.ordinal();
            if (iOrdinal == 0) {
                arrayList3.add(webViewAsset2);
            } else if (iOrdinal == 1) {
                arrayList2.add(webViewAsset2);
            } else if (iOrdinal == 2) {
                arrayList.add(webViewAsset2);
            } else if (iOrdinal == 3) {
                d.f("Cannot process unsupported asset " + webViewAsset2.a);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            a((WebViewAsset) it.next());
        }
        if (str != null) {
            Iterator it2 = this.c.a(arrayList3, arrayList2).iterator();
            while (it2.hasNext()) {
                a((WebViewAsset) it2.next());
            }
            return;
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            a((WebViewAsset) it3.next());
        }
        if (!arrayList.isEmpty()) {
            pg.k.getClass();
            pg pgVar = pg.l;
            if (pgVar != null) {
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(((WebViewAsset) it4.next()).a);
                }
                ga gaVar = new ga(arrayList4);
                Intrinsics.checkNotNullParameter(gaVar, "event");
                pgVar.d.a(gaVar);
                d.f("Sent " + arrayList4.size() + " remote asset events to SR");
            }
        }
        b(arrayList2);
        b(arrayList3);
    }
}
