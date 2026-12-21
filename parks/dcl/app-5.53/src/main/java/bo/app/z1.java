package bo.app;

import android.app.Activity;
import com.braze.models.IBrazeLocation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public interface z1 {
    static /* synthetic */ void a(z1 z1Var, long j, long j2, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestContentCardsSync");
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        z1Var.a(j, j2, i, z);
    }

    String a();

    void a(long j);

    void a(long j, long j2, int i, boolean z);

    void a(a2 a2Var);

    void a(b6 b6Var, u2 u2Var);

    void a(u2 u2Var);

    void a(y3.a aVar);

    void a(IBrazeLocation iBrazeLocation);

    void a(String str);

    void a(Throwable th);

    void a(boolean z);

    boolean a(x1 x1Var);

    void b(x1 x1Var);

    void b(String str);

    void b(Throwable th);

    void b(boolean z);

    boolean b();

    void c(boolean z);

    boolean c();

    void closeSession(Activity activity);

    void d();

    void e();

    void f();

    void g();

    void h();

    void openSession(Activity activity);

    void refreshFeatureFlags();

    static /* synthetic */ void a(z1 z1Var, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performPushDeliveryFlush");
        }
        if ((i & 1) != 0) {
            j = 0;
        }
        z1Var.a(j);
    }
}
