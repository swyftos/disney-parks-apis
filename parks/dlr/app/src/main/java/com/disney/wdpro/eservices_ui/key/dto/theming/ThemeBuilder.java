package com.disney.wdpro.eservices_ui.key.dto.theming;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.utils.ListUtils;
import com.google.common.base.f;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\nJ*\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011H\u0002J\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/theming/ThemeBuilder;", "", "gson", "Lcom/google/gson/Gson;", "themeChecker", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/ThemeChecker;", "<init>", "(Lcom/google/gson/Gson;Lcom/disney/wdpro/eservices_ui/key/dto/theming/ThemeChecker;)V", "fromLocalJSON", "", "", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme;", "context", "Landroid/content/Context;", "jsonFileName", "fillThemesMap", "themes", "", "getThemesArray", "jsonInputStream", "Ljava/io/InputStream;", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class ThemeBuilder {

    @NotNull
    public static final String THEMES_JSON_FILENAME = "themes.json";

    @NotNull
    private final Gson gson;

    @NotNull
    private final ThemeChecker themeChecker;

    @Inject
    public ThemeBuilder(@NotNull Gson gson, @NotNull ThemeChecker themeChecker) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(themeChecker, "themeChecker");
        this.gson = gson;
        this.themeChecker = themeChecker;
    }

    private final Map<String, Theme> fillThemesMap(Context context, List<Theme> themes) {
        HashMap map = new HashMap();
        if (!ListUtils.isEmpty(themes)) {
            for (Theme theme : themes) {
                this.themeChecker.checkIntegrity(context, theme);
                map.put(theme.getId(), theme);
            }
        }
        return map;
    }

    private final List<Theme> getThemesArray(InputStream jsonInputStream) {
        InputStreamReader inputStreamReader = new InputStreamReader(jsonInputStream, f.c);
        try {
            Gson gson = this.gson;
            Type type = new TypeToken<List<? extends Theme>>() { // from class: com.disney.wdpro.eservices_ui.key.dto.theming.ThemeBuilder.getThemesArray.1
            }.getType();
            Object objFromJson = gson == null ? gson.fromJson(inputStreamReader, type) : GsonInstrumentation.fromJson(gson, inputStreamReader, type);
            Intrinsics.checkNotNull(objFromJson);
            return (List) objFromJson;
        } catch (JsonSyntaxException unused) {
            return new ArrayList();
        }
    }

    @NotNull
    public final Map<String, Theme> fromLocalJSON(@NotNull Context context, @NotNull String jsonFileName) {
        InputStream inputStreamOpen;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsonFileName, "jsonFileName");
        try {
            inputStreamOpen = context.getResources().getAssets().open(jsonFileName);
        } catch (IOException unused) {
            inputStreamOpen = null;
        }
        if (inputStreamOpen != null) {
            return fillThemesMap(context, getThemesArray(inputStreamOpen));
        }
        throw new IllegalStateException("The json provided could not be found");
    }
}
