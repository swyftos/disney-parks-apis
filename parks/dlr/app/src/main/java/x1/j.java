package x1;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.q3;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003BG\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\u0010\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012JM\u0010\u0013\u001a\u00020\u00102\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u00002\u0010\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\f¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J!\u0010\u001a\u001a\u0004\u0018\u00018\u00002\u0010\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\f¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001fR\u0016\u0010\u000b\u001a\u00028\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010 R \u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010&¨\u0006("}, d2 = {"Lx1/j;", "T", "Lx1/d0;", "Ln1/q3;", "Lx1/z;", "", "saver", "Lx1/t;", "registry", "", "key", "value", "", "inputs", "<init>", "(Lx1/z;Lx1/t;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V", "", "g", "()V", "h", "", "a", "(Ljava/lang/Object;)Z", "d", "f", "e", "c", "([Ljava/lang/Object;)Ljava/lang/Object;", "Lx1/z;", "b", "Lx1/t;", "Ljava/lang/String;", "Ljava/lang/Object;", "[Ljava/lang/Object;", "Lx1/t$a;", "Lx1/t$a;", "entry", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "valueProvider", "runtime-saveable"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRememberSaveable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberSaveable.kt\nandroidx/compose/runtime/saveable/SaveableHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,391:1\n1#2:392\n*E\n"})
final class j<T> implements d0, q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private z<T, Object> saver;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private t registry;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private String key;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private T value;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Object[] inputs;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private t.a entry;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<Object> valueProvider = new Function0() { // from class: x1.i
        public final Object invoke() {
            return j.i(this.f22683a);
        }
    };

    public j(@NotNull z<T, Object> zVar, @Nullable t tVar, @NotNull String str, T t5, @NotNull Object[] objArr) {
        this.saver = zVar;
        this.registry = tVar;
        this.key = str;
        this.value = t5;
        this.inputs = objArr;
    }

    private final void g() {
        t tVar = this.registry;
        if (this.entry == null) {
            if (tVar != null) {
                h.l(tVar, this.valueProvider.invoke());
                this.entry = tVar.b(this.key, this.valueProvider);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("entry(" + this.entry + ") is not null").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object i(j jVar) {
        z<T, Object> zVar = jVar.saver;
        T t5 = jVar.value;
        if (t5 != null) {
            return zVar.b(jVar, t5);
        }
        throw new IllegalArgumentException("Value should be initialized");
    }

    @Override // x1.d0
    public boolean a(@NotNull Object value) {
        t tVar = this.registry;
        return tVar == null || tVar.a(value);
    }

    @Nullable
    public final T c(@NotNull Object[] inputs) {
        if (Arrays.equals(inputs, this.inputs)) {
            return this.value;
        }
        return null;
    }

    @Override // p008n1.q3
    public void d() {
        g();
    }

    @Override // p008n1.q3
    public void e() {
        t.a aVar = this.entry;
        if (aVar != null) {
            aVar.unregister();
        }
    }

    @Override // p008n1.q3
    public void f() {
        t.a aVar = this.entry;
        if (aVar != null) {
            aVar.unregister();
        }
    }

    public final void h(@NotNull z<T, Object> saver, @Nullable t registry, @NotNull String key, T value, @NotNull Object[] inputs) {
        boolean z5;
        boolean z6 = true;
        if (this.registry != registry) {
            this.registry = registry;
            z5 = true;
        } else {
            z5 = false;
        }
        if (Intrinsics.areEqual(this.key, key)) {
            z6 = z5;
        } else {
            this.key = key;
        }
        this.saver = saver;
        this.value = value;
        this.inputs = inputs;
        t.a aVar = this.entry;
        if (aVar == null || !z6) {
            return;
        }
        if (aVar != null) {
            aVar.unregister();
        }
        this.entry = null;
        g();
    }
}
