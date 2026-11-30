package androidx.view;

import com.baidu.mapsdkplatform.comapi.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u001c\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR*\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0010\u0010\u0014R.\u0010\u001b\u001a\u0004\u0018\u00010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00018\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u000b\u0010\u001aR*\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001c\u0010\u0014R,\u0010\"\u001a\u0006\u0012\u0002\b\u00030\n2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b\u0016\u0010!¨\u0006#"}, d2 = {"Landroidx/navigation/c0;", "", "<init>", "()V", "Landroidx/navigation/b0;", "a", "()Landroidx/navigation/b0;", "Landroidx/navigation/b0$a;", "Landroidx/navigation/b0$a;", "builder", "Landroidx/navigation/c2;", "b", "Landroidx/navigation/c2;", "_type", "", "value", "c", "Z", "getNullable", "()Z", "(Z)V", "nullable", d.a, "Ljava/lang/Object;", "getDefaultValue", "()Ljava/lang/Object;", "(Ljava/lang/Object;)V", "defaultValue", "e", "getUnknownDefaultValuePresent$navigation_common_release", "unknownDefaultValuePresent", "getType", "()Landroidx/navigation/c2;", "(Landroidx/navigation/c2;)V", "type", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final b0.a builder = new b0.a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private c2<?> _type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean nullable;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Object defaultValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean unknownDefaultValuePresent;

    public final b0 a() {
        return this.builder.a();
    }

    public final void b(Object obj) {
        this.defaultValue = obj;
        this.builder.b(obj);
    }

    public final void c(boolean z) {
        this.nullable = z;
        this.builder.c(z);
    }

    public final void d(c2<?> c2Var) {
        Intrinsics.checkNotNullParameter(c2Var, "value");
        this._type = c2Var;
        this.builder.d(c2Var);
    }

    public final void e(boolean z) {
        this.unknownDefaultValuePresent = z;
        this.builder.e(z);
    }
}
