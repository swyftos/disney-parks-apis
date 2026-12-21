package com.contentsquare.android.sdk;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.FileStorageUtil;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import com.contentsquare.android.internal.core.telemetry.event.StatisticRecord;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.f7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nTelemetryEventStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryEventStorage.kt\ncom/contentsquare/android/internal/core/telemetry/storage/TelemetryEventStorage\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 4 Json.kt\nkotlinx/serialization/json/Json\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1855#2,2:99\n2634#2:103\n113#3:101\n96#4:102\n1#5:104\n*S KotlinDebug\n*F\n+ 1 TelemetryEventStorage.kt\ncom/contentsquare/android/internal/core/telemetry/storage/TelemetryEventStorage\n*L\n49#1:99,2\n74#1:103\n57#1:101\n74#1:102\n74#1:104\n*E\n"})
public final class C0182f7 implements InterfaceC0301r7<List<? extends com.contentsquare.android.internal.core.telemetry.event.a>> {

    @NotNull
    public final FileStorageUtil a;

    @NotNull
    public final String b;

    @NotNull
    public final Logger c;

    @NotNull
    public final String d;

    @NotNull
    public final LinkedHashMap e;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.f7$a */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.storage.TelemetryEventStorage", f = "TelemetryEventStorage.kt", i = {}, l = {85}, m = "fetch", n = {}, s = {})
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object a;
        public int c;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return C0182f7.this.a(this);
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.f7$b */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.storage.TelemetryEventStorage", f = "TelemetryEventStorage.kt", i = {0, 0}, l = {46}, m = DatabaseConstants.STORE_TABLE_NAME, n = {"this", "data"}, s = {"L$0", "L$1"})
    public static final class b extends ContinuationImpl {
        public C0182f7 a;
        public List b;
        public /* synthetic */ Object c;
        public int e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return C0182f7.this.a((List<? extends com.contentsquare.android.internal.core.telemetry.event.a>) null, (Continuation<? super Unit>) this);
        }
    }

    public C0182f7(@NotNull FileStorageUtil fileStorageUtil, @NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(fileStorageUtil, "fileStorageUtil");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str, "fileName");
        this.a = fileStorageUtil;
        this.b = str;
        this.c = new Logger("TelemetryEventStorage");
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("cs");
        sb.append(str2);
        sb.append(JsonConfigFeatureFlagNames.TELEMETRY);
        this.d = sb.toString();
        this.e = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.contentsquare.android.sdk.InterfaceC0301r7
    @Nullable
    public final Object a(@NotNull Continuation<? super List<? extends com.contentsquare.android.internal.core.telemetry.event.a>> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.c = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                if (!this.e.isEmpty()) {
                    return CollectionsKt.toList(this.e.values());
                }
                List<String> fileContentByLine = this.a.readFileContentByLine(this.d + File.separator + this.b);
                if (!fileContentByLine.isEmpty()) {
                    String string = StringsKt.trim(fileContentByLine.get(0)).toString();
                    if (string.length() > 0) {
                        Json.Default r2 = Json.Default;
                        r2.getSerializersModule();
                        Iterable<com.contentsquare.android.internal.core.telemetry.event.a> iterable = (Iterable) r2.decodeFromString(new ArrayListSerializer(com.contentsquare.android.internal.core.telemetry.event.a.Companion.serializer()), string);
                        for (com.contentsquare.android.internal.core.telemetry.event.a aVar2 : iterable) {
                            this.e.put(aVar2.getKey(), aVar2);
                        }
                        return (List) iterable;
                    }
                }
                return CollectionsKt.emptyList();
            } catch (Exception e) {
                Q2.a(this.c, "Failed to decode JSON from file", e);
                aVar.c = 1;
                if (clear() == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0301r7
    @Nullable
    public final Unit clear() {
        try {
            this.e.clear();
            this.a.deleteFileOrFolder(this.d + File.separator + this.b);
        } catch (Exception e) {
            Logger logger = this.c;
            StringBuilder sb = new StringBuilder("Failed to delete file from path:");
            sb.append(this.d + File.separator + this.b);
            Q2.a(logger, sb.toString(), e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.contentsquare.android.sdk.InterfaceC0301r7
    public final /* bridge */ /* synthetic */ Object a(StatisticRecord statisticRecord, O3.e eVar) {
        return a((List<? extends com.contentsquare.android.internal.core.telemetry.event.a>) statisticRecord, (Continuation<? super Unit>) eVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull List<? extends com.contentsquare.android.internal.core.telemetry.event.a> list, @NotNull Continuation<? super Unit> continuation) {
        b bVar;
        Unit unit;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.e = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.e;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (list.isEmpty()) {
                    return Unit.INSTANCE;
                }
                if (this.e.isEmpty()) {
                    bVar.a = this;
                    bVar.b = list;
                    bVar.e = 1;
                    if (a(bVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = bVar.b;
                this = bVar.a;
                ResultKt.throwOnFailure(obj);
            }
            for (com.contentsquare.android.internal.core.telemetry.event.a aVar : list) {
                com.contentsquare.android.internal.core.telemetry.event.a aVar2 = (com.contentsquare.android.internal.core.telemetry.event.a) this.e.get(aVar.getKey());
                if (aVar2 != null) {
                    this.e.put(aVar.getKey(), aVar2.a(aVar));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    this.e.put(aVar.getKey(), aVar);
                }
            }
            this.a.mkdirs(this.d);
            Json.Default r5 = Json.Default;
            List list2 = CollectionsKt.toList(this.e.values());
            r5.getSerializersModule();
            String strEncodeToString = r5.encodeToString(new ArrayListSerializer(com.contentsquare.android.internal.core.telemetry.event.a.Companion.serializer()), list2);
            FileStorageUtil fileStorageUtil = this.a;
            String str = this.d + File.separator + this.b;
            byte[] bytes = strEncodeToString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            fileStorageUtil.writeBytesToFile(str, bytes, false);
        } catch (Exception e) {
            Q2.a(this.c, "Failed to store Telemetry event to file", e);
        }
        return Unit.INSTANCE;
    }
}
