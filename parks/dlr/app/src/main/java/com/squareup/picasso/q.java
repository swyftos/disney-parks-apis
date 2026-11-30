package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import com.snap.camerakit.internal.n36;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class q extends g {
    private static final String[] b = {"orientation"};

    enum a {
        MICRO(3, 96, 96),
        MINI(1, 512, n36.FRIEND_NOTIFICATION_EVENT_FIELD_NUMBER),
        FULL(2, -1, -1);

        final int androidKind;
        final int height;
        final int width;

        a(int i, int i2, int i3) {
            this.androidKind = i;
            this.width = i2;
            this.height = i3;
        }
    }

    q(Context context) {
        super(context);
    }

    static int b(ContentResolver contentResolver, Uri uri) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, b, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                int i = cursorQuery.getInt(0);
                cursorQuery.close();
                return i;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return 0;
        } catch (RuntimeException unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return 0;
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
    }

    static a c(int i, int i2) {
        a aVar = a.MICRO;
        if (i <= aVar.width && i2 <= aVar.height) {
            return aVar;
        }
        a aVar2 = a.MINI;
        return (i > aVar2.width || i2 > aVar2.height) ? a.FULL : aVar2;
    }

    @Override // com.squareup.picasso.g, com.squareup.picasso.d0
    public boolean canHandleRequest(b0 b0Var) {
        Uri uri = b0Var.d;
        return "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    @Override // com.squareup.picasso.g, com.squareup.picasso.d0
    public d0.a load(b0 b0Var, int i) throws IOException {
        b0 b0Var2;
        Bitmap thumbnail;
        ContentResolver contentResolver = this.a.getContentResolver();
        int iB = b(contentResolver, b0Var.d);
        String type = contentResolver.getType(b0Var.d);
        boolean z = type != null && type.startsWith("video/");
        if (b0Var.c()) {
            a aVarC = c(b0Var.h, b0Var.i);
            if (!z && aVarC == a.FULL) {
                return new d0.a(null, okio.a0.j(a(b0Var)), v.e.DISK, iB);
            }
            long id = ContentUris.parseId(b0Var.d);
            BitmapFactory.Options optionsCreateBitmapOptions = d0.createBitmapOptions(b0Var);
            optionsCreateBitmapOptions.inJustDecodeBounds = true;
            b0Var2 = b0Var;
            d0.calculateInSampleSize(b0Var.h, b0Var.i, aVarC.width, aVarC.height, optionsCreateBitmapOptions, b0Var2);
            if (z) {
                thumbnail = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, id, aVarC != a.FULL ? aVarC.androidKind : 1, optionsCreateBitmapOptions);
            } else {
                thumbnail = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, id, aVarC.androidKind, optionsCreateBitmapOptions);
            }
            if (thumbnail != null) {
                return new d0.a(thumbnail, null, v.e.DISK, iB);
            }
        } else {
            b0Var2 = b0Var;
        }
        return new d0.a(null, okio.a0.j(a(b0Var2)), v.e.DISK, iB);
    }
}
