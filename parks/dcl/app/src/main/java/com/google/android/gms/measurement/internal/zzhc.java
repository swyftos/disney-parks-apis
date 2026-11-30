package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import apptentive.com.android.feedback.survey.utils.SurveyViewModelUtilsKt;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.util.Strings;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzla;
import com.google.android.gms.internal.measurement.zzlr;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.twilio.voice.PublisherMetadata;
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

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzhc extends zzg {

    @VisibleForTesting
    protected zzhy zza;
    final zzp zzb;

    @VisibleForTesting
    protected boolean zzc;
    private zzhb zzd;
    private final Set<zzha> zze;
    private boolean zzf;
    private final AtomicReference<String> zzg;

    protected zzhc(zzfy zzfyVar) {
        super(zzfyVar);
        this.zze = new CopyOnWriteArraySet();
        this.zzc = true;
        this.zzg = new AtomicReference<>();
        this.zzb = new zzp(zzfyVar);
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
        return (Boolean) zzq().zza(atomicReference, 15000L, "boolean test flag value", new zzhh(this, atomicReference));
    }

    public final String zzad() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) zzq().zza(atomicReference, 15000L, "String test flag value", new zzho(this, atomicReference));
    }

    public final Long zzae() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) zzq().zza(atomicReference, 15000L, "long test flag value", new zzht(this, atomicReference));
    }

    public final Integer zzaf() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) zzq().zza(atomicReference, 15000L, "int test flag value", new zzhs(this, atomicReference));
    }

    public final Double zzag() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) zzq().zza(atomicReference, 15000L, "double test flag value", new zzhv(this, atomicReference));
    }

    public final void zza(boolean z) {
        zzw();
        zzb();
        zzq().zza(new zzhu(this, z));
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
        zzhc zzhcVar;
        zzd();
        String strZza = zzs().zzn.zza();
        if (strZza == null) {
            zzhcVar = this;
        } else if (SurveyViewModelUtilsKt.UNSET_QUESTION_SET.equals(strZza)) {
            zzhcVar = this;
            zzhcVar.zza("app", "_npa", (Object) null, zzm().currentTimeMillis());
        } else {
            zzhcVar = this;
            zzhcVar.zza("app", "_npa", Long.valueOf("true".equals(strZza) ? 1L : 0L), zzhcVar.zzm().currentTimeMillis());
        }
        if (zzhcVar.zzy.zzab() && zzhcVar.zzc) {
            zzhcVar.zzr().zzw().zza("Recording app launch after enabling measurement for the first time (FE)");
            zzhcVar.zzai();
            if (zzla.zzb() && zzhcVar.zzt().zza(zzaq.zzbv)) {
                zzhcVar.zzk().zza.zza();
            }
            if (com.google.android.gms.internal.measurement.zzko.zzb() && zzhcVar.zzt().zza(zzaq.zzca) && zzhcVar.zzy.zzf().zza.zzc().zzi.zza() <= 0) {
                zzfp zzfpVarZzf = zzhcVar.zzy.zzf();
                zzfpVarZzf.zza.zzad();
                zzfpVarZzf.zza(zzfpVarZzf.zza.zzn().getPackageName());
            }
            if (zzhcVar.zzt().zza(zzaq.zzcq)) {
                zzhcVar.zzq().zza(new zzhw(zzhcVar));
                return;
            }
            return;
        }
        zzhcVar.zzr().zzw().zza("Updating Scion state (FE)");
        zzhcVar.zzh().zzac();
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
        zza(str, str2, j, bundle, true, this.zzd == null || zzkr.zze(str2), false, null);
    }

    protected final void zza(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        ArrayList arrayList;
        long j2;
        zzhc zzhcVar;
        int i;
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
            zza(PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE, "_lgclid", bundle.getString("gclid"), zzm().currentTimeMillis());
        }
        if (zzlr.zzb() && zzt().zza(zzaq.zzcm)) {
            zzu();
            if (z && zzkr.zzg(str2)) {
                zzp().zza(bundle, zzs().zzx.zza());
            }
        }
        if (z3) {
            zzu();
            if (!"_iap".equals(str2)) {
                zzkr zzkrVarZzi = this.zzy.zzi();
                int i2 = 2;
                if (zzkrVarZzi.zza("event", str2)) {
                    if (!zzkrVarZzi.zza("event", zzgw.zza, str2)) {
                        i2 = 13;
                    } else if (zzkrVarZzi.zza("event", 40, str2)) {
                        i2 = 0;
                    }
                }
                if (i2 != 0) {
                    zzr().zzh().zza("Invalid public event name. Event will not be logged (FE)", zzo().zza(str2));
                    this.zzy.zzi();
                    this.zzy.zzi().zza(i2, "_ev", zzkr.zza(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
            }
        }
        zzu();
        zzij zzijVarZza = zzi().zza(false);
        if (zzijVarZza != null && !bundle.containsKey("_sc")) {
            zzijVarZza.zzd = true;
        }
        zzii.zza(zzijVarZza, bundle, z && z3);
        boolean zEquals = "am".equals(str4);
        boolean zZze = zzkr.zze(str2);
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
                this.zzy.zzi().zza(str3, iZzb, "_ev", zzkr.zza(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            List<String> listListOf = CollectionUtils.listOf((Object[]) new String[]{"_o", "_sn", "_sc", "_si"});
            String str5 = "_o";
            Bundle bundleZza = zzp().zza(str3, str2, bundle, listListOf, z3, true);
            String str6 = str2;
            zzij zzijVar = (bundleZza != null && bundleZza.containsKey("_sc") && bundleZza.containsKey("_si")) ? new zzij(bundleZza.getString("_sn"), bundleZza.getString("_sc"), bundleZza.getLong("_si")) : null;
            if (zzijVar != null) {
                zzijVarZza = zzijVar;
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
            if (com.google.android.gms.internal.measurement.zzkh.zzb() && zzt().zza(zzaq.zzbu)) {
                if (!PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE.equals(str4) && "_ssr".equals(str6)) {
                    zzkr zzkrVarZzp = zzp();
                    String string = bundleZza.getString("_ffr");
                    String strTrim = Strings.isEmptyOrWhitespace(string) ? null : string.trim();
                    if (zzkr.zzc(strTrim, zzkrVarZzp.zzs().zzu.zza())) {
                        zzkrVarZzp.zzr().zzw().zza("Not logging duplicate session_start_with_rollout event");
                        return;
                    }
                    zzkrVarZzp.zzs().zzu.zza(strTrim);
                } else if ("_ae".equals(str6)) {
                    String strZza = zzp().zzs().zzu.zza();
                    if (!TextUtils.isEmpty(strZza)) {
                        bundleZza.putString("_ffr", strZza);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(bundleZza);
            long jNextLong = zzp().zzh().nextLong();
            if (zzs().zzp.zza() > 0 && zzs().zza(j) && zzs().zzr.zza()) {
                zzr().zzx().zza("Current session is expired, remove the session number, ID, and engagement time");
                arrayList = arrayList2;
                j2 = jNextLong;
                zza(PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE, "_sid", (Object) null, zzm().currentTimeMillis());
                zza(PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE, "_sno", (Object) null, zzm().currentTimeMillis());
                zza(PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE, "_se", (Object) null, zzm().currentTimeMillis());
                zzhcVar = this;
            } else {
                arrayList = arrayList2;
                j2 = jNextLong;
                zzhcVar = this;
            }
            if (bundleZza.getLong("extend_session", 0L) == 1) {
                zzhcVar.zzr().zzx().zza("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                zzhcVar.zzy.zze().zza.zza(j, true);
            }
            String[] strArr = (String[]) bundleZza.keySet().toArray(new String[bundleZza.size()]);
            Arrays.sort(strArr);
            if (com.google.android.gms.internal.measurement.zzjw.zzb() && zzhcVar.zzt().zza(zzaq.zzcg) && zzhcVar.zzt().zza(zzaq.zzcf)) {
                for (String str7 : strArr) {
                    zzhcVar.zzp();
                    Bundle[] bundleArrZzb = zzkr.zzb(bundleZza.get(str7));
                    if (bundleArrZzb != null) {
                        bundleZza.putParcelableArray(str7, bundleArrZzb);
                    }
                }
            } else {
                int length = strArr.length;
                int i3 = 0;
                int length2 = 0;
                while (i3 < length) {
                    String str8 = strArr[i3];
                    Object obj = bundleZza.get(str8);
                    zzhcVar.zzp();
                    Bundle[] bundleArrZzb2 = zzkr.zzb(obj);
                    String[] strArr2 = strArr;
                    if (bundleArrZzb2 != null) {
                        bundleZza.putInt(str8, bundleArrZzb2.length);
                        int i4 = 0;
                        while (i4 < bundleArrZzb2.length) {
                            Bundle bundle2 = bundleArrZzb2[i4];
                            zzii.zza(zzijVarZza, bundle2, true);
                            Bundle bundleZza2 = zzhcVar.zzp().zza(str3, "_ep", bundle2, listListOf, z3, false);
                            bundleZza2.putString("_en", str6);
                            bundleZza2.putLong("_eid", j2);
                            bundleZza2.putString("_gn", str8);
                            bundleZza2.putInt("_ll", bundleArrZzb2.length);
                            bundleZza2.putInt("_i", i4);
                            arrayList.add(bundleZza2);
                            i4++;
                            str8 = str8;
                            i3 = i3;
                        }
                        i = i3;
                        length2 += bundleArrZzb2.length;
                    } else {
                        i = i3;
                    }
                    i3 = i + 1;
                    strArr = strArr2;
                    length = length;
                    j2 = j2;
                }
                long j3 = j2;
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
                    bundleZza3 = zzhcVar.zzp().zza(bundleZza3);
                }
                Bundle bundle3 = bundleZza3;
                zzhcVar.zzh().zza(new zzao(str9, new zzan(bundle3), str4, j), str3);
                if (!zEquals) {
                    Iterator<zzha> it = zzhcVar.zze.iterator();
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
            zzhcVar.zzu();
            if (zzhcVar.zzi().zza(false) == null || !"_ae".equals(str11)) {
                return;
            }
            zzhcVar.zzk().zza(true, true, zzhcVar.zzm().elapsedRealtime());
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
        if (zzt().zza(zzaq.zzcc) && zzkr.zzc(str2, "screen_view")) {
            zzi().zza(bundle2);
        } else {
            zzb(str3, str2, j, bundle2, z2, !z2 || this.zzd == null || zzkr.zze(str2), !z, null);
        }
    }

    private final void zzb(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        zzq().zza(new zzhj(this, str, str2, j, zzkr.zzb(bundle), z, z2, z3, str3));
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
            zzkr zzkrVarZzp = zzp();
            if (!zzkrVarZzp.zza("user property", str2)) {
                iZzc = 6;
            } else if (!zzkrVarZzp.zza("user property", zzgy.zza, str2)) {
                iZzc = 15;
            } else if (zzkrVarZzp.zza("user property", 24, str2)) {
                iZzc = 0;
            } else {
                iZzc = 6;
            }
        }
        if (iZzc != 0) {
            zzp();
            this.zzy.zzi().zza(iZzc, "_ev", zzkr.zza(str2, 24, true), str2 != null ? str2.length() : 0);
            return;
        }
        if (obj != null) {
            int iZzb = zzp().zzb(str2, obj);
            if (iZzb != 0) {
                zzp();
                this.zzy.zzi().zza(iZzb, "_ev", zzkr.zza(str2, 24, true), ((obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0);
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
        zzq().zza(new zzhi(this, str, str2, obj, j));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    /* JADX WARN: Code duplicated, block: B:19:0x0065  */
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
                    zzs().zzn.zza(SurveyViewModelUtilsKt.UNSET_QUESTION_SET);
                    obj2 = obj;
                } else {
                    str3 = str2;
                    obj2 = obj;
                }
            } else if (obj == null) {
                zzs().zzn.zza(SurveyViewModelUtilsKt.UNSET_QUESTION_SET);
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
            zzh().zza(new zzkq(str3, j, obj2, str));
        }
    }

    public final List<zzkq> zzb(boolean z) {
        zzb();
        zzw();
        zzr().zzx().zza("Getting user properties (FE)");
        if (zzq().zzg()) {
            zzr().zzf().zza("Cannot get all user properties from analytics worker thread");
            return Collections.EMPTY_LIST;
        }
        if (zzx.zza()) {
            zzr().zzf().zza("Cannot get all user properties from main thread");
            return Collections.EMPTY_LIST;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.zzy.zzq().zza(atomicReference, ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS, "get user properties", new zzhl(this, atomicReference, z));
        List<zzkq> list = (List) atomicReference.get();
        if (list != null) {
            return list;
        }
        zzr().zzf().zza("Timed out waiting for get user properties, includeInternal", Boolean.valueOf(z));
        return Collections.EMPTY_LIST;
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
                    zzq().zza(new Runnable(this) { // from class: com.google.android.gms.measurement.internal.zzhe
                        private final zzhc zza;

                        {
                            this.zza = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            zzhc zzhcVar = this.zza;
                            zzhcVar.zzd();
                            if (zzhcVar.zzs().zzs.zza()) {
                                zzhcVar.zzr().zzw().zza("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long jZza = zzhcVar.zzs().zzt.zza();
                            zzhcVar.zzs().zzt.zza(1 + jZza);
                            if (jZza < 5) {
                                zzhcVar.zzy.zzah();
                            } else {
                                zzhcVar.zzr().zzi().zza("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                zzhcVar.zzs().zzs.zza(true);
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
            zza(PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE, "_ou", bundle);
        }
    }

    public final void zza(zzhb zzhbVar) {
        zzhb zzhbVar2;
        zzd();
        zzb();
        zzw();
        if (zzhbVar != null && zzhbVar != (zzhbVar2 = this.zzd)) {
            Preconditions.checkState(zzhbVar2 == null, "EventInterceptor already set.");
        }
        this.zzd = zzhbVar;
    }

    public final void zza(zzha zzhaVar) {
        zzb();
        zzw();
        Preconditions.checkNotNull(zzhaVar);
        if (this.zze.add(zzhaVar)) {
            return;
        }
        zzr().zzi().zza("OnEventListener already registered");
    }

    public final void zzb(zzha zzhaVar) {
        zzb();
        zzw();
        Preconditions.checkNotNull(zzhaVar);
        if (this.zze.remove(zzhaVar)) {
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
        if (!TextUtils.isEmpty(bundle2.getString(PublisherMetadata.APP_ID))) {
            zzr().zzi().zza("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove(PublisherMetadata.APP_ID);
        zzb(bundle2, j);
    }

    public final void zzb(Bundle bundle) {
        Preconditions.checkNotNull(bundle);
        Preconditions.checkNotEmpty(bundle.getString(PublisherMetadata.APP_ID));
        zza();
        zzb(new Bundle(bundle), zzm().currentTimeMillis());
    }

    private final void zzb(Bundle bundle, long j) {
        Preconditions.checkNotNull(bundle);
        zzgx.zza(bundle, PublisherMetadata.APP_ID, String.class, null);
        zzgx.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.ORIGIN, String.class, null);
        zzgx.zza(bundle, "name", String.class, null);
        zzgx.zza(bundle, "value", Object.class, null);
        zzgx.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, String.class, null);
        zzgx.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.class, 0L);
        zzgx.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, String.class, null);
        zzgx.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, Bundle.class, null);
        zzgx.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, String.class, null);
        zzgx.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, Bundle.class, null);
        zzgx.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.class, 0L);
        zzgx.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, String.class, null);
        zzgx.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, Bundle.class, null);
        Preconditions.checkNotEmpty(bundle.getString("name"));
        Preconditions.checkNotEmpty(bundle.getString(AppMeasurementSdk.ConditionalUserProperty.ORIGIN));
        Preconditions.checkNotNull(bundle.get("value"));
        bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, j);
        String string = bundle.getString("name");
        Object obj = bundle.get("value");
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
        zzgx.zza(bundle, objZzc);
        long j2 = bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT);
        if (!TextUtils.isEmpty(bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME)) && (j2 > 15552000000L || j2 < 1)) {
            zzr().zzf().zza("Invalid conditional user property timeout", zzo().zzc(string), Long.valueOf(j2));
            return;
        }
        long j3 = bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE);
        if (j3 > 15552000000L || j3 < 1) {
            zzr().zzf().zza("Invalid conditional user property time to live", zzo().zzc(string), Long.valueOf(j3));
        } else {
            zzq().zza(new zzhm(this, bundle));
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
            bundle2.putString(PublisherMetadata.APP_ID, str);
        }
        bundle2.putString("name", str2);
        bundle2.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, jCurrentTimeMillis);
        if (str3 != null) {
            bundle2.putString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, str3);
            bundle2.putBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, bundle);
        }
        zzq().zza(new zzhp(this, bundle2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzc(Bundle bundle) {
        zzd();
        zzw();
        Preconditions.checkNotNull(bundle);
        Preconditions.checkNotEmpty(bundle.getString("name"));
        Preconditions.checkNotEmpty(bundle.getString(AppMeasurementSdk.ConditionalUserProperty.ORIGIN));
        Preconditions.checkNotNull(bundle.get("value"));
        if (!this.zzy.zzab()) {
            zzr().zzx().zza("Conditional property not set since app measurement is disabled");
            return;
        }
        zzkq zzkqVar = new zzkq(bundle.getString("name"), bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP), bundle.get("value"), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.ORIGIN));
        try {
            zzao zzaoVarZza = zzp().zza(bundle.getString(PublisherMetadata.APP_ID), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.ORIGIN), 0L, true, false);
            zzh().zza(new zzw(bundle.getString(PublisherMetadata.APP_ID), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.ORIGIN), zzkqVar, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), false, bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME), zzp().zza(bundle.getString(PublisherMetadata.APP_ID), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.ORIGIN), 0L, true, false), bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT), zzaoVarZza, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE), zzp().zza(bundle.getString(PublisherMetadata.APP_ID), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.ORIGIN), 0L, true, false)));
        } catch (IllegalArgumentException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzd(Bundle bundle) {
        zzd();
        zzw();
        Preconditions.checkNotNull(bundle);
        Preconditions.checkNotEmpty(bundle.getString("name"));
        if (!this.zzy.zzab()) {
            zzr().zzx().zza("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            zzh().zza(new zzw(bundle.getString(PublisherMetadata.APP_ID), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.ORIGIN), new zzkq(bundle.getString("name"), 0L, null, null), bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), bundle.getBoolean("active"), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME), null, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT), null, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE), zzp().zza(bundle.getString(PublisherMetadata.APP_ID), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.ORIGIN), bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), true, false)));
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

    @VisibleForTesting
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
        this.zzy.zzq().zza(atomicReference, ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS, "get conditional user properties", new zzhr(this, atomicReference, str, str2, str3));
        List list = (List) atomicReference.get();
        if (list == null) {
            zzr().zzf().zza("Timed out waiting for get conditional user properties", str);
            return new ArrayList<>();
        }
        return zzkr.zzb((List<zzw>) list);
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

    @VisibleForTesting
    private final Map<String, Object> zzb(String str, String str2, String str3, boolean z) {
        if (zzq().zzg()) {
            zzr().zzf().zza("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (zzx.zza()) {
            zzr().zzf().zza("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.zzy.zzq().zza(atomicReference, ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS, "get user properties", new zzhq(this, atomicReference, str, str2, str3, z));
        List<zzkq> list = (List) atomicReference.get();
        if (list == null) {
            zzr().zzf().zza("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.EMPTY_MAP;
        }
        ArrayMap arrayMap = new ArrayMap(list.size());
        for (zzkq zzkqVar : list) {
            arrayMap.put(zzkqVar.zza, zzkqVar.zza());
        }
        return arrayMap;
    }

    public final String zzaj() {
        zzij zzijVarZzab = this.zzy.zzv().zzab();
        if (zzijVarZzab != null) {
            return zzijVarZzab.zza;
        }
        return null;
    }

    public final String zzak() {
        zzij zzijVarZzab = this.zzy.zzv().zzab();
        if (zzijVarZzab != null) {
            return zzijVarZzab.zzb;
        }
        return null;
    }

    public final String zzal() {
        if (this.zzy.zzo() != null) {
            return this.zzy.zzo();
        }
        try {
            return new StringResourceValueReader(zzn()).getString("google_app_id");
        } catch (IllegalStateException e) {
            this.zzy.zzr().zzf().zza("getGoogleAppId failed with exception", e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ void zza() {
        super.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ void zzb() {
        super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ void zzc() {
        super.zzc();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ void zzd() {
        super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zza zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzhc zzf() {
        return super.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzer zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzir zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzii zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzeq zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzjv zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ zzai zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs, com.google.android.gms.measurement.internal.zzgu
    public final /* bridge */ /* synthetic */ Clock zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs, com.google.android.gms.measurement.internal.zzgu
    public final /* bridge */ /* synthetic */ Context zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ zzes zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ zzkr zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs, com.google.android.gms.measurement.internal.zzgu
    public final /* bridge */ /* synthetic */ zzfv zzq() {
        return super.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs, com.google.android.gms.measurement.internal.zzgu
    public final /* bridge */ /* synthetic */ zzeu zzr() {
        return super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ zzfg zzs() {
        return super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ zzy zzt() {
        return super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs, com.google.android.gms.measurement.internal.zzgu
    public final /* bridge */ /* synthetic */ zzx zzu() {
        return super.zzu();
    }
}
