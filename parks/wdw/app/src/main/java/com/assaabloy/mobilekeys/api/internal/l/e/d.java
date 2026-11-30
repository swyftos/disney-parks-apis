package com.assaabloy.mobilekeys.api.internal.l.e;

import com.assaabloy.mobilekeys.api.secureelement.AsynchronousUninstallParameters;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementConnection;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.SessionParameters;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.Oid;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class d implements a {

    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.b.e c;

    @NotNull
    public a d;

    public d(@NotNull a aVar, @NotNull com.assaabloy.mobilekeys.api.internal.b.e eVar) {
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.c = eVar;
        this.d = aVar;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final ReaderSession a(@NotNull byte[] bArr, boolean z) {
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        this.c.d();
        return this.d.a(bArr, z);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final Session b(@NotNull SessionParameters sessionParameters) throws SessionException {
        Intrinsics.checkNotNullParameter(sessionParameters, ResidentOffersDataFactory.EMPTY_STRING);
        this.c.d();
        return this.d.b(sessionParameters);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final byte[] c() {
        return this.d.c();
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final SecureElementConnection.UninstallResult d(@Nullable AsynchronousUninstallParameters asynchronousUninstallParameters) {
        this.c.d();
        return this.d.d(asynchronousUninstallParameters);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.l.e e(@NotNull com.assaabloy.mobilekeys.api.internal.l.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.c.d();
        return this.d.e(bVar);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    public final boolean a() {
        return this.d.a();
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    public final void d(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        this.d.d(str);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final List<KeyNumber> e(@NotNull Oid oid) {
        Intrinsics.checkNotNullParameter(oid, ResidentOffersDataFactory.EMPTY_STRING);
        return this.d.e(oid);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    public final void a(@Nullable byte[] bArr) {
        this.d.a(bArr);
    }
}
