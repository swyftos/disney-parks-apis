package com.disney.wdpro.ma.assets.adapter;

import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAAssetDocumentChangeListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001f\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocumentChangeListener;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "T", "", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "assetCache", "Lcom/disney/wdpro/analytics/CrashHelper;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lcom/disney/wdpro/analytics/CrashHelper;)V", "document", "", "onRefresh", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;)V", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/analytics/CrashHelper;", "ma-assets-couchbase-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAAssetDocumentChangeListener<T extends MAAssetDocument> {
    private final MAAssetCache<T> assetCache;
    private final CrashHelper crashHelper;

    @Inject
    public MAAssetDocumentChangeListener(MAAssetCache<T> assetCache, CrashHelper crashHelper) {
        Intrinsics.checkNotNullParameter(assetCache, "assetCache");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        this.crashHelper = crashHelper;
    }

    public void onRefresh(T document) {
        Intrinsics.checkNotNullParameter(document, "document");
        throw null;
    }
}
