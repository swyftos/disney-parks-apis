package com.disney.wdpro.family_and_friends_ui.flutter.ui;

import android.app.Application;
import com.disney.wdpro.family_and_friends_ui.flutter.PartyFlowResultPayload;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000/\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/FnfEmbedFlowCompletionCoordinator;", "", "<init>", "()V", "completionHandler", "Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/FnfEmbedCompletionHandler;", "getCompletionHandler", "()Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/FnfEmbedCompletionHandler;", "setCompletionHandler", "(Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/FnfEmbedCompletionHandler;)V", "armed", "Lcom/disney/wdpro/family_and_friends_ui/flutter/PartyFlowResultPayload;", "callbacks", "com/disney/wdpro/family_and_friends_ui/flutter/ui/FnfEmbedFlowCompletionCoordinator$callbacks$1", "Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/FnfEmbedFlowCompletionCoordinator$callbacks$1;", "prepareCompletionOnNextResume", "", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "result", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FnfEmbedFlowCompletionCoordinator {

    @Nullable
    private static PartyFlowResultPayload armed;

    @Nullable
    private static FnfEmbedCompletionHandler completionHandler;

    @NotNull
    public static final FnfEmbedFlowCompletionCoordinator INSTANCE = new FnfEmbedFlowCompletionCoordinator();

    @NotNull
    private static final FnfEmbedFlowCompletionCoordinator$callbacks$1 callbacks = new FnfEmbedFlowCompletionCoordinator$callbacks$1();

    private FnfEmbedFlowCompletionCoordinator() {
    }

    @Nullable
    public final FnfEmbedCompletionHandler getCompletionHandler() {
        return completionHandler;
    }

    public final void prepareCompletionOnNextResume(@NotNull Application application, @NotNull PartyFlowResultPayload result) {
        Intrinsics.checkNotNullParameter(application, MimeTypes.BASE_TYPE_APPLICATION);
        Intrinsics.checkNotNullParameter(result, "result");
        FnfEmbedFlowCompletionCoordinator$callbacks$1 fnfEmbedFlowCompletionCoordinator$callbacks$1 = callbacks;
        application.unregisterActivityLifecycleCallbacks(fnfEmbedFlowCompletionCoordinator$callbacks$1);
        armed = result;
        application.registerActivityLifecycleCallbacks(fnfEmbedFlowCompletionCoordinator$callbacks$1);
    }

    public final void setCompletionHandler(@Nullable FnfEmbedCompletionHandler fnfEmbedCompletionHandler) {
        completionHandler = fnfEmbedCompletionHandler;
    }
}
