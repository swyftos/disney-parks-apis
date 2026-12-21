package co.ujet.android.service;

import android.os.Binder;
import co.ujet.android.service.UjetCommunicationService;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class UjetBinder<T extends UjetCommunicationService> extends Binder {
    public final WeakReference a;

    public UjetBinder(UjetCommunicationService ujetCommunicationService) {
        this.a = new WeakReference(ujetCommunicationService);
    }
}
