package io.cucumber.junit;

import android.content.Context;
import cucumber.runtime.io.Resource;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public final class AndroidResource implements Resource {
    private final Context context;
    private final URI path;
    private final String pathInAssets;

    AndroidResource(Context context, URI uri) {
        this.context = context;
        this.path = uri;
        this.pathInAssets = uri.getSchemeSpecificPart();
    }

    @Override // cucumber.runtime.io.Resource
    public URI getPath() {
        return this.path;
    }

    @Override // cucumber.runtime.io.Resource
    public InputStream getInputStream() throws IOException {
        return this.context.getAssets().open(this.pathInAssets, 0);
    }

    public String toString() {
        return "AndroidResource (" + this.pathInAssets + ")";
    }
}
