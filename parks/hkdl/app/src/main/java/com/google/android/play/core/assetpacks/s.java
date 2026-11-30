package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class s extends q {
    s(b0 b0Var, TaskCompletionSource taskCompletionSource) {
        super(b0Var, taskCompletionSource);
    }

    @Override // com.google.android.play.core.assetpacks.q, xa0.a0
    public final void y(Bundle bundle, Bundle bundle2) throws RemoteException {
        super.y(bundle, bundle2);
        this.a.trySetResult((ParcelFileDescriptor) bundle.getParcelable("chunk_file_descriptor"));
    }
}
