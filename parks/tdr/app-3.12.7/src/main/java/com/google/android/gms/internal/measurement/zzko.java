package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class zzko extends IOException {
    public zzko(String str) {
        super(str);
    }

    static zzkn a() {
        return new zzkn("Protocol message tag had invalid wire type.");
    }

    static zzko b() {
        return new zzko("Protocol message contained an invalid tag (zero).");
    }

    static zzko c() {
        return new zzko("Protocol message had invalid UTF-8.");
    }

    static zzko d() {
        return new zzko("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static zzko e() {
        return new zzko("Failed to parse the message.");
    }

    static zzko f() {
        return new zzko("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
