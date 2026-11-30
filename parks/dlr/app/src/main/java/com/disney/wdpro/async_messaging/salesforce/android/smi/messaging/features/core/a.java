package com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core;

import ah0.i;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.utils.e;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Singleton
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0097@¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/async_messaging/salesforce/android/smi/messaging/features/core/a;", "Lah0/i;", "Lol/a;", "Lcom/disney/wdpro/async_messaging/salesforce/b;", "hidden", "Lcom/disney/wdpro/commons/utils/e;", "commonsLocationUtils", "<init>", "(Lcom/disney/wdpro/async_messaging/salesforce/b;Lcom/disney/wdpro/commons/utils/e;)V", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "input", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/async_messaging/salesforce/b;", "b", "()Lcom/disney/wdpro/async_messaging/salesforce/b;", "Lcom/disney/wdpro/commons/utils/e;", "", "defaultValue", "Ljava/lang/String;", "getDefaultValue", "()Ljava/lang/String;", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nHiddenPreChat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HiddenPreChat.kt\ncom/disney/wdpro/async_messaging/salesforce/android/smi/messaging/features/core/HiddenPreChat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n1869#2,2:36\n*S KotlinDebug\n*F\n+ 1 HiddenPreChat.kt\ncom/disney/wdpro/async_messaging/salesforce/android/smi/messaging/features/core/HiddenPreChat\n*L\n26#1:36,2\n*E\n"})
public class a extends ol.a implements i {
    public static final int $stable = 8;

    @NotNull
    private final e commonsLocationUtils;

    @NotNull
    private final String defaultValue;

    @NotNull
    private final com.disney.wdpro.async_messaging.salesforce.b hidden;

    /* JADX INFO: renamed from: com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.HiddenPreChat", f = "HiddenPreChat.kt", i = {0, 0}, l = {25}, m = "setValues$suspendImpl", n = {"$this", "input"}, s = {"L$0", "L$1"}, v = 1)
    static final class C0023a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C0023a(Continuation<? super C0023a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.c(a.this, null, this);
        }
    }

    @Inject
    public a(@NotNull com.disney.wdpro.async_messaging.salesforce.b bVar, @NotNull e eVar) {
        Intrinsics.checkNotNullParameter(bVar, "hidden");
        Intrinsics.checkNotNullParameter(eVar, "commonsLocationUtils");
        this.hidden = bVar;
        this.commonsLocationUtils = eVar;
        this.defaultValue = "%S-HiddenPlaceholder";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object c(a aVar, List<? extends PreChatField> list, Continuation<? super List<? extends PreChatField>> continuation) {
        C0023a c0023a;
        if (continuation instanceof C0023a) {
            c0023a = (C0023a) continuation;
            int i = c0023a.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0023a.label = i - Integer.MIN_VALUE;
            } else {
                c0023a = aVar.new C0023a(continuation);
            }
        } else {
            c0023a = aVar.new C0023a(continuation);
        }
        Object obj = c0023a.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0023a.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.async_messaging.salesforce.b bVar = aVar.hidden;
            e eVar = aVar.commonsLocationUtils;
            c0023a.L$0 = aVar;
            c0023a.L$1 = list;
            c0023a.label = 1;
            if (bVar.m(eVar, c0023a) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c0023a.L$1;
            aVar = (a) c0023a.L$0;
            ResultKt.throwOnFailure(obj);
        }
        for (PreChatField preChatField : list) {
            String str = aVar.hidden.g().get(preChatField.getName());
            if (str != null) {
                preChatField.setUserInput(str);
                preChatField.getName();
                preChatField.getUserInput();
            }
        }
        return list;
    }

    @Nullable
    public Object a(@NotNull List<? extends PreChatField> list, @NotNull Continuation<? super List<? extends PreChatField>> continuation) {
        return c(this, list, continuation);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final com.disney.wdpro.async_messaging.salesforce.b getHidden() {
        return this.hidden;
    }
}
