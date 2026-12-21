package com.disney.ix.asset.domain.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadResult.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/ix/asset/domain/model/DownloadResult;", "", "info", "Lcom/disney/ix/asset/domain/model/DownloadInfo;", "<init>", "(Lcom/disney/ix/asset/domain/model/DownloadInfo;)V", "getInfo", "()Lcom/disney/ix/asset/domain/model/DownloadInfo;", "Success", "Failure", "Lcom/disney/ix/asset/domain/model/DownloadResult$Failure;", "Lcom/disney/ix/asset/domain/model/DownloadResult$Success;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class DownloadResult {
    private final DownloadInfo info;

    public /* synthetic */ DownloadResult(DownloadInfo downloadInfo, DefaultConstructorMarker defaultConstructorMarker) {
        this(downloadInfo);
    }

    private DownloadResult(DownloadInfo downloadInfo) {
        this.info = downloadInfo;
    }

    public final DownloadInfo getInfo() {
        return this.info;
    }

    /* JADX INFO: compiled from: DownloadResult.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/ix/asset/domain/model/DownloadResult$Success;", "Lcom/disney/ix/asset/domain/model/DownloadResult;", "Lcom/disney/ix/asset/domain/model/DownloadInfo;", "downloadInfo", "<init>", "(Lcom/disney/ix/asset/domain/model/DownloadInfo;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/ix/asset/domain/model/DownloadInfo;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Success extends DownloadResult {
        private final DownloadInfo downloadInfo;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.downloadInfo, ((Success) other).downloadInfo);
        }

        public int hashCode() {
            return this.downloadInfo.hashCode();
        }

        public String toString() {
            return "Success(downloadInfo=" + this.downloadInfo + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(DownloadInfo downloadInfo) {
            super(downloadInfo, null);
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            this.downloadInfo = downloadInfo;
        }
    }

    /* JADX INFO: compiled from: DownloadResult.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/ix/asset/domain/model/DownloadResult$Failure;", "Lcom/disney/ix/asset/domain/model/DownloadResult;", "Lcom/disney/ix/asset/domain/model/DownloadInfo;", "downloadInfo", "", "error", "<init>", "(Lcom/disney/ix/asset/domain/model/DownloadInfo;Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/ix/asset/domain/model/DownloadInfo;", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Failure extends DownloadResult {
        private final DownloadInfo downloadInfo;
        private final Throwable error;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) other;
            return Intrinsics.areEqual(this.downloadInfo, failure.downloadInfo) && Intrinsics.areEqual(this.error, failure.error);
        }

        public int hashCode() {
            return (this.downloadInfo.hashCode() * 31) + this.error.hashCode();
        }

        public String toString() {
            return "Failure(downloadInfo=" + this.downloadInfo + ", error=" + this.error + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(DownloadInfo downloadInfo, Throwable th) {
            super(downloadInfo, null);
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            Intrinsics.checkNotNullParameter(th, "error");
            this.downloadInfo = downloadInfo;
            this.error = th;
        }
    }
}
