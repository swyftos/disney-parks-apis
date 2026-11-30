package com.disney.wdpro.flutter.park.dao;

import com.disney.wdpro.dash.couchbase.b0;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.flutter.park.models.NotificationDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/flutter/park/dao/CBNotificationsDAO;", "", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "", "notificationId", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/flutter/park/models/NotificationDTO;", "getNotification", "(Ljava/lang/String;)Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "flutter-park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CBNotificationsDAO {

    @NotNull
    private final i channel;

    @NotNull
    private final w database;

    public CBNotificationsDAO(@NotNull w wVar, @NotNull i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @Nullable
    public final g<NotificationDTO> getNotification(@NotNull String notificationId) {
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        w wVar = this.database;
        g<NotificationDTO> document = wVar.getDocument(wVar.getDocumentMetaId(notificationId, this.channel), NotificationDTO.class, (b0) null);
        if (document == null) {
            return null;
        }
        return document;
    }
}
