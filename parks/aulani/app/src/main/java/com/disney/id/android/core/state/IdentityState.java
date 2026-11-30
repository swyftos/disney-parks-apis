package com.disney.id.android.core.state;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.error.InternalSDKError;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: IdentityState.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/id/android/core/state/IdentityState;", "", "<init>", "(Ljava/lang/String;I)V", InternalSDKError.ErrorCodeNames.NOT_INITIALIZED, "INITIALIZING", "READY", "PERMANENT_FAILURE", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum IdentityState {
    NOT_INITIALIZED,
    INITIALIZING,
    READY,
    PERMANENT_FAILURE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<IdentityState> getEntries() {
        return $ENTRIES;
    }
}
