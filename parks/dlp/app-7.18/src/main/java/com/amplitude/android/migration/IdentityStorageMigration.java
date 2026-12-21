package com.amplitude.android.migration;

import com.amplitude.common.Logger;
import com.amplitude.core.events.Plan;
import com.amplitude.id.Identity;
import com.amplitude.id.IdentityStorage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amplitude/android/migration/IdentityStorageMigration;", "", Plan.AMP_PLAN_SOURCE, "Lcom/amplitude/id/IdentityStorage;", "destination", "logger", "Lcom/amplitude/common/Logger;", "(Lcom/amplitude/id/IdentityStorage;Lcom/amplitude/id/IdentityStorage;Lcom/amplitude/common/Logger;)V", "execute", "", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IdentityStorageMigration {
    private final IdentityStorage destination;
    private final Logger logger;
    private final IdentityStorage source;

    public IdentityStorageMigration(@NotNull IdentityStorage identityStorage, @NotNull IdentityStorage identityStorage2, @NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(identityStorage, Plan.AMP_PLAN_SOURCE);
        Intrinsics.checkNotNullParameter(identityStorage2, "destination");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.source = identityStorage;
        this.destination = identityStorage2;
        this.logger = logger;
    }

    public final void execute() {
        try {
            Identity identityLoad = this.source.load();
            this.logger.debug("Loaded old identity: " + identityLoad);
            if (identityLoad.getUserId() != null) {
                this.destination.saveUserId(identityLoad.getUserId());
            }
            if (identityLoad.getDeviceId() != null) {
                this.destination.saveDeviceId(identityLoad.getDeviceId());
            }
        } catch (Exception e) {
            this.logger.error("Unable to migrate file identity storage: " + e.getMessage());
        }
    }
}
