package com.disney.wdpro.mstemplate.engine.observer;

import android.database.Observable;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import com.disney.wdpro.mstemplate.engine.util.IConvertManager;
import com.disney.wdpro.mstemplate.utils.ThreadUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u0006J\u0012\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mstemplate/engine/observer/ConvertFileObservable;", "Landroid/database/Observable;", "Lcom/disney/wdpro/mstemplate/engine/observer/ConvertFileObserver;", "<init>", "()V", "onConvertProgress", "", NotificationCompat.CATEGORY_PROGRESS, "", "onConvertFinish", "convertParam", "Lcom/disney/wdpro/mstemplate/engine/util/IConvertManager$ConvertParam;", "convertSuccess", "", "onConvertCancel", "registerObserver", "observer", "unregisterObserver", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ConvertFileObservable extends Observable<ConvertFileObserver> {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConvertCancel$lambda$2(ConvertFileObservable convertFileObservable) {
        int size = ((Observable) convertFileObservable).mObservers.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            ConvertFileObserver convertFileObserver = (ConvertFileObserver) ((Observable) convertFileObservable).mObservers.get(size);
            if (convertFileObserver != null) {
                convertFileObserver.onConvertCancel();
            }
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConvertFinish$lambda$1(ConvertFileObservable convertFileObservable, IConvertManager.ConvertParam convertParam, boolean z) {
        int size = ((Observable) convertFileObservable).mObservers.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            ConvertFileObserver convertFileObserver = (ConvertFileObserver) ((Observable) convertFileObservable).mObservers.get(size);
            if (convertFileObserver != null) {
                convertFileObserver.onConvertFinish(convertParam, z);
            }
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConvertProgress$lambda$0(ConvertFileObservable convertFileObservable, float f) {
        int size = ((Observable) convertFileObservable).mObservers.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            ConvertFileObserver convertFileObserver = (ConvertFileObserver) ((Observable) convertFileObservable).mObservers.get(size);
            if (convertFileObserver != null) {
                convertFileObserver.onConvertProgress(f);
            }
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    public final void onConvertCancel() {
        if (!Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.ConvertFileObservable$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    ConvertFileObservable.onConvertCancel$lambda$2(this.f$0);
                }
            });
            return;
        }
        int size = ((Observable) this).mObservers.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            ConvertFileObserver convertFileObserver = (ConvertFileObserver) ((Observable) this).mObservers.get(size);
            if (convertFileObserver != null) {
                convertFileObserver.onConvertCancel();
            }
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    public final void onConvertFinish(final IConvertManager.ConvertParam convertParam, final boolean convertSuccess) {
        if (!Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.ConvertFileObservable$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ConvertFileObservable.onConvertFinish$lambda$1(this.f$0, convertParam, convertSuccess);
                }
            });
            return;
        }
        int size = ((Observable) this).mObservers.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            ConvertFileObserver convertFileObserver = (ConvertFileObserver) ((Observable) this).mObservers.get(size);
            if (convertFileObserver != null) {
                convertFileObserver.onConvertFinish(convertParam, convertSuccess);
            }
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    public final void onConvertProgress(final float progress) {
        if (!Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.ConvertFileObservable$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ConvertFileObservable.onConvertProgress$lambda$0(this.f$0, progress);
                }
            });
            return;
        }
        int size = ((Observable) this).mObservers.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            ConvertFileObserver convertFileObserver = (ConvertFileObserver) ((Observable) this).mObservers.get(size);
            if (convertFileObserver != null) {
                convertFileObserver.onConvertProgress(progress);
            }
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    @Override // android.database.Observable
    public void registerObserver(ConvertFileObserver observer) {
        if (((Observable) this).mObservers.contains(observer)) {
            return;
        }
        super.registerObserver(observer);
    }

    @Override // android.database.Observable
    public void unregisterObserver(ConvertFileObserver observer) {
        if (((Observable) this).mObservers.contains(observer)) {
            super.unregisterObserver(observer);
        }
    }
}
