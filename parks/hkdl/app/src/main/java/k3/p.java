package k3;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.n3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010*¨\u0006,"}, d2 = {"Lk3/p;", "Lk3/l$b;", "Lk3/k0;", "platformFontLoader", "Lk3/n0;", "platformResolveInterceptor", "Lk3/y0;", "typefaceRequestCache", "Lk3/u;", "fontListFontFamilyTypefaceAdapter", "Lk3/j0;", "platformFamilyTypefaceAdapter", "<init>", "(Lk3/k0;Lk3/n0;Lk3/y0;Lk3/u;Lk3/j0;)V", "Lk3/w0;", "typefaceRequest", "Lk1/n3;", "", "f", "(Lk3/w0;)Lk1/n3;", "Lk3/l;", "fontFamily", "Lk3/d0;", "fontWeight", "Lk3/y;", "fontStyle", "Lk3/z;", "fontSynthesis", "b", "(Lk3/l;Lk3/d0;II)Lk1/n3;", "a", "Lk3/k0;", "getPlatformFontLoader$ui_text", "()Lk3/k0;", "Lk3/n0;", "c", "Lk3/y0;", "d", "Lk3/u;", "e", "Lk3/j0;", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "createDefaultTypeface", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFontFamilyResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontFamilyResolver.kt\nandroidx/compose/ui/text/font/FontFamilyResolverImpl\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,259:1\n151#2,2:260\n35#2,5:262\n153#2:267\n*S KotlinDebug\n*F\n+ 1 FontFamilyResolver.kt\nandroidx/compose/ui/text/font/FontFamilyResolverImpl\n*L\n46#1:260,2\n46#1:262,5\n46#1:267\n*E\n"})
public final class p implements l.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final k0 platformFontLoader;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final n0 platformResolveInterceptor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final y0 typefaceRequestCache;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final u fontListFontFamilyTypefaceAdapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final j0 platformFamilyTypefaceAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Function1<TypefaceRequest, Object> createDefaultTypeface;

    public p(k0 k0Var, n0 n0Var, y0 y0Var, u uVar, j0 j0Var) {
        this.platformFontLoader = k0Var;
        this.platformResolveInterceptor = n0Var;
        this.typefaceRequestCache = y0Var;
        this.fontListFontFamilyTypefaceAdapter = uVar;
        this.platformFamilyTypefaceAdapter = j0Var;
        this.createDefaultTypeface = new Function1() { // from class: k3.n
            public final Object invoke(Object obj) {
                return p.e(this.f19371a, (TypefaceRequest) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(p pVar, TypefaceRequest typefaceRequest) {
        return pVar.f(TypefaceRequest.b(typefaceRequest, null, null, 0, 0, null, 30, null)).getValue();
    }

    private final n3<Object> f(final TypefaceRequest typefaceRequest) {
        return this.typefaceRequestCache.b(typefaceRequest, new Function1() { // from class: k3.o
            public final Object invoke(Object obj) {
                return p.g(this.f19375a, typefaceRequest, (Function1) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z0 g(p pVar, TypefaceRequest typefaceRequest, Function1 function1) {
        z0 z0VarA = pVar.fontListFontFamilyTypefaceAdapter.a(typefaceRequest, pVar.platformFontLoader, function1, pVar.createDefaultTypeface);
        if (z0VarA != null) {
            return z0VarA;
        }
        z0 z0VarA2 = pVar.platformFamilyTypefaceAdapter.a(typefaceRequest, pVar.platformFontLoader, function1, pVar.createDefaultTypeface);
        if (z0VarA2 != null) {
            return z0VarA2;
        }
        throw new IllegalStateException("Could not load font");
    }

    @Override // k3.l.b
    public n3<Object> b(l fontFamily, FontWeight fontWeight, int fontStyle, int fontSynthesis) {
        return f(new TypefaceRequest(this.platformResolveInterceptor.a(fontFamily), this.platformResolveInterceptor.d(fontWeight), this.platformResolveInterceptor.b(fontStyle), this.platformResolveInterceptor.c(fontSynthesis), this.platformFontLoader.getCacheKey(), null));
    }

    public /* synthetic */ p(k0 k0Var, n0 n0Var, y0 y0Var, u uVar, j0 j0Var, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(k0Var, (i6 & 2) != 0 ? n0.INSTANCE.a() : n0Var, (i6 & 4) != 0 ? q.b() : y0Var, (i6 & 8) != 0 ? new u(q.a(), null, 2, null) : uVar, (i6 & 16) != 0 ? new j0() : j0Var);
    }
}
