package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstall;
import com.google.android.gms.common.moduleinstall.ModuleInstallRequest;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_common.zzaf;
import com.google.android.gms.internal.mlkit_common.zzah;
import com.google.android.gms.internal.mlkit_common.zzai;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Tasks;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes36.dex */
@KeepForSdk
@Instrumented
public class m {
    private static final zzai A;
    private static final zzai B;

    @KeepForSdk
    public static final Feature[] a = new Feature[0];

    @KeepForSdk
    public static final Feature b;

    @KeepForSdk
    public static final Feature c;

    @KeepForSdk
    public static final Feature d;

    @KeepForSdk
    public static final Feature e;

    @KeepForSdk
    public static final Feature f;

    @KeepForSdk
    public static final Feature g;

    @KeepForSdk
    public static final Feature h;

    @KeepForSdk
    public static final Feature i;

    @KeepForSdk
    public static final Feature j;

    @KeepForSdk
    public static final Feature k;

    @KeepForSdk
    public static final Feature l;

    @KeepForSdk
    public static final Feature m;

    @KeepForSdk
    public static final Feature n;

    @KeepForSdk
    public static final Feature o;

    @KeepForSdk
    public static final Feature p;

    @KeepForSdk
    public static final Feature q;

    @KeepForSdk
    public static final Feature r;

    @KeepForSdk
    public static final Feature s;

    @KeepForSdk
    public static final Feature t;

    @KeepForSdk
    public static final Feature u;

    @KeepForSdk
    public static final Feature v;

    @KeepForSdk
    public static final Feature w;

    @KeepForSdk
    public static final Feature x;

    @KeepForSdk
    public static final Feature y;

    @KeepForSdk
    public static final Feature z;

    static {
        Feature feature = new Feature("vision.barcode", 1L);
        b = feature;
        Feature feature2 = new Feature("vision.custom.ica", 1L);
        c = feature2;
        Feature feature3 = new Feature("vision.face", 1L);
        d = feature3;
        Feature feature4 = new Feature("vision.ica", 1L);
        e = feature4;
        Feature feature5 = new Feature("vision.ocr", 1L);
        f = feature5;
        g = new Feature("mlkit.ocr.chinese", 1L);
        h = new Feature("mlkit.ocr.common", 1L);
        i = new Feature("mlkit.ocr.devanagari", 1L);
        j = new Feature("mlkit.ocr.japanese", 1L);
        k = new Feature("mlkit.ocr.korean", 1L);
        Feature feature6 = new Feature("mlkit.langid", 1L);
        l = feature6;
        Feature feature7 = new Feature("mlkit.nlclassifier", 1L);
        m = feature7;
        Feature feature8 = new Feature("tflite_dynamite", 1L);
        n = feature8;
        Feature feature9 = new Feature("mlkit.barcode.ui", 1L);
        o = feature9;
        Feature feature10 = new Feature("mlkit.smartreply", 1L);
        p = feature10;
        q = new Feature("mlkit.image.caption", 1L);
        r = new Feature("mlkit.docscan.detect", 1L);
        s = new Feature("mlkit.docscan.crop", 1L);
        t = new Feature("mlkit.docscan.enhance", 1L);
        u = new Feature("mlkit.docscan.ui", 1L);
        v = new Feature("mlkit.docscan.stain", 1L);
        w = new Feature("mlkit.docscan.shadow", 1L);
        x = new Feature("mlkit.quality.aesthetic", 1L);
        y = new Feature("mlkit.quality.technical", 1L);
        z = new Feature("mlkit.segmentation.subject", 1L);
        zzah zzahVar = new zzah();
        zzahVar.zza("barcode", feature);
        zzahVar.zza("custom_ica", feature2);
        zzahVar.zza("face", feature3);
        zzahVar.zza("ica", feature4);
        zzahVar.zza("ocr", feature5);
        zzahVar.zza("langid", feature6);
        zzahVar.zza("nlclassifier", feature7);
        zzahVar.zza("tflite_dynamite", feature8);
        zzahVar.zza("barcode_ui", feature9);
        zzahVar.zza("smart_reply", feature10);
        A = zzahVar.zzb();
        zzah zzahVar2 = new zzah();
        zzahVar2.zza("com.google.android.gms.vision.barcode", feature);
        zzahVar2.zza("com.google.android.gms.vision.custom.ica", feature2);
        zzahVar2.zza("com.google.android.gms.vision.face", feature3);
        zzahVar2.zza("com.google.android.gms.vision.ica", feature4);
        zzahVar2.zza("com.google.android.gms.vision.ocr", feature5);
        zzahVar2.zza("com.google.android.gms.mlkit.langid", feature6);
        zzahVar2.zza("com.google.android.gms.mlkit.nlclassifier", feature7);
        zzahVar2.zza("com.google.android.gms.tflite_dynamite", feature8);
        zzahVar2.zza("com.google.android.gms.mlkit_smartreply", feature10);
        B = zzahVar2.zzb();
    }

