package p009o0;

import androidx.compose.runtime.Composer;
import g3.Placeholder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\n\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo0/d2;", "", "Lg3/e0;", "placeholder", "Lkotlin/Function1;", "", "", "children", "<init>", "(Lg3/e0;Lkotlin/jvm/functions/Function3;)V", "a", "Lg3/e0;", "b", "()Lg3/e0;", "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Placeholder placeholder;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Function3<String, Composer, Integer, Unit> children;

    /* JADX WARN: Multi-variable type inference failed */
    public d2(Placeholder placeholder, Function3<? super String, ? super Composer, ? super Integer, Unit> function3) {
        this.placeholder = placeholder;
        this.children = function3;
    }

    public final Function3<String, Composer, Integer, Unit> a() {
        return this.children;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Placeholder getPlaceholder() {
        return this.placeholder;
    }
}
