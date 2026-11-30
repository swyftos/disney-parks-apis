package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.service.dto.GuestDTO;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.google.common.collect.q1;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0001\u001a\f\u0010\u0007\u001a\u00020\b*\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"setEmail", "Lcom/disney/wdpro/service/model/itinerary/Guest$Builder;", "email", "", "setPhone", "phone", "setRoleOwner", "isOwner", "", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class GuestBuilderExtensionsKt {
    public static final boolean isOwner(@Nullable Guest guest) {
        List roles;
        if (guest == null || (roles = guest.getRoles()) == null) {
            return false;
        }
        return roles.contains("OWNER");
    }

    @NotNull
    public static final Guest.Builder setEmail(@NotNull Guest.Builder builder, @Nullable String str) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        if (str != null && str.length() != 0) {
            GuestDTO.EmailDTO.Builder builder2 = new GuestDTO.EmailDTO.Builder();
            builder2.emailAddress(str);
            LinkedList linkedList = new LinkedList();
            linkedList.add(builder2.build());
            builder.guestEmails(linkedList);
        }
        return builder;
    }

    @NotNull
    public static final Guest.Builder setPhone(@NotNull Guest.Builder builder, @Nullable String str) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        if (str != null && str.length() != 0) {
            GuestDTO.PhoneDTO.Builder builder2 = new GuestDTO.PhoneDTO.Builder();
            builder2.phoneNumber(str);
            LinkedList linkedList = new LinkedList();
            linkedList.add(builder2.build());
            builder.guestPhones(linkedList);
        }
        return builder;
    }

    @NotNull
    public static final Guest.Builder setRoleOwner(@NotNull Guest.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        builder.roles(q1.l(new String[]{"OWNER", "PARTICIPANT"}));
        return builder;
    }
}
