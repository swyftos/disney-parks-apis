package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderAutoVendedExponentialBackoff;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderAutoVendedLinearBackoff;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderAutoVendedSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/RemoteAutoVendedSettings;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "maxRetries", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "linearDelaySeconds", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "exponentialBaseDelaySeconds", "exponentialMaxDelaySeconds", "exponentialMultiplier", "exponentialJitter", "<init>", "(IDDDDD)V", "getMaxRetries", "()I", "getLinearDelaySeconds", "()D", "getExponentialBaseDelaySeconds", "getExponentialMaxDelaySeconds", "getExponentialMultiplier", "getExponentialJitter", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RemoteAutoVendedSettings {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final double DEFAULT_EXPONENTIAL_BASE_DELAY_SECONDS = 30.0d;
    public static final double DEFAULT_EXPONENTIAL_JITTER = 0.3d;
    public static final double DEFAULT_EXPONENTIAL_MAX_DELAY_SECONDS = 300.0d;
    public static final double DEFAULT_EXPONENTIAL_MULTIPLIER = 3.0d;
    public static final double DEFAULT_LINEAR_DELAY_SECONDS = 30.0d;
    public static final int DEFAULT_MAX_RETRIES = 10;
    private final double exponentialBaseDelaySeconds;
    private final double exponentialJitter;
    private final double exponentialMaxDelaySeconds;
    private final double exponentialMultiplier;
    private final double linearDelaySeconds;
    private final int maxRetries;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/RemoteAutoVendedSettings$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "DEFAULT_MAX_RETRIES", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "DEFAULT_LINEAR_DELAY_SECONDS", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "DEFAULT_EXPONENTIAL_BASE_DELAY_SECONDS", "DEFAULT_EXPONENTIAL_MAX_DELAY_SECONDS", "DEFAULT_EXPONENTIAL_MULTIPLIER", "DEFAULT_EXPONENTIAL_JITTER", "defaults", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/RemoteAutoVendedSettings;", "from", "source", "Lcom/disney/wdpro/opp/dine/common/data/config/model/MobileOrderAutoVendedSettings;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRemoteAutoVendedSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteAutoVendedSettings.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/RemoteAutoVendedSettings$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1#2:57\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RemoteAutoVendedSettings defaults() {
            return new RemoteAutoVendedSettings(10, 30.0d, 30.0d, 300.0d, 3.0d, 0.3d);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0026  */
        /* JADX WARN: Code duplicated, block: B:25:0x0046  */
        /* JADX WARN: Code duplicated, block: B:44:0x0078  */
        /* JADX WARN: Code duplicated, block: B:54:0x0096  */
        /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
        @NotNull
        public final RemoteAutoVendedSettings from(@Nullable MobileOrderAutoVendedSettings source) {
            int iIntValue;
            double dDoubleValue;
            double dDoubleValue2;
            double dDoubleValue3;
            double dDoubleValue4;
            Double jitter;
            Double multiplier;
            Double maxDelay;
            Double baseDelay;
            Double delay;
            if (source == null) {
                return defaults();
            }
            MobileOrderAutoVendedExponentialBackoff exponentialBackoff = source.getExponentialBackoff();
            MobileOrderAutoVendedLinearBackoff linearBackoff = source.getLinearBackoff();
            Integer maxRetries = source.getMaxRetries();
            if (maxRetries == null) {
                iIntValue = 10;
            } else {
                if (maxRetries.intValue() < 0) {
                    maxRetries = null;
                }
                if (maxRetries != null) {
                    iIntValue = maxRetries.intValue();
                } else {
                    iIntValue = 10;
                }
            }
            int i = iIntValue;
            double dDoubleValue5 = 30.0d;
            if (linearBackoff == null || (delay = linearBackoff.getDelay()) == null) {
                dDoubleValue = 30.0d;
            } else {
                if (delay.doubleValue() <= 0.0d) {
                    delay = null;
                }
                if (delay != null) {
                    dDoubleValue = delay.doubleValue();
                } else {
                    dDoubleValue = 30.0d;
                }
            }
            if (exponentialBackoff != null && (baseDelay = exponentialBackoff.getBaseDelay()) != null) {
                if (baseDelay.doubleValue() <= 0.0d) {
                    baseDelay = null;
                }
                if (baseDelay != null) {
                    dDoubleValue5 = baseDelay.doubleValue();
                }
            }
            if (exponentialBackoff == null || (maxDelay = exponentialBackoff.getMaxDelay()) == null) {
                dDoubleValue2 = 300.0d;
            } else {
                if (maxDelay.doubleValue() <= 0.0d) {
                    maxDelay = null;
                }
                if (maxDelay != null) {
                    dDoubleValue2 = maxDelay.doubleValue();
                } else {
                    dDoubleValue2 = 300.0d;
                }
            }
            if (exponentialBackoff == null || (multiplier = exponentialBackoff.getMultiplier()) == null) {
                dDoubleValue3 = 3.0d;
            } else {
                if (multiplier.doubleValue() <= 0.0d) {
                    multiplier = null;
                }
                if (multiplier != null) {
                    dDoubleValue3 = multiplier.doubleValue();
                } else {
                    dDoubleValue3 = 3.0d;
                }
            }
            if (exponentialBackoff == null || (jitter = exponentialBackoff.getJitter()) == null) {
                dDoubleValue4 = 0.3d;
            } else {
                Double d = jitter.doubleValue() >= 0.0d ? jitter : null;
                if (d != null) {
                    dDoubleValue4 = d.doubleValue();
                } else {
                    dDoubleValue4 = 0.3d;
                }
            }
            return new RemoteAutoVendedSettings(i, dDoubleValue, dDoubleValue5, dDoubleValue2, dDoubleValue3, dDoubleValue4);
        }

        private Companion() {
        }
    }

    public RemoteAutoVendedSettings(int i, double d, double d2, double d3, double d4, double d5) {
        this.maxRetries = i;
        this.linearDelaySeconds = d;
        this.exponentialBaseDelaySeconds = d2;
        this.exponentialMaxDelaySeconds = d3;
        this.exponentialMultiplier = d4;
        this.exponentialJitter = d5;
    }

    public static /* synthetic */ RemoteAutoVendedSettings copy$default(RemoteAutoVendedSettings remoteAutoVendedSettings, int i, double d, double d2, double d3, double d4, double d5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = remoteAutoVendedSettings.maxRetries;
        }
        if ((i2 & 2) != 0) {
            d = remoteAutoVendedSettings.linearDelaySeconds;
        }
        if ((i2 & 4) != 0) {
            d2 = remoteAutoVendedSettings.exponentialBaseDelaySeconds;
        }
        if ((i2 & 8) != 0) {
            d3 = remoteAutoVendedSettings.exponentialMaxDelaySeconds;
        }
        if ((i2 & 16) != 0) {
            d4 = remoteAutoVendedSettings.exponentialMultiplier;
        }
        if ((i2 & 32) != 0) {
            d5 = remoteAutoVendedSettings.exponentialJitter;
        }
        double d6 = d5;
        double d7 = d4;
        double d8 = d3;
        return remoteAutoVendedSettings.copy(i, d, d2, d8, d7, d6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMaxRetries() {
        return this.maxRetries;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLinearDelaySeconds() {
        return this.linearDelaySeconds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getExponentialBaseDelaySeconds() {
        return this.exponentialBaseDelaySeconds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getExponentialMaxDelaySeconds() {
        return this.exponentialMaxDelaySeconds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getExponentialMultiplier() {
        return this.exponentialMultiplier;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getExponentialJitter() {
        return this.exponentialJitter;
    }

    @NotNull
    public final RemoteAutoVendedSettings copy(int maxRetries, double linearDelaySeconds, double exponentialBaseDelaySeconds, double exponentialMaxDelaySeconds, double exponentialMultiplier, double exponentialJitter) {
        return new RemoteAutoVendedSettings(maxRetries, linearDelaySeconds, exponentialBaseDelaySeconds, exponentialMaxDelaySeconds, exponentialMultiplier, exponentialJitter);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteAutoVendedSettings)) {
            return false;
        }
        RemoteAutoVendedSettings remoteAutoVendedSettings = (RemoteAutoVendedSettings) other;
        return this.maxRetries == remoteAutoVendedSettings.maxRetries && Double.compare(this.linearDelaySeconds, remoteAutoVendedSettings.linearDelaySeconds) == 0 && Double.compare(this.exponentialBaseDelaySeconds, remoteAutoVendedSettings.exponentialBaseDelaySeconds) == 0 && Double.compare(this.exponentialMaxDelaySeconds, remoteAutoVendedSettings.exponentialMaxDelaySeconds) == 0 && Double.compare(this.exponentialMultiplier, remoteAutoVendedSettings.exponentialMultiplier) == 0 && Double.compare(this.exponentialJitter, remoteAutoVendedSettings.exponentialJitter) == 0;
    }

    public final double getExponentialBaseDelaySeconds() {
        return this.exponentialBaseDelaySeconds;
    }

    public final double getExponentialJitter() {
        return this.exponentialJitter;
    }

    public final double getExponentialMaxDelaySeconds() {
        return this.exponentialMaxDelaySeconds;
    }

    public final double getExponentialMultiplier() {
        return this.exponentialMultiplier;
    }

    public final double getLinearDelaySeconds() {
        return this.linearDelaySeconds;
    }

    public final int getMaxRetries() {
        return this.maxRetries;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.maxRetries) * 31) + Double.hashCode(this.linearDelaySeconds)) * 31) + Double.hashCode(this.exponentialBaseDelaySeconds)) * 31) + Double.hashCode(this.exponentialMaxDelaySeconds)) * 31) + Double.hashCode(this.exponentialMultiplier)) * 31) + Double.hashCode(this.exponentialJitter);
    }

    @NotNull
    public String toString() {
        return "RemoteAutoVendedSettings(maxRetries=" + this.maxRetries + ", linearDelaySeconds=" + this.linearDelaySeconds + ", exponentialBaseDelaySeconds=" + this.exponentialBaseDelaySeconds + ", exponentialMaxDelaySeconds=" + this.exponentialMaxDelaySeconds + ", exponentialMultiplier=" + this.exponentialMultiplier + ", exponentialJitter=" + this.exponentialJitter + ")";
    }
}
