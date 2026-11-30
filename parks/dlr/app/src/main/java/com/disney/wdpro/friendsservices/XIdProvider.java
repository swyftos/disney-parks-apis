package com.disney.wdpro.friendsservices;

import com.disney.wdpro.friendsservices.model.GuestIdentifier;
import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/friendsservices/XIdProvider;", StringUtils.EMPTY, GuestIdentifier.ID_TYPE_XID, StringUtils.EMPTY, "getXid", "()Ljava/lang/String;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface XIdProvider {
    @Nullable
    String getXid();
}
