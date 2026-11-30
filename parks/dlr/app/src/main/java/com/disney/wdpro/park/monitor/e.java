package com.disney.wdpro.park.monitor;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR$\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u0015¨\u0006!"}, d2 = {"Lcom/disney/wdpro/park/monitor/e;", "", "", "decayConstant", "<init>", "(D)V", "", "bytes", "timeInMs", "", "a", "(JJ)Z", "", "c", "()V", "Lcom/disney/wdpro/park/monitor/p;", "b", "()Lcom/disney/wdpro/park/monitor/p;", "D", "", "cutover", "I", "value", "totalTimeInMs", "J", "getTotalTimeInMs", "()J", "totalBytes", "getTotalBytes", "average", "getAverage", "()D", "count", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class e {
    private double average;
    private int count;
    private final int cutover;
    private final double decayConstant;
    private long totalBytes;
    private long totalTimeInMs;

    public e(double d) {
        this.decayConstant = d;
        this.cutover = d == 0.0d ? Integer.MAX_VALUE : (int) Math.ceil(((double) 1) / d);
        this.average = -1.0d;
    }

    public final boolean a(long bytes, long timeInMs) {
        if (timeInMs == 0) {
            return false;
        }
        this.totalBytes += bytes;
        this.totalTimeInMs += timeInMs;
        double dExp = ((bytes * 1.0d) / timeInMs) * ((double) 8);
        double d = ((double) 1) - this.decayConstant;
        int i = this.count;
        if (i > this.cutover) {
            dExp = Math.exp((d * Math.log(this.average)) + (this.decayConstant * Math.log(dExp)));
        } else if (i > 0) {
            double d2 = (d * ((double) i)) / (((double) i) + 1.0d);
            dExp = Math.exp((d2 * Math.log(this.average)) + ((1.0d - d2) * Math.log(dExp)));
        }
        this.average = dExp;
        this.count++;
        return true;
    }

    @NotNull
    public final SpeedInfo b() {
        return new SpeedInfo(this.totalTimeInMs, this.totalBytes, this.average);
    }

    public final void c() {
        this.totalBytes = 0L;
        this.totalTimeInMs = 0L;
        this.average = -1.0d;
        this.count = 0;
    }
}
