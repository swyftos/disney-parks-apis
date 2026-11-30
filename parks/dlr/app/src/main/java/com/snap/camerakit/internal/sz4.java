package com.snap.camerakit.internal;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sz4 implements yd1 {
    public final mk3 a;

    public sz4(mk3 mk3Var) {
        this.a = mk3Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Context context = (Context) this.a.get();
        return new wf0(new jq0(new File(context.getFilesDir(), "camera_kit_lens_sdk_documents"), new File(context.getCacheDir(), "camera_kit_lens_sdk_cache"), new File(context.getFilesDir(), "camera_kit_lens_sdk_data")), new jq0(new File(context.getFilesDir(), "looksery_sdk"), new File(context.getCacheDir(), "looksery_cache"), new File(context.getFilesDir(), "looksery_user_data_cache")), new pb6(1));
    }
}
