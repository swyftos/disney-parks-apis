package com.go.disney.flutter.listeners;

import androidx.lifecycle.LiveData;
import kotlin.Metadata;

/* JADX INFO: compiled from: FinderSearchListener.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/flutter/listeners/FinderSearchListener;", "", "", "showBanner", "", "updateIsShowBanner", "(Z)V", "Landroidx/lifecycle/LiveData;", "getIsShowBanner", "()Landroidx/lifecycle/LiveData;", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FinderSearchListener {
    LiveData<Boolean> getIsShowBanner();

    void updateIsShowBanner(boolean showBanner);
}
