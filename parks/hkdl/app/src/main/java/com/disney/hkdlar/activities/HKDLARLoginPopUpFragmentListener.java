package com.disney.hkdlar.activities;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/hkdlar/activities/HKDLARLoginPopUpFragmentListener;", C4Constants.LogDomain.DEFAULT, "loginOrSignUpClick", C4Constants.LogDomain.DEFAULT, "fragment", "Lcom/disney/hkdlar/activities/HKDLARLoginPopUpFragment;", "skipClick", "cancelClick", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface HKDLARLoginPopUpFragmentListener {
    void cancelClick(HKDLARLoginPopUpFragment fragment);

    void loginOrSignUpClick(HKDLARLoginPopUpFragment fragment);

    void skipClick(HKDLARLoginPopUpFragment fragment);
}
