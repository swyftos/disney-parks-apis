package y2;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a-\u0010\u0007\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u00032\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ly2/g;", "a", "()Ly2/g;", "T", "Lkotlin/Pair;", "Ly2/c;", "entry", "b", "(Lkotlin/Pair;)Ly2/g;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModifierLocalModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/ModifierLocalModifierNodeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,237:1\n1#2:238\n11165#3:239\n11500#3,3:240\n37#4,2:243\n37#4,2:253\n37#4,2:255\n151#5,2:245\n35#5,5:247\n153#5:252\n*S KotlinDebug\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/ModifierLocalModifierNodeKt\n*L\n200#1:239\n200#1:240,3\n200#1:243,2\n223#1:253,2\n235#1:255,2\n223#1:245,2\n223#1:247,5\n223#1:252\n*E\n"})
public final class i {
    @NotNull
    public static final g a() {
        return b.f22895a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> g b(@NotNull Pair<? extends c<T>, ? extends T> pair) {
        m mVar = new m((c) pair.getFirst());
        mVar.d((c) pair.getFirst(), pair.getSecond());
        return mVar;
    }
}
