package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import dh.s;
import dh.t;
import dh.v;
import dh.x;
import gh.b0;
import gh.c0;
import gh.n;
import gh.q;
import gh.u;
import gh.w;
import gh.y;
import gh.z;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mh.p;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public class b implements ComponentCallbacks2 {
    private static volatile b l;
    private static volatile boolean m;
    private final zg.k a;
    private final ah.d b;
    private final bh.h c;
    private final d d;
    private final i e;
    private final ah.b f;
    private final p g;
    private final mh.d h;
    private final a j;
    private final List<k> i = new ArrayList();
    private f k = f.NORMAL;

    public interface a {
        com.bumptech.glide.request.i build();
    }

    b(Context context, zg.k kVar, bh.h hVar, ah.d dVar, ah.b bVar, p pVar, mh.d dVar2, int i, a aVar, Map<Class<?>, l<?, ?>> map, List<com.bumptech.glide.request.h<Object>> list, e eVar) {
        xg.j gVar;
        xg.j zVar;
        i iVar;
        this.a = kVar;
        this.b = dVar;
        this.f = bVar;
        this.c = hVar;
        this.g = pVar;
        this.h = dVar2;
        this.j = aVar;
        Resources resources = context.getResources();
        i iVar2 = new i();
        this.e = iVar2;
        iVar2.o(new gh.l());
        iVar2.o(new q());
        List<ImageHeaderParser> listG = iVar2.g();
        kh.a aVar2 = new kh.a(context, listG, dVar, bVar);
        xg.j<ParcelFileDescriptor, Bitmap> jVarH = c0.h(dVar);
        n nVar = new n(iVar2.g(), resources.getDisplayMetrics(), dVar, bVar);
        if (eVar.a(c.C0119c.class)) {
            zVar = new u();
            gVar = new gh.h();
        } else {
            gVar = new gh.g(nVar);
            zVar = new z(nVar, bVar);
        }
        if (eVar.a(c.b.class)) {
            iVar2.e("Animation", InputStream.class, Drawable.class, ih.a.f(listG, bVar));
            iVar2.e("Animation", ByteBuffer.class, Drawable.class, ih.a.a(listG, bVar));
        }
        ih.f fVar = new ih.f(context);
        s.c cVar = new s.c(resources);
        s.d dVar3 = new s.d(resources);
        s.b bVar2 = new s.b(resources);
        s.a aVar3 = new s.a(resources);
        gh.c cVar2 = new gh.c(bVar);
        lh.a aVar4 = new lh.a();
        lh.d dVar4 = new lh.d();
        ContentResolver contentResolver = context.getContentResolver();
        iVar2.c(ByteBuffer.class, new dh.c()).c(InputStream.class, new t(bVar)).e("Bitmap", ByteBuffer.class, Bitmap.class, gVar).e("Bitmap", InputStream.class, Bitmap.class, zVar);
        if (ParcelFileDescriptorRewinder.c()) {
            iVar2.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new w(nVar));
        }
        iVar2.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, jVarH).e("Bitmap", AssetFileDescriptor.class, Bitmap.class, c0.c(dVar)).a(Bitmap.class, Bitmap.class, v.a.a()).e("Bitmap", Bitmap.class, Bitmap.class, new b0()).d(Bitmap.class, cVar2).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new gh.a(resources, gVar)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new gh.a(resources, zVar)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new gh.a(resources, jVarH)).d(BitmapDrawable.class, new gh.b(dVar, cVar2)).e("Animation", InputStream.class, kh.c.class, new kh.j(listG, aVar2, bVar)).e("Animation", ByteBuffer.class, kh.c.class, aVar2).d(kh.c.class, new kh.d()).a(vg.a.class, vg.a.class, v.a.a()).e("Bitmap", vg.a.class, Bitmap.class, new kh.h(dVar)).b(Uri.class, Drawable.class, fVar).b(Uri.class, Bitmap.class, new y(fVar, dVar)).p(new hh.a.C0225a()).a(File.class, ByteBuffer.class, new dh.d.b()).a(File.class, InputStream.class, new dh.f.e()).b(File.class, File.class, new jh.a()).a(File.class, ParcelFileDescriptor.class, new dh.f.b()).a(File.class, File.class, v.a.a()).p(new com.bumptech.glide.load.data.k.a(bVar));
        if (ParcelFileDescriptorRewinder.c()) {
            iVar = iVar2;
            iVar.p(new ParcelFileDescriptorRewinder.a());
        } else {
            iVar = iVar2;
        }
        Class cls = Integer.TYPE;
        iVar.a(cls, InputStream.class, cVar).a(cls, ParcelFileDescriptor.class, bVar2).a(Integer.class, InputStream.class, cVar).a(Integer.class, ParcelFileDescriptor.class, bVar2).a(Integer.class, Uri.class, dVar3).a(cls, AssetFileDescriptor.class, aVar3).a(Integer.class, AssetFileDescriptor.class, aVar3).a(cls, Uri.class, dVar3).a(String.class, InputStream.class, new dh.e.c()).a(Uri.class, InputStream.class, new dh.e.c()).a(String.class, InputStream.class, new dh.u.c()).a(String.class, ParcelFileDescriptor.class, new dh.u.b()).a(String.class, AssetFileDescriptor.class, new dh.u.a()).a(Uri.class, InputStream.class, new dh.a.c(context.getAssets())).a(Uri.class, AssetFileDescriptor.class, new dh.a.b(context.getAssets())).a(Uri.class, InputStream.class, new eh.b.a(context)).a(Uri.class, InputStream.class, new eh.c.a(context));
        iVar.a(Uri.class, InputStream.class, new eh.d.c(context));
        iVar.a(Uri.class, ParcelFileDescriptor.class, new eh.d.b(context));
        iVar.a(Uri.class, InputStream.class, new dh.w.d(contentResolver)).a(Uri.class, ParcelFileDescriptor.class, new dh.w.b(contentResolver)).a(Uri.class, AssetFileDescriptor.class, new dh.w.a(contentResolver)).a(Uri.class, InputStream.class, new x.a()).a(URL.class, InputStream.class, new eh.e.a()).a(Uri.class, File.class, new dh.k.a(context)).a(dh.g.class, InputStream.class, new eh.a.C0193a()).a(byte[].class, ByteBuffer.class, new dh.b.a()).a(byte[].class, InputStream.class, new dh.b.d()).a(Uri.class, Uri.class, v.a.a()).a(Drawable.class, Drawable.class, v.a.a()).b(Drawable.class, Drawable.class, new ih.g()).q(Bitmap.class, BitmapDrawable.class, new lh.b(resources)).q(Bitmap.class, byte[].class, aVar4).q(Drawable.class, byte[].class, new lh.c(dVar, aVar4, dVar4)).q(kh.c.class, byte[].class, dVar4);
        xg.j<ByteBuffer, Bitmap> jVarD = c0.d(dVar);
        iVar.b(ByteBuffer.class, Bitmap.class, jVarD);
        iVar.b(ByteBuffer.class, BitmapDrawable.class, new gh.a(resources, jVarD));
        this.d = new d(context, bVar, iVar, new ph.g(), aVar, map, list, kVar, eVar, i);
    }

    private static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (m) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        m = true;
        m(context, generatedAppGlideModule);
        m = false;
    }

    public static b c(Context context) {
        if (l == null) {
            GeneratedAppGlideModule generatedAppGlideModuleD = d(context.getApplicationContext());
            synchronized (b.class) {
                try {
                    if (l == null) {
                        a(context, generatedAppGlideModuleD);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return l;
    }

    private static GeneratedAppGlideModule d(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            LogInstrumentation.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e) {
            q(e);
            return null;
        } catch (InstantiationException e2) {
            q(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            q(e3);
            return null;
        } catch (InvocationTargetException e4) {
            q(e4);
            return null;
        }
    }

    private static p l(Context context) {
        sh.k.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return c(context).k();
    }

    private static void m(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        n(context, new c(), generatedAppGlideModule);
    }

    private static void n(Context context, c cVar, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<nh.b> listA = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.isManifestParsingEnabled()) {
            listA = new nh.d(applicationContext).a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.a().isEmpty()) {
            Set<Class<?>> setA = generatedAppGlideModule.a();
            Iterator<nh.b> it = listA.iterator();
            while (it.hasNext()) {
                nh.b next = it.next();
                if (setA.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        LogInstrumentation.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<nh.b> it2 = listA.iterator();
            while (it2.hasNext()) {
                LogInstrumentation.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        cVar.b(generatedAppGlideModule != null ? generatedAppGlideModule.b() : null);
        Iterator<nh.b> it3 = listA.iterator();
        while (it3.hasNext()) {
            it3.next().a(applicationContext, cVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.applyOptions(applicationContext, cVar);
        }
        b bVarA = cVar.a(applicationContext);
        for (nh.b bVar : listA) {
            try {
                bVar.b(applicationContext, bVarA, bVarA.e);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + bVar.getClass().getName(), e);
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.registerComponents(applicationContext, bVarA, bVarA.e);
        }
        applicationContext.registerComponentCallbacks(bVarA);
        l = bVarA;
    }

    private static void q(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public static k t(Context context) {
        return l(context).k(context);
    }

    public static k u(View view) {
        return l(view.getContext()).l(view);
    }

    public static k v(Fragment fragment) {
        return l(fragment.getContext()).m(fragment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static k w(r rVar) {
        return l(rVar).n(rVar);
    }

    public void b() {
        sh.l.b();
        this.c.b();
        this.b.b();
        this.f.b();
    }

    public ah.b e() {
        return this.f;
    }

    public ah.d f() {
        return this.b;
    }

    mh.d g() {
        return this.h;
    }

    public Context h() {
        return this.d.getBaseContext();
    }

    d i() {
        return this.d;
    }

    public i j() {
        return this.e;
    }

    public p k() {
        return this.g;
    }

    void o(k kVar) {
        synchronized (this.i) {
            try {
                if (this.i.contains(kVar)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.i.add(kVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        r(i);
    }

    boolean p(ph.j<?> jVar) {
        synchronized (this.i) {
            try {
                Iterator<k> it = this.i.iterator();
                while (it.hasNext()) {
                    if (it.next().s(jVar)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void r(int i) {
        sh.l.b();
        synchronized (this.i) {
            try {
                Iterator<k> it = this.i.iterator();
                while (it.hasNext()) {
                    it.next().onTrimMemory(i);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.c.a(i);
        this.b.a(i);
        this.f.a(i);
    }

    void s(k kVar) {
        synchronized (this.i) {
            try {
                if (!this.i.contains(kVar)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.i.remove(kVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
