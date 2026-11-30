package com.disney.wdpro.ma.orion.ui.common;

import android.content.SharedPreferences;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¨\u0006\u0004"}, d2 = {"consume", "", "Landroid/content/SharedPreferences;", "key", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OrionFacilityConsumableDataSourceKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String consume(SharedPreferences sharedPreferences, String str) {
        String string = sharedPreferences.getString(str, null);
        sharedPreferences.edit().remove(str).apply();
        return string;
    }
}
