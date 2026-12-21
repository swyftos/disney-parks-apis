package cucumber.runtime;

import cucumber.api.TypeRegistry;
import cucumber.api.TypeRegistryConfigurer;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class DefaultTypeRegistryConfiguration implements TypeRegistryConfigurer, io.cucumber.core.api.TypeRegistryConfigurer {
    @Override // cucumber.api.TypeRegistryConfigurer
    public void configureTypeRegistry(TypeRegistry typeRegistry) {
    }

    @Override // io.cucumber.core.api.TypeRegistryConfigurer
    public void configureTypeRegistry(io.cucumber.core.api.TypeRegistry typeRegistry) {
    }

    @Override // cucumber.api.TypeRegistryConfigurer, io.cucumber.core.api.TypeRegistryConfigurer
    public Locale locale() {
        return Locale.ENGLISH;
    }
}
