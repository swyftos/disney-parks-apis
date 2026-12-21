package com.contentsquare.android.internal.features.webviewbridge.assets;

import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.internal.features.srm.SrmKeysCache;
import com.contentsquare.android.sdk.C5;
import com.contentsquare.android.sdk.G6;
import com.contentsquare.android.sdk.K;
import com.contentsquare.android.sdk.L;
import com.contentsquare.android.sdk.L6;
import com.contentsquare.android.sdk.M6;
import com.contentsquare.android.sdk.M8;
import com.contentsquare.android.sdk.P0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nWebViewAssetsProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewAssetsProcessor.kt\ncom/contentsquare/android/internal/features/webviewbridge/assets/WebViewAssetsProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n1855#2,2:135\n1855#2,2:137\n1855#2,2:139\n1549#2:141\n1620#2,3:142\n819#2:145\n847#2,2:146\n*S KotlinDebug\n*F\n+ 1 WebViewAssetsProcessor.kt\ncom/contentsquare/android/internal/features/webviewbridge/assets/WebViewAssetsProcessor\n*L\n69#1:135,2\n73#1:137,2\n75#1:139,2\n108#1:141\n108#1:142,3\n120#1:145\n120#1:146,2\n*E\n"})
public final class a {

    @NotNull
    public static final Logger d = new Logger("WebViewAssetsProcessor");

    @NotNull
    public final K a;

    @NotNull
    public final M6 b;

    @NotNull
    public final P0 c;

    public a(@NotNull K k, @NotNull M6 m6, @NotNull P0 p0) {
        Intrinsics.checkNotNullParameter(k, "webViewAssetsCache");
        Intrinsics.checkNotNullParameter(m6, "staticResourceManager");
        Intrinsics.checkNotNullParameter(p0, "cssProcessor");
        this.a = k;
        this.b = m6;
        this.c = p0;
    }

    public final void a(@NotNull List<WebViewAsset> list, @Nullable String str, boolean z) {
        C5 c5;
        Intrinsics.checkNotNullParameter(list, "assets");
        if (z) {
            for (WebViewAsset webViewAsset : list) {
                webViewAsset.d = null;
                K k = this.a;
                String str2 = webViewAsset.a;
                k.getClass();
                Intrinsics.checkNotNullParameter(str2, "assetId");
                if (!k.a.containsKey(str2)) {
                    K k2 = this.a;
                    k2.getClass();
                    Intrinsics.checkNotNullParameter(webViewAsset, "asset");
                    k2.a.put(webViewAsset.a, webViewAsset);
                }
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (WebViewAsset webViewAsset2 : list) {
            K k3 = this.a;
            String str3 = webViewAsset2.a;
            k3.getClass();
            Intrinsics.checkNotNullParameter(str3, "assetId");
            WebViewAsset webViewAsset3 = k3.a.get(str3);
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
                d.d("Cannot process unsupported asset " + webViewAsset2.a);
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
        if (!arrayList.isEmpty() && (c5 = C5.k) != null) {
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((WebViewAsset) it4.next()).a);
            }
            M8 m8 = new M8(arrayList4);
            Intrinsics.checkNotNullParameter(m8, DatabaseConstants.EVENT_FIELD);
            c5.d.a(m8);
            d.d("Sent " + arrayList4.size() + " remote asset events to SR");
        }
        a(arrayList2);
        a(arrayList3);
    }

    public final void a(WebViewAsset webViewAsset) {
        JsonConfig.StaticResourceManager staticResourceManager;
        JsonConfig.ProjectConfiguration projectConfig = this.b.e.getProjectConfig();
        if (!((projectConfig == null || (staticResourceManager = projectConfig.getStaticResourceManager()) == null) ? false : staticResourceManager.getEnabled())) {
            d.d("Static Resource Manager feature disabled");
            return;
        }
        String str = webViewAsset.e;
        WebViewAssetContent webViewAssetContent = webViewAsset.d;
        byte[] bArr = webViewAssetContent != null ? webViewAssetContent.c : null;
        String str2 = webViewAssetContent != null ? webViewAssetContent.a : null;
        if (str != null && bArr != null && str2 != null) {
            M6 m6 = this.b;
            synchronized (m6) {
                try {
                    Intrinsics.checkNotNullParameter(str, "key");
                    Intrinsics.checkNotNullParameter(bArr, "data");
                    Intrinsics.checkNotNullParameter(str2, "mimeType");
                    SrmKeysCache srmKeysCache = m6.b;
                    srmKeysCache.getClass();
                    Intrinsics.checkNotNullParameter(str, "element");
                    LinkedHashSet linkedHashSet = srmKeysCache.d;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(linkedHashSet, 10));
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((SrmKeysCache.Key) it.next()).a);
                    }
                    if (!arrayList.contains(str)) {
                        m6.i.add(new G6(str, bArr, str2));
                        if (m6.i.size() >= m6.d) {
                            m6.f.d("Max bucket size reached");
                            JsonConfig.ProjectConfiguration projectConfig2 = m6.e.getProjectConfig();
                            if (projectConfig2 != null) {
                                BuildersKt.launch$default(m6.h, (CoroutineContext) null, (CoroutineStart) null, new L6(m6, CollectionsKt.toList(m6.i), projectConfig2.getCsProjectId(), null), 3, (Object) null);
                                m6.i.clear();
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            webViewAsset.d = null;
            K k = this.a;
            String str3 = webViewAsset.a;
            k.getClass();
            Intrinsics.checkNotNullParameter(str3, "assetId");
            if (!k.a.containsKey(str3)) {
                K k2 = this.a;
                k2.getClass();
                Intrinsics.checkNotNullParameter(webViewAsset, "asset");
                k2.a.put(webViewAsset.a, webViewAsset);
            }
            d.d("Asset sent to SRM: " + webViewAsset.a + " => " + webViewAsset.e);
            return;
        }
        d.d("Asset " + webViewAsset.a + " not sent to SRM: hash, payload or mimeType are null");
    }

    public static void a(ArrayList arrayList) {
        C5 c5 = C5.k;
        if (c5 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((WebViewAsset) obj).e != null) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty()) {
            L l = new L(arrayList2);
            Intrinsics.checkNotNullParameter(l, DatabaseConstants.EVENT_FIELD);
            c5.e.a(l);
        }
        d.d("Sent " + arrayList2.size() + " asset hash events to SR");
    }
}
