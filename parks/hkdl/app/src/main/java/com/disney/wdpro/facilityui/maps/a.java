package com.disney.wdpro.facilityui.maps;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface a {

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.maps.a$a, reason: collision with other inner class name */
    public enum EnumC0048a {
        MINI_MAP,
        FULL_MAP
    }

    wt.h currentMapProvider();

    default boolean isLiveMapDisplaying() {
        return !(currentMapProvider() instanceof wt.e);
    }

    default boolean isMapProviderConfigInvalid() {
        return (isLiveMapDisplaying() && !shouldDisplayLiveMap()) || (!isLiveMapDisplaying() && shouldDisplayLiveMap());
    }

    default EnumC0048a mapDisplayMode() {
        return EnumC0048a.FULL_MAP;
    }

    wt.i mapProviderDelegate();

    default void reloadMapIfMapProviderConfigIsInvalid(FragmentManager fragmentManager, Fragment fragment) {
        boolean zIsVisible = shouldBeVisibleOnReload() ? fragment.isVisible() : true;
        if (isMapProviderConfigInvalid() && zIsVisible) {
            fragmentManager.r().p(fragment).k();
            fragmentManager.r().j(fragment).k();
        }
    }

    default boolean shouldBeVisibleOnReload() {
        return false;
    }

    default boolean shouldDisplayLiveMap() {
        return !(mapProviderDelegate().a() instanceof wt.e);
    }
}
