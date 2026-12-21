package com.contentsquare.android.sdk;

import android.content.Context;
import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.FileStorageUtil;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import com.contentsquare.android.internal.core.telemetry.event.StatisticRecord;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.t7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nTelemetryTimeStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryTimeStorage.kt\ncom/contentsquare/android/internal/core/telemetry/storage/TelemetryTimeStorage\n+ 2 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,90:1\n113#2:91\n96#3:92\n215#4,2:93\n*S KotlinDebug\n*F\n+ 1 TelemetryTimeStorage.kt\ncom/contentsquare/android/internal/core/telemetry/storage/TelemetryTimeStorage\n*L\n35#1:91\n52#1:92\n82#1:93,2\n*E\n"})
public final class C0321t7 implements InterfaceC0301r7<Map<String, ? extends StatisticRecord>> {

    @NotNull
    public final FileStorageUtil a;

    @NotNull
    public final Logger b;

    @NotNull
    public final LinkedHashMap c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.t7$a */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.storage.TelemetryTimeStorage", f = "TelemetryTimeStorage.kt", i = {}, l = {63}, m = "fetch", n = {}, s = {})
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
            return C0321t7.this.a(this);
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.t7$b */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.storage.TelemetryTimeStorage", f = "TelemetryTimeStorage.kt", i = {0, 0}, l = {31}, m = DatabaseConstants.STORE_TABLE_NAME, n = {"this", "data"}, s = {"L$0", "L$1"})
    public static final class b extends ContinuationImpl {
        public C0321t7 a;
        public Map b;
        public /* synthetic */ Object c;
        public int e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return C0321t7.this.a((Map<String, StatisticRecord>) null, (Continuation<? super Unit>) this);
        }
    }

    public C0321t7(@NotNull Context context, @NotNull FileStorageUtil fileStorageUtil) {
        Intrinsics.checkNotNullParameter(fileStorageUtil, "fileStorageUtil");
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.a = fileStorageUtil;
        this.b = new Logger("TelemetryTimeStorage");
        this.c = new LinkedHashMap();
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("cs");
        sb.append(str);
        sb.append(JsonConfigFeatureFlagNames.TELEMETRY);
        String string = sb.toString();
        this.d = string;
        this.e = string + str + "time";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.contentsquare.android.sdk.InterfaceC0301r7
    @Nullable
    public final Object a(@NotNull Continuation<? super Map<String, ? extends StatisticRecord>> continuation) {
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
                if (!this.c.isEmpty()) {
                    return this.c;
                }
                List<String> fileContentByLine = this.a.readFileContentByLine(this.e);
                if (fileContentByLine.isEmpty() || StringsKt.trim(fileContentByLine.get(0)).toString().length() <= 0) {
                    return MapsKt.emptyMap();
                }
                Json.Default r4 = Json.Default;
                String str = fileContentByLine.get(0);
                r4.getSerializersModule();
                this.c.putAll((Map) r4.decodeFromString(new LinkedHashMapSerializer(StringSerializer.INSTANCE, StatisticRecord.Companion.serializer()), str));
                return this.c;
            } catch (Exception e) {
                Q2.a(this.b, "Failed to decode JSON from file", e);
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
        return MapsKt.emptyMap();
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0301r7
    @Nullable
    public final Unit clear() {
        try {
            this.c.clear();
            this.a.deleteFileOrFolder(this.e);
        } catch (Exception e) {
            Q2.a(this.b, "Failed to delete file from path:" + this.e, e);
        }
        return Unit.INSTANCE;
    }

    public static void a(LinkedHashMap linkedHashMap, Map map) {
        Unit unit;
        for (Map.Entry entry : map.entrySet()) {
            StatisticRecord statisticRecord = (StatisticRecord) linkedHashMap.get(entry.getKey());
            if (statisticRecord != null) {
                Object key = entry.getKey();
                StatisticRecord.a aVar = StatisticRecord.Companion;
                StatisticRecord statisticRecord2 = (StatisticRecord) entry.getValue();
                aVar.getClass();
                linkedHashMap.put(key, StatisticRecord.a.a(statisticRecord2, statisticRecord));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.contentsquare.android.sdk.InterfaceC0301r7
    public final /* bridge */ /* synthetic */ Object a(StatisticRecord statisticRecord, O3.e eVar) {
        return a((Map<String, StatisticRecord>) statisticRecord, (Continuation<? super Unit>) eVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull Map<String, StatisticRecord> map, @NotNull Continuation<? super Unit> continuation) {
        b bVar;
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
                if (map.isEmpty()) {
                    return Unit.INSTANCE;
                }
                if (this.c.isEmpty()) {
                    bVar.a = this;
                    bVar.b = map;
                    bVar.e = 1;
                    if (a(bVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = bVar.b;
                this = bVar.a;
                ResultKt.throwOnFailure(obj);
            }
            a(this.c, map);
            this.a.mkdirs(this.d);
            Json.Default r5 = Json.Default;
            LinkedHashMap linkedHashMap = this.c;
            r5.getSerializersModule();
            this.a.writeBytesToFile(this.e, StringsKt.encodeToByteArray(r5.encodeToString(new LinkedHashMapSerializer(StringSerializer.INSTANCE, StatisticRecord.Companion.serializer()), linkedHashMap)), false);
        } catch (Exception e) {
            Q2.a(this.b, "Failed to store Telemetry time event to file", e);
        }
        return Unit.INSTANCE;
    }
}
