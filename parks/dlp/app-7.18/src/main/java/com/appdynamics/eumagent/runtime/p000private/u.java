package com.appdynamics.eumagent.runtime.p000private;

import com.appdynamics.repacked.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class u extends j {
    private StackTraceElement[] i;

    public u(cs csVar, cs csVar2, StackTraceElement[] stackTraceElementArr) {
        super("anr", csVar, csVar2);
        this.i = stackTraceElementArr;
    }

    @Override // com.appdynamics.eumagent.runtime.p000private.j
    public final void a(JsonWriter jsonWriter) throws IOException {
        if (this.i == null) {
            return;
        }
        jsonWriter.name("javaStackTrace");
        bz.a(jsonWriter, this.i);
    }
}
