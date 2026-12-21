package com.appdynamics.eumagent.runtime.p000private;

import com.amplitude.android.migration.DatabaseConstants;
import com.appdynamics.repacked.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class cc extends j {
    private UUID i;
    private String j;
    private String k;

    public cc(String str, String str2, UUID uuid, cs csVar, cs csVar2) {
        super("ui", csVar, csVar2);
        this.j = str;
        this.k = str2;
        this.i = uuid;
    }

    @Override // com.appdynamics.eumagent.runtime.p000private.j
    public final void a(JsonWriter jsonWriter) throws IOException {
        jsonWriter.name(DatabaseConstants.EVENT_FIELD).value(this.k);
        jsonWriter.name("fragmentName").value(this.j);
        jsonWriter.name("fragmentUuid").value(this.i.toString().toLowerCase());
    }
}
