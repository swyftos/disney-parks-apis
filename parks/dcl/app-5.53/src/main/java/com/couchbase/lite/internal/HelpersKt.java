package com.couchbase.lite.internal;

import com.couchbase.lite.Collection;
import com.couchbase.lite.CollectionConfiguration;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: Helpers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0000¨\u0006\u0006"}, d2 = {"getCollectionConfigs", "", "Lcom/couchbase/lite/Collection;", "Lcom/couchbase/lite/CollectionConfiguration;", "config", "Lcom/couchbase/lite/internal/BaseReplicatorConfiguration;", "couchbase-lite-android-ee-ktx-3.2.4-2_release"}, k = 2, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HelpersKt {
    public static final Map<Collection, CollectionConfiguration> getCollectionConfigs(BaseReplicatorConfiguration baseReplicatorConfiguration) {
        Map<Collection, CollectionConfiguration> map = baseReplicatorConfiguration != null ? baseReplicatorConfiguration.collectionConfigurations : null;
        if (map == null || map.isEmpty()) {
            return null;
        }
        return map;
    }
}
