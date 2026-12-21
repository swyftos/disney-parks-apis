package p030c2;

/* JADX INFO: compiled from: InputMergerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class j {

    /* JADX INFO: compiled from: InputMergerFactory.java */
    class a extends j {
        a() {
        }

        @Override // p030c2.j
        public i a(String str) {
            return null;
        }
    }

    public static j c() {
        return new a();
    }

    public abstract i a(String str);

    public final i b(String str) {
        i iVarA = a(str);
        return iVarA == null ? i.a(str) : iVarA;
    }
}
