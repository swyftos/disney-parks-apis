package com.disney.wdpro.family_and_friends_ui.flutter.ui;

import android.app.Activity;
import com.disney.wdpro.family_and_friends_ui.flutter.PartyFlowResultPayload;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/FnfEmbedCompletionHandler;", "", "onFlowCompletedPreDismiss", "", "activity", "Landroid/app/Activity;", "result", "Lcom/disney/wdpro/family_and_friends_ui/flutter/PartyFlowResultPayload;", "onFlowCompletedPostDismiss", "", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FnfEmbedCompletionHandler {
    void onFlowCompletedPostDismiss(@NotNull Activity activity, @NotNull PartyFlowResultPayload result);

    boolean onFlowCompletedPreDismiss(@NotNull Activity activity, @NotNull PartyFlowResultPayload result);
}
