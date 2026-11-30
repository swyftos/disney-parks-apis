package ue;

import android.content.Intent;
import android.net.Uri;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class g {
    private Intent a;
    private JSONObject b;
    private int c;
    private Uri d;

    public Intent a() {
        return this.a;
    }

    public JSONObject b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public Uri d() {
        return this.d;
    }

    public g e(Intent intent) {
        this.a = intent;
        return this;
    }

    public g f(int i) {
        this.c = i;
        return this;
    }

    public g g(Uri uri) {
        this.d = uri;
        return this;
    }
}
