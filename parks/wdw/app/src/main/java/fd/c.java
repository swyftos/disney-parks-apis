package fd;

import ae.p;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import ed.f;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ld.j;
import ld.k0;
import ld.o;
import ld.r;
import ld.t;
import ld.w;
import ld.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u001f2\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001dH\u0000¢\u0006\u0004\b \u0010!J\u001b\u0010\"\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lfd/c;", "", "<init>", "()V", "", "url", "Lkotlin/Function1;", "Lld/o;", "", "completionCallback", "i", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "connection", "Landroid/graphics/Bitmap;", "m", "(Ljava/lang/String;Lld/o;)Landroid/graphics/Bitmap;", "bitmap", "Ljava/io/InputStream;", "f", "(Landroid/graphics/Bitmap;)Ljava/io/InputStream;", "Lmd/d;", "cacheService", "bitmapInputStream", "imageUrl", "g", "(Lmd/d;Ljava/io/InputStream;Ljava/lang/String;)V", "downloadedBitmap", "n", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "urlList", "", "h", "(Ljava/util/List;)I", "l", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "k", "()Ljava/lang/String;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
public final class c {

    @NotNull
    public static final c a = new c();

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lld/o;", "connection", "", "a", "(Lld/o;)V"}, k = 3, mv = {1, 5, 1})
    static final class a extends Lambda implements Function1<o, Unit> {
        final /* synthetic */ AtomicBoolean l;
        final /* synthetic */ String p;
        final /* synthetic */ CountDownLatch q;
        final /* synthetic */ AtomicInteger r;
        final /* synthetic */ md.d s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AtomicBoolean atomicBoolean, String str, CountDownLatch countDownLatch, AtomicInteger atomicInteger, md.d dVar) {
            super(1);
            this.l = atomicBoolean;
            this.p = str;
            this.q = countDownLatch;
            this.r = atomicInteger;
            this.s = dVar;
        }

        public final void a(@Nullable o oVar) {
            if (!this.l.get()) {
                c cVar = c.a;
                Bitmap bitmapM = cVar.m(this.p, oVar);
                if (bitmapM != null) {
                    AtomicInteger atomicInteger = this.r;
                    String str = this.p;
                    md.d dVar = this.s;
                    try {
                        InputStream inputStreamF = cVar.f(cVar.n(bitmapM));
                        try {
                            Intrinsics.checkNotNullExpressionValue(dVar, "cacheService");
                            cVar.g(dVar, inputStreamF, str);
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(inputStreamF, (Throwable) null);
                            atomicInteger.incrementAndGet();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(inputStreamF, th);
                                throw th2;
                            }
                        }
                    } catch (IOException e) {
                        t.f("PushTemplates", "PushTemplateImageUtil", "Exception occurred creating an input stream from a bitmap for {" + str + "}: " + e.getLocalizedMessage() + '.', new Object[0]);
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
                this.q.countDown();
            }
            if (oVar != null) {
                oVar.close();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((o) obj);
            return Unit.INSTANCE;
        }
    }

    private c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InputStream f(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
            CloseableKt.closeFinally(byteArrayOutputStream, (Throwable) null);
            return byteArrayInputStream;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(md.d cacheService, InputStream bitmapInputStream, String imageUrl) {
        t.e("PushTemplates", "PushTemplateImageUtil", "Caching image downloaded from " + imageUrl + '.', new Object[0]);
        String strK = k();
        if (strK != null) {
            cacheService.b(strK, imageUrl, new md.a(bitmapInputStream, md.b.a(f.a.a()), null));
        }
    }

    private final void i(String url, final Function1<? super o, Unit> completionCallback) {
        k0.f().h().a(new x(url, r.GET, null, null, 10, 10), new w() { // from class: fd.b
            @Override // ld.w
            public final void a(o oVar) {
                c.j(completionCallback, oVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(Function1 function1, o oVar) {
        Intrinsics.checkNotNullParameter(function1, "$completionCallback");
        function1.invoke(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap m(String url, o connection) {
        if (connection == null) {
            t.f("PushTemplates", "PushTemplateImageUtil", "Failed to download push notification image from url (" + url + "), received a null connection.", new Object[0]);
            return null;
        }
        if (connection.getResponseCode() != 200) {
            t.a("PushTemplates", "PushTemplateImageUtil", "Failed to download push notification image from url (" + url + "). Response code was: " + connection.getResponseCode() + '.', new Object[0]);
            return null;
        }
        Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(connection.getInputStream());
        if (bitmapDecodeStream != null) {
            t.e("PushTemplates", "PushTemplateImageUtil", "Downloaded push notification image from url (" + url + ')', new Object[0]);
        }
        return bitmapDecodeStream;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap n(Bitmap downloadedBitmap) {
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, downloadedBitmap.getWidth(), downloadedBitmap.getHeight()), new RectF(0.0f, 0.0f, 300.0f, 200.0f), Matrix.ScaleToFit.CENTER);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(downloadedBitmap, 0, 0, downloadedBitmap.getWidth(), downloadedBitmap.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(\n          …           true\n        )");
        return bitmapCreateBitmap;
    }

    public final int h(@NotNull List<String> urlList) {
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        String strK = k();
        if (urlList.isEmpty() || strK == null || strK.length() == 0) {
            return 0;
        }
        md.d dVarB = k0.f().b();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        CountDownLatch countDownLatch = new CountDownLatch(urlList.size());
        for (String str : urlList) {
            if (str == null || !p.a(str)) {
                countDownLatch.countDown();
            } else if (dVarB.get(strK, str) != null) {
                t.e("PushTemplates", "PushTemplateImageUtil", "Found cached image for " + str, new Object[0]);
                atomicInteger.incrementAndGet();
                countDownLatch.countDown();
            } else {
                i(str, new a(atomicBoolean, str, countDownLatch, atomicInteger, dVarB));
            }
        }
        try {
            if (countDownLatch.await(10L, TimeUnit.SECONDS)) {
                t.e("PushTemplates", "PushTemplateImageUtil", "All image downloads have completed.", new Object[0]);
            } else {
                t.f("PushTemplates", "PushTemplateImageUtil", "Timed out waiting for image downloads to complete.", new Object[0]);
                atomicBoolean.set(true);
            }
        } catch (InterruptedException e) {
            t.f("PushTemplates", "PushTemplateImageUtil", "Interrupted while waiting for image downloads to complete: " + e.getLocalizedMessage(), new Object[0]);
            atomicBoolean.set(true);
        }
        return atomicInteger.get();
    }

    @Nullable
    public final String k() {
        File fileS;
        j jVarE = k0.f().e();
        if (jVarE == null || (fileS = jVarE.s()) == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fileS.toString());
        String str = File.separator;
        sb2.append(str);
        sb2.append("pushtemplates");
        sb2.append(str);
        sb2.append("pushimagecache");
        return sb2.toString();
    }

    @Nullable
    public final Bitmap l(@Nullable String url) {
        String strK = k();
        if (url == null || !p.a(url) || strK == null || strK.length() == 0) {
            return null;
        }
        md.c cVar = k0.f().b().get(strK, url);
        if (cVar == null) {
            t.f("PushTemplates", "PushTemplateImageUtil", "Image not found in cache for " + url, new Object[0]);
            return null;
        }
        t.e("PushTemplates", "PushTemplateImageUtil", "Found cached image for " + url, new Object[0]);
        return BitmapFactoryInstrumentation.decodeStream(cVar.getData());
    }
}
