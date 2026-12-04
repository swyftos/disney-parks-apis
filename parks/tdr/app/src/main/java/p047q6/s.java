package p047q6;

/* JADX INFO: compiled from: ReflectionAccessFilter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface s {

    /* JADX INFO: compiled from: ReflectionAccessFilter.java */
    public enum a {
        ALLOW,
        INDECISIVE,
        BLOCK_INACCESSIBLE,
        BLOCK_ALL
    }

    a a(Class<?> cls);
}
