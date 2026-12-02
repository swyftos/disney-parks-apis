package com.disney.cruise.disneycruise.vmtm;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MbleCoreEnvironmentInstance_Factory implements Factory<MbleCoreEnvironmentInstance> {
    @Override // javax.inject.Provider
    public MbleCoreEnvironmentInstance get() {
        return newInstance();
    }

    public static MbleCoreEnvironmentInstance_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MbleCoreEnvironmentInstance newInstance() {
        return new MbleCoreEnvironmentInstance();
    }

    private static final class InstanceHolder {
        static final MbleCoreEnvironmentInstance_Factory INSTANCE = new MbleCoreEnvironmentInstance_Factory();

        private InstanceHolder() {
        }
    }
}
