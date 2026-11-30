package yq;

import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lyq/c;", StringUtils.EMPTY, "<init>", "()V", StringUtils.EMPTY, "deeplinkId", "Lyq/a;", "a", "(Ljava/lang/String;)Lyq/a;", "Lyr/l;", "documentWithAssets", StringUtils.EMPTY, "b", "(Lyr/l;)V", StringUtils.EMPTY, "externalDeepLinkMap", "Ljava/util/Map;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExternalDeeplinkCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExternalDeeplinkCache.kt\ncom/disney/wdpro/hawkeye/cms/deeplink/ExternalDeeplinkCache\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,30:1\n136#2,9:31\n216#2:40\n217#2:42\n145#2:43\n1#3:41\n*S KotlinDebug\n*F\n+ 1 ExternalDeeplinkCache.kt\ncom/disney/wdpro/hawkeye/cms/deeplink/ExternalDeeplinkCache\n*L\n25#1:31,9\n25#1:40\n25#1:42\n25#1:43\n25#1:41\n*E\n"})
public final class c {

    @Nullable
    private volatile Map<String, DeepLinkDestination> externalDeepLinkMap;

    @Nullable
    public final synchronized DeepLinkDestination a(@Nullable String deeplinkId) {
        try {
            Map<String, DeepLinkDestination> map = this.externalDeepLinkMap;
            DeepLinkDestination deepLinkDestination = null;
            if (map == null) {
                return null;
            }
            DeepLinkDestination deepLinkDestination2 = map.get(deeplinkId);
            String link = deepLinkDestination2 != null ? deepLinkDestination2.getLink() : null;
            if (link != null && link.length() != 0) {
                deepLinkDestination = deepLinkDestination2;
            }
            return deepLinkDestination;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x000c, B:6:0x0019, B:8:0x001f, B:13:0x0038, B:15:0x0041, B:16:0x0045, B:19:0x004f, B:18:0x004b), top: B:24:0x0001 }] */
    public final synchronized void b(@NotNull l documentWithAssets) {
        Map<String, DeepLinkDestination> mapEmptyMap;
        try {
            Intrinsics.checkNotNullParameter(documentWithAssets, "documentWithAssets");
            Map<String, String> mapC = documentWithAssets.c();
            if (mapC != null) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : mapC.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (value == null) {
                        value = StringUtils.EMPTY;
                    }
                    Pair pair = TuplesKt.to(key, new DeepLinkDestination(value));
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                mapEmptyMap = MapsKt.toMap(arrayList);
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
            } else {
                mapEmptyMap = MapsKt.emptyMap();
            }
            this.externalDeepLinkMap = mapEmptyMap;
        } catch (Throwable th) {
            throw th;
        }
    }
}
