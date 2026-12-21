package com.appdynamics.eumagent.runtime.p000private;

import ch.qos.logback.core.CoreConstants;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class o extends h {
    private String b;

    public o(long j, String str) {
        super(j);
        this.b = str;
    }

    public String toString() {
        return "SerializedBeacon{\"contents\":{" + this.b + CoreConstants.CURLY_RIGHT + CoreConstants.CURLY_RIGHT;
    }

    @Override // com.appdynamics.eumagent.runtime.p000private.h
    public final void a(Writer writer) throws IOException {
        writer.append((CharSequence) this.b);
    }

    @Override // com.appdynamics.eumagent.runtime.p000private.h
    public final String a() {
        return this.b;
    }

    public static class a {
        public o a(long j, String str) {
            return new o(j, str);
        }
    }
}
