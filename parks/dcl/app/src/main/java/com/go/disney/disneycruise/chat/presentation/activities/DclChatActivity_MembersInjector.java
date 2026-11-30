package com.go.disney.disneycruise.chat.presentation.activities;

import androidx.work.WorkManager;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes5.dex */
public final class DclChatActivity_MembersInjector implements MembersInjector<DclChatActivity> {
    public static void injectWorkManager(DclChatActivity instance, WorkManager workManager) {
        instance.workManager = workManager;
    }
}
