package com.assaabloy.mobilekeys.endpointApi.dto;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class PollForMoreData extends SetupCommand {
    private long pollIntervalMillis;

    public PollForMoreData() {
        super(SetupCommandType.POLL);
    }

    public long getPollIntervalMillis() {
        return this.pollIntervalMillis;
    }

    public void setPollIntervalMillis(long j) {
        this.pollIntervalMillis = j;
    }

    public PollForMoreData withPollIntervalMillis(long j) {
        setPollIntervalMillis(j);
        return this;
    }
}
