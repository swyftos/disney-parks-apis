package com.disney.messaging.mobile.android.lib.util;

import com.disney.messaging.mobile.android.lib.manager.Callback;
import com.disney.messaging.mobile.android.lib.model.errors.UmError;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class Callbacks {
    public static <P, T extends P> Callback<T> cast(final Callback<P> callback) {
        return (Callback<T>) new Callback<T>() { // from class: com.disney.messaging.mobile.android.lib.util.Callbacks.2
            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onSuccess(T t) {
                callback.onSuccess(t);
            }

            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onFailure(UmError umError) {
                callback.onFailure(umError);
            }
        };
    }
}
