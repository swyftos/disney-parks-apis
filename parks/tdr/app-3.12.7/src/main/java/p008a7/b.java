package p008a7;

import android.content.Context;
import androidx.fragment.app.Fragment;
import dagger.android.DispatchingAndroidInjector;
import p139k7.a;

/* JADX INFO: compiled from: DaggerFragment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class b extends Fragment implements Z6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @a
    DispatchingAndroidInjector<Object> f14756a;

    public b() {
    }

    @Override // Z6.b
    public dagger.android.a<Object> f() {
        return this.f14756a;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        a.b(this);
        super.onAttach(context);
    }

    public b(int i10) {
        super(i10);
    }
}
