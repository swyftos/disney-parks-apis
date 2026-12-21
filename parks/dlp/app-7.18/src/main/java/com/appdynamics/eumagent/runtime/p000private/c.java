package com.appdynamics.eumagent.runtime.p000private;

import com.amplitude.android.migration.DatabaseConstants;
import com.appdynamics.repacked.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class c extends j {
    private c(cs csVar) {
        super("system-event", csVar);
    }

    public c() {
        this(new cs());
    }

    @Override // com.appdynamics.eumagent.runtime.p000private.j
    public final void a(JsonWriter jsonWriter) throws IOException {
        jsonWriter.name(DatabaseConstants.EVENT_FIELD).value("Agent Init");
    }
}
