package com.disney.wdpro.sag.common.domain.usecase;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.util.SagSharedPreferencesManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\b\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/common/domain/usecase/IsTutorialAlreadySeenUseCase;", "", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "preferencesManager", "Lcom/disney/wdpro/sag/util/SagSharedPreferencesManager;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/sag/util/SagSharedPreferencesManager;)V", "invoke", "", "scan-and-go-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IsTutorialAlreadySeenUseCase {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final SagSharedPreferencesManager preferencesManager;

    @Inject
    public IsTutorialAlreadySeenUseCase(@NotNull AuthenticationManager authenticationManager, @NotNull SagSharedPreferencesManager sagSharedPreferencesManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(sagSharedPreferencesManager, "preferencesManager");
        this.authenticationManager = authenticationManager;
        this.preferencesManager = sagSharedPreferencesManager;
    }

    public final boolean invoke() {
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null || userSwid.length() == 0) {
            return false;
        }
        return SagSharedPreferencesManager.getBooleanOrDefault$default(this.preferencesManager, userSwid, false, 2, null);
    }
}
