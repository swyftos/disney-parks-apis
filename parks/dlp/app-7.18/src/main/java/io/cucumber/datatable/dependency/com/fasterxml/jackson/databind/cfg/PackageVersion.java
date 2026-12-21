package io.cucumber.datatable.dependency.com.fasterxml.jackson.databind.cfg;

import io.cucumber.datatable.dependency.com.fasterxml.jackson.core.Version;
import io.cucumber.datatable.dependency.com.fasterxml.jackson.core.Versioned;
import io.cucumber.datatable.dependency.com.fasterxml.jackson.core.util.VersionUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public final class PackageVersion implements Versioned {
    public static final Version VERSION = VersionUtil.parseVersion("2.9.9", "io.cucumber.datatable.dependency.com.fasterxml.jackson.core", "jackson-databind");

    @Override // io.cucumber.datatable.dependency.com.fasterxml.jackson.core.Versioned
    public Version version() {
        return VERSION;
    }
}
