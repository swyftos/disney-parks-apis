package co.ujet.android.service;

import android.os.Binder;
import co.ujet.android.service.UjetCommunicationService;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class UjetBinder<T extends UjetCommunicationService> extends Binder {
    public final WeakReference a;

    public UjetBinder(UjetCommunicationService ujetCommunicationService) {
        this.a = new WeakReference(ujetCommunicationService);
    }
}
