package ql0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public enum u {
    campaign("preinstall_campaign"),
    partner("preinstall_partner");

    private final String key;

    u(String str) {
        this.key = str;
    }

    public String getKey() {
        return this.key;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.key;
    }
}
