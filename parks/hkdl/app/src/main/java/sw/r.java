package sw;

import com.disney.wdpro.service.model.itinerary.Link;
import com.disney.wdpro.service.model.itinerary.PartyMix;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class r {
    private String asset;
    private Date endDateTime;
    private g entityStatus;
    private final uw.f id;
    private Date lastUpdate;
    private Map<String, Link> links;
    private boolean manageable;
    private uw.f ownerId;
    private PartyMix partyMix;
    private Date startDateTime;
    private String type;
    private final uw.f userSwid;

    public r(uw.f fVar, uw.f fVar2) {
        this.id = fVar;
        this.userSwid = fVar2;
    }

    public String a() {
        return this.asset;
    }

    public Date b() {
        return this.endDateTime;
    }

    public g c() {
        return this.entityStatus;
    }

    public uw.f d() {
        return this.id;
    }

    public Date e() {
        return this.lastUpdate;
    }

    public Map<String, Link> f() {
        return this.links;
    }

    public uw.f g() {
        return this.ownerId;
    }

    public PartyMix h() {
        return this.partyMix;
    }

    public Date i() {
        return this.startDateTime;
    }

    public String j() {
        return this.type;
    }

    public uw.f k() {
        return this.userSwid;
    }

    public boolean l() {
        return this.manageable;
    }

    public void m(String str) {
        this.asset = str;
    }

    public void n(Date date) {
        this.endDateTime = date;
    }

    public void o(g gVar) {
        this.entityStatus = gVar;
    }

    public void p(Date date) {
        this.lastUpdate = date;
    }

    public void q(Map<String, Link> map) {
        this.links = map;
    }

    public void r(boolean z) {
        this.manageable = z;
    }

    public void s(uw.f fVar) {
        this.ownerId = fVar;
    }

    public void t(PartyMix partyMix) {
        this.partyMix = partyMix;
    }

    public void u(Date date) {
        this.startDateTime = date;
    }

    public void v(String str) {
        this.type = str;
    }
}
