package com.adobe.marketing.mobile.internal.migration;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.ServiceProvider;
import kotlin.Metadata;

/* JADX INFO: compiled from: V5LegacyCleaner.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/internal/migration/V5LegacyCleaner;", "", "()V", "cleanup", "", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class V5LegacyCleaner {
    public static final V5LegacyCleaner INSTANCE = new V5LegacyCleaner();

    private V5LegacyCleaner() {
    }

    public final void cleanup() {
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(MigrationConstants.V5.MobileServices.DATASTORE_NAME);
        if (namedCollection != null) {
            namedCollection.removeAll();
        }
    }
}
