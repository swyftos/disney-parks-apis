package com.braze.images;

import Ka.p;
import android.graphics.Bitmap;
import android.widget.ImageView;
import kotlin.coroutines.jvm.internal.l;
import za.G;
import za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f14508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bitmap f14509b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ImageView imageView, Bitmap bitmap, Ca.e eVar) {
        super(2, eVar);
        this.f14508a = imageView;
        this.f14509b = bitmap;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new e(this.f14508a, this.f14509b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new e(this.f14508a, this.f14509b, (Ca.e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        s.b(obj);
        this.f14508a.setImageBitmap(this.f14509b);
        return G.a;
    }
}
