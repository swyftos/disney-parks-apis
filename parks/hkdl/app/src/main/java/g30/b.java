package g30;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public enum b {
    AMX,
    MAS,
    VIS,
    DNN,
    JCB,
    DIN,
    SV,
    GC,
    CUP,
    KTTW,
    KTTMCARD;

    public static b fromValue(String str) {
        return valueOf(str);
    }

    public String value() {
        return name();
    }
}
