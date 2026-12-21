package com.disney.wdpro.photopassdownloads.models;

import androidx.work.ListenableWorker;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadResult.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/DownloadResult;", "", "Landroidx/work/ListenableWorker$Result;", "result", "", "lowStorage", "<init>", "(Landroidx/work/ListenableWorker$Result;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/work/ListenableWorker$Result;", "getResult", "()Landroidx/work/ListenableWorker$Result;", "Z", "getLowStorage", "()Z", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DownloadResult {
    private final boolean lowStorage;
    private final ListenableWorker.Result result;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadResult)) {
            return false;
        }
        DownloadResult downloadResult = (DownloadResult) other;
        return Intrinsics.areEqual(this.result, downloadResult.result) && this.lowStorage == downloadResult.lowStorage;
    }

    public int hashCode() {
        return (this.result.hashCode() * 31) + Boolean.hashCode(this.lowStorage);
    }

    public String toString() {
        return "DownloadResult(result=" + this.result + ", lowStorage=" + this.lowStorage + ")";
    }

    public DownloadResult(ListenableWorker.Result result, boolean z) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
        this.lowStorage = z;
    }

    public final boolean getLowStorage() {
        return this.lowStorage;
    }

    public final ListenableWorker.Result getResult() {
        return this.result;
    }
}
