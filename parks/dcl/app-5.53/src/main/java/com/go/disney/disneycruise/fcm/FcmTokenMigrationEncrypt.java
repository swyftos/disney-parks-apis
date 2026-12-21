package com.go.disney.disneycruise.fcm;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FcmTokenMigrationEncrypt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/fcm/FcmTokenMigrationEncrypt;", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "removeKeyIfExists", "", "keySharedPreferences", "", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FcmTokenMigrationEncrypt {
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    @Inject
    public FcmTokenMigrationEncrypt(@Named("FCM_TOKEN_PREFERENCES_NAME") SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
    }

    public final void removeKeyIfExists(String keySharedPreferences) {
        Intrinsics.checkNotNullParameter(keySharedPreferences, "keySharedPreferences");
        if (this.sharedPreferences.contains(keySharedPreferences)) {
            SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
            editorEdit.remove(keySharedPreferences);
            editorEdit.apply();
        }
    }
}
