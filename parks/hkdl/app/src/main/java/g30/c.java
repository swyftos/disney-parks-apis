package g30;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public enum c implements Serializable {
    PAYMENT("payment"),
    REFUND("refund"),
    RECURRING_PAYMENT("recurringPayment"),
    VALIDATE_CARD("validatecard");

    private final String value;

    c(String str) {
        this.value = str;
    }

    public static c fromValue(String str) {
        for (c cVar : values()) {
            if (cVar.value.equals(str)) {
                return cVar;
            }
        }
        throw new IllegalArgumentException(str);
    }

    public String value() {
        return this.value;
    }
}
