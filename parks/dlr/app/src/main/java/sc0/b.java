package sc0;

import android.annotation.SuppressLint;
import android.util.SparseArray;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcp;
import com.google.android.gms.internal.mlkit_vision_barcode.zzra;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrc;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrn;
import com.google.android.gms.internal.mlkit_vision_barcode.zzro;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrs;
import com.google.android.gms.internal.mlkit_vision_barcode.zzvw;
import com.google.android.gms.internal.mlkit_vision_barcode.zzvx;
import com.google.android.gms.internal.mlkit_vision_barcode.zzvz;
import com.google.android.gms.internal.mlkit_vision_barcode.zzwe;
import com.google.android.gms.internal.mlkit_vision_barcode.zzwo;
import com.google.android.gms.internal.mlkit_vision_barcode.zzwp;
import com.google.android.gms.internal.mlkit_vision_barcode.zzws;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class b {
    private static final SparseArray a;
    private static final SparseArray b;
    static final AtomicReference c;

    @SuppressLint({"UseSparseArrays"})
    private static final Map d;

    static {
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        b = sparseArray2;
        c = new AtomicReference();
        sparseArray.put(-1, zzrn.zza);
        sparseArray.put(1, zzrn.zzb);
        sparseArray.put(2, zzrn.zzc);
        sparseArray.put(4, zzrn.zzd);
        sparseArray.put(8, zzrn.zze);
        sparseArray.put(16, zzrn.zzf);
        sparseArray.put(32, zzrn.zzg);
        sparseArray.put(64, zzrn.zzh);
        sparseArray.put(Gestures.TYPE_LONG_PRESS, zzrn.zzi);
        sparseArray.put(256, zzrn.zzj);
        sparseArray.put(512, zzrn.zzk);
        sparseArray.put(Defaults.RESPONSE_BODY_LIMIT, zzrn.zzl);
        sparseArray.put(2048, zzrn.zzm);
        sparseArray.put(AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH, zzrn.zzn);
        sparseArray2.put(0, zzro.zza);
        sparseArray2.put(1, zzro.zzb);
        sparseArray2.put(2, zzro.zzc);
        sparseArray2.put(3, zzro.zzd);
        sparseArray2.put(4, zzro.zze);
        sparseArray2.put(5, zzro.zzf);
        sparseArray2.put(6, zzro.zzg);
        sparseArray2.put(7, zzro.zzh);
        sparseArray2.put(8, zzro.zzi);
        sparseArray2.put(9, zzro.zzj);
        sparseArray2.put(10, zzro.zzk);
        sparseArray2.put(11, zzro.zzl);
        sparseArray2.put(12, zzro.zzm);
        HashMap map = new HashMap();
        d = map;
        map.put(1, zzvw.zzb);
        map.put(2, zzvw.zzc);
        map.put(4, zzvw.zzd);
        map.put(8, zzvw.zze);
        map.put(16, zzvw.zzf);
        map.put(32, zzvw.zzg);
        map.put(64, zzvw.zzh);
        map.put(Integer.valueOf(Gestures.TYPE_LONG_PRESS), zzvw.zzi);
        map.put(256, zzvw.zzj);
        map.put(512, zzvw.zzk);
        map.put(Integer.valueOf(Defaults.RESPONSE_BODY_LIMIT), zzvw.zzl);
        map.put(2048, zzvw.zzm);
        map.put(Integer.valueOf(AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH), zzvw.zzn);
    }

    public static zzrn a(int i) {
        zzrn zzrnVar = (zzrn) a.get(i);
        return zzrnVar == null ? zzrn.zza : zzrnVar;
    }

    public static zzro b(int i) {
        zzro zzroVar = (zzro) b.get(i);
        return zzroVar == null ? zzro.zza : zzroVar;
    }

    public static zzvz c(pc0.b bVar) {
        int iA = bVar.a();
        zzcp zzcpVar = new zzcp();
        if (iA == 0) {
            zzcpVar.zze(d.values());
        } else {
            for (Map.Entry entry : d.entrySet()) {
                if ((((Integer) entry.getKey()).intValue() & iA) != 0) {
                    zzcpVar.zzd((zzvw) entry.getValue());
                }
            }
        }
        zzvx zzvxVar = new zzvx();
        zzvxVar.zzb(zzcpVar.zzf());
        return zzvxVar.zzc();
    }

    public static String d() {
        return true != f() ? "play-services-mlkit-barcode-scanning" : "barcode-scanning";
    }

    static void e(zzwp zzwpVar, final zzrb zzrbVar) {
        zzwpVar.zzf(new zzwo() { // from class: sc0.a
            public final zzwe zza() {
                zzrd zzrdVar = new zzrd();
                zzra zzraVar = b.f() ? zzra.zzc : zzra.zzb;
                zzrb zzrbVar2 = zzrbVar;
                zzrdVar.zze(zzraVar);
                zzrs zzrsVar = new zzrs();
                zzrsVar.zzb(zzrbVar2);
                zzrdVar.zzh(zzrsVar.zzc());
                return zzws.zzf(zzrdVar);
            }
        }, zzrc.zzm);
    }

    static boolean f() {
        AtomicReference atomicReference = c;
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        boolean zB = o.b(com.google.mlkit.common.sdkinternal.i.c().b());
        atomicReference.set(Boolean.valueOf(zB));
        return zB;
    }
}
