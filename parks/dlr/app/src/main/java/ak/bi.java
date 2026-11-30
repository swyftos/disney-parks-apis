package ak;

import android.content.Context;
import com.contentsquare.android.internal.core.telemetry.event.StatisticRecord;
import java.io.File;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nTelemetryStatisticsStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryStatisticsStorage.kt\ncom/contentsquare/android/internal/core/telemetry/storage/TelemetryStatisticsStorage\n+ 2 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n*L\n1#1,93:1\n113#2:94\n96#3:95\n*S KotlinDebug\n*F\n+ 1 TelemetryStatisticsStorage.kt\ncom/contentsquare/android/internal/core/telemetry/storage/TelemetryStatisticsStorage\n*L\n53#1:94\n70#1:95\n*E\n"})
public final class bi {

    @NotNull
    public final gj.h a;

    @NotNull
    public final String b;

    @NotNull
    public final cj.c c;

    @NotNull
    public final String d;

    @Nullable
    public StatisticRecord e;

    public bi(@NotNull gj.h hVar, @NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(hVar, "fileStorageUtil");
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(str, "fileName");
        this.a = hVar;
        this.b = str;
        this.c = new cj.c("TelemetryStatisticsStorage");
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("cs");
        sb.append(str2);
        sb.append("telemetry");
        this.d = sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@Nullable StatisticRecord statisticRecord, @NotNull ContinuationImpl continuationImpl) {
        oh ohVar;
        if (continuationImpl instanceof oh) {
            ohVar = (oh) continuationImpl;
            int i = ohVar.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                ohVar.s = i - Integer.MIN_VALUE;
            } else {
                ohVar = new oh(this, continuationImpl);
            }
        } else {
            ohVar = new oh(this, continuationImpl);
        }
        Object obj = ohVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = ohVar.s;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (statisticRecord == null) {
                    return Unit.INSTANCE;
                }
                if (this.e == null) {
                    ohVar.o = this;
                    ohVar.p = statisticRecord;
                    ohVar.s = 1;
                    if (b(ohVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                statisticRecord = ohVar.p;
                this = ohVar.o;
                ResultKt.throwOnFailure(obj);
            }
            StatisticRecord.a aVar = StatisticRecord.Companion;
            StatisticRecord statisticRecord2 = this.e;
            aVar.getClass();
            StatisticRecord statisticRecordA = StatisticRecord.a.a(statisticRecord, statisticRecord2);
            if (Intrinsics.areEqual(statisticRecordA, this.e)) {
                return Unit.INSTANCE;
            }
            this.a.o(this.d);
            gj.h hVar = this.a;
            String str = this.d + File.separator + this.b;
            Json.Default r2 = Json.Default;
            r2.getSerializersModule();
            byte[] bytes = r2.encodeToString(aVar.serializer(), statisticRecordA).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            hVar.s(str, bytes, false);
            this.e = statisticRecordA;
            return Unit.INSTANCE;
        } catch (Exception e) {
            wd.a(this.c, "Failed to store Telemetry statistics event to file", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object b(@NotNull ContinuationImpl continuationImpl) {
        ch chVar;
        if (continuationImpl instanceof ch) {
            chVar = (ch) continuationImpl;
            int i = chVar.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                chVar.q = i - Integer.MIN_VALUE;
            } else {
                chVar = new ch(this, continuationImpl);
            }
        } else {
            chVar = new ch(this, continuationImpl);
        }
        Object obj = chVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = chVar.q;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                StatisticRecord statisticRecord = this.e;
                if (statisticRecord != null) {
                    return statisticRecord;
                }
                List<String> listQ = this.a.q(this.d + File.separator + this.b);
                if (listQ.isEmpty() || StringsKt.trim(listQ.get(0)).toString().length() <= 0) {
                    return null;
                }
                Json.Default r5 = Json.Default;
                String str = listQ.get(0);
                r5.getSerializersModule();
                StatisticRecord statisticRecord2 = (StatisticRecord) r5.decodeFromString(BuiltinSerializersKt.getNullable(StatisticRecord.Companion.serializer()), str);
                this.e = statisticRecord2;
                return statisticRecord2;
            } catch (Exception e) {
                wd.a(this.c, "Failed to decode JSON from file", e);
                chVar.q = 1;
                if (c() == coroutine_suspended) {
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

    @Nullable
    public final Unit c() {
        try {
            this.e = null;
            this.a.b(this.d + File.separator + this.b);
        } catch (Exception e) {
            wd.a(this.c, "Failed to delete file from path", e);
        }
        return Unit.INSTANCE;
    }
}
