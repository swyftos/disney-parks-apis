package com.disney.wdpro.eservices_ui.key.dto.theming;

import com.google.gson.Gson;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ThemeBuilder_Factory implements e<ThemeBuilder> {
    private final j<Gson> gsonProvider;
    private final j<ThemeChecker> themeCheckerProvider;

    private ThemeBuilder_Factory(j<Gson> jVar, j<ThemeChecker> jVar2) {
        this.gsonProvider = jVar;
        this.themeCheckerProvider = jVar2;
    }

    public static ThemeBuilder_Factory create(j<Gson> jVar, j<ThemeChecker> jVar2) {
        return new ThemeBuilder_Factory(jVar, jVar2);
    }

    public static ThemeBuilder newInstance(Gson gson, ThemeChecker themeChecker) {
        return new ThemeBuilder(gson, themeChecker);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ThemeBuilder m78get() {
        return newInstance((Gson) this.gsonProvider.get(), (ThemeChecker) this.themeCheckerProvider.get());
    }
}
