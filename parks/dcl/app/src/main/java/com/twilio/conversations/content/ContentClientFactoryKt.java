package com.twilio.conversations.content;

import com.twilio.twilsock.commands.CommandsScheduler;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ContentClientFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\u001a4\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001¨\u0006\f"}, d2 = {"createContentClient", "Lcom/twilio/conversations/content/ContentClient;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "commandsScheduler", "Lcom/twilio/twilsock/commands/CommandsScheduler;", "contentTemplatesUrl", "", "pageSize", "", "cacheTtlInSeconds", "", "convo-android_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContentClientFactoryKt {
    @JvmOverloads
    public static final ContentClient createContentClient(CoroutineScope coroutineScope, CommandsScheduler commandsScheduler, String contentTemplatesUrl) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(commandsScheduler, "commandsScheduler");
        Intrinsics.checkNotNullParameter(contentTemplatesUrl, "contentTemplatesUrl");
        return createContentClient$default(coroutineScope, commandsScheduler, contentTemplatesUrl, 0, 0L, 24, null);
    }

    @JvmOverloads
    public static final ContentClient createContentClient(CoroutineScope coroutineScope, CommandsScheduler commandsScheduler, String contentTemplatesUrl, int i) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(commandsScheduler, "commandsScheduler");
        Intrinsics.checkNotNullParameter(contentTemplatesUrl, "contentTemplatesUrl");
        return createContentClient$default(coroutineScope, commandsScheduler, contentTemplatesUrl, i, 0L, 16, null);
    }

    public static /* synthetic */ ContentClient createContentClient$default(CoroutineScope coroutineScope, CommandsScheduler commandsScheduler, String str, int i, long j, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 100;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            j = 5;
        }
        return createContentClient(coroutineScope, commandsScheduler, str, i3, j);
    }

    @JvmOverloads
    public static final ContentClient createContentClient(CoroutineScope coroutineScope, CommandsScheduler commandsScheduler, String contentTemplatesUrl, int i, long j) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(commandsScheduler, "commandsScheduler");
        Intrinsics.checkNotNullParameter(contentTemplatesUrl, "contentTemplatesUrl");
        Duration.Companion companion = Duration.INSTANCE;
        return new ContentClient(coroutineScope, commandsScheduler, contentTemplatesUrl, i, DurationKt.toDuration(j, DurationUnit.SECONDS), null);
    }
}
