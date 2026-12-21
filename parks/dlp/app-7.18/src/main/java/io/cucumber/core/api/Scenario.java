package io.cucumber.core.api;

import io.cucumber.core.event.Status;
import java.util.Collection;
import org.apiguardian.api.API;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@API(status = API.Status.STABLE)
public interface Scenario {
    void embed(byte[] bArr, String str);

    void embed(byte[] bArr, String str, String str2);

    String getId();

    Integer getLine();

    String getName();

    Collection<String> getSourceTagNames();

    Status getStatus();

    String getUri();

    boolean isFailed();

    void write(String str);
}
