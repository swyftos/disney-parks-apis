package sw;

import com.disney.wdpro.service.model.itinerary.Asset;
import com.disney.wdpro.service.model.itinerary.ItineraryItemStatus;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class h {
    private boolean allDay;
    private List<Asset> assets;
    private boolean cancellable;
    private String displayEndDate;
    private String displayEndTime;
    private String displayStartDate;
    private String displayStartTime;
    private boolean experienceEndsBeforeParkClose;
    private uw.d guestsWithRedemptionsRemaining;
    private final uw.f itineraryId;
    private LineEntitlementKind kind;
    private boolean modifiable;
    private boolean multipleExperiences;
    private boolean multipleLocations;
    private boolean multipleParks;
    private String operationalDay;
    private boolean overrideTimes;
    private String productName;
    private boolean recommendation;
    private String reservationType;
    private Date showEndDateTime;
    private Date showStartDateTime;
    private String showStartTime;
    private String slot;
    private ItineraryItemStatus status;

    public h(uw.f fVar) {
        this.itineraryId = fVar;
    }

    public void A(List<Asset> list) {
        this.assets = list;
    }

    public void B(boolean z) {
        this.cancellable = z;
    }

    public void C(String str) {
        this.displayEndDate = str;
    }

    public void D(String str) {
        this.displayEndTime = str;
    }

    public void E(String str) {
        this.displayStartDate = str;
    }

    public void F(String str) {
        this.displayStartTime = str;
    }

    public void G(boolean z) {
        this.experienceEndsBeforeParkClose = z;
    }

    public void H(uw.d dVar) {
        this.guestsWithRedemptionsRemaining = dVar;
    }

    public void I(LineEntitlementKind lineEntitlementKind) {
        this.kind = lineEntitlementKind;
    }

    public void J(boolean z) {
        this.modifiable = z;
    }

    public void K(boolean z) {
        this.multipleExperiences = z;
    }

    public void L(boolean z) {
        this.multipleLocations = z;
    }

    public void M(boolean z) {
        this.multipleParks = z;
    }

    public void N(String str) {
        this.operationalDay = str;
    }

    public void O(boolean z) {
        this.overrideTimes = z;
    }

    public void P(boolean z) {
        this.recommendation = z;
    }

    public void Q(String str) {
        this.reservationType = str;
    }

    public void R(Date date) {
        this.showEndDateTime = date;
    }

    public void S(Date date) {
        this.showStartDateTime = date;
    }

    public void T(String str) {
        this.showStartTime = str;
    }

    public void U(String str) {
        this.slot = str;
    }

    public void V(ItineraryItemStatus itineraryItemStatus) {
        this.status = itineraryItemStatus;
    }

    public List<Asset> a() {
        return this.assets;
    }

    public String b() {
        return this.displayEndDate;
    }

    public String c() {
        return this.displayEndTime;
    }

    public String d() {
        return this.displayStartDate;
    }

    public String e() {
        return this.displayStartTime;
    }

    public boolean f() {
        return this.experienceEndsBeforeParkClose;
    }

    public uw.d g() {
        return this.guestsWithRedemptionsRemaining;
    }

    public uw.f h() {
        return this.itineraryId;
    }

    public LineEntitlementKind i() {
        return this.kind;
    }

    public String j() {
        return this.operationalDay;
    }

    public String k() {
        return this.productName;
    }

    public String l() {
        return this.reservationType;
    }

    public Date m() {
        return this.showEndDateTime;
    }

    public Date n() {
        return this.showStartDateTime;
    }

    public String o() {
        return this.showStartTime;
    }

    public String p() {
        return this.slot;
    }

    public ItineraryItemStatus q() {
        return this.status;
    }

    public boolean r() {
        return this.multipleParks;
    }

    public boolean s() {
        return this.overrideTimes;
    }

    public boolean t() {
        return this.allDay;
    }

    public boolean u() {
        return this.cancellable;
    }

    public boolean v() {
        return this.modifiable;
    }

    public boolean w() {
        return this.multipleExperiences;
    }

    public boolean x() {
        return this.multipleLocations;
    }

    public boolean y() {
        return this.recommendation;
    }

    public void z(boolean z) {
        this.allDay = z;
    }
}
