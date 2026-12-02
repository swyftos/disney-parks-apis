package com.disney.id.android;

import com.disney.id.android.localdata.LocalStorage;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.Tracker;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class OneIDBiometricSupport_MembersInjector implements MembersInjector<OneIDBiometricSupport> {
    public static void injectStorage(OneIDBiometricSupport oneIDBiometricSupport, LocalStorage localStorage) {
        oneIDBiometricSupport.storage = localStorage;
    }

    public static void injectLogger(OneIDBiometricSupport oneIDBiometricSupport, Logger logger) {
        oneIDBiometricSupport.logger = logger;
    }

    public static void injectScalpController(OneIDBiometricSupport oneIDBiometricSupport, SCALPController sCALPController) {
        oneIDBiometricSupport.scalpController = sCALPController;
    }

    public static void injectTracker(OneIDBiometricSupport oneIDBiometricSupport, Tracker tracker) {
        oneIDBiometricSupport.tracker = tracker;
    }

    public static void injectSwid(OneIDBiometricSupport oneIDBiometricSupport, SWID swid) {
        oneIDBiometricSupport.swid = swid;
    }
}
