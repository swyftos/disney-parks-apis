package jq0;

import android.os.Process;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u0004\u0018\u00010\t2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0096@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR&\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/inmobile/sse/datacollection/core/FridaDataProvider;", "Lcom/inmobile/sse/datacollection/providers/DataProvider;", "<init>", "()V", "", "detectTampering", "()Z", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", OrionDeepLinkConstants.ID_KEY, "", "provide", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "dataProvided", "Ljava/util/List;", "getDataProvided", "()Ljava/util/List;", "", "offsets", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFridaDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FridaDataProvider.kt\ncom/inmobile/sse/datacollection/core/FridaDataProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,118:1\n1747#2,3:119\n*S KotlinDebug\n*F\n+ 1 FridaDataProvider.kt\ncom/inmobile/sse/datacollection/core/FridaDataProvider\n*L\n106#1:119,3\n*E\n"})
public final class z implements e {
    public static int c = 9;
    public static int d = 0;
    public static int e = 1;
    public static int f = 2;

    @NotNull
    private final List<String> a = CollectionsKt.listOf(new String[]{" 015bc000 fc:00 36658 ", " 01575000 fc:00 36658 ", " 00e03000 b3:1c 627095 ", " 00db3000 b3:1c 627095 ", " 01632000 fd:20 36804 ", " 015ab000 fd:20 36804 ", " 012ea000 fd:03 23093 ", " 0125c000 fd:03 23093 ", " 008b8000 fc:00 36664 ", " 00893000 fc:00 36664 ", " 0075d000 fd:03 21139 ", " 00717000 fd:03 21139 ", " 009c4000 fd:20 36732 ", " 00980000 fd:20 36732 ", " 00dea000 b3:1c 627094 ", " 00d94000 b3:1c 627094 ", " 015e8000 fc:00 36664 ", " 0159e000 fc:00 36664 ", " 01319000 fd:03 22183 ", " 0127f000 fd:03 22183 ", " 01649000 fd:20 36731 ", " 01649000 fd:20 36731 ", " 00df1000 b3:1c 627094 ", " 00d9b000 b3:1c 627094 ", " 015d9000 fc:00 36664 ", " 0158f000 fc:00 36664 ", " 0127f000 fd:03 22183 ", " 01631000 fd:20 36731 ", " 015a3000 fd:20 ", " 0131b000 fd:03 10957 ", " 00df2000 b3:1c 627094 ", " 00d9c000 b3:1c 627094 ", " 015db000 fc:00 36664 ", " 01591000 fc:00 36664 ", " 0131b000 fd:03 20931 ", " 01281000 fd:03 20931 ", " 01634000 fd:20 36731 ", " 015a6000 fd:20 36731 ", " 01282000 fd:04 351 ", " 0131c000 fd:04 351 ", " 015a7000 fd:20 36737 ", " 01635000 fd:20 36737 ", " 01592000 fc:00 36663 ", " 015dc000 fc:00 36663 ", " 00d9d000 b3:1c 627094 ", " 00df3000 b3:1c 627094 ", " 0127f000 fd:03 22940 ", " 1281000 fd:03 17170 ", " 0127f000 fd:03 22940 ", " 01319000 fd:03 22940 ", " 0131b000 fd:03 17170 ", " 01281000 fd:03 10957 "});

    @NotNull
    private final List<o<Boolean>> b = CollectionsKt.listOf(rrdmyaixwdidvtq.a.a.g());

    private final boolean a() {
        int i = c;
        if ((i * (e + i)) % f != 0) {
            c = 26;
            d = b();
        }
        boolean z = true;
        try {
            if (new File("/data/local/tmp/frida-server").exists() || new File("/data/local/tmp/re.frida.server").exists()) {
                return true;
            }
        } catch (Exception e2) {
            rrdmyaixwdidvtq.t0.c(e2);
        }
        int iMyPid = Process.myPid();
        boolean z2 = false;
        try {
            Process processExec = Runtime.getRuntime().exec("cat /proc/" + iMyPid + "/maps");
            InputStreamReader inputStreamReader = new InputStreamReader(processExec.getInputStream());
            try {
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                String text = TextStreamsKt.readText(bufferedReader);
                boolean z3 = StringsKt.contains$default(text, "frida-agent", false, 2, (Object) null) || StringsKt.contains$default(text, "frida-gadget", false, 2, (Object) null);
                if (z3) {
                    z2 = z3;
                } else {
                    int i2 = c;
                    if (((e + i2) * i2) % f != d) {
                        c = 11;
                        d = 46;
                    }
                    try {
                        List<String> list = this.a;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it = list.iterator();
                            do {
                                if (!it.hasNext()) {
                                    z = false;
                                    break;
                                }
                            } while (!StringsKt.contains$default(text, (String) it.next(), false, 2, (Object) null));
                        } else {
                            z = false;
                            break;
                        }
                        z2 = z;
                    } catch (Throwable th) {
                        th = th;
                        z2 = z3;
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(bufferedReader, th);
                            throw th2;
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                CloseableKt.closeFinally(inputStreamReader, (Throwable) null);
                processExec.waitFor();
                processExec.destroy();
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(inputStreamReader, th3);
                    throw th4;
                }
            }
        } catch (Exception e3) {
            rrdmyaixwdidvtq.t0.c(e3);
        }
        return z2;
    }

    public static int b() {
        return 84;
    }

    public static int e() {
        return 2;
    }

    @Override // jq0.e
    @NotNull
    public List<o<Boolean>> c() {
        int i = c;
        if (((e + i) * i) % f != d) {
            c = 64;
            d = b();
            int i2 = c;
            if (((e + i2) * i2) % e() != d) {
                c = 9;
                d = b();
            }
        }
        return this.b;
    }

    @Override // jq0.e
    @Nullable
    public Object d(@NotNull o<?> oVar, @NotNull Continuation<Object> continuation) {
        boolean zAreEqual = Intrinsics.areEqual(oVar, rrdmyaixwdidvtq.a.a.g());
        int i = c;
        if (((e + i) * i) % f != d) {
            c = 59;
            d = b();
        }
        if (zAreEqual) {
            return Boxing.boxBoolean(a());
        }
        return null;
    }
}
