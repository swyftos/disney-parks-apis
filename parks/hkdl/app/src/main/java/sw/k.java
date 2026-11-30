package sw;

import com.disney.wdpro.service.model.genie_plus.GeniePlusFeature;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class k {
    private List<GeniePlusFeature> features;
    private final uw.f itineraryId;

    public k(uw.f fVar) {
        this.itineraryId = fVar;
    }

    public List<GeniePlusFeature> a() {
        return this.features;
    }

    public uw.f b() {
        return this.itineraryId;
    }

    public void c(List<GeniePlusFeature> list) {
        this.features = list;
    }
}
