package com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueScope;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualQueueCardIntroAnimationCache.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardVirtualQueueScope
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0015\b\u0007\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/local/VirtualQueueCardIntroAnimationCache;", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "setCardAnimated", "", "queueName", "", "animated", "", "isCardAnimated", "Companion", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VirtualQueueCardIntroAnimationCache {
    public static final String PREFS_NAME = "VirtualQueueCardIntroAnimation";
    public static final String VIRTUAL_QUEUE_CARD_INTRO_ANIMATION_CACHE_SP_NAME = "VIRTUAL_QUEUE_CARD_INTRO_ANIMATION_CACHE_SP_NAME";
    private final SharedPreferences sharedPreferences;

    @Inject
    public VirtualQueueCardIntroAnimationCache(@Named(VIRTUAL_QUEUE_CARD_INTRO_ANIMATION_CACHE_SP_NAME) SharedPreferences sharedPreferences) {
        this.sharedPreferences = sharedPreferences;
    }

    public final void setCardAnimated(String queueName, boolean animated) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutBoolean = editorEdit.putBoolean(queueName, animated)) == null) {
            return;
        }
        editorPutBoolean.apply();
    }

    public final boolean isCardAnimated(String queueName) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean(queueName, false);
        }
        return false;
    }
}
