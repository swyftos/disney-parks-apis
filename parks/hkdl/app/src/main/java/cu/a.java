package cu;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.facility.model.Facility;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class a extends f {
    private String facilityHours;

    public a(Facility facility) {
        this.facility = (Facility) com.google.common.base.p.t(facility, "Facility cannot be null");
    }

    @Override // cu.f
    public String a(Context context) {
        k70.d dVarE = new k70.d(context).e(this.facility.getName());
        String list = this.facility.getLocations().getList();
        if (!TextUtils.isEmpty(list)) {
            dVarE.l(list);
        }
        dVarE.l(this.facilityHours);
        dVarE.j(n2.accessibility_button_suffix);
        return dVarE.toString();
    }

    @Override // cu.f
    public String c() {
        return this.facilityHours;
    }

    @Override // cu.f
    public String e() {
        return this.facility.getType().name();
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 15504;
    }

    public a(Facility facility, String str) {
        this(facility);
        this.facilityHours = str;
    }
}
