package p001qg0;

import j3.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro0.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BT\u0012C\u0010\f\u001a?\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0002¢\u0006\u0002\b\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010RW\u0010\f\u001a?\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0002¢\u0006\u0002\b\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lqg0/c;", "Lqg0/q;", "Lkotlin/Function3;", "Lj3/e$b;", "", "Lkotlin/ParameterName;", "name", "content", "Lro0/a;", "child", "", "Lkotlin/ExtensionFunctionType;", "annotate", "Lqg0/r;", "config", "<init>", "(Lkotlin/jvm/functions/Function3;Lqg0/r;)V", "a", "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "b", "Lqg0/r;", "getConfig", "()Lqg0/r;", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c implements q {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final Function3<e.b, String, a, Boolean> annotate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final r config;

    public c(@Nullable Function3<? super e.b, ? super String, ? super a, Boolean> function3, @NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "config");
        this.annotate = function3;
        this.config = rVar;
    }

    @Override // p001qg0.q
    @Nullable
    public Function3<e.b, String, a, Boolean> a() {
        return this.annotate;
    }

    @Override // p001qg0.q
    @NotNull
    public r getConfig() {
        return this.config;
    }
}
