package com.disney.hkdlar;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.NavigationEntry;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/hkdlar/HKDLARNavEntriesBuilderProvider;", C4Constants.LogDomain.DEFAULT, "getUnityActivityNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "activity", "Landroid/content/Context;", "entryPt", C4Constants.LogDomain.DEFAULT, "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface HKDLARNavEntriesBuilderProvider {
    NavigationEntry<?> getUnityActivityNavigationEntry(Context activity, String entryPt);
}
