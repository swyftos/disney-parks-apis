package pg0;

/* JADX INFO: loaded from: classes3.dex */
public enum k {
    IMMEDIATE,
    DELAYED;

    public k hurried() {
        return this == DELAYED ? IMMEDIATE : this;
    }
}
