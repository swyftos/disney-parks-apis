package com.newrelic.agent.android.stats;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class TicToc {
    private long endTime;
    private long startTime;
    private State state;

    protected enum State {
        STOPPED,
        STARTED
    }

    public long duration() {
        return this.state == State.STARTED ? peek() : this.endTime - this.startTime;
    }

    protected long getEndTime() {
        return this.endTime;
    }

    protected long getStartTime() {
        return this.startTime;
    }

    protected State getState() {
        return this.state;
    }

    public long peek() {
        long jConvert = TimeUnit.MILLISECONDS.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
        if (this.state == State.STARTED) {
            return jConvert - this.startTime;
        }
        return 0L;
    }

    protected void setEndTime(long j) {
        this.endTime = j;
    }

    protected void setStartTime(long j) {
        this.startTime = j;
    }

    protected void setState(State state) {
        this.state = state;
    }

    public TicToc tic() {
        this.state = State.STARTED;
        this.startTime = TimeUnit.MILLISECONDS.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
        return this;
    }

    public long toc() {
        long jConvert = TimeUnit.MILLISECONDS.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
        this.endTime = jConvert;
        if (this.state != State.STARTED) {
            return -1L;
        }
        this.state = State.STOPPED;
        return jConvert - this.startTime;
    }
}
