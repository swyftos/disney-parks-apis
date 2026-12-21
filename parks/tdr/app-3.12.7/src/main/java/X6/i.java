package X6;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static i f13208h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f13209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f13210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Date f13211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f13215g;

    private i() {
    }

    public static i b(Context context) {
        if (f13208h == null) {
            i iVar = new i();
            f13208h = iVar;
            iVar.i(context);
        }
        return f13208h;
    }

    public int a() {
        return this.f13212d;
    }

    public void c(int i10) {
        this.f13212d = i10;
    }

    public void d(Date date) {
        this.f13211c = date;
    }

    public void e(List list) {
        this.f13210b = list;
    }

    public void f(byte[] bArr) {
        this.f13209a = bArr;
    }

    public int g() {
        return this.f13214f;
    }

    public void h(int i10) {
        this.f13214f = i10;
    }

    public void i(Context context) {
        this.f13209a = W6.a.h(context.getSharedPreferences("alv2_core.dat", 0).getString("temp.temp_key", ""));
        this.f13211c = new Date();
    }

    public int j() {
        return this.f13213e;
    }

    public void k(int i10) {
        this.f13213e = i10;
    }

    public void l(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("alv2_core.dat", 0).edit();
        editorEdit.putString("temp.temp_key", W6.a.a(this.f13209a));
        editorEdit.commit();
    }

    public int m() {
        return this.f13215g;
    }

    public void n(int i10) {
        this.f13215g = i10;
    }

    public byte[] o() {
        return this.f13209a;
    }
}
