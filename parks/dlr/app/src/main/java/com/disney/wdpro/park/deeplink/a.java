package com.disney.wdpro.park.deeplink;

import android.app.Application;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/deeplink/a;", "Lcom/disney/wdpro/park/deeplink/w;", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/park/deeplink/h;", "branchIoEnvironment", "Lcom/disney/wdpro/park/settings/u;", "parkLibSecretConfig", "<init>", "(Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/park/deeplink/h;Lcom/disney/wdpro/park/settings/u;)V", "Landroid/app/Application;", "application", "", "a", "(Landroid/app/Application;)V", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/park/deeplink/h;", "Lcom/disney/wdpro/park/settings/u;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements w {
    public static final int $stable = 8;

    @NotNull
    private final h branchIoEnvironment;

    @NotNull
    private final com.disney.wdpro.commons.n parkAppConfiguration;

    @NotNull
    private final com.disney.wdpro.park.settings.u parkLibSecretConfig;

    @Inject
    public a(@NotNull com.disney.wdpro.commons.n nVar, @NotNull h hVar, @NotNull com.disney.wdpro.park.settings.u uVar) {
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(hVar, "branchIoEnvironment");
        Intrinsics.checkNotNullParameter(uVar, "parkLibSecretConfig");
        this.parkAppConfiguration = nVar;
        this.branchIoEnvironment = hVar;
        this.parkLibSecretConfig = uVar;
    }

    @Override // com.disney.wdpro.park.deeplink.w
    public void a(@NotNull Application application) {
        String branchIoKey;
        Intrinsics.checkNotNullParameter(application, "application");
        if (!this.parkAppConfiguration.j()) {
            hl0.c.u();
        }
        if (this.parkLibSecretConfig.getBranchIoTestEnabled()) {
            hl0.c.w();
            branchIoKey = this.branchIoEnvironment.getBranchIoTestKey();
        } else {
            branchIoKey = this.branchIoEnvironment.getBranchIoKey();
        }
        if (branchIoKey != null) {
            hl0.c.G(application, branchIoKey);
        }
    }
}
