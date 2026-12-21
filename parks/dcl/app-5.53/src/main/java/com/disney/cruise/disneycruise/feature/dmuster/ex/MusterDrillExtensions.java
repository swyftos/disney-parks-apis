package com.disney.cruise.disneycruise.feature.dmuster.ex;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.feature.dmuster.MusterDrillFlowState;
import com.disney.cruise.disneycruise.feature.dmuster.MusterDrillStatus;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MusterDrillExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0000*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;", "", "isIncompleteOrCompleteNowMusterDrillStatus", "(Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;)Z", "", "getMusterDrillStatus", "(Ljava/lang/String;)Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillFlowState;", "getMusterDrillFlowState", "(Ljava/lang/String;)Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillFlowState;", "disney-dcl_release"}, k = 2, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@JvmName(name = "MusterDrillExtensions")
@SourceDebugExtension({"SMAP\nMusterDrillExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusterDrillExtensions.kt\ncom/disney/cruise/disneycruise/feature/dmuster/ex/MusterDrillExtensions\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,36:1\n1310#2,2:37\n1310#2,2:39\n*S KotlinDebug\n*F\n+ 1 MusterDrillExtensions.kt\ncom/disney/cruise/disneycruise/feature/dmuster/ex/MusterDrillExtensions\n*L\n22#1:37,2\n30#1:39,2\n*E\n"})
public final class MusterDrillExtensions {
    public static final boolean isIncompleteOrCompleteNowMusterDrillStatus(MusterDrillStatus musterDrillStatus) {
        Intrinsics.checkNotNullParameter(musterDrillStatus, "<this>");
        return musterDrillStatus == MusterDrillStatus.INCOMPLETE || musterDrillStatus == MusterDrillStatus.COMPLETE_NOW || musterDrillStatus == MusterDrillStatus.INCOMPLETE_DEFAULT;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:12:0x0024 A[RETURN] */
    public static final MusterDrillStatus getMusterDrillStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        for (MusterDrillStatus musterDrillStatus : MusterDrillStatus.values()) {
            if (StringsKt.equals(musterDrillStatus.getStatusString(), str, true)) {
                if (musterDrillStatus == null) {
                    return MusterDrillStatus.INCOMPLETE_DEFAULT;
                }
                return musterDrillStatus;
            }
        }
        musterDrillStatus = null;
        if (musterDrillStatus == null) {
            return MusterDrillStatus.INCOMPLETE_DEFAULT;
        }
        return musterDrillStatus;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x001f A[RETURN] */
    public static final MusterDrillFlowState getMusterDrillFlowState(String str) {
        for (MusterDrillFlowState musterDrillFlowState : MusterDrillFlowState.values()) {
            if (StringsKt.equals(musterDrillFlowState.getStateString(), str, true)) {
                if (musterDrillFlowState == null) {
                    return MusterDrillFlowState.LITE_DEFAULT;
                }
                return musterDrillFlowState;
            }
        }
        musterDrillFlowState = null;
        if (musterDrillFlowState == null) {
            return MusterDrillFlowState.LITE_DEFAULT;
        }
        return musterDrillFlowState;
    }
}
