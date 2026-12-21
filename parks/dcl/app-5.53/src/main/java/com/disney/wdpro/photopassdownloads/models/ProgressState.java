package com.disney.wdpro.photopassdownloads.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ProgressState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/ProgressState;", "", "<init>", "()V", "Idle", "InProgress", "AllCompleted", "PartialFailed", "AllFailed", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState$AllCompleted;", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState$AllFailed;", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState$Idle;", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState$InProgress;", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState$PartialFailed;", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ProgressState {
    public /* synthetic */ ProgressState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: ProgressState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/ProgressState$Idle;", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Idle extends ProgressState {
        public static final Idle INSTANCE = new Idle();

        public boolean equals(Object other) {
            return this == other || (other instanceof Idle);
        }

        public int hashCode() {
            return -667580905;
        }

        public String toString() {
            return "Idle";
        }

        private Idle() {
            super(null);
        }
    }

    private ProgressState() {
    }

    /* JADX INFO: compiled from: ProgressState.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/ProgressState$InProgress;", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState;", "", "completed", "total", "", "retried", "<init>", "(IIZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getCompleted", "getTotal", "Z", "getRetried", "()Z", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class InProgress extends ProgressState {
        private final int completed;
        private final boolean retried;
        private final int total;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InProgress)) {
                return false;
            }
            InProgress inProgress = (InProgress) other;
            return this.completed == inProgress.completed && this.total == inProgress.total && this.retried == inProgress.retried;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.completed) * 31) + Integer.hashCode(this.total)) * 31) + Boolean.hashCode(this.retried);
        }

        public String toString() {
            return "InProgress(completed=" + this.completed + ", total=" + this.total + ", retried=" + this.retried + ")";
        }

        public InProgress(int i, int i2, boolean z) {
            super(null);
            this.completed = i;
            this.total = i2;
            this.retried = z;
        }

        public final int getCompleted() {
            return this.completed;
        }

        public final boolean getRetried() {
            return this.retried;
        }

        public final int getTotal() {
            return this.total;
        }
    }

    /* JADX INFO: compiled from: ProgressState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/ProgressState$AllCompleted;", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState;", "", "total", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getTotal", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AllCompleted extends ProgressState {
        private final int total;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AllCompleted) && this.total == ((AllCompleted) other).total;
        }

        public int hashCode() {
            return Integer.hashCode(this.total);
        }

        public String toString() {
            return "AllCompleted(total=" + this.total + ")";
        }

        public AllCompleted(int i) {
            super(null);
            this.total = i;
        }

        public final int getTotal() {
            return this.total;
        }
    }

    /* JADX INFO: compiled from: ProgressState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/ProgressState$PartialFailed;", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState;", "", "failedCount", "total", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getFailedCount", "getTotal", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PartialFailed extends ProgressState {
        private final int failedCount;
        private final int total;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartialFailed)) {
                return false;
            }
            PartialFailed partialFailed = (PartialFailed) other;
            return this.failedCount == partialFailed.failedCount && this.total == partialFailed.total;
        }

        public int hashCode() {
            return (Integer.hashCode(this.failedCount) * 31) + Integer.hashCode(this.total);
        }

        public String toString() {
            return "PartialFailed(failedCount=" + this.failedCount + ", total=" + this.total + ")";
        }

        public PartialFailed(int i, int i2) {
            super(null);
            this.failedCount = i;
            this.total = i2;
        }

        public final int getFailedCount() {
            return this.failedCount;
        }
    }

    /* JADX INFO: compiled from: ProgressState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/ProgressState$AllFailed;", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState;", "", "failedCount", "total", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getFailedCount", "getTotal", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AllFailed extends ProgressState {
        private final int failedCount;
        private final int total;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AllFailed)) {
                return false;
            }
            AllFailed allFailed = (AllFailed) other;
            return this.failedCount == allFailed.failedCount && this.total == allFailed.total;
        }

        public int hashCode() {
            return (Integer.hashCode(this.failedCount) * 31) + Integer.hashCode(this.total);
        }

        public String toString() {
            return "AllFailed(failedCount=" + this.failedCount + ", total=" + this.total + ")";
        }

        public AllFailed(int i, int i2) {
            super(null);
            this.failedCount = i;
            this.total = i2;
        }
    }
}
