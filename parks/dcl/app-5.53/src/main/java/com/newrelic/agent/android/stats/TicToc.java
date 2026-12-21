package com.newrelic.agent.android.stats;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class TicToc {
    private long endTime;
    private long startTime;
    private State state;

    protected enum State {
        STOPPED,
        STARTED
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

    public long peek() {
        long jConvert = TimeUnit.MILLISECONDS.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
        if (this.state == State.STARTED) {
            return jConvert - this.startTime;
        }
        return 0L;
    }

    protected long getStartTime() {
        return this.startTime;
    }

    protected void setStartTime(long j) {
        this.startTime = j;
    }

    protected long getEndTime() {
        return this.endTime;
    }

    protected void setEndTime(long j) {
        this.endTime = j;
    }

    protected State getState() {
        return this.state;
    }

    protected void setState(State state) {
        this.state = state;
    }

    public long duration() {
        return this.state == State.STARTED ? peek() : System.currentTimeMillis() - this.startTime;
    }
}
