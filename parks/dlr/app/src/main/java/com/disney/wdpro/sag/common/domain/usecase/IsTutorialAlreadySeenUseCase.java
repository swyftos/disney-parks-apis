package com.disney.wdpro.sag.common.domain.usecase;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.SagSharedPreferencesManager;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/sag/common/domain/usecase/IsTutorialAlreadySeenUseCase;", "", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/sag/util/SagSharedPreferencesManager;", "preferencesManager", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/sag/util/SagSharedPreferencesManager;)V", "", "invoke", "()Z", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/sag/util/SagSharedPreferencesManager;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class IsTutorialAlreadySeenUseCase {
    public static final int $stable = 8;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final SagSharedPreferencesManager preferencesManager;

    @Inject
    public IsTutorialAlreadySeenUseCase(@NotNull f fVar, @NotNull SagSharedPreferencesManager sagSharedPreferencesManager) {
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(sagSharedPreferencesManager, "preferencesManager");
        this.authenticationManager = fVar;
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
