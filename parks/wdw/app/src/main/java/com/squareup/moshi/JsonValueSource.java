package com.squareup.moshi;

import java.io.IOException;
import okio.BufferedSource;
import okio.e;
import okio.g;
import okio.q0;
import okio.r0;

/* JADX INFO: loaded from: classes31.dex */
final class JsonValueSource implements q0 {
    private final e buffer;
    private boolean closed;
    private long limit;
    private final e prefix;
    private final BufferedSource source;
    private int stackSize;
    private g state;
    static final g STATE_JSON = g.f("[]{}\"'/#");
    static final g STATE_SINGLE_QUOTED = g.f("'\\");
    static final g STATE_DOUBLE_QUOTED = g.f("\"\\");
    static final g STATE_END_OF_LINE_COMMENT = g.f("\r\n");
    static final g STATE_C_STYLE_COMMENT = g.f("*");
    static final g STATE_END_OF_JSON = g.e;

    JsonValueSource(BufferedSource bufferedSource) {
        this(bufferedSource, new e(), STATE_JSON, 0);
    }

    private void advanceLimit(long j) throws IOException {
        while (true) {
            long j2 = this.limit;
            if (j2 >= j) {
                return;
            }
            g gVar = this.state;
            g gVar2 = STATE_END_OF_JSON;
            if (gVar == gVar2) {
                return;
            }
            if (j2 == this.buffer.size()) {
                if (this.limit > 0) {
                    return;
                } else {
                    this.source.q1(1L);
                }
            }
            long jD0 = this.buffer.d0(this.state, this.limit);
            if (jD0 == -1) {
                this.limit = this.buffer.size();
            } else {
                byte bU = this.buffer.U(jD0);
                g gVar3 = this.state;
                g gVar4 = STATE_JSON;
                if (gVar3 == gVar4) {
                    if (bU == 34) {
                        this.state = STATE_DOUBLE_QUOTED;
                        this.limit = jD0 + 1;
                    } else if (bU == 35) {
                        this.state = STATE_END_OF_LINE_COMMENT;
                        this.limit = jD0 + 1;
                    } else if (bU == 39) {
                        this.state = STATE_SINGLE_QUOTED;
                        this.limit = jD0 + 1;
                    } else if (bU != 47) {
                        if (bU != 91) {
                            if (bU != 93) {
                                if (bU != 123) {
                                    if (bU != 125) {
                                    }
                                }
                            }
                            int i = this.stackSize - 1;
                            this.stackSize = i;
                            if (i == 0) {
                                this.state = gVar2;
                            }
                            this.limit = jD0 + 1;
                        }
                        this.stackSize++;
                        this.limit = jD0 + 1;
                    } else {
                        long j3 = 2 + jD0;
                        this.source.q1(j3);
                        long j4 = jD0 + 1;
                        byte bU2 = this.buffer.U(j4);
                        if (bU2 == 47) {
                            this.state = STATE_END_OF_LINE_COMMENT;
                            this.limit = j3;
                        } else if (bU2 == 42) {
                            this.state = STATE_C_STYLE_COMMENT;
                            this.limit = j3;
                        } else {
                            this.limit = j4;
                        }
                    }
                } else if (gVar3 == STATE_SINGLE_QUOTED || gVar3 == STATE_DOUBLE_QUOTED) {
                    if (bU == 92) {
                        long j5 = jD0 + 2;
                        this.source.q1(j5);
                        this.limit = j5;
                    } else {
                        if (this.stackSize > 0) {
                            gVar2 = gVar4;
                        }
                        this.state = gVar2;
                        this.limit = jD0 + 1;
                    }
                } else if (gVar3 == STATE_C_STYLE_COMMENT) {
                    long j6 = 2 + jD0;
                    this.source.q1(j6);
                    long j7 = jD0 + 1;
                    if (this.buffer.U(j7) == 47) {
                        this.limit = j6;
                        this.state = gVar4;
                    } else {
                        this.limit = j7;
                    }
                } else {
                    if (gVar3 != STATE_END_OF_LINE_COMMENT) {
                        throw new AssertionError();
                    }
                    this.limit = jD0 + 1;
                    this.state = gVar4;
                }
            }
        }
    }

    public void close() throws IOException {
        this.closed = true;
    }

    public void discard() throws IOException {
        this.closed = true;
        while (this.state != STATE_END_OF_JSON) {
            advanceLimit(8192L);
            this.source.skip(this.limit);
        }
    }

    public long read(e eVar, long j) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        if (!this.prefix.x1()) {
            long j2 = this.prefix.read(eVar, j);
            long j3 = j - j2;
            if (!this.buffer.x1()) {
                long j4 = read(eVar, j3);
                if (j4 != -1) {
                    return j4 + j2;
                }
            }
            return j2;
        }
        advanceLimit(j);
        long j5 = this.limit;
        if (j5 == 0) {
            if (this.state == STATE_END_OF_JSON) {
                return -1L;
            }
            throw new AssertionError();
        }
        long jMin = Math.min(j, j5);
        eVar.write(this.buffer, jMin);
        this.limit -= jMin;
        return jMin;
    }

    public r0 timeout() {
        return this.source.timeout();
    }

    JsonValueSource(BufferedSource bufferedSource, e eVar, g gVar, int i) {
        this.limit = 0L;
        this.closed = false;
        this.source = bufferedSource;
        this.buffer = bufferedSource.getBuffer();
        this.prefix = eVar;
        this.state = gVar;
        this.stackSize = i;
    }
}
