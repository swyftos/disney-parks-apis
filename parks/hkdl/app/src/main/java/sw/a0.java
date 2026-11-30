package sw;

import com.disney.wdpro.service.model.virtual_queue.BoardingGroup;
import com.disney.wdpro.service.model.virtual_queue.VirtualQueueStatus;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class a0 {
    private BoardingGroup boardingGroup;
    private String contentId;
    private String expectedSummoningTime;
    private final uw.f itineraryId;
    private int lineWaitTime;
    private String queueId;
    private boolean redeemWithBarcode;
    private VirtualQueueStatus status;

    public a0(uw.f fVar) {
        this.itineraryId = fVar;
    }

    public BoardingGroup a() {
        return this.boardingGroup;
    }

    public String b() {
        return this.contentId;
    }

    public String c() {
        return this.expectedSummoningTime;
    }

    public uw.f d() {
        return this.itineraryId;
    }

    public int e() {
        return this.lineWaitTime;
    }

    public String f() {
        return this.queueId;
    }

    public VirtualQueueStatus g() {
        return this.status;
    }

    public boolean h() {
        return this.redeemWithBarcode;
    }

    public void i(BoardingGroup boardingGroup) {
        this.boardingGroup = boardingGroup;
    }

    public void j(String str) {
        this.contentId = str;
    }

    public void k(String str) {
        this.expectedSummoningTime = str;
    }

    public void l(int i) {
        this.lineWaitTime = i;
    }

    public void m(String str) {
        this.queueId = str;
    }

    public void n(boolean z) {
        this.redeemWithBarcode = z;
    }

    public void o(VirtualQueueStatus virtualQueueStatus) {
        this.status = virtualQueueStatus;
    }
}
