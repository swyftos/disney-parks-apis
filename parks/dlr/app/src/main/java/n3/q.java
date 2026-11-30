package n3;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.v4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010*¨\u0006,"}, d2 = {"Ln3/q;", "Ln3/m$b;", "Ln3/l0;", "platformFontLoader", "Ln3/o0;", "platformResolveInterceptor", "Ln3/z0;", "typefaceRequestCache", "Ln3/v;", "fontListFontFamilyTypefaceAdapter", "Ln3/k0;", "platformFamilyTypefaceAdapter", "<init>", "(Ln3/l0;Ln3/o0;Ln3/z0;Ln3/v;Ln3/k0;)V", "Ln3/x0;", "typefaceRequest", "Ln1/v4;", "", "f", "(Ln3/x0;)Ln1/v4;", "Ln3/m;", "fontFamily", "Ln3/e0;", "fontWeight", "Ln3/z;", "fontStyle", "Ln3/a0;", "fontSynthesis", "a", "(Ln3/m;Ln3/e0;II)Ln1/v4;", "Ln3/l0;", "getPlatformFontLoader$ui_text", "()Ln3/l0;", "b", "Ln3/o0;", "c", "Ln3/z0;", "d", "Ln3/v;", "e", "Ln3/k0;", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "createDefaultTypeface", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFontFamilyResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontFamilyResolver.kt\nandroidx/compose/ui/text/font/FontFamilyResolverImpl\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,259:1\n151#2,2:260\n35#2,5:262\n153#2:267\n*S KotlinDebug\n*F\n+ 1 FontFamilyResolver.kt\nandroidx/compose/ui/text/font/FontFamilyResolverImpl\n*L\n46#1:260,2\n46#1:262,5\n46#1:267\n*E\n"})
public final class q implements m.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final l0 platformFontLoader;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final o0 platformResolveInterceptor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z0 typefaceRequestCache;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v fontListFontFamilyTypefaceAdapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k0 platformFamilyTypefaceAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<TypefaceRequest, Object> createDefaultTypeface;

    public q(@NotNull l0 l0Var, @NotNull o0 o0Var, @NotNull z0 z0Var, @NotNull v vVar, @NotNull k0 k0Var) {
        this.platformFontLoader = l0Var;
        this.platformResolveInterceptor = o0Var;
        this.typefaceRequestCache = z0Var;
        this.fontListFontFamilyTypefaceAdapter = vVar;
        this.platformFamilyTypefaceAdapter = k0Var;
        this.createDefaultTypeface = new Function1() { // from class: n3.o
            public final Object invoke(Object obj) {
                return q.e(this.f20005a, (TypefaceRequest) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(q qVar, TypefaceRequest typefaceRequest) {
        return qVar.f(TypefaceRequest.b(typefaceRequest, null, null, 0, 0, null, 30, null)).getValue();
    }

    private final v4<Object> f(final TypefaceRequest typefaceRequest) {
        return this.typefaceRequestCache.b(typefaceRequest, new Function1() { // from class: n3.p
            public final Object invoke(Object obj) {
                return q.g(this.f20009a, typefaceRequest, (Function1) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a1 g(q qVar, TypefaceRequest typefaceRequest, Function1 function1) {
        a1 a1VarA = qVar.fontListFontFamilyTypefaceAdapter.a(typefaceRequest, qVar.platformFontLoader, function1, qVar.createDefaultTypeface);
        if (a1VarA != null) {
            return a1VarA;
        }
        a1 a1VarA2 = qVar.platformFamilyTypefaceAdapter.a(typefaceRequest, qVar.platformFontLoader, function1, qVar.createDefaultTypeface);
        if (a1VarA2 != null) {
            return a1VarA2;
        }
        throw new IllegalStateException("Could not load font");
    }

    @Override // n3.m.b
    @NotNull
    public v4<Object> a(@Nullable m fontFamily, @NotNull FontWeight fontWeight, int fontStyle, int fontSynthesis) {
        return f(new TypefaceRequest(this.platformResolveInterceptor.d(fontFamily), this.platformResolveInterceptor.a(fontWeight), this.platformResolveInterceptor.b(fontStyle), this.platformResolveInterceptor.c(fontSynthesis), this.platformFontLoader.getCacheKey(), null));
    }

    public /* synthetic */ q(l0 l0Var, o0 o0Var, z0 z0Var, v vVar, k0 k0Var, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(l0Var, (i6 & 2) != 0 ? o0.INSTANCE.a() : o0Var, (i6 & 4) != 0 ? r.b() : z0Var, (i6 & 8) != 0 ? new v(r.a(), null, 2, null) : vVar, (i6 & 16) != 0 ? new k0() : k0Var);
    }
}
