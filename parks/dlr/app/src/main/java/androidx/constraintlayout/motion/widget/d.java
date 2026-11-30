package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f6515f = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f6516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f6517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f6518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f6519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    HashMap<String, androidx.constraintlayout.widget.a> f6520e;

    public d() {
        int i6 = f6515f;
        this.f6516a = i6;
        this.f6517b = i6;
        this.f6518c = null;
    }

    public abstract void a(HashMap<String, g4.d> map);

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract d clone();

    public d c(d dVar) {
        this.f6516a = dVar.f6516a;
        this.f6517b = dVar.f6517b;
        this.f6518c = dVar.f6518c;
        this.f6519d = dVar.f6519d;
        this.f6520e = dVar.f6520e;
        return this;
    }

    abstract void d(HashSet<String> hashSet);

    abstract void e(Context context, AttributeSet attributeSet);

    boolean f(String str) {
        String str2 = this.f6518c;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    public void g(HashMap<String, Integer> map) {
    }

    public d h(int i6) {
        this.f6517b = i6;
        return this;
    }
}
