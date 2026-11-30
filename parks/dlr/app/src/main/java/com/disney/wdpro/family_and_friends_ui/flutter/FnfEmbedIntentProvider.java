package com.disney.wdpro.family_and_friends_ui.flutter;

import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "launch", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch;", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FnfEmbedIntentProvider {
    @Nullable
    Intent createIntent(@NotNull Context context, @NotNull FnfEmbedLaunch launch);
}
