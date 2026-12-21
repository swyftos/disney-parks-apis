package jp.tokyodisneyresort.portalapp.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.net.URL;
import jp.tokyodisneyresort.portalapp.exceptions.BitmapCreateErrorException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "url", "Landroid/graphics/Bitmap;", "a", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "bitmap", "b", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C4364c {
    public static final Bitmap a(String url) throws BitmapCreateErrorException {
        C4448t.f(url, "url");
        if (Ua.s.i0(url)) {
            throw new IllegalArgumentException();
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new URL(url).openConnection().getInputStream());
            C4448t.e(bitmapDecodeStream, "decodeStream(...)");
            return bitmapDecodeStream;
        } catch (Exception unused) {
            throw new BitmapCreateErrorException();
        }
    }

    public static final String b(Bitmap bitmap) {
        C4448t.f(bitmap, "bitmap");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        C4448t.e(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}
