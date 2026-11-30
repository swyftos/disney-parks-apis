package com.disney.wdpro.family_and_friends_ui.flutter;

import android.content.Context;
import android.content.Intent;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/NoOpFnfEmbedIntentProvider;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "launch", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch;", "Companion", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class NoOpFnfEmbedIntentProvider implements FnfEmbedIntentProvider {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    public static final String TAG = "NoOpProfileEmbedIP";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/NoOpFnfEmbedIntentProvider$Companion;", "", "<init>", "()V", "TAG", "", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedIntentProvider
    @Nullable
    public Intent createIntent(@NotNull Context context, @NotNull FnfEmbedLaunch launch) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(launch, "launch");
        LogInstrumentation.d(TAG, "No Flutter implementation available. Skipping launch: " + launch);
        return null;
    }
}
