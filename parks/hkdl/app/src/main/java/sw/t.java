package sw;

import com.disney.wdpro.service.model.itinerary.Asset;
import com.disney.wdpro.service.model.itinerary.ItineraryItemStatus;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class t {
    protected boolean allDay;
    protected List<Asset> assets;
    protected boolean cancellable;
    protected String displayEndDate;
    protected String displayEndTime;
    protected String displayStartDate;
    protected String displayStartTime;
    private boolean experienceEndsBeforeParkClose;
    protected uw.d guestsWithRedemptionsRemaining;
    private final uw.f itineraryId;
    protected LineEntitlementKind kind;
    protected boolean modifiable;
    private boolean multiDay;
    protected boolean multipleExperiences;
    protected boolean multipleLocations;
    protected boolean multipleParks;
    protected String operationalDay;
    protected boolean overrideTimes;
    protected String productName;
    protected boolean recommendation;
    protected String reservationType;
    private Date showEndDateTime;
    private Date showStartDateTime;
    protected String showStartTime;
    protected String slot;
    protected ItineraryItemStatus status;

    public t(uw.f fVar) {
        this.itineraryId = fVar;
    }

    public void A(boolean z) {
        this.allDay = z;
    }

    public void B(List<Asset> list) {
        this.assets = list;
    }

    public void C(boolean z) {
        this.cancellable = z;
    }

    public void D(String str) {
        this.displayEndDate = str;
    }

    public void E(String str) {
        this.displayEndTime = str;
    }

    public void F(String str) {
        this.displayStartDate = str;
    }

    public void G(String str) {
        this.displayStartTime = str;
    }

    public void H(boolean z) {
        this.experienceEndsBeforeParkClose = z;
    }

    public void I(uw.d dVar) {
        this.guestsWithRedemptionsRemaining = dVar;
    }

    public void J(LineEntitlementKind lineEntitlementKind) {
        this.kind = lineEntitlementKind;
    }

    public void K(boolean z) {
        this.modifiable = z;
    }

    public void L(boolean z) {
        this.multiDay = z;
    }

    public void M(boolean z) {
        this.multipleExperiences = z;
    }

    public void N(boolean z) {
        this.multipleLocations = z;
    }

    public void O(boolean z) {
        this.multipleParks = z;
    }

    public void P(String str) {
        this.operationalDay = str;
    }

    public void Q(boolean z) {
        this.overrideTimes = z;
    }

    public void R(boolean z) {
        this.recommendation = z;
    }

    public void S(String str) {
        this.reservationType = str;
    }

    public void T(Date date) {
        this.showEndDateTime = date;
    }

    public void U(Date date) {
        this.showStartDateTime = date;
    }

    public void V(String str) {
        this.showStartTime = str;
    }

    public void W(String str) {
        this.slot = str;
    }

    public void X(ItineraryItemStatus itineraryItemStatus) {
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
        return this.multiDay;
    }

    public boolean x() {
        return this.multipleExperiences;
    }

    public boolean y() {
        return this.multipleLocations;
    }

    public boolean z() {
        return this.recommendation;
    }
}
