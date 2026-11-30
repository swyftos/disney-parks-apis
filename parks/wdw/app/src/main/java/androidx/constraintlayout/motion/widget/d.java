package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f6509f = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f6510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f6511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f6512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f6513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    HashMap<String, androidx.constraintlayout.widget.a> f6514e;

    public d() {
        int i6 = f6509f;
        this.f6510a = i6;
        this.f6511b = i6;
        this.f6512c = null;
    }

    public abstract void a(HashMap<String, g4.d> map);

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract d clone();

    public d c(d dVar) {
        this.f6510a = dVar.f6510a;
        this.f6511b = dVar.f6511b;
        this.f6512c = dVar.f6512c;
        this.f6513d = dVar.f6513d;
        this.f6514e = dVar.f6514e;
        return this;
    }

    abstract void d(HashSet<String> hashSet);

    abstract void e(Context context, AttributeSet attributeSet);

    boolean f(String str) {
        String str2 = this.f6512c;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    public void g(HashMap<String, Integer> map) {
    }

    public d h(int i6) {
        this.f6511b = i6;
        return this;
    }
}
