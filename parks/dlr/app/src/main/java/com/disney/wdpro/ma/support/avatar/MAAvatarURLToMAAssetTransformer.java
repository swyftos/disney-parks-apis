package com.disney.wdpro.ma.support.avatar;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦\u0002¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/avatar/MAAvatarURLToMAAssetTransformer;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "invoke", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "url", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "ma-avatar_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAAvatarURLToMAAssetTransformer {
    @NotNull
    MAAssetType invoke(@NotNull String url);
}
