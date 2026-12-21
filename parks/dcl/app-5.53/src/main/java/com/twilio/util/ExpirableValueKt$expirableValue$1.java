package com.twilio.util;

import com.twilio.voice.EventKeys;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: ExpirableValue.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J&\u0010\u0007\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0096\u0002¢\u0006\u0002\u0010\u000bJ.\u0010\f\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n2\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u000f"}, d2 = {"com/twilio/util/ExpirableValueKt$expirableValue$1", "Lkotlin/properties/ReadWriteProperty;", "", "timer", "Lcom/twilio/util/Timer;", EventKeys.VALUE_KEY, "Ljava/lang/Object;", "getValue", "thisRef", "property", "Lkotlin/reflect/KProperty;", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "setValue", "", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "shared-internal_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExpirableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpirableValue.kt\ncom/twilio/util/ExpirableValueKt$expirableValue$1\n+ 2 Timer.kt\ncom/twilio/util/Timer\n*L\n1#1,27:1\n24#2,7:28\n*S KotlinDebug\n*F\n+ 1 ExpirableValue.kt\ncom/twilio/util/ExpirableValueKt$expirableValue$1\n*L\n24#1:28,7\n*E\n"})
public final class ExpirableValueKt$expirableValue$1<T> implements ReadWriteProperty<Object, T> {
    final /* synthetic */ long $ttl;
    private final Timer timer;
    private T value;

    ExpirableValueKt$expirableValue$1(CoroutineScope coroutineScope, long j) {
        this.$ttl = j;
        this.timer = new Timer(coroutineScope);
    }

    public T getValue(Object thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.value;
    }

    public void setValue(Object thisRef, KProperty<?> property, T value) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.value = value;
        Timer timer = this.timer;
        long j = this.$ttl;
        timer.cancel();
        timer.setJob(BuildersKt.launch$default(timer.getScope(), (CoroutineContext) null, (CoroutineStart) null, new ExpirableValueKt$expirableValue$1$setValue$$inlined$scheduleVtjQ1oo$1(j, timer, null, this), 3, (Object) null));
    }
}
