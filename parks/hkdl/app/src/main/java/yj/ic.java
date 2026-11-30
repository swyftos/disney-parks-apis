package yj;

import com.contentsquare.android.internal.core.logmonitor.processing.LogMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.logmonitor.processing.LogProcessor$sendLogs$1", f = "LogProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nLogProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogProcessor.kt\ncom/contentsquare/android/internal/core/logmonitor/processing/LogProcessor$sendLogs$1\n+ 2 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n*L\n1#1,93:1\n113#2:94\n*S KotlinDebug\n*F\n+ 1 LogProcessor.kt\ncom/contentsquare/android/internal/core/logmonitor/processing/LogProcessor$sendLogs$1\n*L\n74#1:94\n*E\n"})
public final class ic extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public final /* synthetic */ yc j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic(yc ycVar, Continuation<? super ic> continuation) {
        super(2, continuation);
        this.j = ycVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ic(this.j, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new ic(this.j, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
    public final Object invokeSuspend(Object obj) {
        ?? EmptyList;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        kd kdVar = this.j.b;
        kdVar.getClass();
        try {
            List<String> listQ = kdVar.b.q(kdVar.e);
            EmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listQ, 10));
            for (String str : listQ) {
                Json.Default r3 = Json.Default;
                r3.getSerializersModule();
                EmptyList.add((LogMessage) r3.decodeFromString(LogMessage.Companion.serializer(), str));
            }
        } catch (Throwable th2) {
            kdVar.c.h("Failed to read log file at path: " + kdVar.e + " | error message: " + th2.getMessage());
            EmptyList = CollectionsKt.emptyList();
        }
        if (!EmptyList.isEmpty()) {
            this.j.d.f("Sending " + EmptyList.size() + " log events");
            String strB = ej.v.b("release");
            Json.Default r10 = Json.Default;
            r10.getSerializersModule();
            zi.d dVarG = zi.a.g(this.j.a, strB, r10.encodeToString(new ArrayListSerializer(LogMessage.Companion.serializer()), (Object) EmptyList), null, 4, null);
            if (dVarG.p()) {
                this.j.d.f("Log events successfully sent.");
                this.j.b.a();
                this.j.e.set(0);
            } else {
                this.j.d.h("Could not send the logs. HTTP status:" + dVarG.getStatus() + " response:" + dVarG.getException());
            }
        }
        return Unit.INSTANCE;
    }
}
