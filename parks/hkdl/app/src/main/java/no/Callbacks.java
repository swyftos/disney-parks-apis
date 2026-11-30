package no;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: no.b, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lno/b;", "", "Lkotlin/Function0;", "", "onForeground", "onBackground", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "a", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final /* data */ class Callbacks {
    private final Function0<Unit> onBackground;
    private final Function0<Unit> onForeground;

    public Callbacks(Function0<Unit> function0, Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(function0, "onForeground");
        Intrinsics.checkNotNullParameter(function1, "onBackground");
        this.onForeground = function0;
        this.onBackground = function1;
    }

    public final Function0<Unit> a() {
        return this.onBackground;
    }

    public final Function0<Unit> b() {
        return this.onForeground;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Callbacks)) {
            return false;
        }
        Callbacks callbacks = (Callbacks) other;
        return Intrinsics.areEqual(this.onForeground, callbacks.onForeground) && Intrinsics.areEqual(this.onBackground, callbacks.onBackground);
    }

    public int hashCode() {
        return (this.onForeground.hashCode() * 31) + this.onBackground.hashCode();
    }

    public String toString() {
        return "Callbacks(onForeground=" + this.onForeground + ", onBackground=" + this.onBackground + ")";
    }
}
