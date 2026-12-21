package com.go.disney.disneycruise.settings;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteGtmKeysRepeatingStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\tJ\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/settings/RemoteGtmKeysRepeatingStore;", "", "preferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "putSetting", "", "key", "", "value", "getSetting", "defaultValue", "getAppLaunchedFromContainerPreviewLink", "", "setAppLaunchedFromContainerPreviewLink", "fromLink", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class RemoteGtmKeysRepeatingStore {
    private final SharedPreferences preferences;
    public static final int $stable = 8;

    @Inject
    public RemoteGtmKeysRepeatingStore(@Named("RemoteGtmKeysRepeatingStore") SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "preferences");
        this.preferences = sharedPreferences;
    }

    public final void putSetting(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putString(key, value);
        editorEdit.apply();
    }

    public final String getSetting(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.preferences.getString(key, defaultValue);
    }

    public final boolean getAppLaunchedFromContainerPreviewLink() {
        return this.preferences.getBoolean("appLaunchedFromContainerPreviewLink", false);
    }

    public final void setAppLaunchedFromContainerPreviewLink(boolean fromLink) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putBoolean("appLaunchedFromContainerPreviewLink", fromLink);
        editorEdit.apply();
    }
}
