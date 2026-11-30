package i4;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class k extends m {
    private Font e(FontFamily fontFamily, int i6) {
        FontStyle fontStyle = new FontStyle((i6 & 1) != 0 ? 700 : 400, (i6 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iJ = j(fontStyle, font.getStyle());
        for (int i7 = 1; i7 < fontFamily.getSize(); i7++) {
            Font font2 = fontFamily.getFont(i7);
            int iJ2 = j(fontStyle, font2.getStyle());
            if (iJ2 < iJ) {
                font = font2;
                iJ = iJ2;
            }
        }
        return font;
    }

    private Font f(CancellationSignal cancellationSignal, q4.i.b bVar, ContentResolver contentResolver) {
        return bVar.h() ? i(bVar) : h(cancellationSignal, bVar, contentResolver);
    }

    private Font h(CancellationSignal cancellationSignal, q4.i.b bVar, ContentResolver contentResolver) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(bVar.d(), "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                Font.Builder ttcIndex = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(bVar.f()).setSlant(bVar.g() ? 1 : 0).setTtcIndex(bVar.c());
                if (!TextUtils.isEmpty(bVar.e())) {
                    ttcIndex.setFontVariationSettings(bVar.e());
                }
                Font fontBuild = ttcIndex.build();
                parcelFileDescriptorOpenFileDescriptor.close();
                return fontBuild;
            } catch (Throwable th) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    private static int j(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // i4.m
    public Typeface a(Context context, h4.e.b bVar, Resources resources, int i6) {
        try {
            FontFamily.Builder builder = null;
            for (h4.e.c cVar : bVar.a()) {
                try {
                    Font fontBuild = new Font.Builder(resources, cVar.a()).setWeight(cVar.d()).setSlant(cVar.e() ? 1 : 0).setTtcIndex(cVar.b()).setFontVariationSettings(cVar.c()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(e(fontFamilyBuild, i6).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // i4.m
    public Typeface b(Context context, CancellationSignal cancellationSignal, q4.i.b[] bVarArr, int i6) {
        try {
            FontFamily fontFamilyG = g(cancellationSignal, bVarArr, context.getContentResolver());
            if (fontFamilyG == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(fontFamilyG).setStyle(e(fontFamilyG, i6).getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // i4.m
    public Typeface c(Context context, CancellationSignal cancellationSignal, List<q4.i.b[]> list, int i6) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyG = g(cancellationSignal, list.get(0), contentResolver);
            if (fontFamilyG == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyG);
            for (int i7 = 1; i7 < list.size(); i7++) {
                FontFamily fontFamilyG2 = g(cancellationSignal, list.get(i7), contentResolver);
                if (fontFamilyG2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyG2);
                }
            }
            return customFallbackBuilder.setStyle(e(fontFamilyG, i6).getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // i4.m
    public Typeface d(Context context, Resources resources, int i6, String str, int i7) {
        try {
            Font fontBuild = new Font.Builder(resources, i6).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    protected FontFamily g(CancellationSignal cancellationSignal, q4.i.b[] bVarArr, ContentResolver contentResolver) {
        FontFamily.Builder builder = null;
        for (q4.i.b bVar : bVarArr) {
            Font fontF = f(cancellationSignal, bVar, contentResolver);
            if (fontF != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(fontF);
                } else {
                    builder.addFont(fontF);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    protected Font i(q4.i.b bVar) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }
}
