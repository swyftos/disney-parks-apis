package g3;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lki/b;", "Lki/a;", "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "obj", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/lang/Object;)Ljava/lang/String;", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b implements a {
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String invoke(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        String simpleName = obj.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "obj.javaClass.simpleName");
        return simpleName;
    }
}
