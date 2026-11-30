package com.disney.wdpro.ma.services.commons;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"joinWithCommas", "", "", "ma-services_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ListExtensionsKt {
    @NotNull
    public static final String joinWithCommas(@Nullable List<String> list) {
        String strJoinToString$default;
        return (list == null || (strJoinToString$default = CollectionsKt.joinToString$default(list, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)) == null) ? "" : strJoinToString$default;
    }
}
