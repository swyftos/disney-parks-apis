package com.bumptech.glide;

import ah.u;
import ah.v;
import ah.w;
import ah.x;
import ah.y;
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
import dh.b0;
import dh.c0;
import dh.t;
import dh.z;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class m {

    class a implements ph.f.b<l> {
        private boolean a;
        final /* synthetic */ b b;
        final /* synthetic */ List c;
        final /* synthetic */ kh.a d;

        a(b bVar, List list, kh.a aVar) {
            this.b = bVar;
            this.c = list;
            this.d = aVar;
        }

        @Override // ph.f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l get() {
            if (this.a) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            q9.a.b("Glide registry");
            this.a = true;
            try {
                return m.a(this.b, this.c, this.d);
            } finally {
                this.a = false;
                q9.a.d();
            }
        }
    }

    static l a(b bVar, List<kh.b> list, kh.a aVar) {
        xg.d dVarF = bVar.f();
        xg.b bVarE = bVar.e();
        Context applicationContext = bVar.i().getApplicationContext();
        e eVarG = bVar.i().g();
        l lVar = new l();
        b(applicationContext, lVar, dVarF, bVarE, eVarG);
        c(applicationContext, bVar, lVar, list, aVar);
        return lVar;
    }

    private static void b(Context context, l lVar, xg.d dVar, xg.b bVar, e eVar) {
        ug.k gVar;
        ug.k zVar;
        l lVar2;
        lVar.o(new dh.k());
        lVar.o(new dh.p());
        Resources resources = context.getResources();
        List<ImageHeaderParser> listG = lVar.g();
        hh.a aVar = new hh.a(context, listG, dVar, bVar);
        ug.k<ParcelFileDescriptor, Bitmap> kVarM = c0.m(dVar);
        dh.m mVar = new dh.m(lVar.g(), resources.getDisplayMetrics(), dVar, bVar);
        if (eVar.a(c.b.class)) {
            zVar = new t();
            gVar = new dh.h();
        } else {
            gVar = new dh.g(mVar);
            zVar = new z(mVar, bVar);
        }
        lVar.e("Animation", InputStream.class, Drawable.class, fh.a.f(listG, bVar));
        lVar.e("Animation", ByteBuffer.class, Drawable.class, fh.a.a(listG, bVar));
        fh.e eVar2 = new fh.e(context);
        dh.c cVar = new dh.c(bVar);
        ih.a aVar2 = new ih.a();
        ih.d dVar2 = new ih.d();
        ContentResolver contentResolver = context.getContentResolver();
        lVar.c(ByteBuffer.class, new ah.c()).c(InputStream.class, new v(bVar)).e("Bitmap", ByteBuffer.class, Bitmap.class, gVar).e("Bitmap", InputStream.class, Bitmap.class, zVar);
        if (ParcelFileDescriptorRewinder.c()) {
            lVar.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new dh.v(mVar));
        }
        lVar.e("Bitmap", AssetFileDescriptor.class, Bitmap.class, c0.c(dVar));
        lVar.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, kVarM).a(Bitmap.class, Bitmap.class, x.a.a()).e("Bitmap", Bitmap.class, Bitmap.class, new b0()).d(Bitmap.class, cVar).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new dh.a(resources, gVar)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new dh.a(resources, zVar)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new dh.a(resources, kVarM)).d(BitmapDrawable.class, new dh.b(dVar, cVar)).e("Animation", InputStream.class, hh.c.class, new hh.j(listG, aVar, bVar)).e("Animation", ByteBuffer.class, hh.c.class, aVar).d(hh.c.class, new hh.d()).a(qg.a.class, qg.a.class, x.a.a()).e("Bitmap", qg.a.class, Bitmap.class, new hh.h(dVar)).b(Uri.class, Drawable.class, eVar2).b(Uri.class, Bitmap.class, new dh.x(eVar2, dVar)).p(new eh.a.C0164a()).a(File.class, ByteBuffer.class, new ah.d.b()).a(File.class, InputStream.class, new ah.g.e()).b(File.class, File.class, new gh.a()).a(File.class, ParcelFileDescriptor.class, new ah.g.b()).a(File.class, File.class, x.a.a()).p(new com.bumptech.glide.load.data.k.a(bVar));
        if (ParcelFileDescriptorRewinder.c()) {
            lVar2 = lVar;
            lVar2.p(new ParcelFileDescriptorRewinder.a());
        } else {
            lVar2 = lVar;
        }
        ah.p<Integer, InputStream> pVarG = ah.f.g(context);
        ah.p<Integer, AssetFileDescriptor> pVarC = ah.f.c(context);
        ah.p<Integer, Drawable> pVarE = ah.f.e(context);
        Class cls = Integer.TYPE;
        lVar2.a(cls, InputStream.class, pVarG).a(Integer.class, InputStream.class, pVarG).a(cls, AssetFileDescriptor.class, pVarC).a(Integer.class, AssetFileDescriptor.class, pVarC).a(cls, Drawable.class, pVarE).a(Integer.class, Drawable.class, pVarE).a(Uri.class, InputStream.class, u.f(context)).a(Uri.class, AssetFileDescriptor.class, u.e(context));
        ah.t.c cVar2 = new ah.t.c(resources);
        ah.t.a aVar3 = new ah.t.a(resources);
        ah.t.b bVar2 = new ah.t.b(resources);
        lVar2.a(Integer.class, Uri.class, cVar2).a(cls, Uri.class, cVar2).a(Integer.class, AssetFileDescriptor.class, aVar3).a(cls, AssetFileDescriptor.class, aVar3).a(Integer.class, InputStream.class, bVar2).a(cls, InputStream.class, bVar2);
        lVar2.a(String.class, InputStream.class, new ah.e.c()).a(Uri.class, InputStream.class, new ah.e.c()).a(String.class, InputStream.class, new w.c()).a(String.class, ParcelFileDescriptor.class, new w.b()).a(String.class, AssetFileDescriptor.class, new w.a()).a(Uri.class, InputStream.class, new ah.a.c(context.getAssets())).a(Uri.class, AssetFileDescriptor.class, new ah.a.b(context.getAssets())).a(Uri.class, InputStream.class, new bh.b.a(context)).a(Uri.class, InputStream.class, new bh.c.a(context));
        lVar2.a(Uri.class, InputStream.class, new bh.d.c(context));
        lVar2.a(Uri.class, ParcelFileDescriptor.class, new bh.d.b(context));
        lVar2.a(Uri.class, InputStream.class, new y.d(contentResolver)).a(Uri.class, ParcelFileDescriptor.class, new y.b(contentResolver)).a(Uri.class, AssetFileDescriptor.class, new y.a(contentResolver)).a(Uri.class, InputStream.class, new ah.z.a()).a(URL.class, InputStream.class, new bh.e.a()).a(Uri.class, File.class, new ah.l.a(context)).a(ah.h.class, InputStream.class, new bh.a.C0061a()).a(byte[].class, ByteBuffer.class, new ah.b.a()).a(byte[].class, InputStream.class, new ah.b.d()).a(Uri.class, Uri.class, x.a.a()).a(Drawable.class, Drawable.class, x.a.a()).b(Drawable.class, Drawable.class, new fh.f()).q(Bitmap.class, BitmapDrawable.class, new ih.b(resources)).q(Bitmap.class, byte[].class, aVar2).q(Drawable.class, byte[].class, new ih.c(dVar, aVar2, dVar2)).q(hh.c.class, byte[].class, dVar2);
        ug.k<ByteBuffer, Bitmap> kVarD = c0.d(dVar);
        lVar2.b(ByteBuffer.class, Bitmap.class, kVarD);
        lVar2.b(ByteBuffer.class, BitmapDrawable.class, new dh.a(resources, kVarD));
    }

    private static void c(Context context, b bVar, l lVar, List<kh.b> list, kh.a aVar) {
        for (kh.b bVar2 : list) {
            try {
                bVar2.b(context, bVar, lVar);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + bVar2.getClass().getName(), e);
            }
        }
        if (aVar != null) {
            aVar.a(context, bVar, lVar);
        }
    }

    static ph.f.b<l> d(b bVar, List<kh.b> list, kh.a aVar) {
        return new a(bVar, list, aVar);
    }
}
