package f30;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class d implements Serializable {
    private static final long serialVersionUID = 1;
    private final String code;
    private final String name;

    public d(String str, String str2) {
        this.name = str;
        this.code = str2;
    }

    public String a() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }

    public String toString() {
        return this.name;
    }
}
