package com.allegion.accesssdk.assemblies;

import com.allegion.accesssdk.actions.BLEManagerFactory;
import com.allegion.accesssdk.interfaces.AccountManagement;
import com.allegion.accesssdk.interfaces.EnrollmentManagement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/allegion/accesssdk/assemblies/AuthenticationManagerDependenciesAssembly;", "Lcom/allegion/accesssdk/assemblies/ManagerDependenciesAssembly;", "managerFactory", "Lcom/allegion/accesssdk/actions/BLEManagerFactory;", "(Lcom/allegion/accesssdk/actions/BLEManagerFactory;)V", "accountManager", "Lcom/allegion/accesssdk/interfaces/AccountManagement;", "getAccountManager", "()Lcom/allegion/accesssdk/interfaces/AccountManagement;", "enrollmentManager", "Lcom/allegion/accesssdk/interfaces/EnrollmentManagement;", "getEnrollmentManager", "()Lcom/allegion/accesssdk/interfaces/EnrollmentManagement;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AuthenticationManagerDependenciesAssembly extends ManagerDependenciesAssembly {

    @NotNull
    private final AccountManagement accountManager;

    @NotNull
    private final EnrollmentManagement enrollmentManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationManagerDependenciesAssembly(@NotNull BLEManagerFactory bLEManagerFactory) {
        super(bLEManagerFactory);
        Intrinsics.checkNotNullParameter(bLEManagerFactory, "managerFactory");
        this.accountManager = bLEManagerFactory.getSingletonManagerFactory().getInitializableAccountManager();
        this.enrollmentManager = bLEManagerFactory.getEnrollmentManager();
    }

    @NotNull
    public final AccountManagement getAccountManager() {
        return this.accountManager;
    }

    @NotNull
    public final EnrollmentManagement getEnrollmentManager() {
        return this.enrollmentManager;
    }
}
