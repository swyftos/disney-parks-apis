package p059l2;

import android.annotation.SuppressLint;
import androidx.p005lifecycle.LiveData;
import androidx.work.b;
import java.util.List;
import p019d2.u;

/* JADX INFO: compiled from: WorkSpecDao.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@SuppressLint({"UnknownNullness"})
public interface q {
    List<p> a(long j5);

    List<p> b();

    List<String> c(String str);

    u.a d(String str);

    void delete(String str);

    p e(String str);

    List<b> f(String str);

    List<p> g(int i5);

    int h();

    int i(String str, long j5);

    List<p.b> j(String str);

    List<p> k(int i5);

    void l(String str, b bVar);

    void m(p pVar);

    int n(u.a aVar, String... strArr);

    List<p> o();

    boolean p();

    int q(String str);

    LiveData<List<p.c>> r(List<String> list);

    int s(String str);

    void t(String str, long j5);
}
