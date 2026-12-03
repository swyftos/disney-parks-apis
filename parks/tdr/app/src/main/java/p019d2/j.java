package p019d2;

/* JADX INFO: compiled from: InputMergerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class j {

    /* JADX INFO: compiled from: InputMergerFactory.java */
    class a extends j {
        a() {
        }

        @Override // p019d2.j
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
