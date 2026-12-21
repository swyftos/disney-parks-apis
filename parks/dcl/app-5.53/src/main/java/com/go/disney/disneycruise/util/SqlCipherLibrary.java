package com.go.disney.disneycruise.util;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;

/* JADX INFO: compiled from: DbCipherUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/util/SqlCipherLibrary;", "", "<init>", "()V", "loaded", "", "ensureLoaded", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class SqlCipherLibrary {
    private static boolean loaded;
    public static final SqlCipherLibrary INSTANCE = new SqlCipherLibrary();
    public static final int $stable = 8;

    private SqlCipherLibrary() {
    }

    public final synchronized void ensureLoaded() {
        if (!loaded) {
            System.loadLibrary("sqlcipher");
            loaded = true;
        }
    }
}
