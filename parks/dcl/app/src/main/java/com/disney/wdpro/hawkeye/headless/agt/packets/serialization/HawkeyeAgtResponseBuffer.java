package com.disney.wdpro.hawkeye.headless.agt.packets.serialization;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.ranges.IntRange;
import org.jivesoftware.smackx.jingle_filetransfer.element.Range;

/* JADX INFO: compiled from: HawkeyeAgtResponseBuffer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002&'B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\nJ\u001d\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR&\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010 R \u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010 ¨\u0006("}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;", "", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtStreamType;", "streamType", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtStreamType;)V", "", "transactionId", "", "clearAll", "(B)V", "", "getTransactionPackets", "(B)Ljava/util/List;", "", "getPacketsReceived", "(B)I", "getRemainingLengths", Range.ATTR_LENGTH, "setRemainingLengths", "(BI)V", "incrementPacketCount", "data", "updateResponseBuffer", "(BB)V", "getNextAvailableTransactionId", "()B", "addTransactionIdBack", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtStreamType;", "", "", "responsesBuffer", "Ljava/util/Map;", "", "availableTransactionIds", "Ljava/util/Set;", "remainingLengths", "packetsReceived", "Companion", "HawkeyeHeadlessTransactionIdsExhaustedException", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class HawkeyeAgtResponseBuffer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int appId;
    private static boolean hasAppId;
    private final Set<Byte> availableTransactionIds;
    private final Map<Byte, Integer> packetsReceived;
    private final Map<Byte, Integer> remainingLengths;
    private final Map<Byte, List<Byte>> responsesBuffer;
    private final HawkeyeAgtStreamType streamType;

    public HawkeyeAgtResponseBuffer(HawkeyeAgtStreamType streamType) {
        Intrinsics.checkNotNullParameter(streamType, "streamType");
        this.streamType = streamType;
        this.responsesBuffer = new LinkedHashMap();
        this.availableTransactionIds = new LinkedHashSet();
        this.remainingLengths = new LinkedHashMap();
        this.packetsReceived = new LinkedHashMap();
        IntRange intRange = new IntRange(0, 3);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            LogInstrumentation.d("HARB", "adding transactionId: " + iNextInt);
            arrayList.add(Boolean.valueOf(this.availableTransactionIds.add(Byte.valueOf((byte) iNextInt))));
        }
    }

    public final void clearAll(byte transactionId) {
        this.responsesBuffer.remove(Byte.valueOf(transactionId));
        this.remainingLengths.remove(Byte.valueOf(transactionId));
        this.packetsReceived.remove(Byte.valueOf(transactionId));
    }

    public final synchronized List<Byte> getTransactionPackets(byte transactionId) {
        return this.responsesBuffer.get(Byte.valueOf(transactionId));
    }

    public final int getPacketsReceived(byte transactionId) {
        Integer num = this.packetsReceived.get(Byte.valueOf(transactionId));
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final int getRemainingLengths(byte transactionId) {
        Integer num = this.remainingLengths.get(Byte.valueOf(transactionId));
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final void setRemainingLengths(byte transactionId, int length) {
        this.remainingLengths.put(Byte.valueOf(transactionId), Integer.valueOf(length));
    }

    public final void incrementPacketCount(byte transactionId) {
        Byte bValueOf = Byte.valueOf(transactionId);
        Map<Byte, Integer> map = this.packetsReceived;
        map.put(bValueOf, Integer.valueOf(map.getOrDefault(Byte.valueOf(transactionId), 0).intValue() + 1));
    }

    public final void updateResponseBuffer(byte transactionId, byte data) {
        if (getTransactionPackets(transactionId) == null) {
            this.responsesBuffer.put(Byte.valueOf(transactionId), new ArrayList());
        }
        List<Byte> list = this.responsesBuffer.get(Byte.valueOf(transactionId));
        if (list != null) {
            list.add(Byte.valueOf(data));
        }
    }

    /* JADX INFO: compiled from: HawkeyeAgtResponseBuffer.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer$HawkeyeHeadlessTransactionIdsExhaustedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class HawkeyeHeadlessTransactionIdsExhaustedException extends Exception {
        public HawkeyeHeadlessTransactionIdsExhaustedException() {
            super("No more transaction ids available, please finish transactions and add them back");
        }
    }

    public final byte getNextAvailableTransactionId() throws HawkeyeHeadlessTransactionIdsExhaustedException {
        if (!this.availableTransactionIds.isEmpty()) {
            byte bByteValue = ((Number) CollectionsKt.first(this.availableTransactionIds)).byteValue();
            this.availableTransactionIds.remove(Byte.valueOf(bByteValue));
            return bByteValue;
        }
        throw new HawkeyeHeadlessTransactionIdsExhaustedException();
    }

    public final void addTransactionIdBack(byte transactionId) {
        this.availableTransactionIds.add(Byte.valueOf(transactionId));
    }

    /* JADX INFO: compiled from: HawkeyeAgtResponseBuffer.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer$Companion;", "", "()V", "value", "", AnalyticsAttribute.APP_ID_ATTRIBUTE, "getAppId", "()I", "setAppId", "(I)V", "hasAppId", "", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getAppId() {
            return HawkeyeAgtResponseBuffer.appId;
        }

        public final void setAppId(int i) {
            if (HawkeyeAgtResponseBuffer.hasAppId) {
                return;
            }
            HawkeyeAgtResponseBuffer.appId = i;
            HawkeyeAgtResponseBuffer.hasAppId = true;
        }
    }
}
