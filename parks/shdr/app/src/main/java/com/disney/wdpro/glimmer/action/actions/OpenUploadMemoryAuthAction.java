package com.disney.wdpro.glimmer.action.actions;

import com.disney.wdpro.glimmer.action.GlimmerAction;
import com.disney.wdpro.glimmer.action.listener.GlimmerListener;
import com.disney.wdpro.glimmer.action.model.OpenUploadMemoryAuthModel;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class OpenUploadMemoryAuthAction implements GlimmerAction {
    @Override // com.disney.wdpro.glimmer.action.GlimmerAction
    public void onAction(String str, GlimmerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        OpenUploadMemoryAuthModel openUploadMemoryAuthModel = (OpenUploadMemoryAuthModel) new Gson().fromJson(str, OpenUploadMemoryAuthModel.class);
        Intrinsics.checkNotNull(openUploadMemoryAuthModel);
        listener.openUploadMemoryAuthDialog(openUploadMemoryAuthModel);
    }
}
