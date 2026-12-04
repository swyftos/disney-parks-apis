package Ib;

import android.content.Context;
import android.os.AsyncTask;
import android.provider.Settings;

/* JADX INFO: compiled from: ModelSpecificDistanceUpdater.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class f extends AsyncTask<Void, Void, Void> {
    private Exception a = null;
    private String b = null;
    private String c = null;
    private Context d;
    private d e;
    private a f;

    /* JADX INFO: compiled from: ModelSpecificDistanceUpdater.java */
    interface a {
        void a(String str, Exception exc, int i);
    }

    public f(Context context, String str, a aVar) {
        this.d = context;
        this.e = new d(str, e());
        this.f = aVar;
    }

    private String b() {
        return Settings.Secure.getString(this.d.getContentResolver(), "android_id");
    }

    private String c() {
        return Ib.a.a().toString();
    }

    private String d() {
        return this.d.getPackageName();
    }

    private String e() {
        return "Android Beacon Library;" + f() + ";" + d() + ";" + b() + ";" + c();
    }

    private String f() {
        return "2.19";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void doInBackground(Void... voidArr) {
        this.e.d();
        a aVar = this.f;
        if (aVar == null) {
            return null;
        }
        aVar.a(this.e.c(), this.e.a(), this.e.b());
        return null;
    }
}
