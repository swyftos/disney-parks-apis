package com.disney.hkdlar.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlar.activities.HKDLARLoadingFragment;
import com.disney.hkdlar.activities.HKDLARLoginPopUpFragment;
import com.disney.hkdlar.activities.HKDLARUnityFragment;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'¨\u0006\n"}, d2 = {"Lcom/disney/hkdlar/di/ArFragmentBuilderModule;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "contributesHKDLLARLoadingFragment", "Lcom/disney/hkdlar/activities/HKDLARLoadingFragment;", "contributesHKDLARLoginPopUpFragment", "Lcom/disney/hkdlar/activities/HKDLARLoginPopUpFragment;", "contributesHKDLARUnityFragment", "Lcom/disney/hkdlar/activities/HKDLARUnityFragment;", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class ArFragmentBuilderModule {
    public abstract HKDLARLoginPopUpFragment contributesHKDLARLoginPopUpFragment();

    public abstract HKDLARUnityFragment contributesHKDLARUnityFragment();

    public abstract HKDLARLoadingFragment contributesHKDLLARLoadingFragment();
}
