package com.adobe.marketing.mobile.notificationbuilder.internal.util;

import android.os.Bundle;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.util.DataReader;
import com.disney.id.android.Guest;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MapData.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u0017\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0002\u0010\u000eJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0002\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/MapData;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;", Guest.DATA, "", "", "(Ljava/util/Map;)V", "getBoolean", "", "key", "(Ljava/lang/String;)Ljava/lang/Boolean;", "getBundle", "Landroid/os/Bundle;", "getInteger", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "getLong", "", "(Ljava/lang/String;)Ljava/lang/Long;", "getString", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class MapData implements NotificationData {
    private final Map<String, String> data;

    public MapData(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, Guest.DATA);
        this.data = map;
    }

    @Override // com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData
    public String getRequiredString(String str) {
        return NotificationData.DefaultImpls.getRequiredString(this, str);
    }

    @Override // com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData
    public String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return DataReader.optString(this.data, key, null);
    }

    @Override // com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData
    public Integer getInteger(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strOptString = DataReader.optString(this.data, key, null);
        if (strOptString != null) {
            return StringsKt.toIntOrNull(strOptString);
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData
    public Boolean getBoolean(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strOptString = DataReader.optString(this.data, key, null);
        if (strOptString != null) {
            return Boolean.valueOf(Boolean.parseBoolean(strOptString));
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData
    public Long getLong(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strOptString = DataReader.optString(this.data, key, null);
        if (strOptString != null) {
            return StringsKt.toLongOrNull(strOptString);
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData
    /* JADX INFO: renamed from: getBundle */
    public Bundle getExtras() {
        Bundle bundle = new Bundle();
        for (String str : this.data.keySet()) {
            bundle.putString(str, this.data.get(str));
        }
        return bundle;
    }
}
