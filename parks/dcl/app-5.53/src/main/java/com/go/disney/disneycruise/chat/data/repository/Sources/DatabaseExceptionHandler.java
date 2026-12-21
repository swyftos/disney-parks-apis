package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.actions.SearchIntents;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteNotADatabaseException;

/* JADX INFO: compiled from: DatabaseExceptionHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fJ+\u0010\r\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\n\u001a\u00020\u00032\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u000e0\u0010¢\u0006\u0002\u0010\u0011J5\u0010\r\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\n\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u0001H\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u000e0\u0010¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\n\u0010\u0015\u001a\u00060\u0016j\u0002`\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/repository/Sources/DatabaseExceptionHandler;", "", "tag", "", "chatMetricsAnalytics", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;)V", "runSafely", "", "operation", OnBoardMetricsAnalyticsConstants.ACTION, "Ljava/lang/Runnable;", "querySafely", "T", SearchIntents.EXTRA_QUERY, "Ljava/util/concurrent/Callable;", "(Ljava/lang/String;Ljava/util/concurrent/Callable;)Ljava/lang/Object;", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;Ljava/util/concurrent/Callable;)Ljava/lang/Object;", "logDatabaseException", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class DatabaseExceptionHandler {
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private final String tag;

    public DatabaseExceptionHandler(String str, ChatMetricsAnalytics chatMetricsAnalytics) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(chatMetricsAnalytics, "chatMetricsAnalytics");
        this.tag = str;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
    }

    public final void runSafely(String operation, Runnable action) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(action, OnBoardMetricsAnalyticsConstants.ACTION);
        try {
            action.run();
        } catch (Exception e) {
            logDatabaseException(operation, e);
            this.chatMetricsAnalytics.recordHandledException(e);
        }
    }

    public final <T> T querySafely(String operation, Callable<T> query) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(query, SearchIntents.EXTRA_QUERY);
        return (T) querySafely(operation, null, query);
    }

    public final <T> T querySafely(String operation, T defaultValue, Callable<T> query) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(query, SearchIntents.EXTRA_QUERY);
        try {
            return query.call();
        } catch (Exception e) {
            logDatabaseException(operation, e);
            this.chatMetricsAnalytics.recordHandledException(e);
            return defaultValue;
        }
    }

    private final void logDatabaseException(String operation, Exception e) {
        if ((e instanceof SQLiteNotADatabaseException) || (e.getCause() instanceof SQLiteNotADatabaseException)) {
            LogInstrumentation.e(this.tag, operation + " failed: database passphrase mismatch or corrupt file — the DB file may need to be deleted on next initialization", e);
            return;
        }
        LogInstrumentation.e(this.tag, operation + " failed", e);
    }
}
