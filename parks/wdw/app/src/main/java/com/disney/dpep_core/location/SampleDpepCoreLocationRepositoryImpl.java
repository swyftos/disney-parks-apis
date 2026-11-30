package com.disney.dpep_core.location;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/disney/dpep_core/location/SampleDpepCoreLocationRepositoryImpl;", "Lcom/disney/dpep_core/location/DpepCoreLocationRepository;", "<init>", "()V", "countryCodeForCurrentLocation", C4Constants.LogDomain.DEFAULT, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enteredRegions", C4Constants.LogDomain.DEFAULT, "dpep_core_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class SampleDpepCoreLocationRepositoryImpl implements DpepCoreLocationRepository {
    @Inject
    public SampleDpepCoreLocationRepositoryImpl() {
    }

    @Override // com.disney.dpep_core.location.DpepCoreLocationRepository
    @Nullable
    public Object countryCodeForCurrentLocation(@NotNull Continuation<? super String> continuation) {
        return "mock-US";
    }

    @Override // com.disney.dpep_core.location.DpepCoreLocationRepository
    @Nullable
    public Object enteredRegions(@NotNull Continuation<? super Set<String>> continuation) {
        return SetsKt.setOf(new String[]{"mock-reg-1", "mock-reg-2"});
    }
}
