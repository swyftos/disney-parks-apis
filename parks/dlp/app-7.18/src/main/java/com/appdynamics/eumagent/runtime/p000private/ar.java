package com.appdynamics.eumagent.runtime.p000private;

import com.appdynamics.repacked.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class ar extends j {
    private String i;
    private Throwable j;
    private int k;

    public ar(String str, Throwable th, int i) {
        super("log-event", new cs());
        this.i = str;
        this.j = th;
        this.k = i;
    }

    @Override // com.appdynamics.eumagent.runtime.p000private.j
    public final void a(JsonWriter jsonWriter) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append(this.i);
        sb.append("\n");
        sb.append(ct.b(this.j));
        if (this.k > 0) {
            sb.append("\n");
            sb.append("Dropped ");
            sb.append(this.k);
            sb.append(" previous log messages.");
            jsonWriter.name("droppedMessages").value(this.k);
        }
        jsonWriter.name("text").value(sb.toString());
    }
}
