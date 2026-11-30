package com.disney.wdpro.zootopia_ui_lib.entrance;

import android.app.Application;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/entrance/ZootopiaEntryManager;", "", "context", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "getContext", "()Landroid/app/Application;", "isFirstEntry", "", "saveIsFirstEnterZootopia", "", HybridActionConstants.ACTION_ZOOTOPIA_IS_FIRST_ENTER, "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaEntryManager {
    private final Application context;

    @Inject
    public ZootopiaEntryManager(Application context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Application getContext() {
        return this.context;
    }

    public final boolean isFirstEntry() {
        return SharedPreferenceUtility.getBoolean(this.context, ZootopiaConstants.CACHE_KEY_IS_FIRST_ENTRY, true);
    }

    public final void saveIsFirstEnterZootopia(boolean isFirstEnterZootopia) {
        SharedPreferenceUtility.putBoolean(this.context, ZootopiaConstants.CACHE_KEY_IS_FIRST_ENTRY, isFirstEnterZootopia);
    }
}
