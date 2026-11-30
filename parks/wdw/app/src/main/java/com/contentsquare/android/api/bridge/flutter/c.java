package com.contentsquare.android.api.bridge.flutter;

import ak.a9;
import ak.pg;
import ak.vd;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$Event;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/contentsquare/android/api/bridge/flutter/c;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Event;", "protoEvents", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/util/List;)V", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {
    public final void a(@NotNull List<SessionRecordingV1$Event> protoEvents) {
        Intrinsics.checkNotNullParameter(protoEvents, "protoEvents");
        pg.k.getClass();
        pg pgVar = pg.l;
        if (pgVar == null || protoEvents.isEmpty()) {
            return;
        }
        Iterator<SessionRecordingV1$Event> it = protoEvents.iterator();
        while (it.hasNext()) {
            ei.e eVar = new ei.e(it.next());
            Intrinsics.checkNotNullParameter(eVar, "event");
            vd vdVar = pgVar.f;
            Intrinsics.checkNotNullParameter(eVar, "newEvent");
            a9 a9Var = vdVar.a;
            synchronized (a9Var) {
                Intrinsics.checkNotNullParameter(eVar, "event");
                a9Var.a.add(eVar);
            }
        }
        FlutterInterface.setsIsFirstFlutterEventAdded(true);
    }
}
