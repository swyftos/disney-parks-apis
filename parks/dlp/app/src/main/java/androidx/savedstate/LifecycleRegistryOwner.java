package androidx.savedstate;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes.dex */
@Deprecated
public interface LifecycleRegistryOwner extends LifecycleOwner {
    @Override // androidx.savedstate.LifecycleOwner
    @NonNull
    LifecycleRegistry getLifecycle();
}
