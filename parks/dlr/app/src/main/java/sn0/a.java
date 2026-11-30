package sn0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
abstract class a implements f {
    a() {
    }

    protected String g(String str, Object... objArr) {
        return objArr.length == 0 ? str : String.format(str, objArr);
    }
}
