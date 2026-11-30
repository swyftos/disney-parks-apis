package com.disney.wdpro.sag.util;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.j;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tH\u0002J\u0010\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\f0\fH\u0002J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/sag/util/SagSharedPreferencesManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "getDefaultPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getEditor", "Landroid/content/SharedPreferences$Editor;", "putBoolean", "", "key", "", ServicesConstants.VALUE, "", "getBooleanOrDefault", "default", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class SagSharedPreferencesManager {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Inject
    public SagSharedPreferencesManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public static /* synthetic */ boolean getBooleanOrDefault$default(SagSharedPreferencesManager sagSharedPreferencesManager, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return sagSharedPreferencesManager.getBooleanOrDefault(str, z);
    }

    private final SharedPreferences getDefaultPreferences() {
        return j.b(this.context);
    }

    private final SharedPreferences.Editor getEditor() {
        return getDefaultPreferences().edit();
    }

    public final boolean getBooleanOrDefault(@NotNull String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences defaultPreferences = getDefaultPreferences();
        return defaultPreferences.contains(key) ? defaultPreferences.getBoolean(key, z) : z;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public final void putBoolean(@NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        getEditor().putBoolean(key, value).apply();
    }
}
