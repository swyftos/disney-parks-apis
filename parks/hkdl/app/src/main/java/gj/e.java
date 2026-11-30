package gj;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\t\"\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t\"\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lui/b;", "", "a", "(Lui/b;)Z", "", "", "validUrls", "b", "(Lui/b;Ljava/util/List;)Z", "Ljava/util/List;", "urlsExcluded", "urlsAllowed", "Laj/c;", "c", "Laj/c;", "logger", "error-analysis_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNetworkEventFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkEventFilter.kt\ncom/contentsquare/android/error/analysis/apierror/NetworkEventFilterKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1747#2,3:56\n2624#2,3:59\n766#2:62\n857#2,2:63\n1747#2,3:65\n*S KotlinDebug\n*F\n+ 1 NetworkEventFilter.kt\ncom/contentsquare/android/error/analysis/apierror/NetworkEventFilterKt\n*L\n27#1:56,3\n31#1:59,3\n48#1:62\n48#1:63,2\n48#1:65,3\n*E\n"})
public final class e {
    private static final List<String> a = CollectionsKt.listOf(new String[]{"csq.io", "contentsquare.net", "csqtrk.net"});
    private static final List<String> b = CollectionsKt.listOf("qa-mock-server.contentsquare.net");
    private static final aj.c c = new aj.c("NetworkEventFilter");

    /* JADX WARN: Code duplicated, block: B:26:0x0050 A[Catch: URISyntaxException -> 0x0018, TryCatch #0 {URISyntaxException -> 0x0018, blocks: (B:3:0x0006, B:6:0x0011, B:21:0x0043, B:23:0x0049, B:26:0x0050, B:27:0x0054, B:29:0x005a, B:32:0x0070, B:11:0x001a, B:12:0x001e, B:14:0x0024, B:17:0x003a), top: B:39:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x005a A[Catch: URISyntaxException -> 0x0018, TryCatch #0 {URISyntaxException -> 0x0018, blocks: (B:3:0x0006, B:6:0x0011, B:21:0x0043, B:23:0x0049, B:26:0x0050, B:27:0x0054, B:29:0x005a, B:32:0x0070, B:11:0x001a, B:12:0x001e, B:14:0x0024, B:17:0x003a), top: B:39:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:? A[LOOP:0: B:27:0x0054->B:43:?, LOOP_END, SYNTHETIC] */
    public static final boolean a(ui.b bVar) {
        boolean z;
        List<String> list;
        String host;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        boolean z2 = true;
        try {
            List<String> list2 = b;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str = (String) it.next();
                        String host2 = new URI(bVar.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String()).getHost();
                        if (host2 == null) {
                            host2 = "";
                        }
                        if (StringsKt.endsWith$default(host2, str, false, 2, (Object) null)) {
                            z = true;
                            break;
                        }
                    }
                }
                list = a;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (String str2 : list) {
                        host = new URI(bVar.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String()).getHost();
                        if (host == null) {
                            host = "";
                        }
                        if (StringsKt.endsWith$default(host, str2, false, 2, (Object) null)) {
                            z2 = false;
                            break;
                        }
                    }
                }
                return z | z2;
            }
            z = false;
            list = a;
            if (!(list instanceof Collection)) {
                while (r2.hasNext()) {
                    host = new URI(bVar.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String()).getHost();
                    if (host == null) {
                        host = "";
                    }
                    if (StringsKt.endsWith$default(host, str2, false, 2, (Object) null)) {
                        z2 = false;
                        break;
                    }
                }
            } else {
                while (r2.hasNext()) {
                    host = new URI(bVar.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String()).getHost();
                    if (host == null) {
                        host = "";
                    }
                    if (StringsKt.endsWith$default(host, str2, false, 2, (Object) null)) {
                        z2 = false;
                        break;
                    }
                }
            }
            return z | z2;
        } catch (URISyntaxException e) {
            c.g(e, "Cannot parse url: " + bVar.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String());
            return true;
        }
    }

    public static final boolean b(ui.b bVar, List<String> list) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        if (list != null) {
            try {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (StringsKt.contains$default(pj.e.d(bVar.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String()), (String) it.next(), false, 2, (Object) null)) {
                            return true;
                        }
                    }
                }
            } catch (URISyntaxException e) {
                c.g(e, "Cannot parse url: " + bVar.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String());
            }
        }
        return false;
    }
}
