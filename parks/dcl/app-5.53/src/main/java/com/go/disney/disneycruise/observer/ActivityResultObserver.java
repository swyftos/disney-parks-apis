package com.go.disney.disneycruise.observer;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityResultObserver.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0002\u001c\u001dB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\fR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/observer/ActivityResultObserver;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Ljava/io/Serializable;", "Landroidx/activity/result/ActivityResultRegistry;", "registry", "<init>", "(Landroidx/activity/result/ActivityResultRegistry;)V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "", "onCreate", "(Landroidx/lifecycle/LifecycleOwner;)V", "Landroidx/activity/result/ActivityResultRegistry;", "Lcom/go/disney/disneycruise/observer/ActivityResultObserver$IntentListener;", "observer", "Lcom/go/disney/disneycruise/observer/ActivityResultObserver$IntentListener;", "getObserver", "()Lcom/go/disney/disneycruise/observer/ActivityResultObserver$IntentListener;", "setObserver", "(Lcom/go/disney/disneycruise/observer/ActivityResultObserver$IntentListener;)V", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "getContent", "Landroidx/activity/result/ActivityResultLauncher;", "getGetContent", "()Landroidx/activity/result/ActivityResultLauncher;", "setGetContent", "(Landroidx/activity/result/ActivityResultLauncher;)V", "Companion", "IntentListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ActivityResultObserver implements DefaultLifecycleObserver, Serializable {
    public ActivityResultLauncher<Intent> getContent;
    private IntentListener observer;
    private final ActivityResultRegistry registry;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ActivityResultObserver.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/observer/ActivityResultObserver$IntentListener;", "", "onResult", "", "result", "Landroidx/activity/result/ActivityResult;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface IntentListener {
        void onResult(ActivityResult result);
    }

    public ActivityResultObserver(ActivityResultRegistry activityResultRegistry) {
        Intrinsics.checkNotNullParameter(activityResultRegistry, "registry");
        this.registry = activityResultRegistry;
    }

    public final void setObserver(IntentListener intentListener) {
        this.observer = intentListener;
    }

    public final void setGetContent(ActivityResultLauncher<Intent> activityResultLauncher) {
        Intrinsics.checkNotNullParameter(activityResultLauncher, "<set-?>");
        this.getContent = activityResultLauncher;
    }

    public void onCreate(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        setGetContent(this.registry.register("keyOwner", owner, new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.go.disney.disneycruise.observer.ActivityResultObserver$$ExternalSyntheticLambda0
            public final void onActivityResult(Object obj) {
                ActivityResultObserver.onCreate$lambda$0(this.f$0, (ActivityResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(ActivityResultObserver activityResultObserver, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        IntentListener intentListener = activityResultObserver.observer;
        if (intentListener != null) {
            intentListener.onResult(activityResult);
        }
    }
}
