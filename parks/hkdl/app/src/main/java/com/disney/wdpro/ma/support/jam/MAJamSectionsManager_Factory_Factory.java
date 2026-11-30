package com.disney.wdpro.ma.support.jam;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
public final class MAJamSectionsManager_Factory_Factory<GuestModelType, JamContentType, ScreenConfigType, ProductType> implements e<MAJamSectionsManager.Factory<GuestModelType, JamContentType, ScreenConfigType, ProductType>> {
    private final j<MAJamSectionMapper<GuestModelType, JamContentType, ScreenConfigType, ProductType>> mapperProvider;

    private MAJamSectionsManager_Factory_Factory(j<MAJamSectionMapper<GuestModelType, JamContentType, ScreenConfigType, ProductType>> jVar) {
        this.mapperProvider = jVar;
    }

    public static <GuestModelType, JamContentType, ScreenConfigType, ProductType> MAJamSectionsManager_Factory_Factory<GuestModelType, JamContentType, ScreenConfigType, ProductType> create(j<MAJamSectionMapper<GuestModelType, JamContentType, ScreenConfigType, ProductType>> jVar) {
        return new MAJamSectionsManager_Factory_Factory<>(jVar);
    }

    public static <GuestModelType, JamContentType, ScreenConfigType, ProductType> MAJamSectionsManager.Factory<GuestModelType, JamContentType, ScreenConfigType, ProductType> newInstance(MAJamSectionMapper<GuestModelType, JamContentType, ScreenConfigType, ProductType> mAJamSectionMapper) {
        return new MAJamSectionsManager.Factory<>(mAJamSectionMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAJamSectionsManager.Factory<GuestModelType, JamContentType, ScreenConfigType, ProductType> m7get() {
        return newInstance((MAJamSectionMapper) this.mapperProvider.get());
    }
}
