package ip0;

/* JADX INFO: loaded from: classes7.dex */
abstract class a implements f {
    a() {
    }

    protected String g(String str, Object... objArr) {
        return objArr.length == 0 ? str : String.format(str, objArr);
    }
}
