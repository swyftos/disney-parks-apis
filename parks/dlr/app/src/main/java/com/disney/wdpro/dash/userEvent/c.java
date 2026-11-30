package com.disney.wdpro.dash.userEvent;

import com.google.common.base.a0;
import com.google.common.base.z;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p000kotlin.time.Duration;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a7\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"T", "Lkotlin/time/Duration;", "duration", "Lkotlin/Function0;", "supplier", "Lkotlin/properties/ReadOnlyProperty;", "", "a", "(JLkotlin/jvm/functions/Function0;)Lkotlin/properties/ReadOnlyProperty;", "dash-android_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class c {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00028\u00000\u0001J&\u0010\u0006\u001a\u00028\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R8\u0010\n\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/dash/userEvent/c$a", "Lkotlin/properties/ReadOnlyProperty;", "", "thisRef", "Lkotlin/reflect/KProperty;", "property", "getValue", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "Lcom/google/common/base/z;", "kotlin.jvm.PlatformType", "delegate", "Lcom/google/common/base/z;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements ReadOnlyProperty<Object, T> {
        private final z<T> delegate;

        a(final Function0<? extends T> function0, long j) {
            this.delegate = a0.b(new z() { // from class: com.disney.wdpro.dash.userEvent.b
                public final Object get() {
                    return c.a.b(function0);
                }
            }, Duration.m752getInWholeMillisecondsimpl(j), TimeUnit.MILLISECONDS);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object b(Function0 function0) {
            return function0.invoke();
        }

        public T getValue(Object thisRef, KProperty<?> property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return (T) this.delegate.get();
        }
    }

    @NotNull
    public static final <T> ReadOnlyProperty<Object, T> a(long j, @NotNull Function0<? extends T> function0) {
        Intrinsics.checkNotNullParameter(function0, "supplier");
        return new a(function0, j);
    }
}
