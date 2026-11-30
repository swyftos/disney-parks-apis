package com.disney.hkdlar;

import com.disney.hkdlar.activities.HKDLARUnityActivity;
import com.disney.hkdlar.di.interfaces.HKDLAREnvironment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public interface HKDLARComponent {
    HKDLAREnvironment hkdlarEnvironment();

    void inject(HKDLARUnityActivity hKDLARUnityActivity);
}
