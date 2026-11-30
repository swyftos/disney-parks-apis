package org.apache.tika.pipes;

import dq0.e;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class LoggingPipesReporter extends PipesReporter {
    dq0.c LOGGER = e.l(LoggingPipesReporter.class);

    @Override // org.apache.tika.pipes.PipesReporter
    public void error(Throwable th) {
        this.LOGGER.error("pipes error", th);
    }

    @Override // org.apache.tika.pipes.PipesReporter
    public void report(FetchEmitTuple fetchEmitTuple, PipesResult pipesResult, long j) {
        this.LOGGER.u("{} {} {}", fetchEmitTuple, pipesResult, Long.valueOf(j));
    }

    @Override // org.apache.tika.pipes.PipesReporter
    public void error(String str) {
        this.LOGGER.n("error {}", str);
    }
}
