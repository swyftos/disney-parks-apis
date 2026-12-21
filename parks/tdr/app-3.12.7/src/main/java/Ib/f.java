package Ib;

import android.content.Context;
import android.os.AsyncTask;
import android.provider.Settings;

/* JADX INFO: compiled from: ModelSpecificDistanceUpdater.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class f extends AsyncTask<Void, Void, Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Exception f3068a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3069b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3070c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f3071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f3072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f3073f;

    /* JADX INFO: compiled from: ModelSpecificDistanceUpdater.java */
    interface a {
        void a(String str, Exception exc, int i10);
    }

    public f(Context context, String str, a aVar) {
        this.f3071d = context;
        this.f3072e = new d(str, e());
        this.f3073f = aVar;
    }

    private String b() {
        return Settings.Secure.getString(this.f3071d.getContentResolver(), "android_id");
    }

    private String c() {
        return Ib.a.a().toString();
    }

    private String d() {
        return this.f3071d.getPackageName();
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
        this.f3072e.d();
        a aVar = this.f3073f;
        if (aVar == null) {
            return null;
        }
        aVar.a(this.f3072e.c(), this.f3072e.a(), this.f3072e.b());
        return null;
    }
}
