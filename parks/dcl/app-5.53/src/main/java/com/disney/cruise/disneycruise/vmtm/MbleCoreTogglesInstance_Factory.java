package com.disney.cruise.disneycruise.vmtm;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
