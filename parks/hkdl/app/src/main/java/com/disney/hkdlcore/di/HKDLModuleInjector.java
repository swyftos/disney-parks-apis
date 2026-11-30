package com.disney.hkdlcore.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import com.disney.hkdlcore.views.components.EmailMobileTextField;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/hkdlcore/di/HKDLModuleInjector;", C4Constants.LogDomain.DEFAULT, "inject", C4Constants.LogDomain.DEFAULT, "viewHolder", "Lcom/disney/hkdlcore/views/bases/HKDLViewHolder;", "emailMobileTextField", "Lcom/disney/hkdlcore/views/components/EmailMobileTextField;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface HKDLModuleInjector {
    void inject(HKDLViewHolder viewHolder);

    void inject(EmailMobileTextField emailMobileTextField);
}
