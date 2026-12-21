package co.ujet.android.clean.data.inappivrcall;

import co.ujet.android.clean.data.inappivrcall.source.InAppIvrCallLocalDataSource;
import co.ujet.android.clean.data.inappivrcall.source.InAppIvrCallRemoteDataSource;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.inappivrcall.InAppIvrCallRepository;
import co.ujet.android.clean.entity.inappivrcall.InAppIvrCallArgs;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class InAppIvrCallRepositoryImpl implements InAppIvrCallRepository {
    public static WeakReference c;
    public final InAppIvrCallDataSource a;
    public final InAppIvrCallDataSource b;

    public InAppIvrCallRepositoryImpl(InAppIvrCallLocalDataSource inAppIvrCallLocalDataSource, InAppIvrCallRemoteDataSource inAppIvrCallRemoteDataSource) {
        this.b = inAppIvrCallLocalDataSource;
        this.a = inAppIvrCallRemoteDataSource;
    }

    @Override // co.ujet.android.clean.domain.inappivrcall.InAppIvrCallRepository
    public final void a() {
        this.b.a();
    }

    @Override // co.ujet.android.clean.domain.inappivrcall.InAppIvrCallRepository
    public final InAppIvrCallArgs b() {
        return this.b.b();
    }

    @Override // co.ujet.android.clean.domain.inappivrcall.InAppIvrCallRepository
    public final void a(String str, int i, String str2, String str3, Map map, LoadDataCallback loadDataCallback) {
        this.a.a(str, str2, i, str3, map, loadDataCallback);
    }

    @Override // co.ujet.android.clean.domain.inappivrcall.InAppIvrCallRepository
    public final void a(InAppIvrCallArgs inAppIvrCallArgs) {
        this.b.a(inAppIvrCallArgs);
    }
}
