package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation;

import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LocationInteractor;", "", "validateBipaJurisdictionLocationRegions", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateGeoLocatedLens", "regionsLens", "", "", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LocationInteractor {
    @Nullable
    Object validateBipaJurisdictionLocationRegions(@NotNull Continuation<? super Boolean> continuation);

    @Nullable
    Object validateGeoLocatedLens(@NotNull Set<String> set, @NotNull Continuation<? super Boolean> continuation);
}
