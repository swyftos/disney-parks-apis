package jp.tokyodisneyresort.portalapp.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.net.URL;
import jp.tokyodisneyresort.portalapp.exceptions.BitmapCreateErrorException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "url", "Landroid/graphics/Bitmap;", "a", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "bitmap", "b", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1269a {
    /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.BitmapCreateErrorException */
    public static final Bitmap a(String url) throws BitmapCreateErrorException {
        C1346t.f(url, "url");
        if (Ua.s.i0(url)) {
            throw new IllegalArgumentException();
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new URL(url).openConnection().getInputStream());
            C1346t.e(bitmapDecodeStream, "decodeStream(...)");
            return bitmapDecodeStream;
        } catch (Exception unused) {
            throw new BitmapCreateErrorException();
        }
    }

    public static final String b(Bitmap bitmap) {
        C1346t.f(bitmap, "bitmap");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        C1346t.e(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}
