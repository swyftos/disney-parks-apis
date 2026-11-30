package com.disney.hkdlar;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlar.activities.HKDLARUnityActivity;
import com.disney.wdpro.aligator.NavigationEntry;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import p70.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u0000 \n2\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/hkdlar/HKDLARNavEntriesBuilderProviderImpl;", "Lcom/disney/hkdlar/HKDLARNavEntriesBuilderProvider;", "<init>", "()V", "getUnityActivityNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "activity", "Landroid/content/Context;", "entryPt", C4Constants.LogDomain.DEFAULT, "Companion", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class HKDLARNavEntriesBuilderProviderImpl implements HKDLARNavEntriesBuilderProvider {

    @JvmField
    public static final d ANIMATIONS = new d();

    @Inject
    public HKDLARNavEntriesBuilderProviderImpl() {
    }

    @Override // com.disney.hkdlar.HKDLARNavEntriesBuilderProvider
    public NavigationEntry<?> getUnityActivityNavigationEntry(Context activity, String entryPt) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryPt, "entryPt");
        return HKDLARUnityActivity.INSTANCE.createNavigationEntry(activity, entryPt);
    }
}
