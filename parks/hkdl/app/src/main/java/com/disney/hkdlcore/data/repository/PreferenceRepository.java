package com.disney.hkdlcore.data.repository;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.LocalPreferenceDataSource;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/hkdlcore/data/repository/PreferenceRepository;", C4Constants.LogDomain.DEFAULT, "localPreferenceDataSource", "Lcom/disney/hkdlcore/data/datasource/LocalPreferenceDataSource;", "<init>", "(Lcom/disney/hkdlcore/data/datasource/LocalPreferenceDataSource;)V", "getPreferenceString", C4Constants.LogDomain.DEFAULT, "key", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPreferenceString", C4Constants.LogDomain.DEFAULT, "dateString", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removePreferenceString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PreferenceRepository {
    public static final int $stable = 8;
    private final LocalPreferenceDataSource localPreferenceDataSource;

    @Inject
    public PreferenceRepository(LocalPreferenceDataSource localPreferenceDataSource) {
        Intrinsics.checkNotNullParameter(localPreferenceDataSource, "localPreferenceDataSource");
        this.localPreferenceDataSource = localPreferenceDataSource;
    }

    public final Object getPreferenceString(String str, Continuation<? super String> continuation) {
        return this.localPreferenceDataSource.getPreferenceString(str, continuation);
    }

    public final Object removePreferenceString(String str, Continuation<? super Unit> continuation) {
        Object objRemovePreferenceString = this.localPreferenceDataSource.removePreferenceString(str, continuation);
        return objRemovePreferenceString == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemovePreferenceString : Unit.INSTANCE;
    }

    public final Object setPreferenceString(String str, String str2, Continuation<? super Unit> continuation) {
        Object preferenceString = this.localPreferenceDataSource.setPreferenceString(str, str2, continuation);
        return preferenceString == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? preferenceString : Unit.INSTANCE;
    }
}
