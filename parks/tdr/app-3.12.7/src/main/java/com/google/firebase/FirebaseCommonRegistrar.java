package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static /* synthetic */ String a(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? e(installerPackageName) : "";
    }

    public static /* synthetic */ String b(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.minSdkVersion) : "";
    }

    public static /* synthetic */ String c(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    public static /* synthetic */ String d(Context context) {
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
            return "tv";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "watch";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return "auto";
        }
        return context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") ? "embedded" : "";
    }

    private static String e(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C5.c<?>> getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(p125j6.c.b());
        arrayList.add(Y5.f.g());
        arrayList.add(p125j6.h.b("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(p125j6.h.b("fire-core", "21.0.0"));
        arrayList.add(p125j6.h.b("device-name", e(Build.PRODUCT)));
        arrayList.add(p125j6.h.b("device-model", e(Build.DEVICE)));
        arrayList.add(p125j6.h.b("device-brand", e(Build.BRAND)));
        arrayList.add(p125j6.h.c("android-target-sdk", new j6.h.a() { // from class: com.google.firebase.f
            @Override // j6.h.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.c((Context) obj);
            }
        }));
        arrayList.add(p125j6.h.c("android-min-sdk", new j6.h.a() { // from class: com.google.firebase.g
            @Override // j6.h.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.b((Context) obj);
            }
        }));
        arrayList.add(p125j6.h.c("android-platform", new j6.h.a() { // from class: com.google.firebase.h
            @Override // j6.h.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.d((Context) obj);
            }
        }));
        arrayList.add(p125j6.h.c("android-installer", new j6.h.a() { // from class: com.google.firebase.i
            @Override // j6.h.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.a((Context) obj);
            }
        }));
        String strA = p125j6.e.a();
        if (strA != null) {
            arrayList.add(p125j6.h.b("kotlin", strA));
        }
        return arrayList;
    }
}
