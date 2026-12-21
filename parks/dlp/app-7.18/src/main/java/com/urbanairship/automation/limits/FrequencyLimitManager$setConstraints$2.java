package com.urbanairship.automation.limits;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class FrequencyLimitManager$setConstraints$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ List $constraints;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ FrequencyLimitManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FrequencyLimitManager$setConstraints$2(FrequencyLimitManager frequencyLimitManager, List list, Continuation continuation) {
        super(1, continuation);
        this.this$0 = frequencyLimitManager;
        this.$constraints = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new FrequencyLimitManager$setConstraints$2(this.this$0, this.$constraints, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((FrequencyLimitManager$setConstraints$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x020f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:103:0x0214 A[Catch: Exception -> 0x0026, TryCatch #1 {Exception -> 0x0026, blocks: (B:7:0x0021, B:101:0x0210, B:103:0x0214, B:104:0x0218, B:106:0x0231, B:90:0x01cf, B:92:0x01d5, B:96:0x01f4, B:98:0x01fa, B:111:0x023c, B:109:0x0238, B:110:0x023b, B:12:0x0035, B:15:0x0045, B:78:0x0199, B:86:0x01c0, B:89:0x01c9, B:87:0x01c5, B:88:0x01c8, B:18:0x0052, B:75:0x0185, B:19:0x0057, B:28:0x007e, B:30:0x0082, B:31:0x0086, B:32:0x0097, B:34:0x009d, B:35:0x00ab, B:36:0x00ba, B:38:0x00c0, B:39:0x00ce, B:40:0x00d7, B:42:0x00dd, B:44:0x00ea, B:45:0x00ee, B:46:0x00f9, B:48:0x00ff, B:62:0x0146, B:52:0x0113, B:55:0x011a, B:56:0x011e, B:58:0x0124, B:60:0x0138, B:63:0x014a, B:64:0x0153, B:66:0x0159, B:68:0x0165, B:69:0x0169, B:71:0x016f, B:25:0x006e, B:105:0x0223, B:79:0x01a4, B:80:0x01ac, B:82:0x01b2, B:85:0x01be), top: B:118:0x0006, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01d5 A[Catch: Exception -> 0x0026, TryCatch #1 {Exception -> 0x0026, blocks: (B:7:0x0021, B:101:0x0210, B:103:0x0214, B:104:0x0218, B:106:0x0231, B:90:0x01cf, B:92:0x01d5, B:96:0x01f4, B:98:0x01fa, B:111:0x023c, B:109:0x0238, B:110:0x023b, B:12:0x0035, B:15:0x0045, B:78:0x0199, B:86:0x01c0, B:89:0x01c9, B:87:0x01c5, B:88:0x01c8, B:18:0x0052, B:75:0x0185, B:19:0x0057, B:28:0x007e, B:30:0x0082, B:31:0x0086, B:32:0x0097, B:34:0x009d, B:35:0x00ab, B:36:0x00ba, B:38:0x00c0, B:39:0x00ce, B:40:0x00d7, B:42:0x00dd, B:44:0x00ea, B:45:0x00ee, B:46:0x00f9, B:48:0x00ff, B:62:0x0146, B:52:0x0113, B:55:0x011a, B:56:0x011e, B:58:0x0124, B:60:0x0138, B:63:0x014a, B:64:0x0153, B:66:0x0159, B:68:0x0165, B:69:0x0169, B:71:0x016f, B:25:0x006e, B:105:0x0223, B:79:0x01a4, B:80:0x01ac, B:82:0x01b2, B:85:0x01be), top: B:118:0x0006, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:95:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fa A[Catch: Exception -> 0x0026, TryCatch #1 {Exception -> 0x0026, blocks: (B:7:0x0021, B:101:0x0210, B:103:0x0214, B:104:0x0218, B:106:0x0231, B:90:0x01cf, B:92:0x01d5, B:96:0x01f4, B:98:0x01fa, B:111:0x023c, B:109:0x0238, B:110:0x023b, B:12:0x0035, B:15:0x0045, B:78:0x0199, B:86:0x01c0, B:89:0x01c9, B:87:0x01c5, B:88:0x01c8, B:18:0x0052, B:75:0x0185, B:19:0x0057, B:28:0x007e, B:30:0x0082, B:31:0x0086, B:32:0x0097, B:34:0x009d, B:35:0x00ab, B:36:0x00ba, B:38:0x00c0, B:39:0x00ce, B:40:0x00d7, B:42:0x00dd, B:44:0x00ea, B:45:0x00ee, B:46:0x00f9, B:48:0x00ff, B:62:0x0146, B:52:0x0113, B:55:0x011a, B:56:0x011e, B:58:0x0124, B:60:0x0138, B:63:0x014a, B:64:0x0153, B:66:0x0159, B:68:0x0165, B:69:0x0169, B:71:0x016f, B:25:0x006e, B:105:0x0223, B:79:0x01a4, B:80:0x01ac, B:82:0x01b2, B:85:0x01be), top: B:118:0x0006, inners: #0, #2 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x01f8 -> B:107:0x0234). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x020d -> B:101:0x0210). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.automation.limits.FrequencyLimitManager$setConstraints$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
