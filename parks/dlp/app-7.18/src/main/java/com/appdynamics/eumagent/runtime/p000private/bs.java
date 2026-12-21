package com.appdynamics.eumagent.runtime.p000private;

import com.amplitude.android.migration.DatabaseConstants;
import com.appdynamics.repacked.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class bs extends j {
    private UUID i;
    private String j;
    private String k;

    public bs(String str, cs csVar, cs csVar2, UUID uuid, String str2) {
        super("ui", csVar, csVar2);
        this.j = str;
        this.i = uuid;
        this.k = str2;
    }

    @Override // com.appdynamics.eumagent.runtime.p000private.j
    public final void a(JsonWriter jsonWriter) throws IOException {
        jsonWriter.name(DatabaseConstants.EVENT_FIELD).value(this.k);
        jsonWriter.name("sessionFrameName").value(this.j);
        jsonWriter.name("sessionFrameUuid").value(this.i.toString().toLowerCase());
    }
}
