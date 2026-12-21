package com.go.disney.disneycruise.app;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;

/* JADX INFO: compiled from: FragmentUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/app/FragmentUtils;", "", "<init>", "()V", "disableFragmentAnimations", "", "getDisableFragmentAnimations", "()Z", "setDisableFragmentAnimations", "(Z)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FragmentUtils {
    private static boolean disableFragmentAnimations;
    public static final FragmentUtils INSTANCE = new FragmentUtils();
    public static final int $stable = 8;

    private FragmentUtils() {
    }

    public final boolean getDisableFragmentAnimations() {
        return disableFragmentAnimations;
    }

    public final void setDisableFragmentAnimations(boolean z) {
        disableFragmentAnimations = z;
    }
}
