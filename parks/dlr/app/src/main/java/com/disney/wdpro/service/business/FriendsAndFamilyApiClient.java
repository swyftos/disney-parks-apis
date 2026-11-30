package com.disney.wdpro.service.business;

import com.disney.wdpro.service.model.fnf.Friend;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H&J(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/service/business/FriendsAndFamilyApiClient;", "", "createManagedGuest", "", "swid", "", "newFriend", "Lcom/disney/wdpro/service/model/fnf/Friend;", "retrieveManagedGuests", "", "guestIdType", "guestId", "retrieveGuests", "groupClassificationType", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FriendsAndFamilyApiClient {
    boolean createManagedGuest(@NotNull String swid, @NotNull Friend newFriend) throws IOException;

    @NotNull
    List<Friend> retrieveGuests(@NotNull String guestIdType, @NotNull String guestId, @Nullable String groupClassificationType) throws IOException;

    @NotNull
    List<Friend> retrieveManagedGuests(@NotNull String guestIdType, @NotNull String guestId) throws IOException;
}
