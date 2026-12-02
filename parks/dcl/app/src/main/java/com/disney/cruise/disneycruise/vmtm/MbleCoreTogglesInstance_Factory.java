package com.disney.cruise.disneycruise.vmtm;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MbleCoreTogglesInstance_Factory implements Factory<MbleCoreTogglesInstance> {
    @Override // javax.inject.Provider
    public MbleCoreTogglesInstance get() {
        return newInstance();
    }

    public static MbleCoreTogglesInstance_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MbleCoreTogglesInstance newInstance() {
        return new MbleCoreTogglesInstance();
    }

    private static final class InstanceHolder {
        static final MbleCoreTogglesInstance_Factory INSTANCE = new MbleCoreTogglesInstance_Factory();

        private InstanceHolder() {
        }
    }
}
