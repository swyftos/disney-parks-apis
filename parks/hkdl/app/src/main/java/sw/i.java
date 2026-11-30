package sw;

import com.disney.wdpro.service.model.fastpass.FastPassSubtype;
import com.disney.wdpro.service.model.itinerary.Asset;
import com.disney.wdpro.service.model.itinerary.ItineraryItemStatus;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class i {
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
    private boolean multiDay;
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
    private FastPassSubtype subType;

    public i(uw.f fVar) {
        this.itineraryId = fVar;
    }

    public boolean A() {
        return this.recommendation;
    }

    public void B(boolean z) {
        this.allDay = z;
    }

    public void C(List<Asset> list) {
        this.assets = list;
    }

    public void D(boolean z) {
        this.cancellable = z;
    }

    public void E(String str) {
        this.displayEndDate = str;
    }

    public void F(String str) {
        this.displayEndTime = str;
    }

    public void G(String str) {
        this.displayStartDate = str;
    }

    public void H(String str) {
        this.displayStartTime = str;
    }

    public void I(boolean z) {
        this.experienceEndsBeforeParkClose = z;
    }

    public void J(uw.d dVar) {
        this.guestsWithRedemptionsRemaining = dVar;
    }

    public void K(LineEntitlementKind lineEntitlementKind) {
        this.kind = lineEntitlementKind;
    }

    public void L(boolean z) {
        this.modifiable = z;
    }

    public void M(boolean z) {
        this.multiDay = z;
    }

    public void N(boolean z) {
        this.multipleExperiences = z;
    }

    public void O(boolean z) {
        this.multipleLocations = z;
    }

    public void P(boolean z) {
        this.multipleParks = z;
    }

    public void Q(String str) {
        this.operationalDay = str;
    }

    public void R(boolean z) {
        this.overrideTimes = z;
    }

    public void S(boolean z) {
        this.recommendation = z;
    }

    public void T(String str) {
        this.reservationType = str;
    }

    public void U(Date date) {
        this.showEndDateTime = date;
    }

    public void V(Date date) {
        this.showStartDateTime = date;
    }

    public void W(String str) {
        this.showStartTime = str;
    }

    public void X(String str) {
        this.slot = str;
    }

    public void Y(ItineraryItemStatus itineraryItemStatus) {
        this.status = itineraryItemStatus;
    }

    public void Z(FastPassSubtype fastPassSubtype) {
        this.subType = fastPassSubtype;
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

    public FastPassSubtype r() {
        return this.subType;
    }

    public boolean s() {
        return this.multipleParks;
    }

    public boolean t() {
        return this.overrideTimes;
    }

    public boolean u() {
        return this.allDay;
    }

    public boolean v() {
        return this.cancellable;
    }

    public boolean w() {
        return this.modifiable;
    }

    public boolean x() {
        return this.multiDay;
    }

    public boolean y() {
        return this.multipleExperiences;
    }

    public boolean z() {
        return this.multipleLocations;
    }
}
