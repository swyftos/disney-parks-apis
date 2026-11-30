package pd0;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstall;
import com.google.android.gms.internal.mlkit_code_scanner.zziv;
import com.google.android.gms.internal.mlkit_code_scanner.zzka;
import com.google.android.gms.internal.mlkit_code_scanner.zzkb;
import com.google.android.gms.internal.mlkit_code_scanner.zzkc;
import com.google.android.gms.internal.mlkit_code_scanner.zzny;
import com.google.android.gms.internal.mlkit_code_scanner.zzoa;
import com.google.android.gms.internal.mlkit_code_scanner.zzob;
import com.google.android.gms.internal.mlkit_code_scanner.zzoj;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.sdkinternal.m;
import com.google.mlkit.vision.codescanner.internal.GmsBarcodeScanningDelegateActivity;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Instrumented
public final class e implements od0.a {
    static final AtomicReference e = new AtomicReference();
    private static final Object f = new Object();
    private static boolean g;
    private final Context a;
    private final od0.b b;
    private final zzny c;
    private final zzoa d;

    public e(Context context, od0.b bVar) {
        zzoa zzoaVarZza = zzoa.zza(context);
        this.c = zzoj.zzb("play-services-code-scanner");
        this.a = context;
        this.b = bVar;
        this.d = zzoaVarZza;
    }

    static void d(ld0.a aVar, int i) {
        Pair pair = (Pair) e.getAndSet(null);
        if (pair == null) {
            LogInstrumentation.e("GmsBarcodeScannerImpl", "Scanning task source doesn't exist when setting back result.");
            return;
        }
        if (aVar != null) {
            ((TaskCompletionSource) pair.first).setResult(aVar);
        } else if (i == 201) {
            ((CancellationTokenSource) pair.second).cancel();
        } else {
            ((TaskCompletionSource) pair.first).setException(new fd0.a("Failed to scan code.", i));
        }
    }

    @Override // od0.a
    public final Task<ld0.a> a() {
        if (GoogleApiAvailabilityLight.getInstance().getApkVersion(this.a) >= 221500000) {
            return ModuleInstall.getClient(this.a).areModulesAvailable(new OptionalModuleApi[]{new OptionalModuleApi() { // from class: pd0.c
                public final Feature[] getOptionalFeatures() {
                    AtomicReference atomicReference = e.e;
                    return new Feature[]{m.b};
                }
            }}).onSuccessTask(new SuccessContinuation() { // from class: pd0.d
                public final Task then(Object obj) {
                    return this.a.b((ModuleAvailabilityResponse) obj);
                }
            });
        }
        c(207, SystemClock.elapsedRealtime(), System.currentTimeMillis());
        return Tasks.forException(new fd0.a("Code scanner module is not supported on current Google Play Services version, please upgrade.", 207));
    }

    final /* synthetic */ Task b(ModuleAvailabilityResponse moduleAvailabilityResponse) throws Exception {
        boolean z = false;
        if (moduleAvailabilityResponse.areModulesAvailable()) {
            if (new Intent().setPackage("com.google.android.gms").setAction("com.google.android.gms.mlkit.ACTION_SCAN_BARCODE").resolveActivity(this.a.getApplicationContext().getPackageManager()) != null) {
                z = true;
            }
        }
        synchronized (f) {
            try {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                final long jCurrentTimeMillis = System.currentTimeMillis();
                if (!z) {
                    if (!g) {
                        m.c(this.a, "barcode_ui");
                        g = true;
                    }
                    c(200, jElapsedRealtime, jCurrentTimeMillis);
                    return Tasks.forException(new fd0.a("Waiting for the Barcode UI module to be downloaded.", 200));
                }
                AtomicReference atomicReference = e;
                Pair pair = (Pair) atomicReference.getAndSet(null);
                if (pair != null) {
                    ((CancellationTokenSource) pair.second).cancel();
                }
                CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
                atomicReference.set(new Pair(taskCompletionSource, cancellationTokenSource));
                Intent intent = new Intent(this.a, (Class<?>) GmsBarcodeScanningDelegateActivity.class);
                intent.putExtra("extra_supported_formats", this.b.a());
                intent.putExtra("extra_allow_manual_input", this.b.c());
                intent.putExtra("extra_enable_auto_zoom", this.b.b());
                intent.setFlags(268435456);
                this.a.startActivity(intent);
                return taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: pd0.b
                    public final void onComplete(Task task) {
                        int iA;
                        e eVar = this.a;
                        long j = jElapsedRealtime;
                        long j2 = jCurrentTimeMillis;
                        if (task.isCanceled()) {
                            iA = 201;
                        } else {
                            iA = !task.isSuccessful() ? ((fd0.a) Preconditions.checkNotNull((fd0.a) task.getException())).a() : 0;
                        }
                        eVar.c(iA, j, j2);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final void c(int i, long j, long j2) {
        zzka zzkaVar;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzny zznyVar = this.c;
        zzkc zzkcVar = new zzkc();
        zziv zzivVar = new zziv();
        zzivVar.zzd(Integer.valueOf(this.b.a()));
        zzivVar.zza(Boolean.valueOf(this.b.c()));
        zzivVar.zzb(Long.valueOf(jElapsedRealtime - j));
        if (i == 0) {
            zzkaVar = zzka.zza;
        } else if (i != 207) {
            switch (i) {
                case 200:
                    zzkaVar = zzka.zzN;
                    break;
                case 201:
                    zzkaVar = zzka.zzO;
                    break;
                case 202:
                    zzkaVar = zzka.zzP;
                    break;
                case 203:
                    zzkaVar = zzka.zzQ;
                    break;
                case 204:
                    zzkaVar = zzka.zzR;
                    break;
                case 205:
                    zzkaVar = zzka.zzS;
                    break;
                default:
                    zzkaVar = zzka.zzX;
                    break;
            }
        } else {
            zzkaVar = zzka.zzU;
        }
        zzivVar.zzc(zzkaVar);
        zzkcVar.zzc(zzivVar.zze());
        zznyVar.zzc(zzob.zze(zzkcVar), zzkb.zzcr);
        this.d.zzc(24323, i, j2, jCurrentTimeMillis);
    }

    public final Feature[] getOptionalFeatures() {
        return new Feature[]{m.o};
    }
}
