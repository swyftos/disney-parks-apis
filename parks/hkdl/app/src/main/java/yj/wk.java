package yj;

import com.contentsquare.android.internal.features.srm.SrmKeysCache;
import java.util.LinkedHashSet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.features.srm.SrmKeysCache$plusAssign$2", f = "SrmKeysCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class wk extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SrmKeysCache j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk(SrmKeysCache srmKeysCache, Continuation<? super wk> continuation) {
        super(2, continuation);
        this.j = srmKeysCache;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wk(this.j, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new wk(this.j, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        SrmKeysCache srmKeysCache = this.j;
        synchronized (srmKeysCache) {
            Json.Default r4 = Json.Default;
            LinkedHashSet linkedHashSet = srmKeysCache.d;
            r4.getSerializersModule();
            String strEncodeToString = r4.encodeToString(new LinkedHashSetSerializer(SrmKeysCache.Key.Companion.serializer()), linkedHashSet);
            srmKeysCache.a.o(srmKeysCache.e);
            srmKeysCache.a.s(srmKeysCache.f, StringsKt.encodeToByteArray(strEncodeToString), false);
            srmKeysCache.i.f("Saved " + srmKeysCache.d.size() + " keys to disk.");
        }
        return Unit.INSTANCE;
    }
}
