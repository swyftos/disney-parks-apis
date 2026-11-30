package r3;

import j3.Placeholder;
import j3.PlatformParagraphStyle;
import j3.PlatformTextStyle;
import j3.TextStyle;
import j3.e0;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q3.LocaleList;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aY\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\f0\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u001b\u001a\u00020\u0018*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lu3/l;", "textDirection", "Lq3/e;", "localeList", "", "d", "(ILq3/e;)I", "", "text", "Lj3/g3;", "style", "", "Lj3/e$d;", "Lj3/e$a;", "annotations", "Lj3/j0;", "placeholders", "Lx3/d;", "density", "Ln3/m$b;", "fontFamilyResolver", "Lj3/e0;", "a", "(Ljava/lang/String;Lj3/g3;Ljava/util/List;Ljava/util/List;Lx3/d;Ln3/m$b;)Lj3/e0;", "", "c", "(Lj3/g3;)Z", "hasEmojiCompat", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidParagraphIntrinsics.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraphIntrinsics.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphIntrinsics_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
public final class f {
    @NotNull
    public static final e0 a(@NotNull String str, @NotNull TextStyle textStyle, @NotNull List<? extends j3.e.Range<? extends j3.e.a>> list, @NotNull List<j3.e.Range<Placeholder>> list2, @NotNull x3.d dVar, @NotNull n3.m.b bVar) {
        return new e(str, textStyle, list, list2, bVar, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(TextStyle textStyle) {
        PlatformParagraphStyle paragraphSyle;
        PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
        j3.n nVarD = (platformStyle == null || (paragraphSyle = platformStyle.getParagraphSyle()) == null) ? null : j3.n.d(paragraphSyle.getEmojiSupportMatch());
        return !(nVarD == null ? false : j3.n.g(nVarD.getValue(), j3.n.INSTANCE.c()));
    }

    public static final int d(int i6, @Nullable LocaleList localeList) {
        Locale platformLocale;
        u3.l.Companion companion = u3.l.INSTANCE;
        if (u3.l.j(i6, companion.b())) {
            return 2;
        }
        if (u3.l.j(i6, companion.c())) {
            return 3;
        }
        if (u3.l.j(i6, companion.d())) {
            return 0;
        }
        if (u3.l.j(i6, companion.e())) {
            return 1;
        }
        if (!u3.l.j(i6, companion.a()) && !u3.l.j(i6, companion.f())) {
            throw new IllegalStateException("Invalid TextDirection.");
        }
        if (localeList == null || (platformLocale = localeList.g(0).getPlatformLocale()) == null) {
            platformLocale = Locale.getDefault();
        }
        int iA = v4.f.a(platformLocale);
        return (iA == 0 || iA != 1) ? 2 : 3;
    }
}
