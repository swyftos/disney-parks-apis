package com.assaabloy.mobilekeys.api.hce;

import com.assaabloy.mobilekeys.api.ReaderConnectionEventType;
import com.assaabloy.mobilekeys.api.ReaderConnectionInfoType;
import νεββρλνλοϕγώγθθ.ϖϖχχϖϖχ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class HceConnectionEvent {
    private final ReaderConnectionEventType eventType;
    private final ReaderConnectionInfoType info;
    private final int status;

    public HceConnectionEvent(ϖϖχχϖϖχ r1, ReaderConnectionEventType readerConnectionEventType, int i, ReaderConnectionInfoType readerConnectionInfoType) {
        this.eventType = readerConnectionEventType;
        this.status = i;
        this.info = readerConnectionInfoType;
    }

    public ReaderConnectionEventType getEventType() {
        return this.eventType;
    }

    public ReaderConnectionInfoType getInfo() {
        return this.info;
    }

    public int getStatus() {
        return this.status;
    }
}
