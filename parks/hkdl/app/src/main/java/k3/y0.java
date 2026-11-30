package k3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.n3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014¨\u0006\u0016"}, d2 = {"Lk3/y0;", "", "<init>", "()V", "Lk3/w0;", "typefaceRequest", "Lkotlin/Function1;", "Lk3/z0;", "", "resolveTypeface", "Lk1/n3;", "b", "(Lk3/w0;Lkotlin/jvm/functions/Function1;)Lk1/n3;", "Lo3/t;", "a", "Lo3/t;", "getLock$ui_text", "()Lo3/t;", "lock", "Landroidx/collection/d0;", "Landroidx/collection/d0;", "resultCache", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFontFamilyResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontFamilyResolver.kt\nandroidx/compose/ui/text/font/TypefaceRequestCache\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n*L\n1#1,259:1\n27#2,2:260\n35#2:262\n35#2:263\n35#2:264\n35#2:265\n35#2:266\n35#2:267\n35#2:268\n*S KotlinDebug\n*F\n+ 1 FontFamilyResolver.kt\nandroidx/compose/ui/text/font/TypefaceRequestCache\n*L\n168#1:260,2\n176#1:262\n216#1:263\n233#1:264\n247#1:265\n253#1:266\n257#1:267\n205#1:268\n*E\n"})
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o3.t lock = new o3.t();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final androidx.collection.d0<TypefaceRequest, z0> resultCache = new androidx.collection.d0<>(16);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(y0 y0Var, TypefaceRequest typefaceRequest, z0 z0Var) {
        synchronized (y0Var.lock) {
            try {
                if (z0Var.getCacheable()) {
                    y0Var.resultCache.put(typefaceRequest, z0Var);
                } else {
                    y0Var.resultCache.remove(typefaceRequest);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.INSTANCE;
    }

    public final n3<Object> b(final TypefaceRequest typefaceRequest, Function1<? super Function1<? super z0, Unit>, ? extends z0> resolveTypeface) {
        synchronized (this.lock) {
            z0 z0Var = this.resultCache.get(typefaceRequest);
            if (z0Var != null) {
                if (z0Var.getCacheable()) {
                    return z0Var;
                }
                this.resultCache.remove(typefaceRequest);
            }
            try {
                z0 z0Var2 = (z0) resolveTypeface.invoke(new Function1() { // from class: k3.x0
                    public final Object invoke(Object obj) {
                        return y0.c(this.f19411a, typefaceRequest, (z0) obj);
                    }
                });
                synchronized (this.lock) {
                    try {
                        if (this.resultCache.get(typefaceRequest) == null && z0Var2.getCacheable()) {
                            this.resultCache.put(typefaceRequest, z0Var2);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return z0Var2;
            } catch (Exception e7) {
                throw new IllegalStateException("Could not load font", e7);
            }
        }
    }
}
