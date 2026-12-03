package com.braze.images;

import Ka.p;
import Xa.F0;
import Xa.J;
import Xa.a0;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.TrafficStats;
import android.widget.ImageView;
import com.braze.R$string;
import com.braze.enums.BrazeViewBounds;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.t;
import za.G;
import za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f14513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DefaultBrazeImageLoader f14515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f14516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f14517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BrazeViewBounds f14518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImageView f14519g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(DefaultBrazeImageLoader defaultBrazeImageLoader, Context context, String str, BrazeViewBounds brazeViewBounds, ImageView imageView, Ca.e eVar) {
        super(2, eVar);
        this.f14515c = defaultBrazeImageLoader;
        this.f14516d = context;
        this.f14517e = str;
        this.f14518f = brazeViewBounds;
        this.f14519g = imageView;
    }

    public static final String a(String str) {
        return "Failed to retrieve bitmap from url: " + str;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new g(this.f14515c, this.f14516d, this.f14517e, this.f14518f, this.f14519g, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Bitmap bitmap;
        Object objF = Da.b.f();
        int i5 = this.f14514b;
        if (i5 == 0) {
            s.b(obj);
            TrafficStats.setThreadStatsTag(1337);
            Bitmap bitmapFromUrl = this.f14515c.getBitmapFromUrl(this.f14516d, this.f14517e, this.f14518f);
            if (bitmapFromUrl == null) {
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                String str = DefaultBrazeImageLoader.TAG;
                final String str2 = this.f14517e;
                BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: K2.A
                    public final Object invoke() {
                        return com.braze.images.g.a(str2);
                    }
                }, 14, (Object) null);
            } else {
                String str3 = this.f14517e;
                Object tag = this.f14519g.getTag(R$string.com_braze_image_lru_cache_image_url_key);
                t.d(tag, "null cannot be cast to non-null type kotlin.String");
                if (t.a(str3, (String) tag)) {
                    F0 f0C = a0.c();
                    e eVar = new e(this.f14519g, bitmapFromUrl, null);
                    this.f14513a = bitmapFromUrl;
                    this.f14514b = 1;
                    if (Xa.g.g(f0C, eVar, this) == objF) {
                        return objF;
                    }
                    bitmap = bitmapFromUrl;
                }
            }
            return G.a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        bitmap = this.f14513a;
        s.b(obj);
        BrazeViewBounds brazeViewBounds = this.f14518f;
        ImageView imageView = this.f14519g;
        imageView.addOnLayoutChangeListener(new f(brazeViewBounds, imageView, bitmap));
        return G.a;
    }
}
