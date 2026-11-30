package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v16 implements LensesComponent.HttpHandler.Configuration {
    public LensesComponent.HttpHandler a;

    public v16(o15 o15Var) {
        this.a = o15Var;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.HttpHandler.Configuration
    public final LensesComponent.HttpHandler getHttpHandler() {
        return this.a;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.HttpHandler.Configuration
    public final void setHttpHandler(LensesComponent.HttpHandler httpHandler) {
        vc0.j(httpHandler, "<set-?>");
        this.a = httpHandler;
    }
}
