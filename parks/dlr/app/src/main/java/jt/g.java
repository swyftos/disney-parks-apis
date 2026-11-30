package jt;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\b\u0018\u0000 &2\u00020\u0001:\u0002'(B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\nJ\u001d\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR&\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010 R \u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010 ¨\u0006)"}, d2 = {"Ljt/g;", StringUtils.EMPTY, "Ljt/h;", "streamType", "<init>", "(Ljt/h;)V", StringUtils.EMPTY, "transactionId", StringUtils.EMPTY, "f", "(B)V", StringUtils.EMPTY, "j", "(B)Ljava/util/List;", StringUtils.EMPTY, "h", "(B)I", "i", "length", "l", "(BI)V", "k", "data", "m", "(BB)V", "g", "()B", "e", "Ljt/h;", StringUtils.EMPTY, StringUtils.EMPTY, "responsesBuffer", "Ljava/util/Map;", StringUtils.EMPTY, "availableTransactionIds", "Ljava/util/Set;", "remainingLengths", "packetsReceived", "Companion", "b", "a", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeAgtResponseBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAgtResponseBuffer.kt\ncom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,103:1\n1563#2:104\n1634#2,3:105\n*S KotlinDebug\n*F\n+ 1 HawkeyeAgtResponseBuffer.kt\ncom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer\n*L\n17#1:104\n17#1:105,3\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static int appId;
    private static boolean hasAppId;

    @NotNull
    private final Set<Byte> availableTransactionIds;

    @NotNull
    private final Map<Byte, Integer> packetsReceived;

    @NotNull
    private final Map<Byte, Integer> remainingLengths;

    @NotNull
    private final Map<Byte, List<Byte>> responsesBuffer;

    @NotNull
    private final h streamType;

    /* JADX INFO: renamed from: jt.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljt/g$a;", StringUtils.EMPTY, "<init>", "()V", StringUtils.EMPTY, "value", "appId", "I", "a", "()I", "b", "(I)V", StringUtils.EMPTY, "hasAppId", "Z", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return g.appId;
        }

        public final void b(int i) {
            if (g.hasAppId) {
                return;
            }
            g.appId = i;
            g.hasAppId = true;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ljt/g$b;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends Exception {
        public b() {
            super("No more transaction ids available, please finish transactions and add them back");
        }
    }

    public g(@NotNull h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "streamType");
        this.streamType = hVar;
        this.responsesBuffer = new LinkedHashMap();
        this.availableTransactionIds = new LinkedHashSet();
        this.remainingLengths = new LinkedHashMap();
        this.packetsReceived = new LinkedHashMap();
        IntRange intRange = new IntRange(0, 3);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        IntIterator it = intRange.iterator();
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            LogInstrumentation.d("HARB", "adding transactionId: " + iNextInt);
            arrayList.add(Boolean.valueOf(this.availableTransactionIds.add(Byte.valueOf((byte) iNextInt))));
        }
    }

    public final void e(byte transactionId) {
        this.availableTransactionIds.add(Byte.valueOf(transactionId));
    }

    public final void f(byte transactionId) {
        this.responsesBuffer.remove(Byte.valueOf(transactionId));
        this.remainingLengths.remove(Byte.valueOf(transactionId));
        this.packetsReceived.remove(Byte.valueOf(transactionId));
    }

    public final byte g() throws b {
        if (this.availableTransactionIds.isEmpty()) {
            throw new b();
        }
        byte bByteValue = ((Number) CollectionsKt.first(this.availableTransactionIds)).byteValue();
        this.availableTransactionIds.remove(Byte.valueOf(bByteValue));
        return bByteValue;
    }

    public final int h(byte transactionId) {
        Integer num = this.packetsReceived.get(Byte.valueOf(transactionId));
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final int i(byte transactionId) {
        Integer num = this.remainingLengths.get(Byte.valueOf(transactionId));
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Nullable
    public final synchronized List<Byte> j(byte transactionId) {
        return this.responsesBuffer.get(Byte.valueOf(transactionId));
    }

    public final void k(byte transactionId) {
        this.packetsReceived.put(Byte.valueOf(transactionId), Integer.valueOf(this.packetsReceived.getOrDefault(Byte.valueOf(transactionId), 0).intValue() + 1));
    }

    public final void l(byte transactionId, int length) {
        this.remainingLengths.put(Byte.valueOf(transactionId), Integer.valueOf(length));
    }

    public final void m(byte transactionId, byte data) {
        if (j(transactionId) == null) {
            this.responsesBuffer.put(Byte.valueOf(transactionId), new ArrayList());
        }
        List<Byte> list = this.responsesBuffer.get(Byte.valueOf(transactionId));
        if (list != null) {
            list.add(Byte.valueOf(data));
        }
    }
}
