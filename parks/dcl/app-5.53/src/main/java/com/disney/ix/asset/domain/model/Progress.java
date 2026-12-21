package com.disney.ix.asset.domain.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Progress.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/ix/asset/domain/model/Progress;", "", "<init>", "()V", "InProgress", "Completed", "Lcom/disney/ix/asset/domain/model/Progress$Completed;", "Lcom/disney/ix/asset/domain/model/Progress$InProgress;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class Progress {
    public /* synthetic */ Progress(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private Progress() {
    }

    /* JADX INFO: compiled from: Progress.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/disney/ix/asset/domain/model/Progress$InProgress;", "Lcom/disney/ix/asset/domain/model/Progress;", "", "percent", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getPercent", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class InProgress extends Progress {
        private final int percent;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InProgress) && this.percent == ((InProgress) other).percent;
        }

        public int hashCode() {
            return Integer.hashCode(this.percent);
        }

        public String toString() {
            return "InProgress(percent=" + this.percent + ")";
        }

        public final int getPercent() {
            return this.percent;
        }

        public InProgress(int i) {
            super(null);
            this.percent = i;
        }
    }

    /* JADX INFO: compiled from: Progress.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/ix/asset/domain/model/Progress$Completed;", "Lcom/disney/ix/asset/domain/model/Progress;", "<init>", "()V", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Completed extends Progress {
        public static final Completed INSTANCE = new Completed();

        private Completed() {
            super(null);
        }
    }
}
