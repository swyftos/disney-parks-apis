package androidx.constraintlayout.widget;

import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SparseIntArray f7043a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<Integer, HashSet<WeakReference<a>>> f7044b = new HashMap<>();

    public interface a {
    }

    public void a(int i6, a aVar) {
        HashSet<WeakReference<a>> hashSet = this.f7044b.get(Integer.valueOf(i6));
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.f7044b.put(Integer.valueOf(i6), hashSet);
        }
        hashSet.add(new WeakReference<>(aVar));
    }
}
