package com.disney.wdpro.hawkeye.headless.agt.packets.serialization;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeAgtNonExtendedPayloadPackager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\b\u0018\u0000 \"2\u00020\u0001:\u0002\"#B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J]\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018JC\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u001c0\u001b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010 ¨\u0006$"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtNonExtendedPayloadPackager;", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtPayloadPackager;", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtNonExtendedPayloadPackager$PackagerConfig;", ConfigurationDownloader.CONFIG_CACHE_NAME, "(Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtNonExtendedPayloadPackager$PackagerConfig;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtStreamType;", "streamType", "", AnalyticsAttribute.APP_ID_ATTRIBUTE, "transactionId", "sequence", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtTransactionType;", "transactionType", "", "requireAck", "", "", "packet", "remainingPayloadSize", "currentPayloadSize", "", "addPacketHeaders", "(Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtStreamType;IIILcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtTransactionType;ZLjava/util/List;II)V", "", "payload", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "", "createAgtPackets", "(Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtStreamType;II[BZ)Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "maximumTxSizeInBytes", "I", "maxTransmissionUnit", "Companion", "PackagerConfig", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeAgtNonExtendedPayloadPackager implements HawkeyeAgtPayloadPackager {
    private int maxTransmissionUnit;
    private int maximumTxSizeInBytes;

    /* JADX INFO: compiled from: HawkeyeAgtNonExtendedPayloadPackager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtNonExtendedPayloadPackager$PackagerConfig;", "", "", "maximumTxSizeInBytes", "maxTransmissionUnit", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getMaximumTxSizeInBytes", "getMaxTransmissionUnit", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class PackagerConfig {
        private final int maxTransmissionUnit;
        private final int maximumTxSizeInBytes;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PackagerConfig)) {
                return false;
            }
            PackagerConfig packagerConfig = (PackagerConfig) other;
            return this.maximumTxSizeInBytes == packagerConfig.maximumTxSizeInBytes && this.maxTransmissionUnit == packagerConfig.maxTransmissionUnit;
        }

        public int hashCode() {
            return (Integer.hashCode(this.maximumTxSizeInBytes) * 31) + Integer.hashCode(this.maxTransmissionUnit);
        }

        public String toString() {
            return "PackagerConfig(maximumTxSizeInBytes=" + this.maximumTxSizeInBytes + ", maxTransmissionUnit=" + this.maxTransmissionUnit + ')';
        }

        public PackagerConfig(int i, int i2) {
            this.maximumTxSizeInBytes = i;
            this.maxTransmissionUnit = i2;
        }

        public final int getMaximumTxSizeInBytes() {
            return this.maximumTxSizeInBytes;
        }

        public final int getMaxTransmissionUnit() {
            return this.maxTransmissionUnit;
        }
    }

    public HawkeyeAgtNonExtendedPayloadPackager() {
        this.maximumTxSizeInBytes = -1;
        this.maxTransmissionUnit = -1;
    }

    public HawkeyeAgtNonExtendedPayloadPackager(PackagerConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.maximumTxSizeInBytes = -1;
        this.maxTransmissionUnit = -1;
        this.maximumTxSizeInBytes = config.getMaximumTxSizeInBytes();
        this.maxTransmissionUnit = config.getMaxTransmissionUnit();
    }

    @Override // com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtPayloadPackager
    public HawkeyeResult<List<byte[]>> createAgtPackets(HawkeyeAgtStreamType streamType, int appId, int transactionId, byte[] payload, boolean requireAck) {
        HawkeyeAgtTransactionType hawkeyeAgtTransactionType;
        int iMin;
        Intrinsics.checkNotNullParameter(streamType, "streamType");
        Intrinsics.checkNotNullParameter(payload, "payload");
        int length = payload.length;
        int length2 = payload.length;
        int i = this.maximumTxSizeInBytes;
        if (i != -1 && this.maxTransmissionUnit != -1) {
            if (length2 > i) {
                return new HawkeyeResult.Failure(new HawkeyeAgtPayloadTooBigException());
            }
            ArrayList arrayList = new ArrayList();
            boolean z = true;
            int i2 = length2;
            int i3 = 0;
            while (i2 > 0) {
                ArrayList arrayList2 = new ArrayList();
                if (z) {
                    hawkeyeAgtTransactionType = HawkeyeAgtTransactionType.FIRST;
                } else {
                    int i4 = this.maxTransmissionUnit;
                    if (i2 > i4) {
                        hawkeyeAgtTransactionType = HawkeyeAgtTransactionType.CONTINUATION;
                    } else if (i2 <= i4) {
                        hawkeyeAgtTransactionType = HawkeyeAgtTransactionType.LAST;
                    } else {
                        hawkeyeAgtTransactionType = (i2 > i4 || !requireAck) ? null : HawkeyeAgtTransactionType.CONTROL;
                    }
                }
                HawkeyeAgtTransactionType hawkeyeAgtTransactionType2 = hawkeyeAgtTransactionType;
                if (hawkeyeAgtTransactionType2 == null) {
                    return new HawkeyeResult.Failure(new IllegalStateException("Something went wrong with our calculations"));
                }
                if (hawkeyeAgtTransactionType2 == HawkeyeAgtTransactionType.FIRST) {
                    iMin = Math.min(this.maxTransmissionUnit - 6, 255);
                } else {
                    iMin = Math.min(this.maxTransmissionUnit - 3, 255);
                }
                int iMin2 = Math.min(iMin, i2);
                addPacketHeaders(streamType, appId, transactionId, i3, hawkeyeAgtTransactionType2, requireAck, arrayList2, i2, iMin2);
                for (int i5 = 0; i5 < iMin2; i5++) {
                    arrayList2.add(Byte.valueOf(payload[(length - i2) + i5]));
                }
                i2 -= iMin2;
                i3++;
                arrayList.add(CollectionsKt.toByteArray(arrayList2));
                z = false;
            }
            return new HawkeyeResult.Success(CollectionsKt.toList(arrayList));
        }
        return new HawkeyeResult.Failure(new HawkeyeAgtPackagerNotInitializedException());
    }

    private final void addPacketHeaders(HawkeyeAgtStreamType streamType, int appId, int transactionId, int sequence, HawkeyeAgtTransactionType transactionType, boolean requireAck, List<Byte> packet, int remainingPayloadSize, int currentPayloadSize) {
        List<Byte> list = packet;
        list.add(Byte.valueOf((byte) ((((streamType.getValue() << 2) | appId) << 2) | transactionId)));
        if (!requireAck) {
            if (transactionType == HawkeyeAgtTransactionType.FIRST) {
                packet.add(Byte.valueOf((byte) ((sequence % 16) << 4)));
            } else if (transactionType == HawkeyeAgtTransactionType.LAST) {
                packet.add(Byte.valueOf((byte) (((sequence % 16) << 4) | 4)));
            } else {
                packet.add(Byte.valueOf((byte) (((sequence % 16) << 4) | 8)));
            }
        } else if (transactionType == HawkeyeAgtTransactionType.FIRST) {
            packet.add(Byte.valueOf((byte) (((sequence % 16) << 4) | 1)));
        } else if (transactionType == HawkeyeAgtTransactionType.LAST) {
            packet.add(Byte.valueOf((byte) (((sequence % 16) << 4) | 5)));
        } else {
            packet.add(Byte.valueOf((byte) (((sequence % 16) << 4) | 9)));
        }
        if (transactionType == HawkeyeAgtTransactionType.FIRST) {
            list.add((byte) 0);
            list.add(Byte.valueOf((byte) ((remainingPayloadSize >>> 8) & 255)));
            list.add(Byte.valueOf((byte) (remainingPayloadSize & 255)));
        }
        list.add(Byte.valueOf((byte) (currentPayloadSize & 255)));
    }
}
