package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.util.Strings;
import com.google.android.gms.internal.measurement.zzmo;
import com.google.android.gms.internal.measurement.zzmv;
import com.google.android.gms.internal.measurement.zzng;
import com.google.android.gms.internal.measurement.zzns;
import com.google.android.gms.internal.measurement.zzof;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzhh extends zzg {
    protected zzid zza;
    final zzp zzb;
    protected boolean zzc;
    private zzhc zzd;
    private final Set<zzhf> zze;
    private boolean zzf;
    private final AtomicReference<String> zzg;

    protected zzhh(zzgd zzgdVar) {
        super(zzgdVar);
        this.zze = new CopyOnWriteArraySet();
        this.zzc = true;
        this.zzg = new AtomicReference<>();
        this.zzb = new zzp(zzgdVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    protected final boolean zzz() {
        return false;
    }

    public final void zzab() {
        if (zzn().getApplicationContext() instanceof Application) {
            ((Application) zzn().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.zza);
        }
    }

    public final Boolean zzac() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) zzq().zza(atomicReference, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS, "boolean test flag value", new zzhi(this, atomicReference));
    }

    public final String zzad() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) zzq().zza(atomicReference, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS, "String test flag value", new zzht(this, atomicReference));
    }

    public final Long zzae() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) zzq().zza(atomicReference, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS, "long test flag value", new zzhu(this, atomicReference));
    }

    public final Integer zzaf() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) zzq().zza(atomicReference, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS, "int test flag value", new zzhx(this, atomicReference));
    }

    public final Double zzag() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) zzq().zza(atomicReference, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS, "double test flag value", new zzhw(this, atomicReference));
    }

    public final void zza(boolean z) {
        zzw();
        zzb();
        zzq().zza(new zzhz(this, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzc(boolean z) {
        zzd();
        zzb();
        zzw();
        zzr().zzw().zza("Setting app measurement enabled (FE)", Boolean.valueOf(z));
        zzs().zzb(z);
        zzam();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzam() {
        zzhh zzhhVar;
        zzd();
        String strZza = zzs().zzn.zza();
        if (strZza == null) {
            zzhhVar = this;
        } else if ("unset".equals(strZza)) {
            zzhhVar = this;
            zzhhVar.zza("app", "_npa", (Object) null, zzm().currentTimeMillis());
        } else {
            zzhhVar = this;
            zzhhVar.zza("app", "_npa", Long.valueOf("true".equals(strZza) ? 1L : 0L), zzhhVar.zzm().currentTimeMillis());
        }
        if (zzhhVar.zzy.zzab() && zzhhVar.zzc) {
            zzhhVar.zzr().zzw().zza("Recording app launch after enabling measurement for the first time (FE)");
            zzhhVar.zzai();
            if (zzns.zzb() && zzhhVar.zzt().zza(zzaq.zzbv)) {
                zzhhVar.zzk().zza.zza();
            }
            if (zzng.zzb() && zzhhVar.zzt().zza(zzaq.zzca) && zzhhVar.zzy.zzf().zza.zzc().zzi.zza() <= 0) {
                zzfq zzfqVarZzf = zzhhVar.zzy.zzf();
                zzfqVarZzf.zza.zzad();
                zzfqVarZzf.zza(zzfqVarZzf.zza.zzn().getPackageName());
            }
            if (zzhhVar.zzt().zza(zzaq.zzcq)) {
                zzhhVar.zzq().zza(new zzib(zzhhVar));
                return;
            }
            return;
        }
        zzhhVar.zzr().zzw().zza("Updating Scion state (FE)");
        zzhhVar.zzh().zzac();
    }

    public final void zza(String str, String str2, Bundle bundle) {
        zza(str, str2, bundle, true, true, zzm().currentTimeMillis());
    }

    final void zzb(String str, String str2, Bundle bundle) {
        zzb();
        zzd();
        zza(str, str2, zzm().currentTimeMillis(), bundle);
    }

    final void zza(String str, String str2, long j, Bundle bundle) {
        zzb();
        zzd();
        zza(str, str2, j, bundle, true, this.zzd == null || zzkw.zze(str2), false, null);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0128  */
    protected final void zza(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        zzhh zzhhVar;
        long j2;
        int i;
        int i2;
        Class<?> cls;
        List<String> listZzah;
        String str4 = str;
        Preconditions.checkNotEmpty(str4);
        Preconditions.checkNotNull(bundle);
        zzd();
        zzw();
        if (!this.zzy.zzab()) {
            zzr().zzw().zza("Event not sent since app measurement is disabled");
            return;
        }
        if (zzt().zza(zzaq.zzbb) && (listZzah = zzg().zzah()) != null && !listZzah.contains(str2)) {
            zzr().zzw().zza("Dropping non-safelisted event. event name, origin", str2, str4);
            return;
        }
        if (!this.zzf) {
            this.zzf = true;
            try {
                if (!this.zzy.zzt()) {
                    cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, zzn().getClassLoader());
                } else {
                    cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService");
                }
                try {
                    cls.getDeclaredMethod("initialize", Context.class).invoke(null, zzn());
                } catch (Exception e) {
                    zzr().zzi().zza("Failed to invoke Tag Manager's initialize() method", e);
                }
            } catch (ClassNotFoundException unused) {
                zzr().zzv().zza("Tag Manager is not found and thus will not be used");
            }
        }
        if (zzt().zza(zzaq.zzbh) && "_cmp".equals(str2) && bundle.containsKey("gclid")) {
            zza(TtmlNode.TEXT_EMPHASIS_AUTO, "_lgclid", bundle.getString("gclid"), zzm().currentTimeMillis());
        }
        if (zzof.zzb() && zzt().zza(zzaq.zzcm)) {
            zzu();
            if (z && zzkw.zzg(str2)) {
                zzp().zza(bundle, zzs().zzx.zza());
            }
        }
        if (z3) {
            zzu();
            if (!"_iap".equals(str2)) {
                zzkw zzkwVarZzi = this.zzy.zzi();
                if (!zzkwVarZzi.zza("event", str2)) {
                    i2 = 2;
                } else if (!zzkwVarZzi.zza("event", zzhb.zza, str2)) {
                    i2 = 13;
                } else if (zzkwVarZzi.zza("event", 40, str2)) {
                    i2 = 0;
                } else {
                    i2 = 2;
                }
                if (i2 != 0) {
                    zzr().zzh().zza("Invalid public event name. Event will not be logged (FE)", zzo().zza(str2));
                    this.zzy.zzi();
                    this.zzy.zzi().zza(i2, "_ev", zzkw.zza(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
            }
        }
        zzu();
        zzik zzikVarZza = zzi().zza(false);
        if (zzikVarZza != null && !bundle.containsKey("_sc")) {
            zzikVarZza.zzd = true;
        }
        zzin.zza(zzikVarZza, bundle, z && z3);
        boolean zEquals = "am".equals(str4);
        boolean zZze = zzkw.zze(str2);
        if (z && this.zzd != null && !zZze && !zEquals) {
            zzr().zzw().zza("Passing event to registered event handler (FE)", zzo().zza(str2), zzo().zza(bundle));
            this.zzd.interceptEvent(str4, str2, bundle, j);
            return;
        }
        if (this.zzy.zzag()) {
            int iZzb = zzp().zzb(str2);
            if (iZzb != 0) {
                zzr().zzh().zza("Invalid event name. Event will not be logged (FE)", zzo().zza(str2));
                zzp();
                this.zzy.zzi().zza(str3, iZzb, "_ev", zzkw.zza(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            List<String> listListOf = CollectionUtils.listOf((Object[]) new String[]{"_o", "_sn", "_sc", "_si"});
            String str5 = "_o";
            Bundle bundleZza = zzp().zza(str3, str2, bundle, listListOf, z3, true);
            String str6 = str2;
            zzik zzikVar = (bundleZza != null && bundleZza.containsKey("_sc") && bundleZza.containsKey("_si")) ? new zzik(bundleZza.getString("_sn"), bundleZza.getString("_sc"), Long.valueOf(bundleZza.getLong("_si")).longValue()) : null;
            if (zzikVar != null) {
                zzikVarZza = zzikVar;
            }
            if (zzt().zza(zzaq.zzat)) {
                zzu();
                if (zzi().zza(false) != null && "_ae".equals(str6)) {
                    long jZzb = zzk().zzb.zzb();
                    if (jZzb > 0) {
                        zzp().zza(bundleZza, jZzb);
                    }
                }
            }
            if (zzmv.zzb() && zzt().zza(zzaq.zzbu)) {
                if (!TtmlNode.TEXT_EMPHASIS_AUTO.equals(str4) && "_ssr".equals(str6)) {
                    zzkw zzkwVarZzp = zzp();
                    String string = bundleZza.getString("_ffr");
                    String strTrim = Strings.isEmptyOrWhitespace(string) ? null : string.trim();
                    if (zzkw.zzc(strTrim, zzkwVarZzp.zzs().zzu.zza())) {
                        zzkwVarZzp.zzr().zzw().zza("Not logging duplicate session_start_with_rollout event");
                        return;
                    }
                    zzkwVarZzp.zzs().zzu.zza(strTrim);
                } else if ("_ae".equals(str6)) {
                    String strZza = zzp().zzs().zzu.zza();
                    if (!TextUtils.isEmpty(strZza)) {
                        bundleZza.putString("_ffr", strZza);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleZza);
            long jNextLong = zzp().zzh().nextLong();
            if (zzs().zzp.zza() > 0 && zzs().zza(j) && zzs().zzr.zza()) {
                zzr().zzx().zza("Current session is expired, remove the session number, ID, and engagement time");
                j2 = 0;
                zza(TtmlNode.TEXT_EMPHASIS_AUTO, "_sid", (Object) null, zzm().currentTimeMillis());
                zza(TtmlNode.TEXT_EMPHASIS_AUTO, "_sno", (Object) null, zzm().currentTimeMillis());
                zza(TtmlNode.TEXT_EMPHASIS_AUTO, "_se", (Object) null, zzm().currentTimeMillis());
                zzhhVar = this;
            } else {
                zzhhVar = this;
                j2 = 0;
            }
            if (bundleZza.getLong("extend_session", j2) == 1) {
                zzhhVar.zzr().zzx().zza("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                zzhhVar.zzy.zze().zza.zza(j, true);
            }
            String[] strArr = (String[]) bundleZza.keySet().toArray(new String[bundleZza.size()]);
            Arrays.sort(strArr);
            if (zzmo.zzb() && zzhhVar.zzt().zza(zzaq.zzcg) && zzhhVar.zzt().zza(zzaq.zzcf)) {
                for (String str7 : strArr) {
                    zzhhVar.zzp();
                    Bundle[] bundleArrZzb = zzkw.zzb(bundleZza.get(str7));
                    if (bundleArrZzb != null) {
                        bundleZza.putParcelableArray(str7, bundleArrZzb);
                    }
                }
            } else {
                int length = strArr.length;
                int length2 = 0;
                int i3 = 0;
                while (i3 < length) {
                    String str8 = strArr[i3];
                    Object obj = bundleZza.get(str8);
                    zzhhVar.zzp();
                    Bundle[] bundleArrZzb2 = zzkw.zzb(obj);
                    if (bundleArrZzb2 != null) {
                        bundleZza.putInt(str8, bundleArrZzb2.length);
                        int i4 = 0;
                        while (i4 < bundleArrZzb2.length) {
                            Bundle bundle2 = bundleArrZzb2[i4];
                            zzin.zza(zzikVarZza, bundle2, true);
                            Bundle bundleZza2 = zzhhVar.zzp().zza(str3, "_ep", bundle2, listListOf, z3, false);
                            bundleZza2.putString("_en", str6);
                            bundleZza2.putLong("_eid", jNextLong);
                            bundleZza2.putString("_gn", str8);
                            bundleZza2.putInt("_ll", bundleArrZzb2.length);
                            bundleZza2.putInt("_i", i4);
                            arrayList.add(bundleZza2);
                            i4++;
                            str8 = str8;
                            length = length;
                        }
                        i = length;
                        length2 += bundleArrZzb2.length;
                    } else {
                        i = length;
                    }
                    i3++;
                    jNextLong = jNextLong;
                    strArr = strArr;
                    length = i;
                }
                long j3 = jNextLong;
                if (length2 != 0) {
                    bundleZza.putLong("_eid", j3);
                    bundleZza.putInt("_epc", length2);
                }
            }
            int i5 = 0;
            while (i5 < arrayList.size()) {
                Bundle bundleZza3 = (Bundle) arrayList.get(i5);
                String str9 = i5 != 0 ? "_ep" : str6;
                String str10 = str5;
                bundleZza3.putString(str10, str4);
                if (z2) {
                    bundleZza3 = zzhhVar.zzp().zza(bundleZza3);
                }
                Bundle bundle3 = bundleZza3;
                zzhhVar.zzh().zza(new zzao(str9, new zzan(bundle3), str4, j), str3);
                if (!zEquals) {
                    Iterator<zzhf> it = zzhhVar.zze.iterator();
                    while (it.hasNext()) {
                        it.next().onEvent(str, str6, new Bundle(bundle3), j);
                    }
                }
                i5++;
                str4 = str;
                str6 = str6;
                str5 = str10;
            }
            String str11 = str6;
            zzhhVar.zzu();
            if (zzhhVar.zzi().zza(false) == null || !"_ae".equals(str11)) {
                return;
            }
            zzhhVar.zzk().zza(true, true, zzhhVar.zzm().elapsedRealtime());
        }
    }

    public final void zza(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        zzb();
        if (str == null) {
            str = "app";
        }
        String str3 = str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (zzt().zza(zzaq.zzcc) && zzkw.zzc(str2, "screen_view")) {
            zzi().zza(bundle2, j);
        } else {
            zzb(str3, str2, j, bundle2, z2, !z2 || this.zzd == null || zzkw.zze(str2), !z, null);
        }
    }

    private final void zzb(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        zzq().zza(new zzhk(this, str, str2, j, zzkw.zzb(bundle), z, z2, z3, str3));
    }

    public final void zza(String str, String str2, Object obj, boolean z) {
        zza(str, str2, obj, true, zzm().currentTimeMillis());
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    public final void zza(String str, String str2, Object obj, boolean z, long j) {
        int iZzc;
        if (str == null) {
            str = "app";
        }
        String str3 = str;
        if (z) {
            iZzc = zzp().zzc(str2);
        } else {
            zzkw zzkwVarZzp = zzp();
            if (!zzkwVarZzp.zza("user property", str2)) {
                iZzc = 6;
            } else if (!zzkwVarZzp.zza("user property", zzhd.zza, str2)) {
                iZzc = 15;
            } else if (zzkwVarZzp.zza("user property", 24, str2)) {
                iZzc = 0;
            } else {
                iZzc = 6;
            }
        }
        if (iZzc != 0) {
            zzp();
            this.zzy.zzi().zza(iZzc, "_ev", zzkw.zza(str2, 24, true), str2 != null ? str2.length() : 0);
            return;
        }
        if (obj != null) {
            int iZzb = zzp().zzb(str2, obj);
            if (iZzb != 0) {
                zzp();
                this.zzy.zzi().zza(iZzb, "_ev", zzkw.zza(str2, 24, true), ((obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0);
                return;
            } else {
                Object objZzc = zzp().zzc(str2, obj);
                if (objZzc != null) {
                    zza(str3, str2, j, objZzc);
                    return;
                }
                return;
            }
        }
        zza(str3, str2, j, (Object) null);
    }

    private final void zza(String str, String str2, long j, Object obj) {
        zzq().zza(new zzhn(this, str, str2, obj, j));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    final void zza(String str, String str2, Object obj, long j) {
        String str3;
        Object obj2;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzd();
        zzb();
        zzw();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (!TextUtils.isEmpty(str4)) {
                    Long lValueOf = Long.valueOf("false".equals(str4.toLowerCase(Locale.ENGLISH)) ? 1L : 0L);
                    zzs().zzn.zza(lValueOf.longValue() == 1 ? "true" : "false");
                    obj2 = lValueOf;
                } else if (obj == null) {
                    zzs().zzn.zza("unset");
                    obj2 = obj;
                } else {
                    str3 = str2;
                    obj2 = obj;
                }
            } else if (obj == null) {
                zzs().zzn.zza("unset");
                obj2 = obj;
            } else {
                str3 = str2;
                obj2 = obj;
            }
            str3 = "_npa";
        } else {
            str3 = str2;
            obj2 = obj;
        }
        if (!this.zzy.zzab()) {
            zzr().zzx().zza("User property not set since app measurement is disabled");
        } else if (this.zzy.zzag()) {
            zzh().zza(new zzkr(str3, j, obj2, str));
        }
    }

    public final List<zzkr> zzb(boolean z) {
        zzb();
        zzw();
        zzr().zzx().zza("Getting user properties (FE)");
        if (zzq().zzg()) {
            zzr().zzf().zza("Cannot get all user properties from analytics worker thread");
            return Collections.emptyList();
        }
        if (zzx.zza()) {
            zzr().zzf().zza("Cannot get all user properties from main thread");
            return Collections.emptyList();
        }
        AtomicReference atomicReference = new AtomicReference();
        this.zzy.zzq().zza(atomicReference, 5000L, "get user properties", new zzhm(this, atomicReference, z));
        List<zzkr> list = (List) atomicReference.get();
        if (list != null) {
            return list;
        }
        zzr().zzf().zza("Timed out waiting for get user properties, includeInternal", Boolean.valueOf(z));
        return Collections.emptyList();
    }

    public final String zzah() {
        zzb();
        return this.zzg.get();
    }

    final void zza(String str) {
        this.zzg.set(str);
    }

    public final void zzai() {
        zzd();
        zzb();
        zzw();
        if (this.zzy.zzag()) {
            if (zzt().zza(zzaq.zzbg)) {
                zzy zzyVarZzt = zzt();
                zzyVarZzt.zzu();
                Boolean boolZze = zzyVarZzt.zze("google_analytics_deferred_deep_link_enabled");
                if (boolZze != null && boolZze.booleanValue()) {
                    zzr().zzw().zza("Deferred Deep Link feature enabled.");
                    zzq().zza(new Runnable(this) { // from class: com.google.android.gms.measurement.internal.zzhj
                        private final zzhh zza;

                        {
                            this.zza = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            zzhh zzhhVar = this.zza;
                            zzhhVar.zzd();
                            if (zzhhVar.zzs().zzs.zza()) {
                                zzhhVar.zzr().zzw().zza("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long jZza = zzhhVar.zzs().zzt.zza();
                            zzhhVar.zzs().zzt.zza(1 + jZza);
                            if (jZza < 5) {
                                zzhhVar.zzy.zzah();
                            } else {
                                zzhhVar.zzr().zzi().zza("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                zzhhVar.zzs().zzs.zza(true);
                            }
                        }
                    });
                }
            }
            zzh().zzae();
            this.zzc = false;
            String strZzw = zzs().zzw();
            if (TextUtils.isEmpty(strZzw)) {
                return;
            }
            zzl().zzaa();
            if (strZzw.equals(Build.VERSION.RELEASE)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", strZzw);
            zza(TtmlNode.TEXT_EMPHASIS_AUTO, "_ou", bundle);
        }
    }

    public final void zza(zzhc zzhcVar) {
        zzhc zzhcVar2;
        zzd();
        zzb();
        zzw();
        if (zzhcVar != null && zzhcVar != (zzhcVar2 = this.zzd)) {
            Preconditions.checkState(zzhcVar2 == null, "EventInterceptor already set.");
        }
        this.zzd = zzhcVar;
    }

    public final void zza(zzhf zzhfVar) {
        zzb();
        zzw();
        Preconditions.checkNotNull(zzhfVar);
        if (this.zze.add(zzhfVar)) {
            return;
        }
        zzr().zzi().zza("OnEventListener already registered");
    }

    public final void zzb(zzhf zzhfVar) {
        zzb();
        zzw();
        Preconditions.checkNotNull(zzhfVar);
        if (this.zze.remove(zzhfVar)) {
            return;
        }
        zzr().zzi().zza("OnEventListener had not been registered");
    }

    public final void zza(Bundle bundle) {
        zza(bundle, zzm().currentTimeMillis());
    }

    public final void zza(Bundle bundle, long j) {
        Preconditions.checkNotNull(bundle);
        zzb();
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            zzr().zzi().zza("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        zzb(bundle2, j);
    }

    public final void zzb(Bundle bundle) {
        Preconditions.checkNotNull(bundle);
        Preconditions.checkNotEmpty(bundle.getString("app_id"));
        zza();
        zzb(new Bundle(bundle), zzm().currentTimeMillis());
    }

    private final void zzb(Bundle bundle, long j) {
        Preconditions.checkNotNull(bundle);
        zzgy.zza(bundle, "app_id", String.class, null);
        zzgy.zza(bundle, "origin", String.class, null);
        zzgy.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.NAME, String.class, null);
        zzgy.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.VALUE, Object.class, null);
        zzgy.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, String.class, null);
        zzgy.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.class, 0L);
        zzgy.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, String.class, null);
        zzgy.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, Bundle.class, null);
        zzgy.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, String.class, null);
        zzgy.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, Bundle.class, null);
        zzgy.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.class, 0L);
        zzgy.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, String.class, null);
        zzgy.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, Bundle.class, null);
        Preconditions.checkNotEmpty(bundle.getString(AppMeasurementSdk.ConditionalUserProperty.NAME));
        Preconditions.checkNotEmpty(bundle.getString("origin"));
        Preconditions.checkNotNull(bundle.get(AppMeasurementSdk.ConditionalUserProperty.VALUE));
        bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, j);
        String string = bundle.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
        Object obj = bundle.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
        if (zzp().zzc(string) != 0) {
            zzr().zzf().zza("Invalid conditional user property name", zzo().zzc(string));
            return;
        }
        if (zzp().zzb(string, obj) != 0) {
            zzr().zzf().zza("Invalid conditional user property value", zzo().zzc(string), obj);
            return;
        }
        Object objZzc = zzp().zzc(string, obj);
        if (objZzc == null) {
            zzr().zzf().zza("Unable to normalize conditional user property value", zzo().zzc(string), obj);
            return;
        }
        zzgy.zza(bundle, objZzc);
        long j2 = bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT);
        if (!TextUtils.isEmpty(bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME)) && (j2 > 15552000000L || j2 < 1)) {
            zzr().zzf().zza("Invalid conditional user property timeout", zzo().zzc(string), Long.valueOf(j2));
            return;
        }
        long j3 = bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE);
        if (j3 > 15552000000L || j3 < 1) {
            zzr().zzf().zza("Invalid conditional user property time to live", zzo().zzc(string), Long.valueOf(j3));
        } else {
            zzq().zza(new zzhr(this, bundle));
        }
    }

    public final void zzc(String str, String str2, Bundle bundle) {
        zzb();
        zzb((String) null, str, str2, bundle);
    }

    public final void zza(String str, String str2, String str3, Bundle bundle) {
        Preconditions.checkNotEmpty(str);
        zza();
        zzb(str, str2, str3, bundle);
    }

    private final void zzb(String str, String str2, String str3, Bundle bundle) {
        long jCurrentTimeMillis = zzm().currentTimeMillis();
        Preconditions.checkNotEmpty(str2);
        Bundle bundle2 = new Bundle();
        if (str != null) {
            bundle2.putString("app_id", str);
        }
        bundle2.putString(AppMeasurementSdk.ConditionalUserProperty.NAME, str2);
        bundle2.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, jCurrentTimeMillis);
        if (str3 != null) {
            bundle2.putString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, str3);
            bundle2.putBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, bundle);
        }
        zzq().zza(new zzhq(this, bundle2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzc(Bundle bundle) {
        zzd();
        zzw();
        Preconditions.checkNotNull(bundle);
        Preconditions.checkNotEmpty(bundle.getString(AppMeasurementSdk.ConditionalUserProperty.NAME));
        Preconditions.checkNotEmpty(bundle.getString("origin"));
        Preconditions.checkNotNull(bundle.get(AppMeasurementSdk.ConditionalUserProperty.VALUE));
        if (!this.zzy.zzab()) {
            zzr().zzx().zza("Conditional property not set since app measurement is disabled");
            return;
        }
        zzkr zzkrVar = new zzkr(bundle.getString(AppMeasurementSdk.ConditionalUserProperty.NAME), bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP), bundle.get(AppMeasurementSdk.ConditionalUserProperty.VALUE), bundle.getString("origin"));
        try {
            zzao zzaoVarZza = zzp().zza(bundle.getString("app_id"), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS), bundle.getString("origin"), 0L, true, false);
            zzh().zza(new zzw(bundle.getString("app_id"), bundle.getString("origin"), zzkrVar, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), false, bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME), zzp().zza(bundle.getString("app_id"), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS), bundle.getString("origin"), 0L, true, false), bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT), zzaoVarZza, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE), zzp().zza(bundle.getString("app_id"), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS), bundle.getString("origin"), 0L, true, false)));
        } catch (IllegalArgumentException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzd(Bundle bundle) {
        zzd();
        zzw();
        Preconditions.checkNotNull(bundle);
        Preconditions.checkNotEmpty(bundle.getString(AppMeasurementSdk.ConditionalUserProperty.NAME));
        if (!this.zzy.zzab()) {
            zzr().zzx().zza("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            zzh().zza(new zzw(bundle.getString("app_id"), bundle.getString("origin"), new zzkr(bundle.getString(AppMeasurementSdk.ConditionalUserProperty.NAME), 0L, null, null), bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), bundle.getBoolean(AppMeasurementSdk.ConditionalUserProperty.ACTIVE), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME), null, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT), null, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE), zzp().zza(bundle.getString("app_id"), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS), bundle.getString("origin"), bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), true, false)));
        } catch (IllegalArgumentException unused) {
        }
    }

    public final ArrayList<Bundle> zza(String str, String str2) {
        zzb();
        return zzb((String) null, str, str2);
    }

    public final ArrayList<Bundle> zza(String str, String str2, String str3) {
        Preconditions.checkNotEmpty(str);
        zza();
        return zzb(str, str2, str3);
    }

    private final ArrayList<Bundle> zzb(String str, String str2, String str3) {
        if (zzq().zzg()) {
            zzr().zzf().zza("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList<>(0);
        }
        if (zzx.zza()) {
            zzr().zzf().zza("Cannot get conditional user properties from main thread");
            return new ArrayList<>(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.zzy.zzq().zza(atomicReference, 5000L, "get conditional user properties", new zzhs(this, atomicReference, str, str2, str3));
        List list = (List) atomicReference.get();
        if (list == null) {
            zzr().zzf().zza("Timed out waiting for get conditional user properties", str);
            return new ArrayList<>();
        }
        return zzkw.zzb((List<zzw>) list);
    }

    public final Map<String, Object> zza(String str, String str2, boolean z) {
        zzb();
        return zzb((String) null, str, str2, z);
    }

    public final Map<String, Object> zza(String str, String str2, String str3, boolean z) {
        Preconditions.checkNotEmpty(str);
        zza();
        return zzb(str, str2, str3, z);
    }

    private final Map<String, Object> zzb(String str, String str2, String str3, boolean z) {
        if (zzq().zzg()) {
            zzr().zzf().zza("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        }
        if (zzx.zza()) {
            zzr().zzf().zza("Cannot get user properties from main thread");
            return Collections.emptyMap();
        }
        AtomicReference atomicReference = new AtomicReference();
        this.zzy.zzq().zza(atomicReference, 5000L, "get user properties", new zzhv(this, atomicReference, str, str2, str3, z));
        List<zzkr> list = (List) atomicReference.get();
        if (list == null) {
            zzr().zzf().zza("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.emptyMap();
        }
        ArrayMap arrayMap = new ArrayMap(list.size());
        for (zzkr zzkrVar : list) {
            arrayMap.put(zzkrVar.zza, zzkrVar.zza());
        }
        return arrayMap;
    }

    public final String zzaj() {
        zzik zzikVarZzab = this.zzy.zzv().zzab();
        if (zzikVarZzab != null) {
            return zzikVarZzab.zza;
        }
        return null;
    }

    public final String zzak() {
        zzik zzikVarZzab = this.zzy.zzv().zzab();
        if (zzikVarZzab != null) {
            return zzikVarZzab.zzb;
        }
        return null;
    }

    public final String zzal() {
        if (this.zzy.zzo() != null) {
            return this.zzy.zzo();
        }
        try {
            return zzil.zza(zzn(), "google_app_id");
        } catch (IllegalStateException e) {
            this.zzy.zzr().zzf().zza("getGoogleAppId failed with exception", e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zza() {
        super.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zzb() {
        super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zzc() {
        super.zzc();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zzd() {
        super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zza zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzhh zzf() {
        return super.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzes zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzis zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzin zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzev zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzjw zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzai zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ Clock zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ Context zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzex zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzkw zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ zzfw zzq() {
        return super.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ zzez zzr() {
        return super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzfl zzs() {
        return super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzy zzt() {
        return super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ zzx zzu() {
        return super.zzu();
    }
}
