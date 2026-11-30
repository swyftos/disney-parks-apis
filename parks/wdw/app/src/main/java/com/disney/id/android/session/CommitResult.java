package com.disney.id.android.session;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/session/CommitResult;", C4Constants.LogDomain.DEFAULT, "Committed", "Stale", "PersistFailed", "Lcom/disney/id/android/session/CommitResult$Committed;", "Lcom/disney/id/android/session/CommitResult$PersistFailed;", "Lcom/disney/id/android/session/CommitResult$Stale;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface CommitResult {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/id/android/session/CommitResult$Committed;", "Lcom/disney/id/android/session/CommitResult;", "<init>", "()V", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Committed implements CommitResult {
        public static final int $stable = 0;

        @NotNull
        public static final Committed INSTANCE = new Committed();

        private Committed() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/id/android/session/CommitResult$PersistFailed;", "Lcom/disney/id/android/session/CommitResult;", "<init>", "()V", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class PersistFailed implements CommitResult {
        public static final int $stable = 0;

        @NotNull
        public static final PersistFailed INSTANCE = new PersistFailed();

        private PersistFailed() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/id/android/session/CommitResult$Stale;", "Lcom/disney/id/android/session/CommitResult;", "<init>", "()V", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Stale implements CommitResult {
        public static final int $stable = 0;

        @NotNull
        public static final Stale INSTANCE = new Stale();

        private Stale() {
        }
    }
}
