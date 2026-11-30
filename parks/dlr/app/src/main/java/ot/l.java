package ot;

import fp.Breadcrumb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lot/l;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", StringUtils.EMPTY, Breadcrumb.MESSAGE_KEY, "<init>", "(Ljava/lang/String;)V", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l extends IllegalStateException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(@NotNull String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, Breadcrumb.MESSAGE_KEY);
    }
}
