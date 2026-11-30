package e3;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import n2.AndroidVectorParser;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParserException;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\u000e\b\u0002\u0010\b\u001a\b\u0018\u00010\u0006R\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\b\u001a\b\u0018\u00010\u0006R\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lm2/d$b;", "", "id", "Lm2/d;", "b", "(Lm2/d$b;ILn1/m;I)Lm2/d;", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "theme", "res", "resId", "c", "(Lm2/d$b;Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;I)Lm2/d;", "Landroid/content/res/XmlResourceParser;", "parser", "changingConfigurations", "Le3/c$a;", "a", "(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Le3/c$a;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVectorResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorResources.android.kt\nandroidx/compose/ui/res/VectorResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n75#2:143\n75#2:144\n1282#3,6:145\n1#4:151\n*S KotlinDebug\n*F\n+ 1 VectorResources.android.kt\nandroidx/compose/ui/res/VectorResources_androidKt\n*L\n50#1:143\n51#1:144\n54#1:145,6\n*E\n"})
public final class i {
    @NotNull
    public static final c.ImageVectorEntry a(@Nullable Resources.Theme theme, @NotNull Resources resources, @NotNull XmlResourceParser xmlResourceParser, int i6) throws XmlPullParserException {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        AndroidVectorParser androidVectorParser = new AndroidVectorParser(xmlResourceParser, 0, 2, null);
        m2.d.a aVarA = n2.c.a(androidVectorParser, resources, theme, attributeSetAsAttributeSet);
        int iG = 0;
        while (!n2.c.d(xmlResourceParser)) {
            iG = n2.c.g(androidVectorParser, resources, attributeSetAsAttributeSet, theme, aVarA, iG);
            xmlResourceParser.next();
        }
        return new c.ImageVectorEntry(aVarA.f(), androidVectorParser.getConfig() | i6);
    }

    @NotNull
    public static final m2.d b(@NotNull m2.d.Companion companion, int i6, @Nullable m mVar, int i7) throws XmlPullParserException, IOException {
        if (w.P()) {
            w.Y(44534090, i7, -1, "androidx.compose.ui.res.vectorResource (VectorResources.android.kt:48)");
        }
        Context context = (Context) mVar.l(AndroidCompositionLocals_androidKt.g());
        Resources resources = (Resources) mVar.l(AndroidCompositionLocals_androidKt.j());
        Resources.Theme theme = context.getTheme();
        boolean zChanged = ((((i7 & 112) ^ 48) > 32 && mVar.w(i6)) || (i7 & 48) == 32) | mVar.changed(resources) | mVar.changed(theme) | mVar.changed(resources.getConfiguration());
        Object objN = mVar.N();
        if (zChanged || objN == m.INSTANCE.a()) {
            objN = c(companion, theme, resources, i6);
            mVar.G(objN);
        }
        m2.d dVar = (m2.d) objN;
        if (w.P()) {
            w.X();
        }
        return dVar;
    }

    @NotNull
    public static final m2.d c(@NotNull m2.d.Companion companion, @Nullable Resources.Theme theme, @NotNull Resources resources, int i6) throws XmlPullParserException, IOException {
        TypedValue typedValue = new TypedValue();
        resources.getValue(i6, typedValue, true);
        XmlResourceParser xml = resources.getXml(i6);
        n2.c.j(xml);
        Unit unit = Unit.INSTANCE;
        return a(theme, resources, xml, typedValue.changingConfigurations).getImageVector();
    }
}
