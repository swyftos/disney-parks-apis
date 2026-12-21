package A7;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: A7.g0, reason: from toString */
/* JADX INFO: compiled from: TicketScanRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u0015R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"LA7/g0;", "", "", "rowNum", "columnNum", "", "cell", "<init>", "(IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getRowNum", "setRowNum", "(I)V", "b", "getColumnNum", "setColumnNum", "c", "Ljava/lang/String;", "getCell", "setCell", "(Ljava/lang/String;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TicketScanRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("rowNum")
    private int rowNum;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("columnNum")
    private int columnNum;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("cell")
    private String cell;

    public TicketScanRequest() {
        this(0, 0, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketScanRequest)) {
            return false;
        }
        TicketScanRequest ticketScanRequest = (TicketScanRequest) other;
        return this.rowNum == ticketScanRequest.rowNum && this.columnNum == ticketScanRequest.columnNum && C4448t.a(this.cell, ticketScanRequest.cell);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.rowNum) * 31) + Integer.hashCode(this.columnNum)) * 31) + this.cell.hashCode();
    }

    public String toString() {
        return "TicketScanRequest(rowNum=" + this.rowNum + ", columnNum=" + this.columnNum + ", cell=" + this.cell + ")";
    }

    public TicketScanRequest(int i10, int i11, String cell) {
        C4448t.f(cell, "cell");
        this.rowNum = i10;
        this.columnNum = i11;
        this.cell = cell;
    }

    public /* synthetic */ TicketScanRequest(int i10, int i11, String str, int i12, C4440k c4440k) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? "" : str);
    }
}
