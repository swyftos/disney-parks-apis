package ak;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.features.srm.SrmKeysCache$plusAssign$2", f = "SrmKeysCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class wk extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SrmKeysCache o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk(SrmKeysCache srmKeysCache, Continuation<? super wk> continuation) {
        super(2, continuation);
        this.o = srmKeysCache;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new wk(this.o, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new wk(this.o, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        SrmKeysCache srmKeysCache = this.o;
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
