package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.LruCache;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o implements d {
    final LruCache<String, b> a;

    class a extends LruCache<String, b> {
        a(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, b bVar) {
            return bVar.b;
        }
    }

    static final class b {
        final Bitmap a;
        final int b;

        b(Bitmap bitmap, int i) {
            this.a = bitmap;
            this.b = i;
        }
    }

    public o(Context context) {
        this(k0.b(context));
    }

    @Override // com.squareup.picasso.d
    public int a() {
        return this.a.maxSize();
    }

    @Override // com.squareup.picasso.d
    public void b(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            throw new NullPointerException("key == null || bitmap == null");
        }
        int iJ = k0.j(bitmap);
        if (iJ > a()) {
            this.a.remove(str);
        } else {
            this.a.put(str, new b(bitmap, iJ));
        }
    }

    @Override // com.squareup.picasso.d
    public Bitmap get(String str) {
        b bVar = this.a.get(str);
        if (bVar != null) {
            return bVar.a;
        }
        return null;
    }

    @Override // com.squareup.picasso.d
    public int size() {
        return this.a.size();
    }

    public o(int i) {
        this.a = new a(i);
    }
}
