package com.urbanairship.android.layout;

import android.content.Context;
import android.view.View;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/urbanairship/android/layout/AirshipCustomViewHandler;", "", "onCreateView", "Landroid/view/View;", TCEventPropertiesNames.TCE_CONTEXT, "Landroid/content/Context;", "args", "Lcom/urbanairship/android/layout/AirshipCustomViewArguments;", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface AirshipCustomViewHandler {
    @NotNull
    View onCreateView(@NotNull Context context, @NotNull AirshipCustomViewArguments args);
}
