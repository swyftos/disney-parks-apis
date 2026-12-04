package p004b7;

import a7.a;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class i {
    private static i h;
    private byte[] a;
    private List b;
    private Date c;
    private int d;
    private int e;
    private int f;
    private int g;

    private i() {
    }

    public static i b(Context context) {
        if (h == null) {
            i iVar = new i();
            h = iVar;
            iVar.i(context);
        }
        return h;
    }

    public int a() {
        return this.d;
    }

    public void c(int i) {
        this.d = i;
    }

    public void d(Date date) {
        this.c = date;
    }

    public void e(List list) {
        this.b = list;
    }

    public void f(byte[] bArr) {
        this.a = bArr;
    }

    public int g() {
        return this.f;
    }

    public void h(int i) {
        this.f = i;
    }

    public void i(Context context) {
        this.a = a.h(context.getSharedPreferences("alv2_core.dat", 0).getString("temp.temp_key", ""));
        this.c = new Date();
    }

    public int j() {
        return this.e;
    }

    public void k(int i) {
        this.e = i;
    }

    public void l(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("alv2_core.dat", 0).edit();
        editorEdit.putString("temp.temp_key", a.a(this.a));
        editorEdit.commit();
    }

    public int m() {
        return this.g;
    }

    public void n(int i) {
        this.g = i;
    }

    public byte[] o() {
        return this.a;
    }
}
