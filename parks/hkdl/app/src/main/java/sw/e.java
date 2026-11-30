package sw;

import com.disney.wdpro.service.model.resort_dlr.AccommodationStatus;
import com.disney.wdpro.service.model.resort_dlr.StayLength;
import java.util.Date;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class e {
    private Date arrivalDateTime;
    private uw.f code;
    private Date departureDateTime;
    private uw.f facilityId;
    private final uw.f id;
    private final uw.f itineraryId;
    private String name;
    private String resortArea;
    private uw.c room;
    private AccommodationStatus status;
    private StayLength stayLength;

    public e(uw.f fVar, uw.f fVar2) {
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

    public String h() {
        return this.resortArea;
    }

    public uw.c i() {
        return this.room;
    }

    public AccommodationStatus j() {
        return this.status;
    }

    public StayLength k() {
        return this.stayLength;
    }

    public void l(Date date) {
        this.arrivalDateTime = date;
    }

    public void m(uw.f fVar) {
        this.code = fVar;
    }

    public void n(Date date) {
        this.departureDateTime = date;
    }

    public void o(uw.f fVar) {
        this.facilityId = fVar;
    }

    public void p(String str) {
        this.name = str;
    }

    public void q(String str) {
        this.resortArea = str;
    }

    public void r(uw.c cVar) {
        this.room = cVar;
    }

    public void s(AccommodationStatus accommodationStatus) {
        this.status = accommodationStatus;
    }

    public void t(StayLength stayLength) {
        this.stayLength = stayLength;
    }
}
