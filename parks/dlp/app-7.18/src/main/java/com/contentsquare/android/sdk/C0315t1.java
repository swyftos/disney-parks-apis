package com.contentsquare.android.sdk;

import com.contentsquare.proto.sessionreplay.v1.EtrKt;
import com.contentsquare.proto.sessionreplay.v1.EventKt;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nEtrSessionEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EtrSessionEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/EtrSessionEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 EtrKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EtrKtKt\n*L\n1#1,27:1\n11#2:28\n1#3:29\n1#3:31\n11#4:30\n*S KotlinDebug\n*F\n+ 1 EtrSessionEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/EtrSessionEvent\n*L\n21#1:28\n21#1:29\n22#1:31\n22#1:30\n*E\n"})
public final class C0315t1 extends AbstractC0211i6 {

    @NotNull
    public final String a;

    public C0315t1(@NotNull String str, long j) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.a = str;
        setTimestamp(j);
    }

    @Override // com.contentsquare.android.sdk.AbstractC0211i6
    @NotNull
    /* JADX INFO: renamed from: toProto */
    public final SessionRecordingV1.Event getBaseEvent() {
        EventKt.Dsl dslA = C0191g6.a("newBuilder()", EventKt.Dsl.Companion);
        EtrKt.Dsl.Companion companion = EtrKt.Dsl.Companion;
        SessionRecordingV1.Etr.Builder builderNewBuilder = SessionRecordingV1.Etr.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        EtrKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setUnixTimestampMs(getTimestamp());
        dsl_create.setName(this.a);
        dslA.setEtrSession(dsl_create._build());
        return dslA._build();
    }

    @NotNull
    public final String toString() {
        String string = getBaseEvent().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toProto().toString()");
        return string;
    }
}
