package sw;

import com.disney.wdpro.service.model.dining.Prepaid;
import com.disney.wdpro.service.model.dining.addons.DiningItemAddOns;
import com.disney.wdpro.service.model.itinerary.Allergy;
import com.disney.wdpro.service.model.itinerary.SpecialRequest;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class d {
    private List<Allergy> allergies;
    private uw.f confirmationNumber;
    private boolean creditCardGuaranteed;
    private DiningItemAddOns diningAddOns;
    private String diningAsset;
    private uw.b hasAllergies;
    private uw.b hasSpecialRequests;
    private final uw.f itineraryId;
    private String mealPeriod;
    private Prepaid prepaid;
    private List<SpecialRequest> specialRequests;

    public d(uw.f fVar) {
        this.itineraryId = fVar;
    }

    public List<Allergy> a() {
        return this.allergies;
    }

    public uw.f b() {
        return this.confirmationNumber;
    }

    public DiningItemAddOns c() {
        return this.diningAddOns;
    }

    public String d() {
        return this.diningAsset;
    }

    public uw.b e() {
        return this.hasAllergies;
    }

    public uw.b f() {
        return this.hasSpecialRequests;
    }

    public uw.f g() {
        return this.itineraryId;
    }

    public String h() {
        return this.mealPeriod;
    }

    public Prepaid i() {
        return this.prepaid;
    }

    public List<SpecialRequest> j() {
        return this.specialRequests;
    }

    public boolean k() {
        return this.creditCardGuaranteed;
    }

    public void l(List<Allergy> list) {
        this.allergies = list;
    }

    public void m(uw.f fVar) {
        this.confirmationNumber = fVar;
    }

    public void n(boolean z) {
        this.creditCardGuaranteed = z;
    }

    public void o(DiningItemAddOns diningItemAddOns) {
        this.diningAddOns = diningItemAddOns;
    }

    public void p(String str) {
        this.diningAsset = str;
    }

    public void q(uw.b bVar) {
        this.hasAllergies = bVar;
    }

    public void r(uw.b bVar) {
        this.hasSpecialRequests = bVar;
    }

    public void s(String str) {
        this.mealPeriod = str;
    }

    public void t(Prepaid prepaid) {
        this.prepaid = prepaid;
    }

    public void u(List<SpecialRequest> list) {
        this.specialRequests = list;
    }
}
