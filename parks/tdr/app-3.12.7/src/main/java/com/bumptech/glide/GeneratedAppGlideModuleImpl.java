package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import java.util.Collections;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.di.modules.MapImageGlideModule;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MapImageGlideModule f24997a = new MapImageGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            Log.d("Glide", "Discovered AppGlideModule from annotation: jp.tokyodisneyresort.portalapp.di.modules.MapImageGlideModule");
        }
    }

    @Override // K3.c
    public void a(Context context, c cVar, Registry registry) {
        this.f24997a.a(context, cVar, registry);
    }

    @Override // K3.a
    public void b(Context context, d dVar) {
        this.f24997a.b(context, dVar);
    }

    @Override // K3.a
    public boolean c() {
        return this.f24997a.c();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    public Set<Class<?>> d() {
        return Collections.EMPTY_SET;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a e() {
        return new a();
    }
}
