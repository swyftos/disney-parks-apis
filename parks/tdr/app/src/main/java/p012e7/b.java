package p012e7;

import android.content.Context;
import androidx.fragment.app.Fragment;
import dagger.android.DispatchingAndroidInjector;
import p042o7.a;

/* JADX INFO: compiled from: DaggerFragment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class b extends Fragment implements p009d7.b {

    @a
    DispatchingAndroidInjector<Object> a;

    public b() {
    }

    @Override // p009d7.b
    public dagger.android.a<Object> f() {
        return this.a;
    }

    public void onAttach(Context context) {
        a.b(this);
        super.onAttach(context);
    }

    public b(int i) {
        super(i);
    }
}
