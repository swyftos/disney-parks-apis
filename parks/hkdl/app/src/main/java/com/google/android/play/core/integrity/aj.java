package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.integrity.internal.c1;
import com.google.android.play.integrity.internal.g0;
import com.google.android.play.integrity.internal.p0;
import com.google.android.play.integrity.internal.v0;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class aj {
    final com.google.android.play.integrity.internal.f a;
    private final v0 b;
    private final String c;
    private final Context d;
    private final at e;
    private final k f;

    aj(Context context, v0 v0Var, at atVar, k kVar) {
        this.c = context.getPackageName();
        this.b = v0Var;
        this.e = atVar;
        this.f = kVar;
        this.d = context;
        if (com.google.android.play.integrity.internal.j.b(context)) {
            this.a = new com.google.android.play.integrity.internal.f(context, v0Var, "IntegrityService", ak.a, new c1() { // from class: com.google.android.play.core.integrity.ae
                @Override // com.google.android.play.integrity.internal.c1
                public final Object a(IBinder iBinder) {
                    return p0.Y(iBinder);
                }
            }, null);
        } else {
            v0Var.b("Phonesky is not installed.", new Object[0]);
            this.a = null;
        }
    }

    static /* bridge */ /* synthetic */ Bundle a(aj ajVar, byte[] bArr, Long l, Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", ajVar.c);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l != null) {
            bundle.putLong("cloud.prj", l.longValue());
        }
        if (parcelable != null) {
            bundle.putParcelable("network", parcelable);
        }
        ArrayList arrayList = new ArrayList();
        g0.b(3, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(g0.a(arrayList)));
        return bundle;
    }

    final Task b(Activity activity, Bundle bundle) {
        if (this.a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, null));
        }
        int i = bundle.getInt("dialog.intent.type");
        this.b.d("requestAndShowDialog(%s, %s)", this.c, Integer.valueOf(i));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.a.t(new ag(this, taskCompletionSource, bundle, activity, taskCompletionSource, i), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task c(IntegrityTokenRequest integrityTokenRequest) {
        if (this.a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, null));
        }
        if (com.google.android.play.integrity.internal.j.a(this.d) < 82380000) {
            return Tasks.forException(new IntegrityServiceException(-14, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(integrityTokenRequest.nonce(), 10);
            Long lCloudProjectNumber = integrityTokenRequest.cloudProjectNumber();
            if (integrityTokenRequest instanceof ao) {
            }
            this.b.d("requestIntegrityToken(%s)", integrityTokenRequest);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.a.t(new af(this, taskCompletionSource, bArrDecode, lCloudProjectNumber, null, taskCompletionSource, integrityTokenRequest), taskCompletionSource);
            return taskCompletionSource.getTask();
        } catch (IllegalArgumentException e) {
            return Tasks.forException(new IntegrityServiceException(-13, e));
        }
    }
}
