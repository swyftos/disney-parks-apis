package com.go.disney.disneycruise.athome.utils;

import android.R;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/athome/utils/ViewUtils;", "", "<init>", "()V", "launchOnBoardExperience", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "apiHeaderProvider", "Lcom/go/disney/disneycruise/util/ApiHeaderProvider;", "onBoardExperienceIntent", "Landroid/content/Intent;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ViewUtils {
    public static final int $stable = 0;
    public static final ViewUtils INSTANCE = new ViewUtils();

    private ViewUtils() {
    }

    public final void launchOnBoardExperience(AppCompatActivity activity, ApiHeaderProvider apiHeaderProvider, Intent onBoardExperienceIntent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(apiHeaderProvider, "apiHeaderProvider");
        Intrinsics.checkNotNullParameter(onBoardExperienceIntent, "onBoardExperienceIntent");
        apiHeaderProvider.deleteConversationID();
        onBoardExperienceIntent.setFlags(268468224);
        activity.startActivity(onBoardExperienceIntent);
        activity.overrideActivityTransition(1, R.anim.fade_in, R.anim.fade_out);
        activity.finish();
    }
}
