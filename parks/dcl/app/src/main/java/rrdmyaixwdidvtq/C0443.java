package rrdmyaixwdidvtq;

import android.os.Process;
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

/* JADX INFO: renamed from: rrdmyaixwdidvtq.μϑμμϑμϑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\u001f\u0010\f\u001a\u0004\u0018\u00010\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000fR \u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/datacollection/core/FridaDataProvider;", "Lcom/inmobile/sse/datacollection/providers/DataProvider;", "()V", "dataProvided", "", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "", "getDataProvided", "()Ljava/util/List;", "offsets", "", "detectTampering", "provide", "", "id", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFridaDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FridaDataProvider.kt\ncom/inmobile/sse/datacollection/core/FridaDataProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,118:1\n1747#2,3:119\n*S KotlinDebug\n*F\n+ 1 FridaDataProvider.kt\ncom/inmobile/sse/datacollection/core/FridaDataProvider\n*L\n106#1:119,3\n*E\n"})
public final class C0443 implements InterfaceC0307 {

    /* JADX INFO: renamed from: Ѻ047A047AѺ047AѺ047A, reason: contains not printable characters */
    public static int f3432047A047A047A047A = 9;

    /* JADX INFO: renamed from: Ѻ047AѺ047A047AѺ047A, reason: contains not printable characters */
    public static int f3433047A047A047A047A = 1;

    /* JADX INFO: renamed from: ѺѺ047A047A047AѺ047A, reason: contains not printable characters */
    public static int f3434047A047A047A047A = 2;

    /* JADX INFO: renamed from: ѺѺѺ047A047AѺ047A, reason: contains not printable characters */
    public static int f3435047A047A047A;

    /* JADX INFO: renamed from: й0439й0439йй0439, reason: contains not printable characters */
    private final List<String> f3436043904390439 = CollectionsKt.listOf((Object[]) new String[]{" 015bc000 fc:00 36658 ", " 01575000 fc:00 36658 ", " 00e03000 b3:1c 627095 ", " 00db3000 b3:1c 627095 ", " 01632000 fd:20 36804 ", " 015ab000 fd:20 36804 ", " 012ea000 fd:03 23093 ", " 0125c000 fd:03 23093 ", " 008b8000 fc:00 36664 ", " 00893000 fc:00 36664 ", " 0075d000 fd:03 21139 ", " 00717000 fd:03 21139 ", " 009c4000 fd:20 36732 ", " 00980000 fd:20 36732 ", " 00dea000 b3:1c 627094 ", " 00d94000 b3:1c 627094 ", " 015e8000 fc:00 36664 ", " 0159e000 fc:00 36664 ", " 01319000 fd:03 22183 ", " 0127f000 fd:03 22183 ", " 01649000 fd:20 36731 ", " 01649000 fd:20 36731 ", " 00df1000 b3:1c 627094 ", " 00d9b000 b3:1c 627094 ", " 015d9000 fc:00 36664 ", " 0158f000 fc:00 36664 ", " 0127f000 fd:03 22183 ", " 01631000 fd:20 36731 ", " 015a3000 fd:20 ", " 0131b000 fd:03 10957 ", " 00df2000 b3:1c 627094 ", " 00d9c000 b3:1c 627094 ", " 015db000 fc:00 36664 ", " 01591000 fc:00 36664 ", " 0131b000 fd:03 20931 ", " 01281000 fd:03 20931 ", " 01634000 fd:20 36731 ", " 015a6000 fd:20 36731 ", " 01282000 fd:04 351 ", " 0131c000 fd:04 351 ", " 015a7000 fd:20 36737 ", " 01635000 fd:20 36737 ", " 01592000 fc:00 36663 ", " 015dc000 fc:00 36663 ", " 00d9d000 b3:1c 627094 ", " 00df3000 b3:1c 627094 ", " 0127f000 fd:03 22940 ", " 1281000 fd:03 17170 ", " 0127f000 fd:03 22940 ", " 01319000 fd:03 22940 ", " 0131b000 fd:03 17170 ", " 01281000 fd:03 10957 "});

    /* JADX INFO: renamed from: йй04390439йй0439, reason: contains not printable characters */
    private final List<C0347<Boolean>> f3437043904390439 = CollectionsKt.listOf(C0291.f26710453045304530453.m922904230423());

    /* JADX INFO: renamed from: Х04250425ХХ0425Х, reason: contains not printable characters */
    private final boolean m9995042504250425() {
        int i = f3432047A047A047A047A;
        if ((i * (f3433047A047A047A047A + i)) % f3434047A047A047A047A != 0) {
            f3432047A047A047A047A = 26;
            f3435047A047A047A = m9996047A047A047A047A047A();
        }
        boolean z = true;
        try {
            if (new File("/data/local/tmp/frida-server").exists() || new File("/data/local/tmp/re.frida.server").exists()) {
                return true;
            }
        } catch (Exception e) {
            C0691.m11147047F047F047F(e);
        }
        int iMyPid = Process.myPid();
        boolean z2 = false;
        try {
            Process processExec = Runtime.getRuntime().exec("cat /proc/" + iMyPid + "/maps");
            InputStreamReader inputStreamReader = new InputStreamReader(processExec.getInputStream());
            try {
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                String text = TextStreamsKt.readText(bufferedReader);
                boolean z3 = StringsKt.contains$default((CharSequence) text, (CharSequence) "frida-agent", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) text, (CharSequence) "frida-gadget", false, 2, (Object) null);
                if (z3) {
                    z2 = z3;
                } else {
                    int i2 = f3432047A047A047A047A;
                    if (((f3433047A047A047A047A + i2) * i2) % f3434047A047A047A047A != f3435047A047A047A) {
                        f3432047A047A047A047A = 11;
                        f3435047A047A047A = 46;
                    }
                    try {
                        List<String> list = this.f3436043904390439;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it = list.iterator();
                            do {
                                if (!it.hasNext()) {
                                    z = false;
                                    break;
                                }
                            } while (!StringsKt.contains$default((CharSequence) text, (CharSequence) it.next(), false, 2, (Object) null));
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
                CloseableKt.closeFinally(bufferedReader, null);
                CloseableKt.closeFinally(inputStreamReader, null);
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
        } catch (Exception e2) {
            C0691.m11147047F047F047F(e2);
        }
        return z2;
    }

    /* JADX INFO: renamed from: Ѻ047A047A047A047AѺ047A, reason: contains not printable characters */
    public static int m9996047A047A047A047A047A() {
        return 84;
    }

    /* JADX INFO: renamed from: ѺѺѺѺѺ047A047A, reason: contains not printable characters */
    public static int m9997047A047A() {
        return 2;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0307
    /* JADX INFO: renamed from: Х042504250425ХХХ */
    public Object mo9351042504250425(C0347<?> c0347, Continuation<Object> continuation) {
        boolean zAreEqual = Intrinsics.areEqual(c0347, C0291.f26710453045304530453.m922904230423());
        int i = f3432047A047A047A047A;
        if (((f3433047A047A047A047A + i) * i) % f3434047A047A047A047A != f3435047A047A047A) {
            f3432047A047A047A047A = 59;
            f3435047A047A047A = m9996047A047A047A047A047A();
        }
        if (zAreEqual) {
            return Boxing.boxBoolean(m9995042504250425());
        }
        return null;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0307
    /* JADX INFO: renamed from: ХХ04250425ХХХ */
    public List<C0347<Boolean>> mo935204250425() {
        int i = f3432047A047A047A047A;
        if (((f3433047A047A047A047A + i) * i) % f3434047A047A047A047A != f3435047A047A047A) {
            f3432047A047A047A047A = 64;
            f3435047A047A047A = m9996047A047A047A047A047A();
            int i2 = f3432047A047A047A047A;
            if (((f3433047A047A047A047A + i2) * i2) % m9997047A047A() != f3435047A047A047A) {
                f3432047A047A047A047A = 9;
                f3435047A047A047A = m9996047A047A047A047A047A();
            }
        }
        return this.f3437043904390439;
    }
}
