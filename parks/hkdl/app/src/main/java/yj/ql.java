package yj;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.features.srm.SrmPayloadSplitter$split$1", f = "SrmPayloadSplitter.kt", i = {0, 0, 0}, l = {26, 36}, m = "invokeSuspend", n = {"$this$sequence", "bucket", "position"}, s = {"L$0", "L$1", "I$0"})
public final class ql extends RestrictedSuspendLambda implements Function2<SequenceScope<? super byte[]>, Continuation<? super Unit>, Object> {
    public ei j;
    public int k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ int n;
    public final /* synthetic */ am o;
    public final /* synthetic */ ArrayList p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql(int i, am amVar, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.n = i;
        this.o = amVar;
        this.p = arrayList;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ql qlVar = new ql(this.n, this.o, this.p, continuation);
        qlVar.m = obj;
        return qlVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((SequenceScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0049  */
    /* JADX WARN: Code duplicated, block: B:16:0x009b A[LOOP:0: B:14:0x0095->B:16:0x009b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:20:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:22:0x0101  */
    /* JADX WARN: Code duplicated, block: B:27:0x0121  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0110 -> B:25:0x0113). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x00eb
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yj.ql.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
