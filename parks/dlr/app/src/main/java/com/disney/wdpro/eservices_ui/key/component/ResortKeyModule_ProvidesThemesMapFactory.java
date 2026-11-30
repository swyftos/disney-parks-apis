package com.disney.wdpro.eservices_ui.key.component;

import android.content.Context;
import com.disney.wdpro.eservices_ui.key.dto.theming.Theme;
import com.disney.wdpro.eservices_ui.key.dto.theming.ThemeBuilder;
import java.util.Map;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortKeyModule_ProvidesThemesMapFactory implements e<Map<String, Theme>> {
    private final j<Context> contextProvider;
    private final ResortKeyModule module;
    private final j<ThemeBuilder> themeBuilderProvider;

    private ResortKeyModule_ProvidesThemesMapFactory(ResortKeyModule resortKeyModule, j<ThemeBuilder> jVar, j<Context> jVar2) {
        this.module = resortKeyModule;
        this.themeBuilderProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static ResortKeyModule_ProvidesThemesMapFactory create(ResortKeyModule resortKeyModule, j<ThemeBuilder> jVar, j<Context> jVar2) {
        return new ResortKeyModule_ProvidesThemesMapFactory(resortKeyModule, jVar, jVar2);
    }

    public static Map<String, Theme> providesThemesMap(ResortKeyModule resortKeyModule, ThemeBuilder themeBuilder, Context context) {
        return (Map) i.e(resortKeyModule.providesThemesMap(themeBuilder, context));
    }

    public Map<String, Theme> get() {
        return providesThemesMap(this.module, (ThemeBuilder) this.themeBuilderProvider.get(), (Context) this.contextProvider.get());
    }
}
