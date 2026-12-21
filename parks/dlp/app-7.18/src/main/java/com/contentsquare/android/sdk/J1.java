package com.contentsquare.android.sdk;

import com.amazonaws.services.s3.internal.Constants;
import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.utils.GzipUtil;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nEventsToBatchProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventsToBatchProcessor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/batch/EventsToBatchProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n1855#2:69\n1855#2,2:70\n1856#2:72\n1855#2,2:73\n*S KotlinDebug\n*F\n+ 1 EventsToBatchProcessor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/batch/EventsToBatchProcessor\n*L\n53#1:69\n55#1:70,2\n53#1:72\n64#1:73,2\n*E\n"})
public final class J1 {
    public final int a;

    @NotNull
    public final SessionRecordingV1.EventPayload.Position b;

    @NotNull
    public C1 c;

    @NotNull
    public final LinkedHashSet d;

    public J1(SessionRecordingV1.EventPayload.Position position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.a = 524288;
        this.b = position;
        this.c = new C1(position);
        this.d = new LinkedHashSet();
    }

    public final synchronized void a(@NotNull List<? extends AbstractC0211i6> list) {
        Intrinsics.checkNotNullParameter(list, "srEvents");
        for (AbstractC0211i6 abstractC0211i6 : list) {
            C1 c1 = this.c;
            c1.getClass();
            Intrinsics.checkNotNullParameter(abstractC0211i6, DatabaseConstants.EVENT_FIELD);
            SessionRecordingV1.Event baseEvent = abstractC0211i6.getBaseEvent();
            c1.b.addEvents(baseEvent);
            c1.c += baseEvent.toByteArray().length;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((D1) it.next()).a(abstractC0211i6);
            }
        }
    }

    public final synchronized void a() {
        this.c = new C1(this.b);
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((D1) it.next()).a();
        }
    }

    @NotNull
    public final synchronized Q a(@NotNull String str) {
        Q q;
        Intrinsics.checkNotNullParameter(str, Constants.URL_ENCODING);
        C1 c1 = this.c;
        c1.getClass();
        Intrinsics.checkNotNullParameter(str, Constants.URL_ENCODING);
        q = new Q(str, GzipUtil.INSTANCE.compress(c1.a(), c1.a));
        c1.a.reset();
        return q;
    }

    public final synchronized void a(@NotNull D1 d1) {
        Intrinsics.checkNotNullParameter(d1, "listener");
        this.d.add(d1);
    }
}
