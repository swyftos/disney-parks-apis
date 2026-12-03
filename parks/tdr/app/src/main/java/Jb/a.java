package Jb;

/* JADX INFO: compiled from: AbstractAndroidLogger.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
abstract class a implements e {
    a() {
    }

    protected String g(String str, Object... objArr) {
        return objArr.length == 0 ? str : String.format(str, objArr);
    }
}
