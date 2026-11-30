package o3;

import g3.Placeholder;
import g3.PlatformParagraphStyle;
import g3.PlatformTextStyle;
import g3.TextStyle;
import g3.z;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.LocaleList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aY\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\f0\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u001b\u001a\u00020\u0018*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lr3/l;", "textDirection", "Ln3/e;", "localeList", "", "d", "(ILn3/e;)I", "", "text", "Lg3/z2;", "style", "", "Lg3/e$d;", "Lg3/e$a;", "annotations", "Lg3/e0;", "placeholders", "Lu3/d;", "density", "Lk3/l$b;", "fontFamilyResolver", "Lg3/z;", "a", "(Ljava/lang/String;Lg3/z2;Ljava/util/List;Ljava/util/List;Lu3/d;Lk3/l$b;)Lg3/z;", "", "c", "(Lg3/z2;)Z", "hasEmojiCompat", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidParagraphIntrinsics.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraphIntrinsics.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphIntrinsics_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
public final class f {
    public static final z a(String str, TextStyle textStyle, List<? extends g3.e.Range<? extends g3.e.a>> list, List<g3.e.Range<Placeholder>> list2, u3.d dVar, k3.l.b bVar) {
        return new e(str, textStyle, list, list2, bVar, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(TextStyle textStyle) {
        PlatformParagraphStyle paragraphSyle;
        PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
        g3.j jVarD = (platformStyle == null || (paragraphSyle = platformStyle.getParagraphSyle()) == null) ? null : g3.j.d(paragraphSyle.getEmojiSupportMatch());
        return !(jVarD == null ? false : g3.j.g(jVarD.getValue(), g3.j.INSTANCE.c()));
    }

    public static final int d(int i6, LocaleList localeList) {
        Locale platformLocale;
        r3.l.Companion companion = r3.l.INSTANCE;
        if (r3.l.j(i6, companion.b())) {
            return 2;
        }
        if (r3.l.j(i6, companion.c())) {
            return 3;
        }
        if (r3.l.j(i6, companion.d())) {
            return 0;
        }
        if (r3.l.j(i6, companion.e())) {
            return 1;
        }
        if (!r3.l.j(i6, companion.a()) && !r3.l.j(i6, companion.f())) {
            throw new IllegalStateException("Invalid TextDirection.");
        }
        if (localeList == null || (platformLocale = localeList.f(0).getPlatformLocale()) == null) {
            platformLocale = Locale.getDefault();
        }
        int iA = r4.f.a(platformLocale);
        return (iA == 0 || iA != 1) ? 2 : 3;
    }
}
