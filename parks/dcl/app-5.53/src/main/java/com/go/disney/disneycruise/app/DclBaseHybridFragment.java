package com.go.disney.disneycruise.app;

import android.os.Bundle;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclBaseHybridFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0017\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/app/DclBaseHybridFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "shouldHandleBackPress", "", "getShouldHandleBackPress", "()Z", "setShouldHandleBackPress", "(Z)V", "getFlutterFragmentId", "", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public class DclBaseHybridFragment extends DclFragment {
    private boolean shouldHandleBackPress;
    public static final int $stable = 8;

    public boolean getShouldHandleBackPress() {
        return this.shouldHandleBackPress;
    }

    public void setShouldHandleBackPress(boolean z) {
        this.shouldHandleBackPress = z;
    }

    public final boolean shouldHandleBackPress() {
        return getShouldHandleBackPress();
    }

    public final String getFlutterFragmentId() {
        String string;
        Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString("fragment_id")) == null) ? "undefined" : string;
    }
}
