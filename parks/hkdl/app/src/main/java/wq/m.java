package wq;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\"\u0010\u0014R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b#\u0010\u0014¨\u0006$"}, d2 = {"Lwq/m;", "Ljava/io/Serializable;", "", "facilityId", "confirmationNumber", "Lwq/g;", "partyMix", "", "Lwq/h;", "selections", "Lwq/c;", "contactInfo", "Lwq/a;", "checkInFlowEntryPoint", "requesterId", "conflictingReservationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lwq/g;Ljava/util/List;Lwq/c;Lwq/a;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getConfirmationNumber", "Lwq/g;", "getPartyMix", "()Lwq/g;", "Ljava/util/List;", "getSelections", "()Ljava/util/List;", "Lwq/c;", "getContactInfo", "()Lwq/c;", "Lwq/a;", "getCheckInFlowEntryPoint", "()Lwq/a;", "getRequesterId", "getConflictingReservationId", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class m implements Serializable {
    private final a checkInFlowEntryPoint;
    private final String confirmationNumber;
    private final String conflictingReservationId;
    private final c contactInfo;
    private final String facilityId;
    private final g partyMix;
    private final String requesterId;
    private final List<h> selections;

    public m(String str, String str2, g gVar, List<h> list, c cVar, a aVar, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        Intrinsics.checkNotNullParameter(gVar, "partyMix");
        Intrinsics.checkNotNullParameter(list, "selections");
        Intrinsics.checkNotNullParameter(cVar, "contactInfo");
        Intrinsics.checkNotNullParameter(aVar, "checkInFlowEntryPoint");
        Intrinsics.checkNotNullParameter(str3, "requesterId");
        this.facilityId = str;
        this.confirmationNumber = str2;
        this.partyMix = gVar;
        this.selections = list;
        this.contactInfo = cVar;
        this.checkInFlowEntryPoint = aVar;
        this.requesterId = str3;
        this.conflictingReservationId = str4;
    }
}
