package jt;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0002\u0016\u001cB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J]\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017JC\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u001b0\u001a2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001f¨\u0006\""}, d2 = {"Ljt/b;", "Ljt/e;", "Ljt/b$b;", "config", "<init>", "(Ljt/b$b;)V", "Ljt/h;", "streamType", StringUtils.EMPTY, "appId", "transactionId", "sequence", "Ljt/i;", "transactionType", StringUtils.EMPTY, "requireAck", StringUtils.EMPTY, StringUtils.EMPTY, "packet", "remainingPayloadSize", "currentPayloadSize", StringUtils.EMPTY, "b", "(Ljt/h;IIILjt/i;ZLjava/util/List;II)V", StringUtils.EMPTY, "payload", "Lwt/a;", StringUtils.EMPTY, "a", "(Ljt/h;II[BZ)Lwt/a;", "maximumTxSizeInBytes", "I", "maxTransmissionUnit", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements e {
    private static final int MAX_PAYLOAD_SIZE_UNEXTENDED = 255;
    private static final int MAX_SIZE_UNEXTENDED_FIRST_PACKET = 6;
    private static final int MAX_SIZE_UNEXTENDED_OTHER_PACKET = 3;
    private static final int NON_EXTENDED_PAYLOAD_VALUE = 0;
    private int maxTransmissionUnit;
    private int maximumTxSizeInBytes;

    /* JADX INFO: renamed from: jt.b$b, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Ljt/b$b;", StringUtils.EMPTY, StringUtils.EMPTY, "maximumTxSizeInBytes", "maxTransmissionUnit", "<init>", "(II)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "I", "b", "a", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PackagerConfig {
        private final int maxTransmissionUnit;
        private final int maximumTxSizeInBytes;

        public PackagerConfig(int i, int i2) {
            this.maximumTxSizeInBytes = i;
            this.maxTransmissionUnit = i2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getMaxTransmissionUnit() {
            return this.maxTransmissionUnit;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getMaximumTxSizeInBytes() {
            return this.maximumTxSizeInBytes;
        }

        public boolean equals(@Nullable Object other) {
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

        @NotNull
        public String toString() {
            return "PackagerConfig(maximumTxSizeInBytes=" + this.maximumTxSizeInBytes + ", maxTransmissionUnit=" + this.maxTransmissionUnit + ")";
        }
    }

    public b(@NotNull PackagerConfig packagerConfig) {
        Intrinsics.checkNotNullParameter(packagerConfig, "config");
        this.maximumTxSizeInBytes = -1;
        this.maxTransmissionUnit = -1;
        this.maximumTxSizeInBytes = packagerConfig.getMaximumTxSizeInBytes();
        this.maxTransmissionUnit = packagerConfig.getMaxTransmissionUnit();
    }

    private final void b(h streamType, int appId, int transactionId, int sequence, i transactionType, boolean requireAck, List<Byte> packet, int remainingPayloadSize, int currentPayloadSize) {
        List<Byte> list = packet;
        list.add(Byte.valueOf((byte) ((((streamType.getValue() << 2) | appId) << 2) | transactionId)));
        if (requireAck) {
            if (transactionType == i.FIRST) {
                packet.add(Byte.valueOf((byte) (((sequence % 16) << 4) | 1)));
            } else if (transactionType == i.LAST) {
                packet.add(Byte.valueOf((byte) (((sequence % 16) << 4) | 5)));
            } else {
                packet.add(Byte.valueOf((byte) (((sequence % 16) << 4) | 9)));
            }
        } else if (transactionType == i.FIRST) {
            packet.add(Byte.valueOf((byte) ((sequence % 16) << 4)));
        } else if (transactionType == i.LAST) {
            packet.add(Byte.valueOf((byte) (((sequence % 16) << 4) | 4)));
        } else {
            packet.add(Byte.valueOf((byte) (((sequence % 16) << 4) | 8)));
        }
        if (transactionType == i.FIRST) {
            list.add((byte) 0);
            list.add(Byte.valueOf((byte) ((remainingPayloadSize >>> 8) & MAX_PAYLOAD_SIZE_UNEXTENDED)));
            list.add(Byte.valueOf((byte) (remainingPayloadSize & MAX_PAYLOAD_SIZE_UNEXTENDED)));
        }
        list.add(Byte.valueOf((byte) (currentPayloadSize & MAX_PAYLOAD_SIZE_UNEXTENDED)));
    }

    @Override // jt.e
    @NotNull
    public wt.a<List<byte[]>> a(@NotNull h streamType, int appId, int transactionId, @NotNull byte[] payload, boolean requireAck) {
        i iVar;
        Intrinsics.checkNotNullParameter(streamType, "streamType");
        Intrinsics.checkNotNullParameter(payload, "payload");
        int length = payload.length;
        int length2 = payload.length;
        int i = this.maximumTxSizeInBytes;
        if (i != -1 && this.maxTransmissionUnit != -1) {
            if (length2 > i) {
                return new wt.a.Failure(new f());
            }
            ArrayList arrayList = new ArrayList();
            boolean z = true;
            int i2 = length2;
            int i3 = 0;
            while (i2 > 0) {
                ArrayList arrayList2 = new ArrayList();
                if (z) {
                    iVar = i.FIRST;
                } else {
                    int i4 = this.maxTransmissionUnit;
                    if (i2 > i4) {
                        iVar = i.CONTINUATION;
                    } else if (i2 <= i4) {
                        iVar = i.LAST;
                    } else {
                        iVar = (i2 > i4 || !requireAck) ? null : i.CONTROL;
                    }
                }
                i iVar2 = iVar;
                if (iVar2 == null) {
                    return new wt.a.Failure(new IllegalStateException("Something went wrong with our calculations"));
                }
                int iMin = Math.min(iVar2 == i.FIRST ? Math.min(this.maxTransmissionUnit - 6, MAX_PAYLOAD_SIZE_UNEXTENDED) : Math.min(this.maxTransmissionUnit - 3, MAX_PAYLOAD_SIZE_UNEXTENDED), i2);
                b(streamType, appId, transactionId, i3, iVar2, requireAck, arrayList2, i2, iMin);
                for (int i5 = 0; i5 < iMin; i5++) {
                    arrayList2.add(Byte.valueOf(payload[(length - i2) + i5]));
                }
                i2 -= iMin;
                i3++;
                arrayList.add(CollectionsKt.toByteArray(arrayList2));
                z = false;
            }
            return new wt.a.Success(CollectionsKt.toList(arrayList));
        }
        return new wt.a.Failure(new c());
    }
}
