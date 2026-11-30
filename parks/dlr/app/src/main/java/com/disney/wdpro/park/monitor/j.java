package com.disney.wdpro.park.monitor;

import android.net.TrafficStats;
import android.os.SystemClock;
import java.util.HashMap;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J)\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018`\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u0003R\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010&R\u0016\u0010(\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010)\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\"¨\u0006,"}, d2 = {"Lcom/disney/wdpro/park/monitor/j;", "", "<init>", "()V", "", "c", "Lcom/disney/wdpro/park/monitor/e;", "downloadAverage", "", "bytes", "timeInMs", "b", "(Lcom/disney/wdpro/park/monitor/e;JJ)V", "Lcom/disney/wdpro/park/monitor/d;", "callType", "i", "(Lcom/disney/wdpro/park/monitor/d;)V", "j", "Lcom/disney/wdpro/park/monitor/p;", "g", "()Lcom/disney/wdpro/park/monitor/p;", "f", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "e", "()Ljava/util/HashMap;", "h", "downloadWifiBandwidth", "Lcom/disney/wdpro/park/monitor/e;", "downloadMobileBandwidth", "Lcom/disney/wdpro/park/monitor/c;", "callsCount", "Lcom/disney/wdpro/park/monitor/c;", "samplingCounter", "I", "lastTimeReading", "J", "previousBytes", "previousMobileBytes", "samplingCallsCount", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j {
    public static final int BYTES_TO_BITS = 8;
    public static final double DEFAULT_DECAY_CONSTANT = 0.05d;
    private long lastTimeReading;
    private int samplingCounter;
    public static final int $stable = 8;

    @NotNull
    private final e downloadWifiBandwidth = new e(0.05d);

    @NotNull
    private final e downloadMobileBandwidth = new e(0.05d);

    @NotNull
    private final c callsCount = new c();
    private long previousBytes = -1;
    private long previousMobileBytes = -1;

    @NotNull
    private final c samplingCallsCount = new c();

    private final void b(e downloadAverage, long bytes, long timeInMs) {
        if (downloadAverage.a(bytes, timeInMs)) {
            this.callsCount.a(this.samplingCallsCount);
        }
        this.samplingCallsCount.e();
    }

    private final void c() {
        j jVar;
        CollectionsKt.joinToString$default(MapsKt.toList(this.samplingCallsCount.b()), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.park.monitor.i
            public final Object invoke(Object obj) {
                return j.d((Pair) obj);
            }
        }, 30, (Object) null);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.lastTimeReading;
        long totalRxBytes = TrafficStats.getTotalRxBytes();
        long mobileRxBytes = TrafficStats.getMobileRxBytes() - this.previousMobileBytes;
        if (mobileRxBytes > 0) {
            totalRxBytes -= mobileRxBytes;
            jVar = this;
            jVar.b(this.downloadMobileBandwidth, mobileRxBytes, jElapsedRealtime);
        } else {
            jVar = this;
        }
        jVar.b(jVar.downloadWifiBandwidth, totalRxBytes - jVar.previousBytes, jElapsedRealtime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "it");
        return pair.getFirst() + ": " + pair.getSecond();
    }

    @NotNull
    public final synchronized HashMap<String, Integer> e() {
        return this.callsCount.b();
    }

    @NotNull
    public final synchronized SpeedInfo f() {
        return this.downloadMobileBandwidth.b();
    }

    @NotNull
    public final synchronized SpeedInfo g() {
        return this.downloadWifiBandwidth.b();
    }

    public final void h() {
        this.downloadWifiBandwidth.c();
        this.downloadMobileBandwidth.c();
        this.samplingCounter = 0;
        this.callsCount.e();
    }

    public final synchronized void i(@NotNull d callType) {
        try {
            Intrinsics.checkNotNullParameter(callType, "callType");
            int i = this.samplingCounter;
            this.samplingCounter = i + 1;
            if (i == 0) {
                this.lastTimeReading = SystemClock.elapsedRealtime();
                this.previousMobileBytes = TrafficStats.getMobileRxBytes();
                this.previousBytes = TrafficStats.getTotalRxBytes();
            }
            this.samplingCallsCount.d(callType);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void j() {
        int i = this.samplingCounter;
        if (i > 0) {
            int i2 = i - 1;
            this.samplingCounter = i2;
            if (i2 == 0) {
                c();
            }
        }
    }
}
