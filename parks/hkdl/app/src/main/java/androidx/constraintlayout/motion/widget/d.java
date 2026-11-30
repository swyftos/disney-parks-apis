package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f6435f = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f6436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f6437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f6438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f6439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    HashMap<String, androidx.constraintlayout.widget.a> f6440e;

    public d() {
        int i6 = f6435f;
        this.f6436a = i6;
        this.f6437b = i6;
        this.f6438c = null;
    }

    public abstract void a(HashMap<String, c4.d> map);

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract d clone();

    public d c(d dVar) {
        this.f6436a = dVar.f6436a;
        this.f6437b = dVar.f6437b;
        this.f6438c = dVar.f6438c;
        this.f6439d = dVar.f6439d;
        this.f6440e = dVar.f6440e;
        return this;
    }

    abstract void d(HashSet<String> hashSet);

    abstract void e(Context context, AttributeSet attributeSet);

    boolean f(String str) {
        String str2 = this.f6438c;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    public void g(HashMap<String, Integer> map) {
    }

    public d h(int i6) {
        this.f6437b = i6;
        return this;
    }
}
