package com.disney.wdpro.eservices_ui.commons.utils;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u0002H\u0006\u0018\u00010\bH\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/ListUtils;", "", "<init>", "()V", "isEmpty", "", "T", "list", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ListUtils {

    @NotNull
    public static final ListUtils INSTANCE = new ListUtils();

    private ListUtils() {
    }

    @JvmStatic
    public static final <T> boolean isEmpty(@Nullable List<? extends T> list) {
        return list == null || list.isEmpty();
    }
}