    @KeepForSdk
    @Deprecated
    public static boolean a(Context context, List<String> list) {
        if (GoogleApiAvailabilityLight.getInstance().getApkVersion(context) >= 221500000) {
            return b(context, f(B, list));
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                DynamiteModule.load(context, DynamiteModule.PREFER_REMOTE, it.next());
            }
            return true;
        } catch (DynamiteModule.LoadingException unused) {
            return false;
        }
    }

    @KeepForSdk
    public static boolean b(Context context, final Feature[] featureArr) {
        try {
            return ((ModuleAvailabilityResponse) Tasks.await(ModuleInstall.getClient(context).areModulesAvailable(new OptionalModuleApi[]{new OptionalModuleApi() { // from class: com.google.mlkit.common.sdkinternal.d0
                public final Feature[] getOptionalFeatures() {
                    Feature[] featureArr2 = m.a;
                    return featureArr;
                }
            }}).addOnFailureListener(new OnFailureListener() { // from class: com.google.mlkit.common.sdkinternal.e0
                public final void onFailure(Exception exc) {
                    LogInstrumentation.e("OptionalModuleUtils", "Failed to check feature availability", exc);
                }
            }))).areModulesAvailable();
        } catch (InterruptedException | ExecutionException e2) {
            LogInstrumentation.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e2);
            return false;
        }
    }

    @KeepForSdk
    @Deprecated
    public static void c(Context context, String str) {
        d(context, zzaf.zzh(str));
    }

    @KeepForSdk
    @Deprecated
    public static void d(Context context, List<String> list) {
        if (GoogleApiAvailabilityLight.getInstance().getApkVersion(context) >= 221500000) {
            e(context, f(A, list));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(EventConstantsKt.CHECK_IN_COMMA_SYMBOL, list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    @KeepForSdk
    public static void e(Context context, final Feature[] featureArr) {
        ModuleInstall.getClient(context).installModules(ModuleInstallRequest.newBuilder().addApi(new OptionalModuleApi() { // from class: com.google.mlkit.common.sdkinternal.b0
            public final Feature[] getOptionalFeatures() {
                Feature[] featureArr2 = m.a;
                return featureArr;
            }
        }).build()).addOnFailureListener(new OnFailureListener() { // from class: com.google.mlkit.common.sdkinternal.c0
            public final void onFailure(Exception exc) {
                LogInstrumentation.e("OptionalModuleUtils", "Failed to request modules install request", exc);
            }
        });
    }

    private static Feature[] f(Map map, List list) {
        Feature[] featureArr = new Feature[list.size()];
        for (int i2 = 0; i2 < list.size(); i2++) {
            featureArr[i2] = (Feature) Preconditions.checkNotNull((Feature) map.get(list.get(i2)));
        }
        return featureArr;
    }
}
