package p005g1;

import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.s3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import g3.TextStyle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\b\u0001\u0018\u00002\u00020\u0001B\u0090\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u0002\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b(\u0010#R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010#R(\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u0002\b\u00108\u0006¢\u0006\f\n\u0004\b*\u0010/\u001a\u0004\b\u001c\u00100R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\"\u00101\u001a\u0004\b$\u00102R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b-\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b&\u00106\u001a\u0004\b \u00107R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u00108\u001a\u0004\b+\u00109¨\u0006:"}, d2 = {"Lg1/qc;", "", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "title", "Lg3/z2;", "titleTextStyle", "subtitle", "subtitleTextStyle", "Ly1/e$b;", "titleHorizontalAlignment", "navigationIcon", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/e3;", "Lkotlin/ExtensionFunctionType;", "actions", "Lu3/h;", "expandedHeight", "Landroidx/compose/foundation/layout/s3;", "windowInsets", "Lg1/qh;", "colors", "Lg1/uh;", "scrollBehavior", "<init>", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lg3/z2;Lkotlin/jvm/functions/Function2;Lg3/z2;Ly1/e$b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FLandroidx/compose/foundation/layout/s3;Lg1/qh;Lg1/uh;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Landroidx/compose/ui/Modifier;", "d", "()Landroidx/compose/ui/Modifier;", "b", "Lkotlin/jvm/functions/Function2;", "i", "()Lkotlin/jvm/functions/Function2;", "c", "Lg3/z2;", "k", "()Lg3/z2;", "g", "e", "h", "f", "Ly1/e$b;", "j", "()Ly1/e$b;", "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "F", "()F", "Landroidx/compose/foundation/layout/s3;", "l", "()Landroidx/compose/foundation/layout/s3;", "Lg1/qh;", "()Lg1/qh;", "Lg1/uh;", "()Lg1/uh;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class qc {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Modifier modifier;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Function2<Composer, Integer, Unit> title;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextStyle titleTextStyle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Function2<Composer, Integer, Unit> subtitle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final TextStyle subtitleTextStyle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final e.b titleHorizontalAlignment;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Function2<Composer, Integer, Unit> navigationIcon;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Function3<e3, Composer, Integer, Unit> actions;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final float expandedHeight;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final s3 windowInsets;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final qh colors;

    public /* synthetic */ qc(Modifier modifier, Function2 function2, TextStyle textStyle, Function2 function3, TextStyle textStyle2, e.b bVar, Function2 function4, Function3 function5, float f6, s3 s3Var, qh qhVar, uh uhVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(modifier, function2, textStyle, function3, textStyle2, bVar, function4, function5, f6, s3Var, qhVar, uhVar);
    }

    public final Function3<e3, Composer, Integer, Unit> a() {
        return this.actions;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final qh getColors() {
        return this.colors;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getExpandedHeight() {
        return this.expandedHeight;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Modifier getModifier() {
        return this.modifier;
    }

    public final Function2<Composer, Integer, Unit> e() {
        return this.navigationIcon;
    }

    public final uh f() {
        return null;
    }

    public final Function2<Composer, Integer, Unit> g() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final TextStyle getSubtitleTextStyle() {
        return this.subtitleTextStyle;
    }

    public final Function2<Composer, Integer, Unit> i() {
        return this.title;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final e.b getTitleHorizontalAlignment() {
        return this.titleHorizontalAlignment;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final TextStyle getTitleTextStyle() {
        return this.titleTextStyle;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final s3 getWindowInsets() {
        return this.windowInsets;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private qc(Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, TextStyle textStyle, Function2<? super Composer, ? super Integer, Unit> function3, TextStyle textStyle2, e.b bVar, Function2<? super Composer, ? super Integer, Unit> function4, Function3<? super e3, ? super Composer, ? super Integer, Unit> function5, float f6, s3 s3Var, qh qhVar, uh uhVar) {
        this.modifier = modifier;
        this.title = function2;
        this.titleTextStyle = textStyle;
        this.subtitle = function3;
        this.subtitleTextStyle = textStyle2;
        this.titleHorizontalAlignment = bVar;
        this.navigationIcon = function4;
        this.actions = function5;
        this.expandedHeight = f6;
        this.windowInsets = s3Var;
        this.colors = qhVar;
    }
}
