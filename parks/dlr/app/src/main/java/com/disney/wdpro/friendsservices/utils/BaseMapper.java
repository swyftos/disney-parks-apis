package com.disney.wdpro.friendsservices.utils;

import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/friendsservices/utils/BaseMapper;", "T", "U", StringUtils.EMPTY, "map", "input", "(Ljava/lang/Object;)Ljava/lang/Object;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BaseMapper<T, U> {
    U map(T input);
}
