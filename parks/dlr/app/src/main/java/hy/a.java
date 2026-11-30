package hy;

import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J6\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u001b\b\u0002\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u0006H&¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lhy/a;", "", "Lyq/a;", "destination", "Lkotlin/Function1;", "Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry$b;", "Lkotlin/ExtensionFunctionType;", "navigationConfiguration", "", "a", "(Lyq/a;Lkotlin/jvm/functions/Function1;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void b(a aVar, yq.a aVar2, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateTo");
        }
        if ((i & 2) != 0) {
            function1 = null;
        }
        aVar.a(aVar2, function1);
    }

    void a(@Nullable yq.a destination, @Nullable Function1<? super DeepLinkNavigationEntry.b, ? extends DeepLinkNavigationEntry.b> navigationConfiguration);
}
