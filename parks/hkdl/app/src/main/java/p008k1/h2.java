package p008k1;

import androidx.compose.runtime.d;
import com.baidu.location.LocationConst;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b#\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bl\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n\u0012\u0019\u0010\u000f\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f¢\u0006\u0002\b\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R-\u0010\u000f\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f¢\u0006\u0002\b\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\"\u001a\u0004\b\u001a\u0010#R\u001a\u0010\u0010\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b$\u0010%R\u0016\u0010(\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010)\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u0015\u0010%R\u0017\u0010\u0005\u001a\u00028\u00008F¢\u0006\f\u0012\u0004\b+\u0010,\u001a\u0004\b&\u0010*R\u001a\u0010.\u001a\u00028\u00008@X\u0080\u0004¢\u0006\f\u0012\u0004\b-\u0010,\u001a\u0004\b\u001e\u0010*R\u0014\u00100\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u0010%¨\u00061"}, d2 = {"Lk1/h2;", "T", "", "Lk1/x;", "compositionLocal", "value", "", "explicitNull", "Lk1/l3;", "mutationPolicy", "Lk1/o1;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lkotlin/Function1;", "Lk1/y;", "Lkotlin/ExtensionFunctionType;", "compute", "isDynamic", "<init>", "(Lk1/x;Ljava/lang/Object;ZLk1/l3;Lk1/o1;Lkotlin/jvm/functions/Function1;Z)V", "h", "()Lk1/h2;", "a", "Lk1/x;", "b", "()Lk1/x;", "Z", "c", "Lk1/l3;", "e", "()Lk1/l3;", "d", "Lk1/o1;", "f", "()Lk1/o1;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "i", "()Z", "g", "Ljava/lang/Object;", "providedValue", "canOverride", "()Ljava/lang/Object;", "getValue$annotations", "()V", "getEffectiveValue$runtime$annotations", "effectiveValue", "j", "isStatic", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ProvidedValue\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,5012:1\n1#2:5013\n*E\n"})
public final class h2<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f19058i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final x<T> compositionLocal;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean explicitNull;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l3<T> mutationPolicy;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final o1<T> state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Function1<y, T> compute;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean isDynamic;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final T providedValue;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean canOverride = true;

    /* JADX WARN: Multi-variable type inference failed */
    public h2(x<T> xVar, T t6, boolean z6, l3<T> l3Var, o1<T> o1Var, Function1<? super y, ? extends T> function1, boolean z7) {
        this.compositionLocal = xVar;
        this.explicitNull = z6;
        this.mutationPolicy = l3Var;
        this.state = o1Var;
        this.compute = function1;
        this.isDynamic = z7;
        this.providedValue = t6;
    }

    @JvmName(name = "getCanOverride")
    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getCanOverride() {
        return this.canOverride;
    }

    public final x<T> b() {
        return this.compositionLocal;
    }

    public final Function1<y, T> c() {
        return this.compute;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final T d() throws KotlinNothingValueException {
        if (this.explicitNull) {
            return null;
        }
        o1<T> o1Var = this.state;
        if (o1Var != null) {
            return o1Var.getValue();
        }
        T t6 = this.providedValue;
        if (t6 != null) {
            return t6;
        }
        d.w("Unexpected form of a provided value");
        throw new KotlinNothingValueException();
    }

    public final l3<T> e() {
        return this.mutationPolicy;
    }

    public final o1<T> f() {
        return this.state;
    }

    public final T g() {
        return this.providedValue;
    }

    public final h2<T> h() {
        this.canOverride = false;
        return this;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsDynamic() {
        return this.isDynamic;
    }

    public final boolean j() {
        return (this.explicitNull || g() != null) && !this.isDynamic;
    }
}
