package ti;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001aW\u0010\t\u001a\u00020\u0005*\u00020\u00002!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00070\u0001¢\u0006\u0004\b\t\u0010\n\u001a:\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000b*\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00070\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lti/b;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "node", ResidentOffersDataFactory.EMPTY_STRING, "accumulator", ResidentOffersDataFactory.EMPTY_STRING, "filter", "b", "(Lti/b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lti/b;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class c {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class a extends AdaptedFunctionReference implements Function1<b, Unit> {
        public a(Object obj) {
            super(1, obj, List.class, "add", "add(Ljava/lang/Object;)Z", 8);
        }

        public final void b(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "p0");
            ((List) ((AdaptedFunctionReference) this).receiver).add(bVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((b) obj);
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public static final List<b> a(b bVar, Function1<? super b, Boolean> function1) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(function1, "filter");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        b(bVar, new a(listCreateListBuilder), function1);
        return CollectionsKt.build(listCreateListBuilder);
    }

    public static final void b(b bVar, Function1<? super b, Unit> function1, Function1<? super b, Boolean> function2) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(function1, "accumulator");
        Intrinsics.checkNotNullParameter(function2, "filter");
        List listMutableListOf = CollectionsKt.mutableListOf(new b[]{bVar});
        do {
            b bVar2 = (b) listMutableListOf.remove(0);
            if (((Boolean) function2.invoke(bVar2)).booleanValue()) {
                function1.invoke(bVar2);
            }
            listMutableListOf.addAll(bVar2.getChildren());
        } while (!listMutableListOf.isEmpty());
    }
}
