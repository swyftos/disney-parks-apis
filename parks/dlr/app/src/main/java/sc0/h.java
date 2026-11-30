package sc0;

import android.graphics.Point;
import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.mlkit_vision_barcode.zzra;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrc;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrp;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrr;
import com.google.android.gms.internal.mlkit_vision_barcode.zzwp;
import com.google.android.gms.internal.mlkit_vision_barcode.zzws;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxk;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxn;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class h extends wc0.e implements pc0.a {
    private static final pc0.b m = new pc0.b.a().a();
    public static final /* synthetic */ int n = 0;
    private final boolean h;
    private final pc0.b i;
    final zzxk j;
    private int k;
    private boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h(pc0.b bVar, l lVar, Executor executor, zzwp zzwpVar, com.google.mlkit.common.sdkinternal.i iVar) {
        super(lVar, executor);
        bVar.b();
        this.i = bVar;
        boolean zF = b.f();
        this.h = zF;
        zzrp zzrpVar = new zzrp();
        zzrpVar.zzi(b.c(bVar));
        zzrr zzrrVarZzj = zzrpVar.zzj();
        zzrd zzrdVar = new zzrd();
        zzrdVar.zze(zF ? zzra.zzc : zzra.zzb);
        zzrdVar.zzg(zzrrVarZzj);
        zzwpVar.zzd(zzws.zzg(zzrdVar, 1), zzrc.zzk);
        this.j = null;
    }

    private final Task u(Task task, final int i, final int i2) {
        return task.onSuccessTask(new SuccessContinuation() { // from class: sc0.f
            public final Task then(Object obj) {
                return this.a.q(i, i2, (List) obj);
            }
        });
    }

    @Override // pc0.a
    public final Task<List<qc0.a>> I0(vc0.a aVar) {
        return u(super.a(aVar), aVar.j(), aVar.f());
    }

    @Override // wc0.e, java.io.Closeable, java.lang.AutoCloseable, pc0.a
    public final synchronized void close() {
        try {
            zzxk zzxkVar = this.j;
            if (zzxkVar != null) {
                zzxkVar.zzn(this.l);
                this.j.zzj();
            }
            super.close();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Feature[] getOptionalFeatures() {
        return this.h ? com.google.mlkit.common.sdkinternal.m.a : new Feature[]{com.google.mlkit.common.sdkinternal.m.b};
    }

    final /* synthetic */ Task q(int i, int i2, List list) throws Exception {
        if (this.j == null) {
            return Tasks.forResult(list);
        }
        this.k++;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qc0.a aVar = (qc0.a) it.next();
            if (aVar.b() == -1) {
                arrayList2.add(aVar);
            } else {
                arrayList.add(aVar);
            }
        }
        if (arrayList.isEmpty()) {
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                Point[] pointArrA = ((qc0.a) arrayList2.get(i3)).a();
                if (pointArrA != null) {
                    this.j.zzi(this.k, zzxn.zzg(Arrays.asList(pointArrA), i, i2, 0.0f));
                }
            }
        } else {
            this.l = true;
        }
        if (true != this.i.d()) {
            list = arrayList;
        }
        return Tasks.forResult(list);
    }
}
