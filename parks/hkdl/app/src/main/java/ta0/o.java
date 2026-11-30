package ta0;

import java.util.Date;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class o extends e {
    private final Integer a;
    private final Integer b;
    private final Integer c;
    private final Date d;
    private final Integer e;
    private final String f;

    /* synthetic */ o(Integer num, Integer num2, Integer num3, Date date, Integer num4, String str, n nVar) {
        this.a = num;
        this.b = num2;
        this.c = num3;
        this.d = date;
        this.e = num4;
        this.f = str;
    }

    @Override // ta0.e
    public final Integer a() {
        return this.b;
    }

    @Override // ta0.e
    public final Integer b() {
        return this.a;
    }

    @Override // ta0.e
    public final Integer c() {
        return this.c;
    }

    @Override // ta0.e
    public final String e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            Integer num = this.a;
            if (num != null ? num.equals(eVar.b()) : eVar.b() == null) {
                Integer num2 = this.b;
                if (num2 != null ? num2.equals(eVar.a()) : eVar.a() == null) {
                    Integer num3 = this.c;
                    if (num3 != null ? num3.equals(eVar.c()) : eVar.c() == null) {
                        Date date = this.d;
                        if (date != null ? date.equals(eVar.f()) : eVar.f() == null) {
                            Integer num4 = this.e;
                            if (num4 != null ? num4.equals(eVar.g()) : eVar.g() == null) {
                                String str = this.f;
                                if (str != null ? str.equals(eVar.e()) : eVar.e() == null) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // ta0.e
    public final Date f() {
        return this.d;
    }

    @Override // ta0.e
    public final Integer g() {
        return this.e;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = num == null ? 0 : num.hashCode();
        Integer num2 = this.b;
        int iHashCode2 = num2 == null ? 0 : num2.hashCode();
        int i = iHashCode ^ 1000003;
        Integer num3 = this.c;
        int iHashCode3 = ((((i * 1000003) ^ iHashCode2) * 1000003) ^ (num3 == null ? 0 : num3.hashCode())) * 1000003;
        Date date = this.d;
        int iHashCode4 = (iHashCode3 ^ (date == null ? 0 : date.hashCode())) * 1000003;
        Integer num4 = this.e;
        int iHashCode5 = (iHashCode4 ^ (num4 == null ? 0 : num4.hashCode())) * 1000003;
        String str = this.f;
        return iHashCode5 ^ (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "AgeSignalsResult{ageRangeSource=" + this.a + ", ageLower=" + this.b + ", ageUpper=" + this.c + ", significantChangeApprovalDate=" + String.valueOf(this.d) + ", significantChangeStatus=" + this.e + ", installId=" + this.f + "}";
    }
}
