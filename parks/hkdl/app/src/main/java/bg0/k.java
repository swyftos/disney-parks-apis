package bg0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public enum k {
    IMMEDIATE,
    DELAYED;

    public k hurried() {
        return this == DELAYED ? IMMEDIATE : this;
    }
}
