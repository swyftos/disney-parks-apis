package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"eventPayloadVersion", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$EventPayloadVersion;", "block", "Lkotlin/Function1;", "Lcom/contentsquare/proto/sessionreplay/v1/EventPayloadVersionKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeeventPayloadVersion", "copy", "core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventPayloadVersionKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventPayloadVersionKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventPayloadVersionKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
public final class EventPayloadVersionKtKt {
    @JvmName(name = "-initializeeventPayloadVersion")
    @NotNull
    /* JADX INFO: renamed from: -initializeeventPayloadVersion, reason: not valid java name */
    public static final SessionRecordingV1.EventPayloadVersion m551initializeeventPayloadVersion(Function1<? super EventPayloadVersionKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        EventPayloadVersionKt.Dsl.Companion companion = EventPayloadVersionKt.Dsl.INSTANCE;
        SessionRecordingV1.EventPayloadVersion.Builder builderNewBuilder = SessionRecordingV1.EventPayloadVersion.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        EventPayloadVersionKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @NotNull
    public static final SessionRecordingV1.EventPayloadVersion copy(SessionRecordingV1.EventPayloadVersion eventPayloadVersion, Function1<? super EventPayloadVersionKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(eventPayloadVersion, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        EventPayloadVersionKt.Dsl.Companion companion = EventPayloadVersionKt.Dsl.INSTANCE;
        GeneratedMessageLite.Builder builder = eventPayloadVersion.toBuilder();
        Intrinsics.checkNotNullExpressionValue(builder, "this.toBuilder()");
        EventPayloadVersionKt.Dsl dsl_create = companion._create((SessionRecordingV1.EventPayloadVersion.Builder) builder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
