package yj;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nQualitySettingsAppliedEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QualitySettingsAppliedEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/quality/QualitySettingsAppliedEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 QualitySettingsAppliedKt.kt\ncom/contentsquare/proto/sessionreplay/v1/QualitySettingsAppliedKtKt\n+ 5 QualitySettingsAppliedKt.kt\ncom/contentsquare/proto/sessionreplay/v1/QualitySettingsAppliedKt\n*L\n1#1,89:1\n11#2:90\n1#3:91\n1#3:93\n1#3:95\n1#3:97\n11#4:92\n126#5:94\n204#5:96\n*S KotlinDebug\n*F\n+ 1 QualitySettingsAppliedEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/quality/QualitySettingsAppliedEvent\n*L\n44#1:90\n44#1:91\n45#1:93\n48#1:95\n52#1:97\n45#1:92\n48#1:94\n52#1:96\n*E\n"})
public final class n5 extends da {
    public final m4 b;
    public final com.contentsquare.android.core.features.config.model.a c;
    public final com.contentsquare.android.core.features.config.model.a d;
    public final dj.d e;
    public final dj.d f;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[m4.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[com.contentsquare.android.core.features.config.model.a.values().length];
            try {
                iArr2[com.contentsquare.android.core.features.config.model.a.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[com.contentsquare.android.core.features.config.model.a.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[com.contentsquare.android.core.features.config.model.a.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr2;
            int[] iArr3 = new int[dj.d.values().length];
            try {
                iArr3[dj.d.OFFLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[dj.d.CONNECTIVITY_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[dj.d.WIFI.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            b = iArr3;
        }
    }

    public n5(long j, m4 m4Var, com.contentsquare.android.core.features.config.model.a aVar, com.contentsquare.android.core.features.config.model.a aVar2, dj.d dVar, dj.d dVar2) {
        Intrinsics.checkNotNullParameter(m4Var, "changeReason");
        Intrinsics.checkNotNullParameter(aVar, "previousQualityLevel");
        Intrinsics.checkNotNullParameter(aVar2, "currentQualityLevel");
        Intrinsics.checkNotNullParameter(dVar, "previousConnectionType");
        Intrinsics.checkNotNullParameter(dVar2, "currentConnectionType");
        this.b = m4Var;
        this.c = aVar;
        this.d = aVar2;
        this.e = dVar;
        this.f = dVar2;
        b(j);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // yj.da
    /* JADX INFO: renamed from: c */
    public final SessionRecordingV1.Event getBaseEvent() throws NoWhenBranchMatchedException {
        SessionRecordingV1.QualitySettingsApplied.b bVar;
        ek.b bVar2;
        ek.b bVar3;
        ek.a aVar;
        ek.a aVar2;
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.b);
        com.contentsquare.proto.sessionreplay.v1.r.a.a aVar3 = com.contentsquare.proto.sessionreplay.v1.r.a.b;
        SessionRecordingV1.QualitySettingsApplied.a aVarG = SessionRecordingV1.QualitySettingsApplied.g();
        Intrinsics.checkNotNullExpressionValue(aVarG, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.r.a aVarA = aVar3.a(aVarG);
        aVarA.e(a());
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 0) {
            bVar = SessionRecordingV1.QualitySettingsApplied.b.REASON_CONFIG_APPLIED;
        } else if (iOrdinal == 1) {
            bVar = SessionRecordingV1.QualitySettingsApplied.b.REASON_NETWORK_CHANGED;
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            bVar = SessionRecordingV1.QualitySettingsApplied.b.REASON_CPU_USAGE_CHANGED;
        }
        aVarA.d(bVar);
        com.contentsquare.proto.sessionreplay.v1.r rVar = com.contentsquare.proto.sessionreplay.v1.r.a;
        com.contentsquare.proto.sessionreplay.v1.t.a aVar4 = com.contentsquare.proto.sessionreplay.v1.t.b;
        SessionRecordingV1.QualitySettingsApplied.QualityLevels.a aVarD = SessionRecordingV1.QualitySettingsApplied.QualityLevels.d();
        Intrinsics.checkNotNullExpressionValue(aVarD, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.t tVarA = aVar4.a(aVarD);
        com.contentsquare.android.core.features.config.model.a aVar5 = this.c;
        int[] iArr = a.a;
        int i = iArr[aVar5.ordinal()];
        if (i == 1) {
            bVar2 = ek.b.RECORDING_QUALITY_LOW;
        } else if (i == 2) {
            bVar2 = ek.b.RECORDING_QUALITY_MEDIUM;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            bVar2 = ek.b.RECORDING_QUALITY_HIGH;
        }
        tVarA.c(bVar2);
        int i2 = iArr[this.d.ordinal()];
        if (i2 == 1) {
            bVar3 = ek.b.RECORDING_QUALITY_LOW;
        } else if (i2 == 2) {
            bVar3 = ek.b.RECORDING_QUALITY_MEDIUM;
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            bVar3 = ek.b.RECORDING_QUALITY_HIGH;
        }
        tVarA.b(bVar3);
        aVarA.c(tVarA.a());
        com.contentsquare.proto.sessionreplay.v1.s.a aVar6 = com.contentsquare.proto.sessionreplay.v1.s.b;
        SessionRecordingV1.QualitySettingsApplied.NetworkValues.a aVarD2 = SessionRecordingV1.QualitySettingsApplied.NetworkValues.d();
        Intrinsics.checkNotNullExpressionValue(aVarD2, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.s sVarA = aVar6.a(aVarD2);
        dj.d dVar = this.e;
        int[] iArr2 = a.b;
        int i3 = iArr2[dVar.ordinal()];
        if (i3 == 1 || i3 == 2) {
            aVar = ek.a.NETWORK_STATUS_OFFLINE;
        } else {
            aVar = i3 != 3 ? ek.a.NETWORK_STATUS_CELLULAR : ek.a.NETWORK_STATUS_WIFI;
        }
        sVarA.c(aVar);
        int i4 = iArr2[this.f.ordinal()];
        if (i4 == 1 || i4 == 2) {
            aVar2 = ek.a.NETWORK_STATUS_OFFLINE;
        } else {
            aVar2 = i4 != 3 ? ek.a.NETWORK_STATUS_CELLULAR : ek.a.NETWORK_STATUS_WIFI;
        }
        sVarA.b(aVar2);
        aVarA.b(sVarA.a());
        gVarA.l(aVarA.a());
        return gVarA.a();
    }

    public final String toString() {
        String string = getBaseEvent().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toProto().toString()");
        return string;
    }
}
