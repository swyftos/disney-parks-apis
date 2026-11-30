package b3;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import i2.BitmapPainter;
import j2.r;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a3\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"", "id", "Li2/d;", "c", "(ILandroidx/compose/runtime/Composer;I)Li2/d;", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "theme", "res", "changingConfigurations", "Lj2/d;", "b", "(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;IILandroidx/compose/runtime/Composer;I)Lj2/d;", "", "path", "Landroidx/compose/ui/graphics/z0;", "a", "(Ljava/lang/CharSequence;Landroid/content/res/Resources;I)Landroidx/compose/ui/graphics/z0;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPainterResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PainterResources.android.kt\nandroidx/compose/ui/res/PainterResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,122:1\n75#2:123\n75#2:124\n75#2:125\n75#2:132\n1282#3,6:126\n*S KotlinDebug\n*F\n+ 1 PainterResources.android.kt\nandroidx/compose/ui/res/PainterResources_androidKt\n*L\n58#1:123\n60#1:124\n61#1:125\n89#1:132\n72#1:126,6\n*E\n"})
public final class d {
    private static final z0 a(CharSequence charSequence, Resources resources, int i6) {
        try {
            return b.a(z0.INSTANCE, resources, i6);
        } catch (Exception e7) {
            throw new g("Error attempting to load resource: " + ((Object) charSequence), e7);
        }
    }

    private static final j2.d b(Resources.Theme theme, Resources resources, int i6, int i7, Composer composer, int i8) throws XmlPullParserException, IOException {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(21855625, i8, -1, "androidx.compose.ui.res.loadVectorResource (PainterResources.android.kt:87)");
        }
        c cVar = (c) composer.p(AndroidCompositionLocals_androidKt.h());
        c.Key key = new c.Key(theme, i6);
        c.ImageVectorEntry imageVectorEntryB = cVar.b(key);
        if (imageVectorEntryB == null) {
            XmlResourceParser xml = resources.getXml(i6);
            if (!Intrinsics.areEqual(k2.c.j(xml).getName(), "vector")) {
                throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
            }
            imageVectorEntryB = i.a(theme, resources, xml, i7);
            cVar.d(key, imageVectorEntryB);
        }
        j2.d imageVector = imageVectorEntryB.getImageVector();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return imageVector;
    }

    public static final i2.d c(int i6, Composer composer, int i7) {
        i2.d dVarG;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(473971343, i7, -1, "androidx.compose.ui.res.painterResource (PainterResources.android.kt:56)");
        }
        Context context = (Context) composer.p(AndroidCompositionLocals_androidKt.g());
        Resources resources = (Resources) composer.p(AndroidCompositionLocals_androidKt.j());
        TypedValue typedValueB = ((f) composer.p(AndroidCompositionLocals_androidKt.i())).b(resources, i6);
        CharSequence charSequence = typedValueB.string;
        boolean z6 = true;
        if (charSequence == null || !StringsKt.endsWith$default(charSequence, ".xml", false, 2, (Object) null)) {
            composer.v(-1771631096);
            Object theme = context.getTheme();
            boolean zChanged = composer.changed(charSequence);
            if ((((i7 & 14) ^ 6) <= 4 || !composer.z(i6)) && (i7 & 6) != 4) {
                z6 = false;
            }
            boolean zChanged2 = composer.changed(theme) | zChanged | z6;
            Object objO = composer.O();
            if (zChanged2 || objO == Composer.INSTANCE.a()) {
                objO = a(charSequence, resources, i6);
                composer.I(objO);
            }
            BitmapPainter bitmapPainter = new BitmapPainter((z0) objO, 0L, 0L, 6, null);
            composer.t();
            dVarG = bitmapPainter;
        } else {
            composer.v(-1771786530);
            dVarG = r.g(b(context.getTheme(), resources, i6, typedValueB.changingConfigurations, composer, (i7 << 6) & 896), composer, 0);
            composer.t();
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return dVarG;
    }
}
