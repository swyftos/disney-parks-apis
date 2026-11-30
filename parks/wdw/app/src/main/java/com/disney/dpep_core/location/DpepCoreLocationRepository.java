package com.disney.dpep_core.location;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/dpep_core/location/DpepCoreLocationRepository;", C4Constants.LogDomain.DEFAULT, "countryCodeForCurrentLocation", C4Constants.LogDomain.DEFAULT, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enteredRegions", C4Constants.LogDomain.DEFAULT, "dpep_core_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface DpepCoreLocationRepository {
    @Nullable
    Object countryCodeForCurrentLocation(@NotNull Continuation<? super String> continuation);

    @Nullable
    Object enteredRegions(@NotNull Continuation<? super Set<String>> continuation);
}
