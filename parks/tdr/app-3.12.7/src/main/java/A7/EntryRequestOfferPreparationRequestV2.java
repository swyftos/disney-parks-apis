package A7;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: A7.f, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: EntryRequestOfferPreparationRequestV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\u0015R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"LA7/f;", "", "", "encryptTicketNo", "stageId", "", "additionalSeatAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getEncryptTicketNo", "setEncryptTicketNo", "(Ljava/lang/String;)V", "b", "getStageId", "setStageId", "c", "Ljava/lang/Integer;", "getAdditionalSeatAmount", "()Ljava/lang/Integer;", "setAdditionalSeatAmount", "(Ljava/lang/Integer;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EntryRequestOfferPreparationRequestV2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("stageId")
    private String stageId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("additionalSeatAmount")
    private Integer additionalSeatAmount;

    public EntryRequestOfferPreparationRequestV2() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestOfferPreparationRequestV2)) {
            return false;
        }
        EntryRequestOfferPreparationRequestV2 entryRequestOfferPreparationRequestV2 = (EntryRequestOfferPreparationRequestV2) other;
        return C4448t.a(this.encryptTicketNo, entryRequestOfferPreparationRequestV2.encryptTicketNo) && C4448t.a(this.stageId, entryRequestOfferPreparationRequestV2.stageId) && C4448t.a(this.additionalSeatAmount, entryRequestOfferPreparationRequestV2.additionalSeatAmount);
    }

    public int hashCode() {
        int iHashCode = ((this.encryptTicketNo.hashCode() * 31) + this.stageId.hashCode()) * 31;
        Integer num = this.additionalSeatAmount;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "EntryRequestOfferPreparationRequestV2(encryptTicketNo=" + this.encryptTicketNo + ", stageId=" + this.stageId + ", additionalSeatAmount=" + this.additionalSeatAmount + ")";
    }

    public EntryRequestOfferPreparationRequestV2(String encryptTicketNo, String stageId, Integer num) {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        C4448t.f(stageId, "stageId");
        this.encryptTicketNo = encryptTicketNo;
        this.stageId = stageId;
        this.additionalSeatAmount = num;
    }

    public /* synthetic */ EntryRequestOfferPreparationRequestV2(String str, String str2, Integer num, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? null : num);
    }
}
