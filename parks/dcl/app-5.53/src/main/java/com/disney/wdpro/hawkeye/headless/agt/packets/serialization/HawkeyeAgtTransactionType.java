package com.disney.wdpro.hawkeye.headless.agt.packets.serialization;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: HawkeyeAgtTransactionType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtTransactionType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "FIRST", "CONTINUATION", "LAST", "CONTROL", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum HawkeyeAgtTransactionType {
    FIRST(0),
    CONTINUATION(1),
    LAST(2),
    CONTROL(3);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int value;

    HawkeyeAgtTransactionType(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    /* JADX INFO: compiled from: HawkeyeAgtTransactionType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtTransactionType$Companion;", "", "()V", "typeOf", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtTransactionType;", "value", "", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HawkeyeAgtTransactionType typeOf(int value) {
            for (HawkeyeAgtTransactionType hawkeyeAgtTransactionType : HawkeyeAgtTransactionType.values()) {
                if (hawkeyeAgtTransactionType.getValue() == value) {
                    return hawkeyeAgtTransactionType;
                }
            }
            return null;
        }
    }
}
