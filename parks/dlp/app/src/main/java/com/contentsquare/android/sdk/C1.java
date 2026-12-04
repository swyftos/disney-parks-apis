package com.contentsquare.android.sdk;

import com.contentsquare.android.error.analysis.crash.CrashDataUploader;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C1 extends B1 {

    @NotNull
    public final SessionRecordingV1.EventPayload.Builder b;
    public int c;

    public C1(SessionRecordingV1.EventPayload.Position position) {
        SessionRecordingV1.EventPayload.Builder builderNewBuilder = SessionRecordingV1.EventPayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(builderNewBuilder, "payload");
        Intrinsics.checkNotNullParameter(position, "position");
        this.b = builderNewBuilder;
        builderNewBuilder.setSchemaVersion(CrashDataUploader.CRASH_EVENT_PROTOBUF_VERSION);
        builderNewBuilder.setPosition(position);
    }

    @NotNull
    public final byte[] a() {
        byte[] byteArray = this.b.build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "payload.build().toByteArray()");
        return byteArray;
    }
}
