package hf0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public enum k {
    IMMEDIATE,
    DELAYED;

    public k hurried() {
        return this == DELAYED ? IMMEDIATE : this;
    }
}
