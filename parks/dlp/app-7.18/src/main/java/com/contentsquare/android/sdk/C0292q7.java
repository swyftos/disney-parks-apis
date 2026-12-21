package com.contentsquare.android.sdk;

import android.content.Context;
import ch.qos.logback.core.net.SyslogConstants;
import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.FileStorageUtil;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import com.contentsquare.android.internal.core.telemetry.event.StatisticRecord;
import java.io.File;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.q7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nTelemetryStatisticsStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryStatisticsStorage.kt\ncom/contentsquare/android/internal/core/telemetry/storage/TelemetryStatisticsStorage\n+ 2 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n*L\n1#1,93:1\n113#2:94\n96#3:95\n*S KotlinDebug\n*F\n+ 1 TelemetryStatisticsStorage.kt\ncom/contentsquare/android/internal/core/telemetry/storage/TelemetryStatisticsStorage\n*L\n53#1:94\n70#1:95\n*E\n"})
public final class C0292q7 implements InterfaceC0301r7<StatisticRecord> {

    @NotNull
    public final FileStorageUtil a;

    @NotNull
    public final String b;

    @NotNull
    public final Logger c;

    @NotNull
    public final String d;

    @Nullable
    public StatisticRecord e;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.q7$a */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.storage.TelemetryStatisticsStorage", f = "TelemetryStatisticsStorage.kt", i = {}, l = {SyslogConstants.LOG_AUTHPRIV}, m = "fetch", n = {}, s = {})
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
            return C0292q7.this.a(this);
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.q7$b */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.storage.TelemetryStatisticsStorage", f = "TelemetryStatisticsStorage.kt", i = {0, 0}, l = {45}, m = DatabaseConstants.STORE_TABLE_NAME, n = {"this", "data"}, s = {"L$0", "L$1"})
    public static final class b extends ContinuationImpl {
        public C0292q7 a;
        public StatisticRecord b;
        public /* synthetic */ Object c;
        public int e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return C0292q7.this.a((StatisticRecord) null, (Continuation<? super Unit>) this);
        }
    }

    public C0292q7(@NotNull FileStorageUtil fileStorageUtil, @NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(fileStorageUtil, "fileStorageUtil");
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(str, "fileName");
        this.a = fileStorageUtil;
        this.b = str;
        this.c = new Logger("TelemetryStatisticsStorage");
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("cs");
        sb.append(str2);
        sb.append(JsonConfigFeatureFlagNames.TELEMETRY);
        this.d = sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.contentsquare.android.sdk.InterfaceC0301r7
    @Nullable
    public final Object a(@NotNull Continuation<? super StatisticRecord> continuation) {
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
                StatisticRecord statisticRecord = this.e;
                if (statisticRecord != null) {
                    return statisticRecord;
                }
                List<String> fileContentByLine = this.a.readFileContentByLine(this.d + File.separator + this.b);
                if (fileContentByLine.isEmpty() || StringsKt.trim(fileContentByLine.get(0)).toString().length() <= 0) {
                    return null;
                }
                Json.Default r5 = Json.Default;
                String str = fileContentByLine.get(0);
                r5.getSerializersModule();
                StatisticRecord statisticRecord2 = (StatisticRecord) r5.decodeFromString(BuiltinSerializersKt.getNullable(StatisticRecord.Companion.serializer()), str);
                this.e = statisticRecord2;
                return statisticRecord2;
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
        return null;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0301r7
    @Nullable
    public final Unit clear() {
        try {
            this.e = null;
            this.a.deleteFileOrFolder(this.d + File.separator + this.b);
        } catch (Exception e) {
            Logger logger = this.c;
            StringBuilder sb = new StringBuilder("Failed to delete file from path:");
            sb.append(this.d + File.separator + this.b);
            Q2.a(logger, sb.toString(), e);
        }
        return Unit.INSTANCE;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0301r7
    public final /* bridge */ /* synthetic */ Object a(StatisticRecord statisticRecord, O3.e eVar) {
        return a(statisticRecord, (Continuation<? super Unit>) eVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@Nullable StatisticRecord statisticRecord, @NotNull Continuation<? super Unit> continuation) {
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
                if (statisticRecord == null) {
                    return Unit.INSTANCE;
                }
                if (this.e == null) {
                    bVar.a = this;
                    bVar.b = statisticRecord;
                    bVar.e = 1;
                    if (a(bVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                statisticRecord = bVar.b;
                this = bVar.a;
                ResultKt.throwOnFailure(obj);
            }
            StatisticRecord.a aVar = StatisticRecord.Companion;
            StatisticRecord statisticRecord2 = this.e;
            aVar.getClass();
            StatisticRecord statisticRecordA = StatisticRecord.a.a(statisticRecord, statisticRecord2);
            if (Intrinsics.areEqual(statisticRecordA, this.e)) {
                return Unit.INSTANCE;
            }
            this.a.mkdirs(this.d);
            FileStorageUtil fileStorageUtil = this.a;
            String str = this.d + File.separator + this.b;
            Json.Default r2 = Json.Default;
            r2.getSerializersModule();
            byte[] bytes = r2.encodeToString(aVar.serializer(), statisticRecordA).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            fileStorageUtil.writeBytesToFile(str, bytes, false);
            this.e = statisticRecordA;
            return Unit.INSTANCE;
        } catch (Exception e) {
            Q2.a(this.c, "Failed to store Telemetry statistics event to file", e);
        }
    }
}
