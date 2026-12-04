package io.cucumber.core.api;

import java.util.Locale;
import org.apiguardian.api.API;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
@API(status = API.Status.STABLE)
public interface TypeRegistryConfigurer {
    void configureTypeRegistry(TypeRegistry typeRegistry);

    Locale locale();
}
