package com.disney.wdpro.ticket_sales_base_lib.business;

import com.disney.wdpro.service.model.PersonName;
import com.google.common.base.p;
import com.google.common.base.y;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@SuppressFBWarnings({"NP_NULL_PARAM_DEREF"})
public class SettablePersonName extends PersonName {
    private static final int HASH = 21;
    private p<String> guestName;

    public SettablePersonName(String str, String str2, String str3, String str4, String str5) {
        super(str, str2, str3, str4, str5);
        this.guestName = p.a();
    }

    public static SettablePersonName fromPersonName(PersonName personName) {
        return new SettablePersonName((String) personName.getTitle().h(), (String) personName.getFirstName().h(), (String) personName.getMiddleName().h(), (String) personName.getLastName().h(), (String) personName.getSuffix().h());
    }

    public static boolean isProperName(PersonName personName) {
        return (personName == null || !personName.getFirstName().d() || y.b((String) personName.getFirstName().c()) || !personName.getLastName().d() || y.b((String) personName.getLastName().c())) ? false : true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            SettablePersonName settablePersonName = (SettablePersonName) obj;
            p pVarB = p.b(getFirstName().c() != null ? ((String) getFirstName().c()).toLowerCase() : null);
            p pVarB2 = p.b(getLastName().c() != null ? ((String) getLastName().c()).toLowerCase() : null);
            p pVarB3 = p.b(settablePersonName.getFirstName().c() != null ? ((String) settablePersonName.getFirstName().c()).toLowerCase() : null);
            p pVarB4 = p.b(settablePersonName.getLastName().c() != null ? ((String) settablePersonName.getLastName().c()).toLowerCase() : null);
            if (pVarB.equals(pVarB3) && pVarB2.equals(pVarB4)) {
                return true;
            }
        }
        return false;
    }

    public p<String> getGuestName() {
        return this.guestName;
    }

    public int hashCode() {
        boolean zD = getFirstName().d();
        int iHashCode = HASH;
        if (zD) {
            iHashCode = HASH * ((String) getFirstName().c()).toLowerCase().hashCode();
        }
        return getLastName().d() ? iHashCode * ((String) getLastName().c()).toLowerCase().hashCode() : iHashCode;
    }

    public void setFirstName(String str) {
        setFirstName(p.b(str));
    }

    public void setGuestName(String str) {
        this.guestName = p.b(str);
    }

    public void setLastName(String str) {
        setLastName(p.b(str));
    }

    public void setMiddleName(String str) {
        setMiddleName(p.b(str));
    }

    public void setSuffix(String str) {
        setSuffix(p.b(str));
    }

    public void setTitle(String str) {
        setTitle(p.b(str));
    }
}
