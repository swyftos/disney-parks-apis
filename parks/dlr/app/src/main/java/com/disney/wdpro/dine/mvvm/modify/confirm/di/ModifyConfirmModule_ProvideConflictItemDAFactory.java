package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import com.disney.wdpro.commons.adapter.c;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyConfirmModule_ProvideConflictItemDAFactory implements e<c<?, ?>> {
    private final ModifyConfirmModule module;

    private ModifyConfirmModule_ProvideConflictItemDAFactory(ModifyConfirmModule modifyConfirmModule) {
        this.module = modifyConfirmModule;
    }

    public static ModifyConfirmModule_ProvideConflictItemDAFactory create(ModifyConfirmModule modifyConfirmModule) {
        return new ModifyConfirmModule_ProvideConflictItemDAFactory(modifyConfirmModule);
    }

    public static c<?, ?> provideConflictItemDA(ModifyConfirmModule modifyConfirmModule) {
        return (c) i.e(modifyConfirmModule.provideConflictItemDA());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m309get() {
        return provideConflictItemDA(this.module);
    }
}
