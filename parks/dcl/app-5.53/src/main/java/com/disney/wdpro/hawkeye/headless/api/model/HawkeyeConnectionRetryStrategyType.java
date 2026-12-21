package com.disney.wdpro.hawkeye.headless.api.model;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: compiled from: HawkeyeConnectionRetryStrategyType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeConnectionRetryStrategyType;", "", "NoRetries", "WithRetry", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeConnectionRetryStrategyType$NoRetries;", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeConnectionRetryStrategyType$WithRetry;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface HawkeyeConnectionRetryStrategyType {

    /* JADX INFO: compiled from: HawkeyeConnectionRetryStrategyType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeConnectionRetryStrategyType$NoRetries;", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeConnectionRetryStrategyType;", "()V", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class NoRetries implements HawkeyeConnectionRetryStrategyType {
        public static final NoRetries INSTANCE = new NoRetries();

        private NoRetries() {
        }
    }

    /* JADX INFO: compiled from: HawkeyeConnectionRetryStrategyType.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0005J\u001a\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeConnectionRetryStrategyType$WithRetry;", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeConnectionRetryStrategyType;", "", "times", "constructor-impl", "(I)I", "", "toString-impl", "(I)Ljava/lang/String;", "toString", "hashCode-impl", "hashCode", "", "other", "", "equals-impl", "(ILjava/lang/Object;)Z", "equals", "I", "getTimes", "()I", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @JvmInline
    public static final class WithRetry implements HawkeyeConnectionRetryStrategyType {
        private final int times;

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ WithRetry m9718boximpl(int i) {
            return new WithRetry(i);
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m9720equalsimpl(int i, Object obj) {
            return (obj instanceof WithRetry) && i == ((WithRetry) obj).getTimes();
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m9721hashCodeimpl(int i) {
            return Integer.hashCode(i);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m9722toStringimpl(int i) {
            return "WithRetry(times=" + i + ')';
        }

        public boolean equals(Object obj) {
            return m9720equalsimpl(this.times, obj);
        }

        public int hashCode() {
            return m9721hashCodeimpl(this.times);
        }

        public String toString() {
            return m9722toStringimpl(this.times);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
        public final /* synthetic */ int getTimes() {
            return this.times;
        }

        private /* synthetic */ WithRetry(int i) {
            this.times = i;
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m9719constructorimpl(int i) {
            if (i > 0) {
                return i;
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }
}
