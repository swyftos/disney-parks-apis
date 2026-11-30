package b6;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\" \u0010\u0004\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0002\b\u0003\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lkotlin/reflect/KClass;", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lkotlin/reflect/KClass;)Ljava/lang/String;", "canonicalName", "lifecycle-viewmodel"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {
    @Nullable
    public static final String a(@Nullable KClass<?> kClass) {
        if (kClass != null) {
            return kClass.getQualifiedName();
        }
        return null;
    }
}
