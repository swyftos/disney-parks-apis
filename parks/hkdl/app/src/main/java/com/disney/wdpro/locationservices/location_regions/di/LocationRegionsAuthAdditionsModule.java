package com.disney.wdpro.locationservices.location_regions.di;

import com.couchbase.lite.internal.core.C4Constants;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nx.a;
import nx.b;
import nx.c;
import nx.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/di/LocationRegionsAuthAdditionsModule;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lnx/c;", "provideSwidSanitizer", "()Lnx/c;", "Lnx/b;", "magicAccessAuthProvider", "swidSanitizer", "Lnx/a;", "provideDisneyMagicAuth", "(Lnx/b;Lnx/c;)Lnx/a;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LocationRegionsAuthAdditionsModule {
    @Singleton
    public final a provideDisneyMagicAuth(b magicAccessAuthProvider, c swidSanitizer) {
        Intrinsics.checkNotNullParameter(magicAccessAuthProvider, "magicAccessAuthProvider");
        Intrinsics.checkNotNullParameter(swidSanitizer, "swidSanitizer");
        return new a(magicAccessAuthProvider, swidSanitizer);
    }

    @Singleton
    public final c provideSwidSanitizer() {
        return new d();
    }
}
