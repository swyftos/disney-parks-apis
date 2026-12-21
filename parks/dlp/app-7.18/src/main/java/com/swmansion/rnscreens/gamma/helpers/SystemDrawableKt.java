package com.swmansion.rnscreens.gamma.helpers;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.appcompat.content.res.AppCompatResources;
import com.swmansion.rnscreens.gamma.tabs.TabScreen;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u001c\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0000¨\u0006\u0006"}, d2 = {"getSystemDrawableResource", "Landroid/graphics/drawable/Drawable;", TCEventPropertiesNames.TCE_CONTEXT, "Landroid/content/Context;", "iconName", "", "react-native-screens_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SystemDrawableKt {
    @Nullable
    public static final Drawable getSystemDrawableResource(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, TCEventPropertiesNames.TCE_CONTEXT);
        if (str == null) {
            return null;
        }
        int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        if (identifier > 0) {
            return AppCompatResources.getDrawable(context, identifier);
        }
        int identifier2 = context.getResources().getIdentifier(str, "drawable", "android");
        if (identifier2 > 0) {
            return AppCompatResources.getDrawable(context, identifier2);
        }
        Log.w(TabScreen.TAG, "TabScreen could not resolve drawable resource with the name " + str);
        return null;
    }
}
