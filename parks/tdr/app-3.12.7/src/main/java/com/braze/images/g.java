package com.braze.images;

import Ka.p;
import Xa.C2042c0;
import Xa.C2053i;
import Xa.H0;
import Xa.L;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.TrafficStats;
import android.widget.ImageView;
import com.braze.R$string;
import com.braze.enums.BrazeViewBounds;
import com.braze.support.BrazeLogger;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;
import p337za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f23991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DefaultBrazeImageLoader f23993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f23994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f23995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BrazeViewBounds f23996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImageView f23997g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(DefaultBrazeImageLoader defaultBrazeImageLoader, Context context, String str, BrazeViewBounds brazeViewBounds, ImageView imageView, Ca.e eVar) {
        super(2, eVar);
        this.f23993c = defaultBrazeImageLoader;
        this.f23994d = context;
        this.f23995e = str;
        this.f23996f = brazeViewBounds;
        this.f23997g = imageView;
    }

    public static final String a(String str) {
        return "Failed to retrieve bitmap from url: " + str;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        return new g(this.f23993c, this.f23994d, this.f23995e, this.f23996f, this.f23997g, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((L) obj, (Ca.e) obj2)).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        Object objF = Da.b.f();
        int i10 = this.f23992b;
        if (i10 == 0) {
            s.b(obj);
            TrafficStats.setThreadStatsTag(1337);
            Bitmap bitmapFromUrl = this.f23993c.getBitmapFromUrl(this.f23994d, this.f23995e, this.f23996f);
            if (bitmapFromUrl == null) {
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                String str = DefaultBrazeImageLoader.TAG;
                final String str2 = this.f23995e;
                BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: J2.A
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.images.g.a(str2);
                    }
                }, 14, (Object) null);
            } else {
                String str3 = this.f23995e;
                Object tag = this.f23997g.getTag(R$string.com_braze_image_lru_cache_image_url_key);
                C4448t.d(tag, "null cannot be cast to non-null type kotlin.String");
                if (C4448t.a(str3, (String) tag)) {
                    H0 h0C = C2042c0.c();
                    e eVar = new e(this.f23997g, bitmapFromUrl, null);
                    this.f23991a = bitmapFromUrl;
                    this.f23992b = 1;
                    if (C2053i.g(h0C, eVar, this) == objF) {
                        return objF;
                    }
                    bitmap = bitmapFromUrl;
                }
            }
            return G.f62060a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        bitmap = this.f23991a;
        s.b(obj);
        BrazeViewBounds brazeViewBounds = this.f23996f;
        ImageView imageView = this.f23997g;
        imageView.addOnLayoutChangeListener(new f(brazeViewBounds, imageView, bitmap));
        return G.f62060a;
    }
}
