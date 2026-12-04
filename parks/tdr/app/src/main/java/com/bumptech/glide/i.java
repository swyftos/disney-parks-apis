package com.bumptech.glide;

import D3.u;
import D3.v;
import D3.w;
import D3.x;
import D3.y;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.B;
import com.bumptech.glide.load.resource.bitmap.C;
import com.bumptech.glide.load.resource.bitmap.C1113a;
import com.bumptech.glide.load.resource.bitmap.C1114b;
import com.bumptech.glide.load.resource.bitmap.C1115c;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.m;
import com.bumptech.glide.load.resource.bitmap.p;
import com.bumptech.glide.load.resource.bitmap.t;
import com.bumptech.glide.load.resource.bitmap.z;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: RegistryFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class i {

    /* JADX INFO: compiled from: RegistryFactory.java */
    class a implements R3.f.b<Registry> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f15583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f15584b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f15585c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ L3.a f15586d;

        a(c cVar, List list, L3.a aVar) {
            this.f15584b = cVar;
            this.f15585c = list;
            this.f15586d = aVar;
        }

        @Override // R3.f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Registry get() {
            if (this.f15583a) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            W1.a.a("Glide registry");
            this.f15583a = true;
            try {
                return i.a(this.f15584b, this.f15585c, this.f15586d);
            } finally {
                this.f15583a = false;
                W1.a.b();
            }
        }
    }

    static Registry a(c cVar, List<L3.b> list, L3.a aVar) {
        A3.d dVarG = cVar.g();
        A3.b bVarF = cVar.f();
        Context applicationContext = cVar.j().getApplicationContext();
        f fVarG = cVar.j().g();
        Registry registry = new Registry();
        b(applicationContext, registry, dVarG, bVarF, fVarG);
        c(applicationContext, cVar, registry, list, aVar);
        return registry;
    }

    private static void b(Context context, Registry registry, A3.d dVar, A3.b bVar, f fVar) {
        p116x3.j gVar;
        p116x3.j zVar;
        Registry registry2;
        registry.o(new DefaultImageHeaderParser());
        registry.o(new p());
        Resources resources = context.getResources();
        List<ImageHeaderParser> listG = registry.g();
        J3.a aVar = new J3.a(context, listG, dVar, bVar);
        p116x3.j<ParcelFileDescriptor, Bitmap> jVarM = C.m(dVar);
        m mVar = new m(registry.g(), resources.getDisplayMetrics(), dVar, bVar);
        if (fVar.a(d.b.class)) {
            zVar = new t();
            gVar = new com.bumptech.glide.load.resource.bitmap.h();
        } else {
            gVar = new com.bumptech.glide.load.resource.bitmap.g(mVar);
            zVar = new z(mVar, bVar);
        }
        registry.e("Animation", InputStream.class, Drawable.class, H3.a.f(listG, bVar));
        registry.e("Animation", ByteBuffer.class, Drawable.class, H3.a.a(listG, bVar));
        H3.f fVar2 = new H3.f(context);
        C1115c c1115c = new C1115c(bVar);
        K3.a aVar2 = new K3.a();
        K3.d dVar2 = new K3.d();
        ContentResolver contentResolver = context.getContentResolver();
        registry.c(ByteBuffer.class, new D3.c()).c(InputStream.class, new v(bVar)).e("Bitmap", ByteBuffer.class, Bitmap.class, gVar).e("Bitmap", InputStream.class, Bitmap.class, zVar);
        if (ParcelFileDescriptorRewinder.c()) {
            registry.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new com.bumptech.glide.load.resource.bitmap.v(mVar));
        }
        registry.e("Bitmap", AssetFileDescriptor.class, Bitmap.class, C.c(dVar));
        registry.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, jVarM).a(Bitmap.class, Bitmap.class, x.a.a()).e("Bitmap", Bitmap.class, Bitmap.class, new B()).d(Bitmap.class, c1115c).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C1113a(resources, gVar)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C1113a(resources, zVar)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C1113a(resources, jVarM)).d(BitmapDrawable.class, new C1114b(dVar, c1115c)).e("Animation", InputStream.class, J3.c.class, new J3.j(listG, aVar, bVar)).e("Animation", ByteBuffer.class, J3.c.class, aVar).d(J3.c.class, new J3.d()).a(p111w3.a.class, p111w3.a.class, x.a.a()).e("Bitmap", p111w3.a.class, Bitmap.class, new J3.h(dVar)).b(Uri.class, Drawable.class, fVar2).b(Uri.class, Bitmap.class, new com.bumptech.glide.load.resource.bitmap.x(fVar2, dVar)).p(new G3.a.C0020a()).a(File.class, ByteBuffer.class, new D3.d.b()).a(File.class, InputStream.class, new D3.g.e()).b(File.class, File.class, new I3.a()).a(File.class, ParcelFileDescriptor.class, new D3.g.b()).a(File.class, File.class, x.a.a()).p(new com.bumptech.glide.load.data.k.a(bVar));
        if (ParcelFileDescriptorRewinder.c()) {
            registry2 = registry;
            registry2.p(new ParcelFileDescriptorRewinder.a());
        } else {
            registry2 = registry;
        }
        D3.p<Integer, InputStream> pVarG = D3.f.g(context);
        D3.p<Integer, AssetFileDescriptor> pVarC = D3.f.c(context);
        D3.p<Integer, Drawable> pVarE = D3.f.e(context);
        Class cls = Integer.TYPE;
        registry2.a(cls, InputStream.class, pVarG).a(Integer.class, InputStream.class, pVarG).a(cls, AssetFileDescriptor.class, pVarC).a(Integer.class, AssetFileDescriptor.class, pVarC).a(cls, Drawable.class, pVarE).a(Integer.class, Drawable.class, pVarE).a(Uri.class, InputStream.class, u.f(context)).a(Uri.class, AssetFileDescriptor.class, u.e(context));
        D3.t.c cVar = new D3.t.c(resources);
        D3.t.a aVar3 = new D3.t.a(resources);
        D3.t.b bVar2 = new D3.t.b(resources);
        registry2.a(Integer.class, Uri.class, cVar).a(cls, Uri.class, cVar).a(Integer.class, AssetFileDescriptor.class, aVar3).a(cls, AssetFileDescriptor.class, aVar3).a(Integer.class, InputStream.class, bVar2).a(cls, InputStream.class, bVar2);
        registry2.a(String.class, InputStream.class, new D3.e.c()).a(Uri.class, InputStream.class, new D3.e.c()).a(String.class, InputStream.class, new w.c()).a(String.class, ParcelFileDescriptor.class, new w.b()).a(String.class, AssetFileDescriptor.class, new w.a()).a(Uri.class, InputStream.class, new D3.a.c(context.getAssets())).a(Uri.class, AssetFileDescriptor.class, new D3.a.b(context.getAssets())).a(Uri.class, InputStream.class, new E3.b.a(context)).a(Uri.class, InputStream.class, new E3.c.a(context));
        registry2.a(Uri.class, InputStream.class, new E3.d.c(context));
        registry2.a(Uri.class, ParcelFileDescriptor.class, new E3.d.b(context));
        registry2.a(Uri.class, InputStream.class, new y.d(contentResolver)).a(Uri.class, ParcelFileDescriptor.class, new y.b(contentResolver)).a(Uri.class, AssetFileDescriptor.class, new y.a(contentResolver)).a(Uri.class, InputStream.class, new D3.z.a()).a(URL.class, InputStream.class, new E3.e.a()).a(Uri.class, File.class, new D3.l.a(context)).a(D3.h.class, InputStream.class, new E3.a.C0017a()).a(byte[].class, ByteBuffer.class, new D3.b.a()).a(byte[].class, InputStream.class, new D3.b.d()).a(Uri.class, Uri.class, x.a.a()).a(Drawable.class, Drawable.class, x.a.a()).b(Drawable.class, Drawable.class, new H3.g()).q(Bitmap.class, BitmapDrawable.class, new K3.b(resources)).q(Bitmap.class, byte[].class, aVar2).q(Drawable.class, byte[].class, new K3.c(dVar, aVar2, dVar2)).q(J3.c.class, byte[].class, dVar2);
        p116x3.j<ByteBuffer, Bitmap> jVarD = C.d(dVar);
        registry2.b(ByteBuffer.class, Bitmap.class, jVarD);
        registry2.b(ByteBuffer.class, BitmapDrawable.class, new C1113a(resources, jVarD));
    }

    private static void c(Context context, c cVar, Registry registry, List<L3.b> list, L3.a aVar) {
        for (L3.b bVar : list) {
            try {
                bVar.b(context, cVar, registry);
            } catch (AbstractMethodError e5) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + bVar.getClass().getName(), e5);
            }
        }
        if (aVar != null) {
            aVar.a(context, cVar, registry);
        }
    }

    static R3.f.b<Registry> d(c cVar, List<L3.b> list, L3.a aVar) {
        return new a(cVar, list, aVar);
    }
}
