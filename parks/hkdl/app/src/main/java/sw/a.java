package sw;

import com.disney.wdpro.service.model.itinerary.PartyMix;
import com.disney.wdpro.service.model.resort.PackageEntitlement;
import java.util.Date;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class a {
    private Date arrivalDateTime;
    private uw.f code;
    private Date departureDateTime;
    private uw.f facilityId;
    private final uw.f id;
    private final uw.f itineraryId;
    private String name;
    private PackageEntitlement packageEntitlement;
    private PartyMix partyMix;
    private String resortArea;
    private String resortCheckInTime;
    private String resortCheckOutTime;
    private uw.e room;
    private String status;

    public a(uw.f fVar, uw.f fVar2) {
        this.id = fVar;
        this.itineraryId = fVar2;
    }

    public Date a() {
        return this.arrivalDateTime;
    }

    public uw.f b() {
        return this.code;
    }

    public Date c() {
        return this.departureDateTime;
    }

    public uw.f d() {
        return this.facilityId;
    }

    public uw.f e() {
        return this.id;
    }

    public uw.f f() {
        return this.itineraryId;
    }

    public String g() {
        return this.name;
    }

    public PackageEntitlement h() {
        return this.packageEntitlement;
    }

    public PartyMix i() {
        return this.partyMix;
    }

    public String j() {
        return this.resortArea;
    }

    public String k() {
        return this.resortCheckInTime;
    }

    public String l() {
        return this.resortCheckOutTime;
    }

    public uw.e m() {
        return this.room;
    }

    public String n() {
        return this.status;
    }

    public void o(Date date) {
        this.arrivalDateTime = date;
    }

    public void p(uw.f fVar) {
        this.code = fVar;
    }

    public void q(Date date) {
        this.departureDateTime = date;
    }

    public void r(uw.f fVar) {
        this.facilityId = fVar;
    }

    public void s(String str) {
        this.name = str;
    }

    public void t(PackageEntitlement packageEntitlement) {
        this.packageEntitlement = packageEntitlement;
    }

    public void u(PartyMix partyMix) {
        this.partyMix = partyMix;
    }

    public void v(String str) {
        this.resortArea = str;
    }

    public void w(String str) {
        this.resortCheckInTime = str;
    }

    public void x(String str) {
        this.resortCheckOutTime = str;
    }

    public void y(uw.e eVar) {
        this.room = eVar;
    }

    public void z(String str) {
        this.status = str;
    }
}
