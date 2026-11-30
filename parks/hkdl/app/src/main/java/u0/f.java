package u0;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import r0.TextContextMenuData;
import w2.k2;
import w2.l2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aX\u0010\t\u001a\u00020\u0004*\u00020\u00002\u001e\u0010\u0005\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u00040\u00012#\u0010\b\u001a\u001f\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0001¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\u00040\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lw2/j;", "Lkotlin/Function1;", "Lr0/b;", "", "", "filterBlock", "Lq0/a;", "Lkotlin/ExtensionFunctionType;", "builderBlock", "e", "(Lw2/j;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lr0/c;", "c", "(Lw2/j;)Lr0/c;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Function1<? super r0.b, ? extends Boolean>, Unit> {
        a(Object obj) {
            super(1, obj, q0.a.class, "addFilter", "addFilter$foundation_release(Lkotlin/jvm/functions/Function1;)V", 0);
        }

        public final void a(Function1<? super r0.b, Boolean> function1) {
            ((q0.a) ((CallableReference) this).receiver).b(function1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Function1) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final TextContextMenuData c(w2.j jVar) throws KotlinNothingValueException {
        final q0.a aVar = new q0.a();
        e(jVar, new a(aVar), new Function1() { // from class: u0.d
            public final Object invoke(Object obj) {
                return f.d(aVar, (Function1) obj);
            }
        });
        return aVar.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(q0.a aVar, Function1 function1) {
        function1.invoke(aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private static final void e(w2.j jVar, final Function1<? super Function1<? super r0.b, Boolean>, Unit> function1, final Function1<? super Function1<? super q0.a, Unit>, Unit> function2) throws KotlinNothingValueException {
        l2.c(jVar, c.f22017a, new Function1() { // from class: u0.e
            public final Object invoke(Object obj) {
                return Boolean.valueOf(f.f(function2, function1, (k2) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(Function1 function1, Function1 function2, k2 k2Var) {
        if (k2Var instanceof u0.a) {
            function1.invoke(((u0.a) k2Var).M2());
            return true;
        }
        if (!(k2Var instanceof b)) {
            throw new IllegalStateException("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
        }
        function2.invoke(((b) k2Var).M2());
        return true;
    }
}
