package apptentive.com.android.core;

import androidx.lifecycle.LiveData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: asLiveData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0007¨\u0006\u0004"}, d2 = {"asLiveData", "Landroidx/lifecycle/LiveData;", "T", "Lapptentive/com/android/core/Observable;", "apptentive-core-ui_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class AsLiveDataKt {
    public static final <T> LiveData<T> asLiveData(Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        return new ObservableLiveData(observable);
    }
}
